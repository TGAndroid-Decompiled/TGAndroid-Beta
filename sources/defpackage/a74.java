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
public final class a74 extends FrameLayout implements c6c, r18 {
    public Paint H;
    public byte I;
    public AnimatorSet J;
    public final i84 K;
    public int a;
    public int b;
    public final ei9 c;
    public final t3b d;
    public final TextView e;
    public final FrameLayout f;
    public final TextView h;
    public final TextView n;
    public final d09 r;
    public TLRPC.TL_inputStickerSetID s;
    public TLRPC.TL_inputStickerSetID w;
    public w64 x;
    public boolean y;

    public a74(i84 i84Var, Context context) {
        super(context);
        this.K = i84Var;
        l7c l7cVar = m7c.a;
        ?? imageView = new ImageView(context);
        this.c = imageView;
        imageView.f(2131624326, 24, 24, null);
        int i = j6c.Ff;
        f6c f6cVar = i84Var.d2;
        m7c.s(imageView, i, f6cVar, PorterDuff.Mode.SRC_ATOP);
        addView((View) imageView, zdf.i(20.0f, 20.0f, 8388611, 10.0f, 15.0f, 0.0f, 0.0f));
        t3b t3bVar = new t3b(context);
        this.d = t3bVar;
        t3bVar.setTextSize(15);
        m7c.W(t3bVar, i, f6cVar);
        t3bVar.setTypeface(cm.o());
        t3bVar.setOnClickListener(new z64(this, (byte) 0));
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 11.0f);
        m7c.X(textView, i, f6cVar);
        textView.setTypeface(cm.o());
        int M = cm.M(8.0f);
        int i2 = j6c.yf;
        ShapeDrawable Y = j6c.Y(M, j6c.p1(0.12f, i84Var.x(i2)));
        i7c K = m7c.K(0.12f, i2);
        textView.setBackground(Y);
        m7c.j(textView, Y, K, null, f6cVar);
        textView.setPadding(cm.M(6.0f), cm.M(1.5f), cm.M(6.0f), cm.M(1.5f));
        textView.setText(on6.M0(2131749129, null));
        t3bVar.setEllipsizeByGradient(true);
        addView(t3bVar, zdf.i(-2.0f, -1.0f, 8388611, 15.0f, 15.0f, 0.0f, 0.0f));
        addView(textView, zdf.i(-2.0f, -2.0f, 8388611, 15.0f, 10.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setPadding(cm.M(11.0f), cm.M(11.0f), cm.M(11.0f), 0);
        frameLayout.setClipToPadding(false);
        frameLayout.setOnClickListener(new z64(this, (byte) 1));
        addView(frameLayout, zdf.h(-2.0f, -1.0f, 8388725));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(cm.o());
        textView2.setText(on6.M0(2131754479, null));
        m7c.X(textView2, j6c.Bi, f6cVar);
        int i3 = j6c.xi;
        textView2.setBackground(b6c.d(i84Var.x(i3), i84Var.x(j6c.zi), 16.0f));
        textView2.setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
        textView2.setGravity(17);
        textView2.setOnClickListener(new z64(this, (byte) 2));
        frameLayout.addView(textView2, zdf.h(-2.0f, 26.0f, 8388661));
        TextView textView3 = new TextView(context);
        this.n = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(cm.o());
        textView3.setText(on6.M0(2131744379, null));
        m7c.X(textView3, j6c.Ai, f6cVar);
        textView3.setBackground(b6c.d(0, i84Var.x(i3) & 452984831, 16.0f));
        textView3.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        textView3.setGravity(17);
        textView3.setTranslationX(cm.M(4.0f));
        textView3.setOnClickListener(new z64(this, (byte) 3));
        frameLayout.addView(textView3, zdf.h(-2.0f, 26.0f, 8388661));
        d09 d09Var = new d09(cm.M(16.0f), f6cVar, context, false);
        this.r = d09Var;
        d09Var.setIcon(2131624326);
        d09Var.b(on6.M0(2131743398, null), new z64(this, (byte) 4), false);
        try {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) d09Var.getIconView().getLayoutParams();
            marginLayoutParams.leftMargin = cm.M(1.0f);
            marginLayoutParams.topMargin = cm.M(1.0f);
            int M2 = cm.M(20.0f);
            marginLayoutParams.height = M2;
            marginLayoutParams.width = M2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) d09Var.getTextView().getLayoutParams();
            marginLayoutParams2.leftMargin = cm.M(5.0f);
            marginLayoutParams2.topMargin = cm.M(-0.5f);
            d09Var.getChildAt(0).setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
        } catch (Exception unused) {
        }
        this.f.addView(this.r, zdf.h(-2.0f, 26.0f, 8388661));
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
        w64 w64Var = this.x;
        if (w64Var == null) {
            return;
        }
        boolean z8 = w64Var.f;
        i84 i84Var = this.K;
        if (!z8 && !i84Var.t1.contains(Long.valueOf(w64Var.b.id))) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!this.x.e && !ztc.h(i84Var.g1).p() && !i84Var.Y0) {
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
        if (this.I == 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z3 != z4) {
            requestLayout();
        }
        this.I = b;
        AnimatorSet animatorSet = this.J;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.J = null;
        }
        if (b == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        d09 d09Var = this.r;
        d09Var.setEnabled(z5);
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
        t3b t3bVar = this.d;
        ei9 ei9Var = this.c;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.J = animatorSet2;
            if (b == 1) {
                f13 = 0.0f;
                c = 0;
            } else {
                c = 0;
                f13 = -cm.M(16.0f);
            }
            float[] fArr = new float[1];
            fArr[c] = f13;
            Property property = FrameLayout.TRANSLATION_X;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ei9Var, property, fArr);
            if (b == 1) {
                f14 = 1.0f;
            } else {
                f14 = 0.0f;
            }
            float[] fArr2 = new float[1];
            fArr2[c] = f14;
            Property property2 = FrameLayout.ALPHA;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ei9Var, property2, fArr2);
            if (b == 1) {
                f15 = cm.M(16.0f);
            } else {
                f15 = 0.0f;
            }
            float[] fArr3 = new float[1];
            fArr3[c] = f15;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(t3bVar, property, fArr3);
            if (b == 1) {
                f16 = 1.0f;
            } else {
                f16 = 0.0f;
            }
            float[] fArr4 = new float[1];
            fArr4[c] = f16;
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(d09Var, property2, fArr4);
            if (b == 1) {
                f17 = 1.0f;
            } else {
                f17 = 0.6f;
            }
            float[] fArr5 = new float[1];
            fArr5[c] = f17;
            Property property3 = FrameLayout.SCALE_X;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(d09Var, property3, fArr5);
            if (b == 1) {
                f18 = 1.0f;
            } else {
                f18 = 0.6f;
            }
            float[] fArr6 = new float[1];
            fArr6[c] = f18;
            Property property4 = FrameLayout.SCALE_Y;
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(d09Var, property4, fArr6);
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
            this.J.addListener(new ry1(this, b, (byte) 1));
            this.J.setDuration(250L);
            this.J.setInterpolator(new OvershootInterpolator(1.02f));
            this.J.start();
            return;
        }
        if (b == 1) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ei9Var.setAlpha(f);
        if (b == 1) {
            f2 = 0.0f;
        } else {
            f2 = -cm.M(16.0f);
        }
        ei9Var.setTranslationX(f2);
        if (b == 1) {
            f3 = cm.M(16.0f);
        } else {
            f3 = 0.0f;
        }
        t3bVar.setTranslationX(f3);
        if (b == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        d09Var.setAlpha(f4);
        if (b == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.6f;
        }
        d09Var.setScaleX(f5);
        if (b == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.6f;
        }
        d09Var.setScaleY(f6);
        if (b == 1) {
            i = 0;
        } else {
            i = 8;
        }
        d09Var.setVisibility(i);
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
        i84 i84Var = this.K;
        int i3 = i84Var.g1;
        if (i == v18.D0) {
            if (this.s != null && (p02 = l47.d0(i3).p0(this.s.id)) != null && p02.set != null) {
                e eVar = i84Var.c2;
                if (eVar == null) {
                    eVar = new nw0(this, (byte) 5);
                }
                h44.y0(eVar, p02, true, null, new b24(this, (byte) 7));
                this.s = null;
            }
            if (this.w != null && (p0 = l47.d0(i3).p0(this.w.id)) != null && p0.set != null) {
                e eVar2 = i84Var.c2;
                if (eVar2 == null) {
                    eVar2 = new nw0(this, (byte) 5);
                }
                e eVar3 = eVar2;
                s34 s34Var = new s34(this, p0, (byte) 3);
                Pattern pattern = h44.O1;
                if (eVar3.getFragmentView() != null) {
                    l47.d0(eVar3.getCurrentAccount()).j2(eVar3.getFragmentView().getContext(), p0, null, 0, eVar3, null, true, true, s34Var, false);
                }
                this.w = null;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.K.g1).n(this, v18.D0);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.y) {
            if (this.H == null) {
                Paint paint = new Paint(1);
                this.H = paint;
                paint.setStrokeWidth(1.0f);
                this.H.setColor(this.K.x(j6c.X6));
            }
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getMeasuredWidth(), 1.0f, this.H);
        } else {
            canvas2 = canvas;
        }
        super.onDraw(canvas2);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        int M = cm.M(11.0f) + this.f.getWidth();
        TextView textView = this.e;
        if (textView.getVisibility() == 0) {
            i5 = textView.getMeasuredWidth();
        } else {
            i5 = 0;
        }
        int i6 = M + i5;
        t3b t3bVar = this.d;
        t3bVar.setRightPadding(i6);
        if (textView.getVisibility() == 0) {
            textView.setTranslationX(cm.M(4.0f) + t3bVar.getTextWidth());
            float M2 = cm.M(4.0f) + (t3bVar.getMaxTextWidth() - i6);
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
        if (this.I == 0) {
            f = 10.0f;
        } else {
            f = 15.0f;
        }
        marginLayoutParams.topMargin = cm.M(f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (this.I == 0) {
            f2 = 32.0f;
        } else {
            f2 = 42.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cm.M(f2), 1073741824));
    }

    @Override
    public final void updateColors() {
        i84 i84Var = this.K;
        try {
            int x = i84Var.x(j6c.xi);
            int x2 = i84Var.x(j6c.zi);
            if (x != this.a || x2 != this.b) {
                this.a = x;
                this.b = x2;
                TextView textView = this.h;
                if (textView != null) {
                    j6c.F1(textView.getBackground(), x, false);
                    j6c.F1(textView.getBackground(), x2, true);
                    textView.invalidate();
                }
                TextView textView2 = this.n;
                if (textView2 != null) {
                    j6c.F1(textView2.getBackground(), x & 452984831, true);
                    textView2.invalidate();
                }
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
