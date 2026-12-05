package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public abstract class pf5 extends FrameLayout {
    public boolean A0;
    public boolean B0;
    public ValueAnimator C0;
    public long D0;
    public ne5 E;
    public boolean E0;
    public ne5 F;
    public float F0;
    public final vc5 G;
    public float G0;
    public final eb5 H;
    public boolean H0;
    public final ArrayList I;
    public boolean I0;
    public final fu J;
    public float J0;
    public final hd0 K;
    public ValueAnimator K0;
    public final TextView L;
    public final UndoView[] L0;
    public boolean M;
    public boolean M0;
    public long N;
    public boolean N0;
    public float O;
    public ValueAnimator O0;
    public float P;
    public long P0;
    public float Q;
    public xc5 Q0;
    public float R;
    public float S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public final int a;
    public float a0;
    public boolean b;
    public final GradientDrawable b0;
    public float c;
    public final GradientDrawable c0;
    public long d;
    public final b63 d0;
    public me2 e;
    public final TextView e0;
    public boolean f;
    public final TextView f0;
    public final z81 g0;
    public long h;
    public boolean h0;
    public final hw3 i0;
    public le2 j0;
    public final nd5 k0;
    public final c51 l0;
    public final d7 m0;
    public float n;
    public final View n0;
    public final View o0;
    public float p0;
    public float q0;
    public ValueAnimator r;
    public float r0;
    public boolean s;
    public float s0;
    public float t0;
    public boolean u0;
    public float v0;
    public final ImageView w;
    public float w0;
    public final LongSparseIntArray x;
    public int x0;
    public final co y;
    public int y0;
    public float z0;

    public pf5(LaunchActivity launchActivity, vc5 vc5Var, eb5 eb5Var, ArrayList arrayList, le2 le2Var, nd5 nd5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new co((int[]) null);
        this.P = 1.0f;
        this.W = true;
        final ib5 ib5Var = (ib5) this;
        this.i0 = new hw3(ib5Var, (byte) 15);
        this.z0 = 1.0f;
        this.L0 = new UndoView[2];
        this.G = vc5Var;
        this.H = eb5Var;
        this.I = arrayList;
        this.j0 = le2Var;
        this.k0 = nd5Var;
        c51 c51Var = new c51(launchActivity, (byte) 2);
        this.l0 = c51Var;
        ee0 ee0Var = new ee0(false);
        ee0Var.a(-1);
        c51Var.setImageDrawable(ee0Var);
        c51Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        c51Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        c51Var.setBackground(lvb.f0(mo2.o(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.n0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, mo2.o(-16777216, 114)});
        this.b0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, j0f.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.o0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, mo2.o(-16777216, 114)});
        this.c0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, j0f.e(160, -1, 5));
        addView(c51Var, j0f.e(56, -1, 51));
        c51Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                ib5 ib5Var2 = ib5Var;
                switch (b) {
                    case 0:
                        ib5Var2.R0.onBackPressed();
                        return;
                    default:
                        if (ib5Var2.b) {
                            boolean z = !ib5Var2.f;
                            ib5Var2.f = z;
                            ib5Var2.d0.a(z, true);
                            ib5Var2.requestLayout();
                            return;
                        }
                        return;
                }
            }
        });
        d7 d7Var = new d7((byte) 2, launchActivity, ib5Var);
        this.m0 = d7Var;
        int M = pl.M(20.0f);
        int o = mo2.o(-1, 100);
        fg0 i0 = lvb.i0(M, M, M, M, 0, o, o);
        z81 z81Var = new z81(ib5Var, launchActivity, i0, (byte) 9);
        this.g0 = z81Var;
        z81Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                ib5 ib5Var2 = ib5Var;
                switch (b) {
                    case 0:
                        ib5Var2.R0.onBackPressed();
                        return;
                    default:
                        if (ib5Var2.b) {
                            boolean z = !ib5Var2.f;
                            ib5Var2.f = z;
                            ib5Var2.d0.a(z, true);
                            ib5Var2.requestLayout();
                            return;
                        }
                        return;
                }
            }
        });
        i0.setCallback(z81Var);
        addView(z81Var);
        b63 b63Var = new b63(launchActivity, 2131232303, -1);
        this.d0 = b63Var;
        b63Var.i = -pl.M(1.0f);
        b63Var.j = pl.M(2.0f);
        b63Var.k = pl.M(1.0f);
        b63Var.invalidateSelf();
        d7Var.setImageDrawable(b63Var);
        d7Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        addView(d7Var, j0f.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.e0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pl.o());
        textView.setText(ag6.M0(2131752572, null));
        TextView textView2 = new TextView(launchActivity);
        this.f0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(pl.o());
        textView2.setText(ag6.M0(2131752571, null));
        addView(textView, j0f.e(-2, -2, 51));
        addView(textView2, j0f.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(2131231280);
        imageView.setContentDescription(ag6.M0(2131754803, null));
        int M2 = pl.M(4.0f);
        imageView.setPadding(M2, M2, M2, M2);
        imageView.setBackground(lvb.f0(mo2.o(-1, 55), 1, -1));
        imageView.setOnClickListener(new ig3(ib5Var, nd5Var, (byte) 26));
        addView(imageView, j0f.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        fu fuVar = new fu(ib5Var, launchActivity, lvb.b0(pl.M(18.0f), mo2.o(lvb.w0(null, lvb.kh, false), 204)), (byte) 18);
        this.J = fuVar;
        hd0 hd0Var = new hd0(launchActivity, true);
        this.K = hd0Var;
        hd0Var.setStyle(10);
        fuVar.setClipChildren(false);
        fuVar.setClipToPadding(false);
        fuVar.addView(hd0Var, j0f.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.L = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        fuVar.addView(textView3, j0f.e(-2, -2, 16));
        addView(fuVar, j0f.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.L0[i] = new mt1(ib5Var, launchActivity);
            this.L0[i].setHideAnimationType(2);
            this.L0[i].setAdditionalTranslationY(pl.M(10.0f));
            addView(this.L0[i], j0f.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.g0.setVisibility(8);
        setIsTablet(nd5.r5);
    }

    public void setUiVisible(boolean z) {
        if (this.W != z) {
            this.W = z;
            nd5 nd5Var = ((ib5) this).R0;
            ib5 ib5Var = nd5Var.P3;
            if (ib5Var != null) {
                nd5Var.k5.a(!ib5Var.W, true);
            }
            hw3 hw3Var = this.i0;
            if (z && this.b) {
                if (!this.h0) {
                    this.h0 = true;
                    pl.f3(hw3Var, 3000L);
                }
            } else {
                this.h0 = false;
                pl.r(hw3Var);
            }
            ne5 ne5Var = this.E;
            if (ne5Var != null) {
                ne5Var.requestLayout();
            }
        }
    }

    public final void b(boolean z) {
        ValueAnimator ofFloat;
        long j;
        if (this.H0) {
            this.H0 = false;
            float f = this.J0;
            float[] fArr = new float[2];
            if (z) {
                fArr[0] = f;
                fArr[1] = 0.0f;
                ofFloat = ValueAnimator.ofFloat(fArr);
            } else {
                fArr[0] = f;
                fArr[1] = 0.0f;
                ofFloat = ValueAnimator.ofFloat(fArr);
            }
            this.K0 = ofFloat;
            ofFloat.addUpdateListener(new mf5(this, (byte) 0));
            this.K0.addListener(new of5(this, (byte) 1));
            ValueAnimator valueAnimator = this.K0;
            j63 j63Var = j63.f;
            valueAnimator.setInterpolator(j63Var);
            ValueAnimator valueAnimator2 = this.K0;
            if (z) {
                j = 350;
            } else {
                j = 200;
            }
            valueAnimator2.setDuration(j);
            this.K0.setInterpolator(j63Var);
            ne5 ne5Var = this.E;
            if (ne5Var != null) {
                je5 je5Var = ne5Var.a;
                ValueAnimator valueAnimator3 = this.K0;
                if (je5Var.F) {
                    je5Var.H.add(valueAnimator3);
                } else {
                    valueAnimator3.start();
                }
            } else {
                this.K0.start();
            }
            this.h = System.currentTimeMillis();
        }
        this.I0 = false;
    }

    public final boolean c() {
        if (!this.f && System.currentTimeMillis() - this.h > 2000 && !this.H0 && !this.u0) {
            return true;
        }
        return false;
    }

    public final void d() {
        ne5 ne5Var = this.E;
        if (ne5Var != null) {
            if (ne5Var.o0 || ne5Var.p0 != 0.0f) {
                ne5Var.o0 = false;
                ne5Var.p0 = 0.0f;
                ne5Var.a.invalidate();
                ne5Var.invalidate();
            }
            this.E.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        int i;
        ne5 ne5Var;
        int i2;
        ne5 ne5Var2;
        ne5 ne5Var3;
        float f;
        float alpha;
        float f2;
        int M;
        int M2;
        UndoView[] undoViewArr;
        if (nd5.r5) {
            this.T = true;
            super.dispatchDraw(canvas);
            this.T = false;
        }
        this.U = true;
        super.dispatchDraw(canvas);
        this.U = false;
        if (this.F != null || this.E != null) {
            vc5 vc5Var = this.G;
            float y = vc5Var.getY() - getTop();
            float measuredHeight = (vc5Var.getMeasuredHeight() + y) - vc5Var.getTranslationY();
            float f3 = this.c;
            canvas.save();
            boolean z3 = nd5.r5;
            if (!z3 && (ne5Var = this.E) != null && !ne5Var.P && ne5Var.c != null) {
                float f4 = 1.0f - f3;
                canvas.clipRect(0.0f, y * f4, getMeasuredWidth(), (getMeasuredHeight() * f3) + (measuredHeight * f4));
            } else if (z3) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            ne5 ne5Var4 = this.F;
            if (ne5Var4 != null && ne5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.F.getX(), this.F.getY());
                this.F.draw(canvas);
                canvas.restore();
            }
            ne5 ne5Var5 = this.E;
            if (ne5Var5 != null && ne5Var5.getParent() != null) {
                if (this.E.getAlpha() != 1.0f) {
                    RectF rectF = pl.P;
                    rectF.set(this.E.getX(), this.E.getY(), this.E.getX() + this.E.getMeasuredWidth(), this.E.getY() + this.E.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF, (int) (this.E.getAlpha() * 255.0f), 31);
                } else {
                    canvas.save();
                }
                if (!this.H0 && this.K0 == null) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight2 = getMeasuredHeight();
                    if (!nd5.q5 && !nd5.r5) {
                        i = pl.M(90.0f);
                    } else {
                        i = 0;
                    }
                    canvas.clipRect(0, 0, measuredWidth, measuredHeight2 - i);
                }
                canvas.translate(this.E.getX(), this.E.getY());
                ne5 ne5Var6 = this.E;
                float f5 = this.J0;
                if (ne5Var6.o0 != z || ne5Var6.p0 != f5) {
                    ne5Var6.o0 = z;
                    ne5Var6.p0 = f5;
                    ne5Var6.a.invalidate();
                    ne5Var6.invalidate();
                }
                ne5 ne5Var7 = this.E;
                if (!this.A0 && this.C0 == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                ne5Var7.i(this.z0, this.v0, this.w0, this.s0, this.t0, z2);
                this.E.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        for (int i3 = 0; i3 < 2; i3++) {
            UndoView[] undoViewArr2 = this.L0;
            if (undoViewArr2[i3].getVisibility() == 0) {
                canvas.save();
                if (nd5.q5) {
                    f2 = 0.0f;
                } else {
                    f2 = (1.0f - this.a0) * (-pl.M(90.0f));
                }
                float measuredWidth2 = getMeasuredWidth();
                int measuredHeight3 = getMeasuredHeight();
                if (nd5.q5) {
                    M = 0;
                } else {
                    M = pl.M(90.0f);
                }
                canvas.clipRect(0.0f, 0.0f, measuredWidth2, ((measuredHeight3 - M) + f2) - pl.M(18.0f));
                if (this.N0) {
                    canvas.translate(undoViewArr2[i3].getX() - pl.M(8.0f), undoViewArr2[i3].getY() - pl.M(8.0f));
                } else {
                    float x = undoViewArr2[i3].getX() - pl.M(8.0f);
                    float y2 = undoViewArr2[i3].getY();
                    if (nd5.q5) {
                        M2 = 0;
                    } else {
                        M2 = pl.M(90.0f);
                    }
                    canvas.translate(x, ((y2 - M2) + f2) - pl.M(26.0f));
                }
                if (undoViewArr2[i3].getAlpha() != 1.0f) {
                    undoViewArr = undoViewArr2;
                    canvas.saveLayerAlpha(0.0f, 0.0f, undoViewArr2[i3].getMeasuredWidth(), undoViewArr2[i3].getMeasuredHeight(), (int) (undoViewArr2[i3].getAlpha() * 255.0f), 31);
                } else {
                    undoViewArr = undoViewArr2;
                    canvas.save();
                }
                canvas.scale(undoViewArr[i3].getScaleX(), undoViewArr[i3].getScaleY(), undoViewArr[i3].getMeasuredWidth() / 2.0f, undoViewArr[i3].getMeasuredHeight() / 2.0f);
                undoViewArr[i3].draw(canvas);
                canvas.restore();
                canvas.restore();
            }
        }
        float f6 = (1.0f - this.a0) * this.c;
        ValueAnimator valueAnimator = this.O0;
        GradientDrawable gradientDrawable = this.b0;
        GradientDrawable gradientDrawable2 = this.c0;
        if (valueAnimator != null && (ne5Var2 = this.F) != null && (ne5Var3 = this.E) != null) {
            boolean z4 = ne5Var2.W;
            boolean z5 = ne5Var3.W;
            if (z4 != z5) {
                if (!z5) {
                    alpha = 1.0f - ne5Var3.getAlpha();
                } else {
                    alpha = ne5Var3.getAlpha();
                }
                f = alpha * f6;
            } else if (!z5) {
                f = 0.0f;
            } else {
                f = f6;
            }
            int i4 = (int) (f * 255.0f);
            gradientDrawable.setAlpha(i4);
            gradientDrawable2.setAlpha(i4);
        } else {
            ne5 ne5Var8 = this.E;
            float f7 = 255.0f * f6;
            if (ne5Var8 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - ne5Var8.a0) * f7));
                gradientDrawable2.setAlpha((int) ((1.0f - this.E.a0) * f7));
            } else {
                int i5 = (int) f7;
                gradientDrawable.setAlpha(i5);
                gradientDrawable2.setAlpha(i5);
            }
        }
        this.l0.setAlpha(f6);
        le2 le2Var = this.j0;
        d7 d7Var = this.m0;
        ImageView imageView = this.w;
        if (le2Var != null && le2Var.b.rtmp_stream) {
            d7Var.setAlpha(0.0f);
            d7Var.setVisibility(4);
            imageView.setAlpha(f6);
            imageView.setVisibility(0);
            if (nd5.q5) {
                imageView.setTranslationX((1.0f - this.a0) * (-pl.M(72.0f)));
            } else {
                imageView.setTranslationX(0.0f);
            }
        } else {
            d7Var.setAlpha(f6);
            d7Var.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(4);
        }
        int measuredWidth3 = getMeasuredWidth();
        TextView textView = this.e0;
        int measuredWidth4 = getMeasuredWidth();
        TextView textView2 = this.f0;
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - pl.M(1.0f);
        b63 b63Var = this.d0;
        float f8 = b63Var.g;
        float A = tg4.A(1.0f, f8, measuredWidth3 - textView.getMeasuredWidth(), (measuredWidth4 - textView2.getMeasuredWidth()) * f8) - pl.M(21.0f);
        if (nd5.r5) {
            i2 = pl.M(328.0f);
        } else if (nd5.q5) {
            i2 = pl.M(180.0f);
        } else {
            i2 = 0;
        }
        float f9 = A - i2;
        textView.setTranslationX(f9);
        textView2.setTranslationX(f9);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        z81 z81Var = this.g0;
        z81Var.setTranslationX(f9 - pl.M(36.0f));
        z81Var.setTranslationY((a.getCurrentActionBarHeight() - z81Var.getMeasuredHeight()) / 2.0f);
        d7Var.setTranslationX(f9 - pl.M(44.0f));
        textView.setAlpha((1.0f - b63Var.g) * f6);
        textView2.setAlpha(b63Var.g * f6);
        z81Var.setAlpha(f6);
        float f10 = this.P;
        int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
        fu fuVar = this.J;
        if (i6 != 0) {
            float f11 = f10 + 0.07272727f;
            this.P = f11;
            if (f11 > 1.0f) {
                this.P = 1.0f;
            } else {
                invalidate();
            }
            fuVar.invalidate();
        }
        boolean z6 = this.M;
        float f12 = this.O;
        if (z6) {
            if (f12 != 1.0f) {
                float f13 = f12 + 0.10666667f;
                this.O = f13;
                if (f13 > 1.0f) {
                    this.O = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f12 != 0.0f) {
            float f14 = f12 - 0.10666667f;
            this.O = f14;
            if (f14 < 0.0f) {
                this.O = 0.0f;
            } else {
                invalidate();
            }
        }
        if (nd5.q5) {
            fuVar.setTranslationY(pl.M(16.0f));
        } else {
            fuVar.setTranslationY((pl.M(8.0f) * this.a0) + ((1.0f - this.a0) * a.getCurrentActionBarHeight()) + pl.M(8.0f));
        }
        fuVar.setAlpha(this.O * this.c);
        fuVar.setScaleX((this.O * 0.5f) + 0.5f);
        fuVar.setScaleY((this.O * 0.5f) + 0.5f);
        if (nd5.r5) {
            this.V = true;
            super.dispatchDraw(canvas);
            this.V = false;
        } else {
            super.dispatchDraw(canvas);
        }
        eb5 eb5Var = this.H;
        if (eb5Var.getVisibility() == 0) {
            for (int i7 = 0; i7 < eb5Var.getChildCount(); i7++) {
                sd5 sd5Var = (sd5) eb5Var.getChildAt(i7);
                if (sd5Var.getVisibility() == 0 && sd5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(eb5Var.getX() + sd5Var.getX(), eb5Var.getY() + sd5Var.getY());
                    canvas.scale(sd5Var.getScaleX(), sd5Var.getScaleY(), sd5Var.getMeasuredWidth() / 2.0f, sd5Var.getMeasuredHeight() / 2.0f);
                    sd5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.U;
        vc5 vc5Var = this.G;
        if (z) {
            if ((view instanceof ne5) && ((ne5) view).y0) {
                float y = vc5Var.getY() - getTop();
                float measuredHeight = (vc5Var.getMeasuredHeight() + y) - vc5Var.getTranslationY();
                canvas.save();
                canvas.clipRect(0.0f, y, getMeasuredWidth(), measuredHeight);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
        } else {
            UndoView[] undoViewArr = this.L0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof ne5) {
                    ne5 ne5Var = (ne5) view;
                    if (ne5Var != this.E && ne5Var != this.F && !this.V && !ne5Var.y0) {
                        if (ne5Var.c != null) {
                            float y2 = vc5Var.getY() - getTop();
                            float measuredHeight2 = (vc5Var.getMeasuredHeight() + y2) - vc5Var.getTranslationY();
                            float f = this.c;
                            if (ne5Var.d == null) {
                                f = 0.0f;
                            }
                            canvas.save();
                            float f2 = 1.0f - f;
                            canvas.clipRect(0.0f, y2 * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight2 * f2));
                            boolean drawChild2 = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild2;
                        } else if (nd5.r5) {
                            canvas.save();
                            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            boolean drawChild3 = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild3;
                        } else {
                            return super.drawChild(canvas, view, j);
                        }
                    }
                } else if (!this.T) {
                    return super.drawChild(canvas, view, j);
                }
            }
        }
        return true;
    }

    public final void e(ne5 ne5Var) {
        this.I.remove(ne5Var);
        long C1 = e97.C1(ne5Var.x.a.peer);
        LongSparseIntArray longSparseIntArray = this.x;
        longSparseIntArray.put(C1, longSparseIntArray.get(C1, 0) - 1);
    }

    public final void f() {
        pf5 pf5Var;
        if (this.A0) {
            this.A0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.C0 = ofFloat;
            pf5Var = this;
            ofFloat.addUpdateListener(new cw4(pf5Var, this.z0, this.s0, this.t0, (byte) 1));
            pf5Var.C0.addListener(new of5(pf5Var, (byte) 2));
            pf5Var.C0.setDuration(350L);
            pf5Var.C0.setInterpolator(j63.f);
            pf5Var.C0.start();
            pf5Var.h = System.currentTimeMillis();
        } else {
            pf5Var = this;
        }
        pf5Var.B0 = false;
        pf5Var.u0 = false;
    }

    public abstract void g(boolean z);

    public UndoView getUndoView() {
        View[] viewArr = this.L0;
        if (viewArr[0].getVisibility() == 0) {
            UndoView undoView = viewArr[0];
            viewArr[0] = viewArr[1];
            viewArr[1] = undoView;
            undoView.d(2, true);
            removeView(viewArr[0]);
            addView(viewArr[0]);
        }
        return viewArr[0];
    }

    public final void h(defpackage.me2 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf5.h(me2):void");
    }

    public final void i(TLRPC.GroupCallParticipant groupCallParticipant, float f) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.I;
            if (i < arrayList.size()) {
                if (e97.C1(((ne5) arrayList.get(i)).x.a.peer) == e97.C1(groupCallParticipant.peer)) {
                    ((ne5) arrayList.get(i)).setAmplitude(f);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public abstract void j();

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return onTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int measuredWidth;
        int i4;
        int i5;
        boolean z = nd5.r5;
        View view = this.n0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = pl.M(328.0f);
        } else if (nd5.q5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = pl.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        if (nd5.q5 && !nd5.r5) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        this.o0.setVisibility(i3);
        z81 z81Var = this.g0;
        z81Var.getLayoutParams().height = pl.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.e0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.f0;
        textView2.measure(makeMeasureSpec2, i2);
        ViewGroup.LayoutParams layoutParams = z81Var.getLayoutParams();
        int M = pl.M(46.0f);
        if (!this.f) {
            measuredWidth = textView.getMeasuredWidth();
        } else {
            measuredWidth = textView2.getMeasuredWidth();
        }
        layoutParams.width = M + measuredWidth;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.J.getLayoutParams();
        if (nd5.q5) {
            i4 = pl.M(45.0f);
        } else {
            i4 = 0;
        }
        marginLayoutParams.rightMargin = i4;
        for (int i6 = 0; i6 < 2; i6++) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.L0[i6].getLayoutParams();
            if (this.N0) {
                marginLayoutParams2.rightMargin = pl.M(344.0f);
            } else {
                if (nd5.q5) {
                    i5 = pl.M(180.0f);
                } else {
                    i5 = 0;
                }
                marginLayoutParams2.rightMargin = i5;
            }
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pf5.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setGroupCall(le2 le2Var) {
        this.j0 = le2Var;
    }

    public void setIsTablet(boolean z) {
        int i;
        int i2;
        int i3;
        if (this.N0 != z) {
            this.N0 = z;
            c51 c51Var = this.l0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c51Var.getLayoutParams();
            if (z) {
                i = 85;
            } else {
                i = 51;
            }
            layoutParams.gravity = i;
            if (z) {
                i2 = pl.M(328.0f);
            } else {
                i2 = 0;
            }
            layoutParams.rightMargin = i2;
            if (z) {
                i3 = -pl.M(8.0f);
            } else {
                i3 = 0;
            }
            layoutParams.bottomMargin = i3;
            if (this.N0) {
                c51Var.setImageDrawable(getContext().getDrawable(2131232092));
                return;
            }
            ee0 ee0Var = new ee0(false);
            ee0Var.a(-1);
            c51Var.setImageDrawable(ee0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.a0 != f) {
            this.a0 = f;
            invalidate();
            ne5 ne5Var = this.E;
            if (ne5Var != null) {
                ne5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        hd0 hd0Var;
        boolean z2;
        boolean z3;
        int i;
        long j;
        TLRPC.Chat M0;
        TLRPC.User user;
        int i2 = 0;
        if (this.b && !this.N0 && this.e != null && this.r == null && this.j0 != null) {
            int i3 = this.k0.a;
            long j2 = 500;
            if (System.currentTimeMillis() - this.P0 < 500) {
                if (this.Q0 == null) {
                    xc5 xc5Var = new xc5(this, (byte) 7);
                    this.Q0 = xc5Var;
                    pl.f3(xc5Var, (System.currentTimeMillis() - this.P0) + 50);
                    return;
                }
                return;
            }
            this.P0 = System.currentTimeMillis();
            int i4 = 0;
            int i5 = 0;
            SpannableStringBuilder spannableStringBuilder = null;
            while (true) {
                int m = this.j0.P.m();
                hd0Var = this.K;
                if (i4 >= m) {
                    break;
                }
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.j0.P.f(this.j0.P.j(i4));
                if (!groupCallParticipant.self && !groupCallParticipant.muted_by_you) {
                    j = j2;
                    if (e97.C1(this.e.a.peer) == e97.C1(groupCallParticipant.peer)) {
                        i = i4;
                    } else {
                        long C1 = e97.C1(groupCallParticipant.peer);
                        i = i4;
                        if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime >= j) {
                            continue;
                        } else {
                            if (spannableStringBuilder == null) {
                                spannableStringBuilder = new SpannableStringBuilder();
                            }
                            if (i5 == 0) {
                                this.N = e97.C1(groupCallParticipant.peer);
                            }
                            if (i5 < 3) {
                                if (C1 > 0) {
                                    user = kh7.s1(i3).X1(Long.valueOf(C1));
                                    M0 = null;
                                } else {
                                    M0 = kh7.s1(i3).M0(Long.valueOf(C1));
                                    user = null;
                                }
                                if (user != null || M0 != null) {
                                    hd0Var.b(i5, i3, groupCallParticipant);
                                    if (i5 != 0) {
                                        spannableStringBuilder.append((CharSequence) ", ");
                                    }
                                    if (user != null) {
                                        spannableStringBuilder.append(bjc.k(user, true), new ofc(pl.o()), 0);
                                    } else {
                                        spannableStringBuilder.append(M0.title, new ofc(pl.o()), 0);
                                    }
                                }
                            }
                            i5++;
                            if (i5 == 3) {
                                break;
                            }
                        }
                    }
                } else {
                    i = i4;
                    j = j2;
                }
                i4 = i + 1;
                j2 = j;
            }
            if (i5 == 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            boolean z4 = this.M;
            TextView textView = this.L;
            if (!z4 && z2) {
                z3 = false;
            } else if (!z2 && z4) {
                this.M = z2;
                invalidate();
                return;
            } else {
                if (z4 && z2) {
                    fu fuVar = this.J;
                    this.Q = fuVar.getLeft();
                    this.S = fuVar.getRight();
                    this.R = textView.getLeft();
                    this.P = 0.0f;
                }
                z3 = z;
            }
            if (!z2) {
                this.M = z2;
                invalidate();
                return;
            }
            String J0 = ag6.J0(i5, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            textView.setText(spannableStringBuilder2);
            if (i5 != 0) {
                if (i5 == 1) {
                    i2 = pl.M(40.0f);
                } else if (i5 == 2) {
                    i2 = pl.M(64.0f);
                } else {
                    i2 = pl.M(88.0f);
                }
            }
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i2;
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = pl.M(16.0f);
            this.M = z2;
            invalidate();
            while (i5 < 3) {
                hd0Var.b(i5, i3, null);
                i5++;
            }
            hd0Var.a(z3);
        } else if (this.M) {
            this.M = false;
            this.O = 0.0f;
        }
    }
}
