package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class o34 extends FrameLayout implements kvb, ut7 {
    public Paint E;
    public byte F;
    public AnimatorSet G;
    public final w44 H;
    public int a;
    public int b;
    public final g99 c;
    public final tta d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final kr8 r;
    public TLRPC.TL_inputStickerSetID s;
    public TLRPC.TL_inputStickerSetID w;
    public k34 x;
    public boolean y;

    public o34(w44 w44Var, Context context) {
        super(context);
        this.H = w44Var;
        pwb pwbVar = qwb.a;
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.f(2131624313, 24, 24, null);
        int i = svb.Lf;
        nvb nvbVar = w44Var.a2;
        qwb.s(imageView, i, nvbVar, PorterDuff.Mode.SRC_ATOP);
        addView((View) imageView, n0f.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        tta ttaVar = new tta(context);
        this.d = ttaVar;
        ttaVar.setTextSize(15);
        qwb.W(ttaVar, i, nvbVar);
        ttaVar.setTypeface(ul.o());
        ttaVar.setOnClickListener(new n34(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        qwb.X(textView, i, nvbVar);
        textView.setTypeface(ul.o());
        int M = ul.M(8.0f);
        int i2 = svb.Ef;
        ShapeDrawable b0 = svb.b0(M, svb.r1(0.12f, w44Var.y(i2)));
        mwb K = qwb.K(0.12f, i2);
        textView.setBackground(b0);
        qwb.j(textView, b0, K, null, nvbVar);
        textView.setPadding(ul.M(6.0f), ul.M(1.5f), ul.M(6.0f), ul.M(1.5f));
        textView.setText(fg6.M0(2131749191, null));
        ttaVar.setEllipsizeByGradient(true);
        addView(ttaVar, n0f.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, n0f.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(ul.M(11.0f), ul.M(11.0f), ul.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new n34(this, (byte) 1));
        addView(frameLayout, n0f.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(ul.o());
        textView2.setText(fg6.M0(2131754479, null));
        qwb.X(textView2, svb.Hi, nvbVar);
        int i3 = svb.Di;
        textView2.setBackground(jvb.d(w44Var.y(i3), w44Var.y(svb.Fi), 16.0f));
        textView2.setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new n34(this, (byte) 2));
        frameLayout.addView(textView2, n0f.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(ul.o());
        textView3.setText(fg6.M0(2131744454, null));
        qwb.X(textView3, svb.Gi, nvbVar);
        textView3.setBackground(jvb.d(0, w44Var.y(i3) & 452984831, 16.0f));
        textView3.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(ul.M(4.0f));
        textView3.setOnClickListener(new n34(this, (byte) 3));
        frameLayout.addView(textView3, n0f.h(-2.0f, 26.0f, 8388661));
        kr8 kr8Var = new kr8(ul.M(16.0f), nvbVar, context, false);
        this.r = kr8Var;
        kr8Var.setIcon(2131624313);
        kr8Var.b(fg6.M0(2131743473, null), new n34(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) kr8Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = ul.M(1.0f);
            marginLayoutParams.topMargin = ul.M(1.0f);
            int M2 = ul.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) kr8Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = ul.M(5.0f);
            marginLayoutParams2.topMargin = ul.M(-0.5f);
            kr8Var.getChildAt(0).setPadding(ul.M(8.0f), 0, ul.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, n0f.h(-2.0f, 26.0f, 8388661));
        setWillNotDraw(false);
    }

    public final void a(boolean z) {
        boolean z2;
        byte b;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i;
        float f7;
        float f8;
        float f9;
        int i2;
        float f10;
        float f11;
        float f12;
        int i3;
        char c;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        float f20;
        float f21;
        float f22;
        float f23;
        float f24;
        k34 k34Var = this.x;
        if (k34Var == null) {
            return;
        }
        boolean z8 = k34Var.f;
        w44 w44Var = this.H;
        if (!z8 && !w44Var.q1.contains(Long.valueOf(k34Var.b.id))) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!this.x.e && !uic.h(w44Var.d1).p() && !w44Var.V0) {
            b = 1;
        } else if (this.x.g) {
            if (z2) {
                b = 3;
            } else {
                b = 2;
            }
        } else {
            b = 0;
        }
        if (b == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.F == 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z3 != z4) {
            requestLayout();
        }
        this.F = b;
        AnimatorSet animatorSet = this.G;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.G = null;
        }
        if (b == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        kr8 kr8Var = this.r;
        kr8Var.setEnabled(z5);
        if (b == 2) {
            z6 = true;
        } else {
            z6 = false;
        }
        TextView textView = this.h;
        textView.setEnabled(z6);
        if (b == 3) {
            z7 = true;
        } else {
            z7 = false;
        }
        TextView textView2 = this.n;
        textView2.setEnabled(z7);
        tta ttaVar = this.d;
        g99 g99Var = this.c;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.G = animatorSet2;
            if (b == 1) {
                f13 = 0.0f;
                c = 0;
            } else {
                c = 0;
                f13 = -ul.M(16.0f);
            }
            float[] fArr = new float[1];
            fArr[c] = f13;
            Property property = FrameLayout.TRANSLATION_X;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(g99Var, property, fArr);
            if (b == 1) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            float[] fArr2 = new float[1];
            fArr2[c] = f14;
            Property property2 = FrameLayout.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(g99Var, property2, fArr2);
            if (b == 1) {
                f15 = ul.M(16.0f);
            } else {
                f15 = 0.0f;
            }
            float[] fArr3 = new float[1];
            fArr3[c] = f15;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ttaVar, property, fArr3);
            if (b == 1) {
                f16 = 1.0f;
            } else {
                f16 = 0.0f;
            }
            float[] fArr4 = new float[1];
            fArr4[c] = f16;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(kr8Var, property2, fArr4);
            if (b == 1) {
                f17 = 1.0f;
            } else {
                f17 = 0.6f;
            }
            float[] fArr5 = new float[1];
            fArr5[c] = f17;
            Property property3 = FrameLayout.SCALE_X;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(kr8Var, property3, fArr5);
            if (b == 1) {
                f18 = 1.0f;
            } else {
                f18 = 0.6f;
            }
            float[] fArr6 = new float[1];
            fArr6[c] = f18;
            Property property4 = FrameLayout.SCALE_Y;
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(kr8Var, property4, fArr6);
            if (b == 2) {
                f19 = 1.0f;
            } else {
                f19 = 0.0f;
            }
            float[] fArr7 = new float[1];
            fArr7[c] = f19;
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(textView, property2, fArr7);
            if (b == 2) {
                f20 = 1.0f;
            } else {
                f20 = 0.6f;
            }
            float[] fArr8 = new float[1];
            fArr8[c] = f20;
            ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(textView, property3, fArr8);
            if (b == 2) {
                f21 = 1.0f;
            } else {
                f21 = 0.6f;
            }
            float[] fArr9 = new float[1];
            fArr9[c] = f21;
            ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(textView, property4, fArr9);
            if (b == 3) {
                f22 = 1.0f;
            } else {
                f22 = 0.0f;
            }
            float[] fArr10 = new float[1];
            fArr10[c] = f22;
            ObjectAnimator ofFloat10 = ObjectAnimator.ofFloat(textView2, property2, fArr10);
            if (b == 3) {
                f23 = 1.0f;
            } else {
                f23 = 0.6f;
            }
            float[] fArr11 = new float[1];
            fArr11[c] = f23;
            ObjectAnimator ofFloat11 = ObjectAnimator.ofFloat(textView2, property3, fArr11);
            if (b == 3) {
                f24 = 1.0f;
            } else {
                f24 = 0.6f;
            }
            float[] fArr12 = new float[1];
            fArr12[c] = f24;
            ObjectAnimator ofFloat12 = ObjectAnimator.ofFloat(textView2, property4, fArr12);
            Animator[] animatorArr = new Animator[12];
            animatorArr[c] = ofFloat;
            animatorArr[1] = ofFloat2;
            animatorArr[2] = ofFloat3;
            animatorArr[3] = ofFloat4;
            animatorArr[4] = ofFloat5;
            animatorArr[5] = ofFloat6;
            animatorArr[6] = ofFloat7;
            animatorArr[7] = ofFloat8;
            animatorArr[8] = ofFloat9;
            animatorArr[9] = ofFloat10;
            animatorArr[10] = ofFloat11;
            animatorArr[11] = ofFloat12;
            animatorSet2.playTogether(animatorArr);
            this.G.addListener(new yz1(this, b, (byte) 1));
            this.G.setDuration(250L);
            this.G.setInterpolator(new OvershootInterpolator(1.02f));
            this.G.start();
            return;
        }
        if (b == 1) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        g99Var.setAlpha(f);
        if (b == 1) {
            f2 = 0.0f;
        } else {
            f2 = -ul.M(16.0f);
        }
        g99Var.setTranslationX(f2);
        if (b == 1) {
            f3 = ul.M(16.0f);
        } else {
            f3 = 0.0f;
        }
        ttaVar.setTranslationX(f3);
        if (b == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        kr8Var.setAlpha(f4);
        if (b == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.6f;
        }
        kr8Var.setScaleX(f5);
        if (b == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.6f;
        }
        kr8Var.setScaleY(f6);
        if (b == 1) {
            i = 0;
        } else {
            i = 8;
        }
        kr8Var.setVisibility(i);
        if (b == 2) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        textView.setAlpha(f7);
        if (b == 2) {
            f8 = 1.0f;
        } else {
            f8 = 0.6f;
        }
        textView.setScaleX(f8);
        if (b == 2) {
            f9 = 1.0f;
        } else {
            f9 = 0.6f;
        }
        textView.setScaleY(f9);
        if (b == 2) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        textView.setVisibility(i2);
        if (b == 3) {
            f10 = 1.0f;
        } else {
            f10 = 0.0f;
        }
        textView2.setAlpha(f10);
        if (b == 3) {
            f11 = 1.0f;
        } else {
            f11 = 0.6f;
        }
        textView2.setScaleX(f11);
        if (b == 3) {
            f12 = 1.0f;
        } else {
            f12 = 0.6f;
        }
        textView2.setScaleY(f12);
        if (b == 3) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        textView2.setVisibility(i3);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_messages_stickerSet p0;
        TLRPC.TL_messages_stickerSet p02;
        w44 w44Var = this.H;
        int i3 = w44Var.d1;
        if (i == yt7.D0) {
            if (this.s != null && (p02 = yw6.d0(i3).p0(this.s.id)) != null && p02.set != null) {
                e eVar = w44Var.Z1;
                if (eVar == null) {
                    eVar = new uv0(this, (byte) 5);
                }
                t04.z0(eVar, p02, true, null, new dy3(this, (byte) 8));
                this.s = null;
            }
            if (this.w != null && (p0 = yw6.d0(i3).p0(this.w.id)) != null && p0.set != null) {
                e eVar2 = w44Var.Z1;
                if (eVar2 == null) {
                    eVar2 = new uv0(this, (byte) 5);
                }
                e eVar3 = eVar2;
                h24 h24Var = new h24(this, p0, (byte) 2);
                Pattern pattern = t04.L1;
                if (eVar3.getFragmentView() != null) {
                    yw6.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), p0, null, 0, eVar3, null, true, true, h24Var, false);
                }
                this.w = null;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.H.d1).n(this, yt7.D0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.E == null) {
                Paint paint = new Paint(1);
                this.E = paint;
                paint.setStrokeWidth(1.0f);
                this.E.setColor(this.H.y(svb.d7));
            }
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, this.E);
        } else {
            canvas2 = canvas;
        }
        super.onDraw(canvas2);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        int M = ul.M(11.0f) + this.f.getWidth();
        TextView textView = this.e;
        if (textView.getVisibility() == 0) {
            i5 = textView.getMeasuredWidth();
        } else {
            i5 = 0;
        }
        int i6 = M + i5;
        tta ttaVar = this.d;
        ttaVar.setRightPadding(i6);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(ul.M(4.0f) + ttaVar.getTextWidth());
            float M2 = ul.M(4.0f) + (ttaVar.getMaxTextWidth() - i6);
            if (textView.getTranslationX() > M2) {
                textView.setTranslationX(M2);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        float f2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
        if (this.F == 0) {
            f = 10.0f;
        } else {
            f = 15.0f;
        }
        marginLayoutParams.topMargin = ul.M(f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (this.F == 0) {
            f2 = 32.0f;
        } else {
            f2 = 42.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ul.M(f2), 1073741824));
    }

    @Override
    public final void updateColors() {
        w44 w44Var = this.H;
        try {
            int y = w44Var.y(svb.Di);
            int y2 = w44Var.y(svb.Fi);
            if (y != this.a || y2 != this.b) {
                this.a = y;
                this.b = y2;
                TextView textView = this.h;
                if (textView != null) {
                    svb.H1(textView.getBackground(), y, false);
                    svb.H1(textView.getBackground(), y2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    svb.H1(textView2.getBackground(), y & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
