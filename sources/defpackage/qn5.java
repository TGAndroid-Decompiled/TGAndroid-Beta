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
public abstract class qn5 extends FrameLayout {
    public int A0;
    public int B0;
    public float C0;
    public boolean D0;
    public boolean E0;
    public ValueAnimator F0;
    public long G0;
    public pm5 H;
    public boolean H0;
    public pm5 I;
    public float I0;
    public final yk5 J;
    public float J0;
    public final gj5 K;
    public boolean K0;
    public final ArrayList L;
    public boolean L0;
    public final pga M;
    public float M0;
    public final bf0 N;
    public ValueAnimator N0;
    public final TextView O;
    public final UndoView[] O0;
    public boolean P;
    public boolean P0;
    public long Q;
    public boolean Q0;
    public float R;
    public ValueAnimator R0;
    public float S;
    public long S0;
    public float T;
    public lb5 T0;
    public float U;
    public float V;
    public boolean W;
    public final int a;
    public boolean a0;
    public boolean b;
    public boolean b0;
    public float c;
    public boolean c0;
    public long d;
    public float d0;
    public xg2 e;
    public final GradientDrawable e0;
    public boolean f;
    public final GradientDrawable f0;
    public final v83 g0;
    public long h;
    public final TextView h0;
    public final TextView i0;
    public final ya1 j0;
    public boolean k0;
    public final u04 l0;
    public wg2 m0;
    public float n;
    public final pl5 n0;
    public final x61 o0;
    public final e7 p0;
    public final View q0;
    public ValueAnimator r;
    public final View r0;
    public boolean s;
    public float s0;
    public float t0;
    public float u0;
    public float v0;
    public final ImageView w;
    public float w0;
    public final LongSparseIntArray x;
    public boolean x0;
    public final pp y;
    public float y0;
    public float z0;

    public qn5(LaunchActivity launchActivity, yk5 yk5Var, gj5 gj5Var, ArrayList arrayList, wg2 wg2Var, pl5 pl5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new pp((int[]) null);
        this.S = 1.0f;
        this.c0 = true;
        final kj5 kj5Var = (kj5) this;
        this.l0 = new u04(kj5Var, (byte) 15);
        this.C0 = 1.0f;
        this.O0 = new UndoView[2];
        this.J = yk5Var;
        this.K = gj5Var;
        this.L = arrayList;
        this.m0 = wg2Var;
        this.n0 = pl5Var;
        x61 x61Var = new x61(launchActivity, (byte) 2);
        this.o0 = x61Var;
        yf0 yf0Var = new yf0(false);
        yf0Var.a(-1);
        x61Var.setImageDrawable(yf0Var);
        x61Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        x61Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        x61Var.setBackground(ord.d0(gr2.p(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.q0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, gr2.p(-16777216, 114)});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, tzg.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.r0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, gr2.p(-16777216, 114)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, tzg.e(160, -1, 5));
        addView(x61Var, tzg.e(56, -1, 51));
        x61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kj5 kj5Var2 = kj5Var;
                switch (b) {
                    case 0:
                        kj5Var2.U0.onBackPressed();
                        return;
                    default:
                        if (kj5Var2.b) {
                            boolean z = !kj5Var2.f;
                            kj5Var2.f = z;
                            kj5Var2.g0.a(z, true);
                            kj5Var2.requestLayout();
                            return;
                        }
                        return;
                }
            }
        });
        e7 e7Var = new e7((byte) 2, launchActivity, kj5Var);
        this.p0 = e7Var;
        int M = an.M(20.0f);
        int p = gr2.p(-1, 100);
        e4a h0 = ord.h0(M, M, M, M, 0, p, p);
        ya1 ya1Var = new ya1(kj5Var, launchActivity, h0, (byte) 8);
        this.j0 = ya1Var;
        ya1Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kj5 kj5Var2 = kj5Var;
                switch (b) {
                    case 0:
                        kj5Var2.U0.onBackPressed();
                        return;
                    default:
                        if (kj5Var2.b) {
                            boolean z = !kj5Var2.f;
                            kj5Var2.f = z;
                            kj5Var2.g0.a(z, true);
                            kj5Var2.requestLayout();
                            return;
                        }
                        return;
                }
            }
        });
        h0.setCallback(ya1Var);
        addView(ya1Var);
        v83 v83Var = new v83(launchActivity, 2131232310);
        this.g0 = v83Var;
        v83Var.i = -an.M(1.0f);
        v83Var.j = an.M(2.0f);
        v83Var.k = an.M(1.0f);
        v83Var.invalidateSelf();
        e7Var.setImageDrawable(v83Var);
        e7Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        addView(e7Var, tzg.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.h0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(an.o());
        textView.setText(qo6.M0(2131752542, null));
        TextView textView2 = new TextView(launchActivity);
        this.i0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(an.o());
        textView2.setText(qo6.M0(2131752541, null));
        addView(textView, tzg.e(-2, -2, 51));
        addView(textView2, tzg.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(2131231283);
        imageView.setContentDescription(qo6.M0(2131754803, null));
        int M2 = an.M(4.0f);
        imageView.setPadding(M2, M2, M2, M2);
        imageView.setBackground(ord.d0(gr2.p(-1, 55), 1, -1));
        imageView.setOnClickListener(new qk3(kj5Var, pl5Var, (byte) 28));
        addView(imageView, tzg.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        pga pgaVar = new pga(kj5Var, launchActivity, ord.Z(an.M(18.0f), gr2.p(ord.v0(null, ord.ch, false), 204)), (byte) 19);
        this.M = pgaVar;
        bf0 bf0Var = new bf0(launchActivity, true);
        this.N = bf0Var;
        bf0Var.setStyle(10);
        pgaVar.setClipChildren(false);
        pgaVar.setClipToPadding(false);
        pgaVar.addView(bf0Var, tzg.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.O = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        pgaVar.addView(textView3, tzg.e(-2, -2, 16));
        addView(pgaVar, tzg.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.O0[i] = new bv1(kj5Var, launchActivity);
            this.O0[i].setHideAnimationType(2);
            this.O0[i].setAdditionalTranslationY(an.M(10.0f));
            addView(this.O0[i], tzg.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.j0.setVisibility(8);
        setIsTablet(pl5.u5);
    }

    public void setUiVisible(boolean z) {
        if (this.c0 != z) {
            this.c0 = z;
            pl5 pl5Var = ((kj5) this).U0;
            kj5 kj5Var = pl5Var.S3;
            if (kj5Var != null) {
                pl5Var.n5.a(!kj5Var.c0, true);
            }
            u04 u04Var = this.l0;
            if (z && this.b) {
                if (!this.k0) {
                    this.k0 = true;
                    an.i3(u04Var, 3000L);
                }
            } else {
                this.k0 = false;
                an.r(u04Var);
            }
            pm5 pm5Var = this.H;
            if (pm5Var != null) {
                pm5Var.requestLayout();
            }
        }
    }

    public final void b(boolean z) {
        ValueAnimator ofFloat;
        long j;
        if (this.K0) {
            this.K0 = false;
            float f = this.M0;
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
            this.N0 = ofFloat;
            ofFloat.addUpdateListener(new nn5(this, (byte) 0));
            this.N0.addListener(new pn5(this, (byte) 1));
            ValueAnimator valueAnimator = this.N0;
            d93 d93Var = d93.f;
            valueAnimator.setInterpolator(d93Var);
            ValueAnimator valueAnimator2 = this.N0;
            if (z) {
                j = 350;
            } else {
                j = 200;
            }
            valueAnimator2.setDuration(j);
            this.N0.setInterpolator(d93Var);
            pm5 pm5Var = this.H;
            if (pm5Var != null) {
                lm5 lm5Var = pm5Var.a;
                ValueAnimator valueAnimator3 = this.N0;
                if (lm5Var.I) {
                    lm5Var.K.add(valueAnimator3);
                } else {
                    valueAnimator3.start();
                }
            } else {
                this.N0.start();
            }
            this.h = System.currentTimeMillis();
        }
        this.L0 = false;
    }

    public final boolean c() {
        if (!this.f && System.currentTimeMillis() - this.h > 2000 && !this.K0 && !this.x0) {
            return true;
        }
        return false;
    }

    public final void d() {
        pm5 pm5Var = this.H;
        if (pm5Var != null) {
            if (pm5Var.r0 || pm5Var.s0 != 0.0f) {
                pm5Var.r0 = false;
                pm5Var.s0 = 0.0f;
                pm5Var.a.invalidate();
                pm5Var.invalidate();
            }
            this.H.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        int i;
        pm5 pm5Var;
        int i2;
        pm5 pm5Var2;
        pm5 pm5Var3;
        float f;
        float alpha;
        float f2;
        int M;
        int M2;
        UndoView[] undoViewArr;
        if (pl5.u5) {
            this.W = true;
            super.dispatchDraw(canvas);
            this.W = false;
        }
        this.a0 = true;
        super.dispatchDraw(canvas);
        this.a0 = false;
        if (this.I != null || this.H != null) {
            yk5 yk5Var = this.J;
            float y = yk5Var.getY() - getTop();
            float measuredHeight = (yk5Var.getMeasuredHeight() + y) - yk5Var.getTranslationY();
            float f3 = this.c;
            canvas.save();
            boolean z3 = pl5.u5;
            if (!z3 && (pm5Var = this.H) != null && !pm5Var.S && pm5Var.c != null) {
                float f4 = 1.0f - f3;
                canvas.clipRect(0.0f, y * f4, getMeasuredWidth(), (getMeasuredHeight() * f3) + (measuredHeight * f4));
            } else if (z3) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            pm5 pm5Var4 = this.I;
            if (pm5Var4 != null && pm5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.I.getX(), this.I.getY());
                this.I.draw(canvas);
                canvas.restore();
            }
            pm5 pm5Var5 = this.H;
            if (pm5Var5 != null && pm5Var5.getParent() != null) {
                if (this.H.getAlpha() != 1.0f) {
                    RectF rectF = an.P;
                    rectF.set(this.H.getX(), this.H.getY(), this.H.getX() + this.H.getMeasuredWidth(), this.H.getY() + this.H.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF, (int) (this.H.getAlpha() * 255.0f), 31);
                } else {
                    canvas.save();
                }
                if (!this.K0 && this.N0 == null) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight2 = getMeasuredHeight();
                    if (!pl5.t5 && !pl5.u5) {
                        i = an.M(90.0f);
                    } else {
                        i = 0;
                    }
                    canvas.clipRect(0, 0, measuredWidth, measuredHeight2 - i);
                }
                canvas.translate(this.H.getX(), this.H.getY());
                pm5 pm5Var6 = this.H;
                float f5 = this.M0;
                if (pm5Var6.r0 != z || pm5Var6.s0 != f5) {
                    pm5Var6.r0 = z;
                    pm5Var6.s0 = f5;
                    pm5Var6.a.invalidate();
                    pm5Var6.invalidate();
                }
                pm5 pm5Var7 = this.H;
                if (!this.D0 && this.F0 == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                pm5Var7.i(this.C0, this.y0, this.z0, this.v0, this.w0, z2);
                this.H.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        for (int i3 = 0; i3 < 2; i3++) {
            UndoView[] undoViewArr2 = this.O0;
            if (undoViewArr2[i3].getVisibility() == 0) {
                canvas.save();
                if (pl5.t5) {
                    f2 = 0.0f;
                } else {
                    f2 = (1.0f - this.d0) * (-an.M(90.0f));
                }
                float measuredWidth2 = getMeasuredWidth();
                int measuredHeight3 = getMeasuredHeight();
                if (pl5.t5) {
                    M = 0;
                } else {
                    M = an.M(90.0f);
                }
                canvas.clipRect(0.0f, 0.0f, measuredWidth2, ((measuredHeight3 - M) + f2) - an.M(18.0f));
                if (this.Q0) {
                    canvas.translate(undoViewArr2[i3].getX() - an.M(8.0f), undoViewArr2[i3].getY() - an.M(8.0f));
                } else {
                    float x = undoViewArr2[i3].getX() - an.M(8.0f);
                    float y2 = undoViewArr2[i3].getY();
                    if (pl5.t5) {
                        M2 = 0;
                    } else {
                        M2 = an.M(90.0f);
                    }
                    canvas.translate(x, ((y2 - M2) + f2) - an.M(26.0f));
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
        float f6 = (1.0f - this.d0) * this.c;
        ValueAnimator valueAnimator = this.R0;
        GradientDrawable gradientDrawable = this.e0;
        GradientDrawable gradientDrawable2 = this.f0;
        if (valueAnimator != null && (pm5Var2 = this.I) != null && (pm5Var3 = this.H) != null) {
            boolean z4 = pm5Var2.c0;
            boolean z5 = pm5Var3.c0;
            if (z4 != z5) {
                if (!z5) {
                    alpha = 1.0f - pm5Var3.getAlpha();
                } else {
                    alpha = pm5Var3.getAlpha();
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
            pm5 pm5Var8 = this.H;
            float f7 = 255.0f * f6;
            if (pm5Var8 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - pm5Var8.d0) * f7));
                gradientDrawable2.setAlpha((int) ((1.0f - this.H.d0) * f7));
            } else {
                int i5 = (int) f7;
                gradientDrawable.setAlpha(i5);
                gradientDrawable2.setAlpha(i5);
            }
        }
        this.o0.setAlpha(f6);
        wg2 wg2Var = this.m0;
        e7 e7Var = this.p0;
        ImageView imageView = this.w;
        if (wg2Var != null && wg2Var.b.rtmp_stream) {
            e7Var.setAlpha(0.0f);
            e7Var.setVisibility(4);
            imageView.setAlpha(f6);
            imageView.setVisibility(0);
            if (pl5.t5) {
                imageView.setTranslationX((1.0f - this.d0) * (-an.M(72.0f)));
            } else {
                imageView.setTranslationX(0.0f);
            }
        } else {
            e7Var.setAlpha(f6);
            e7Var.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(4);
        }
        int measuredWidth3 = getMeasuredWidth();
        TextView textView = this.h0;
        int measuredWidth4 = getMeasuredWidth();
        TextView textView2 = this.i0;
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - an.M(1.0f);
        v83 v83Var = this.g0;
        float f8 = v83Var.g;
        float z6 = kl4.z(1.0f, f8, measuredWidth3 - textView.getMeasuredWidth(), (measuredWidth4 - textView2.getMeasuredWidth()) * f8) - an.M(21.0f);
        if (pl5.u5) {
            i2 = an.M(328.0f);
        } else if (pl5.t5) {
            i2 = an.M(180.0f);
        } else {
            i2 = 0;
        }
        float f9 = z6 - i2;
        textView.setTranslationX(f9);
        textView2.setTranslationX(f9);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        ya1 ya1Var = this.j0;
        ya1Var.setTranslationX(f9 - an.M(36.0f));
        ya1Var.setTranslationY((a.getCurrentActionBarHeight() - ya1Var.getMeasuredHeight()) / 2.0f);
        e7Var.setTranslationX(f9 - an.M(44.0f));
        textView.setAlpha((1.0f - v83Var.g) * f6);
        textView2.setAlpha(v83Var.g * f6);
        ya1Var.setAlpha(f6);
        float f10 = this.S;
        int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
        pga pgaVar = this.M;
        if (i6 != 0) {
            float f11 = f10 + 0.07272727f;
            this.S = f11;
            if (f11 > 1.0f) {
                this.S = 1.0f;
            } else {
                invalidate();
            }
            pgaVar.invalidate();
        }
        boolean z7 = this.P;
        float f12 = this.R;
        if (z7) {
            if (f12 != 1.0f) {
                float f13 = f12 + 0.10666667f;
                this.R = f13;
                if (f13 > 1.0f) {
                    this.R = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else if (f12 != 0.0f) {
            float f14 = f12 - 0.10666667f;
            this.R = f14;
            if (f14 < 0.0f) {
                this.R = 0.0f;
            } else {
                invalidate();
            }
        }
        if (pl5.t5) {
            pgaVar.setTranslationY(an.M(16.0f));
        } else {
            pgaVar.setTranslationY((an.M(8.0f) * this.d0) + ((1.0f - this.d0) * a.getCurrentActionBarHeight()) + an.M(8.0f));
        }
        pgaVar.setAlpha(this.R * this.c);
        pgaVar.setScaleX((this.R * 0.5f) + 0.5f);
        pgaVar.setScaleY((this.R * 0.5f) + 0.5f);
        if (pl5.u5) {
            this.b0 = true;
            super.dispatchDraw(canvas);
            this.b0 = false;
        } else {
            super.dispatchDraw(canvas);
        }
        gj5 gj5Var = this.K;
        if (gj5Var.getVisibility() == 0) {
            for (int i7 = 0; i7 < gj5Var.getChildCount(); i7++) {
                ul5 ul5Var = (ul5) gj5Var.getChildAt(i7);
                if (ul5Var.getVisibility() == 0 && ul5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(gj5Var.getX() + ul5Var.getX(), gj5Var.getY() + ul5Var.getY());
                    canvas.scale(ul5Var.getScaleX(), ul5Var.getScaleY(), ul5Var.getMeasuredWidth() / 2.0f, ul5Var.getMeasuredHeight() / 2.0f);
                    ul5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.a0;
        yk5 yk5Var = this.J;
        if (z) {
            if ((view instanceof pm5) && ((pm5) view).B0) {
                float y = yk5Var.getY() - getTop();
                float measuredHeight = (yk5Var.getMeasuredHeight() + y) - yk5Var.getTranslationY();
                canvas.save();
                canvas.clipRect(0.0f, y, getMeasuredWidth(), measuredHeight);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
        } else {
            UndoView[] undoViewArr = this.O0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof pm5) {
                    pm5 pm5Var = (pm5) view;
                    if (pm5Var != this.H && pm5Var != this.I && !this.b0 && !pm5Var.B0) {
                        if (pm5Var.c != null) {
                            float y2 = yk5Var.getY() - getTop();
                            float measuredHeight2 = (yk5Var.getMeasuredHeight() + y2) - yk5Var.getTranslationY();
                            float f = this.c;
                            if (pm5Var.d == null) {
                                f = 0.0f;
                            }
                            canvas.save();
                            float f2 = 1.0f - f;
                            canvas.clipRect(0.0f, y2 * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight2 * f2));
                            boolean drawChild2 = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild2;
                        } else if (pl5.u5) {
                            canvas.save();
                            canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
                            boolean drawChild3 = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild3;
                        } else {
                            return super.drawChild(canvas, view, j);
                        }
                    }
                } else if (!this.W) {
                    return super.drawChild(canvas, view, j);
                }
            }
        }
        return true;
    }

    public final void e(pm5 pm5Var) {
        this.L.remove(pm5Var);
        long F1 = vh7.F1(pm5Var.x.a.peer);
        LongSparseIntArray longSparseIntArray = this.x;
        longSparseIntArray.put(F1, longSparseIntArray.get(F1, 0) - 1);
    }

    public final void f() {
        qn5 qn5Var;
        if (this.D0) {
            this.D0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.F0 = ofFloat;
            qn5Var = this;
            ofFloat.addUpdateListener(new d25(qn5Var, this.C0, this.v0, this.w0, (byte) 1));
            qn5Var.F0.addListener(new pn5(qn5Var, (byte) 2));
            qn5Var.F0.setDuration(350L);
            qn5Var.F0.setInterpolator(d93.f);
            qn5Var.F0.start();
            qn5Var.h = System.currentTimeMillis();
        } else {
            qn5Var = this;
        }
        qn5Var.E0 = false;
        qn5Var.x0 = false;
    }

    public abstract void g(boolean z);

    public UndoView getUndoView() {
        View[] viewArr = this.O0;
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

    public final void h(defpackage.xg2 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn5.h(xg2):void");
    }

    public final void i(TLRPC.GroupCallParticipant groupCallParticipant, float f) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L;
            if (i < arrayList.size()) {
                if (vh7.F1(((pm5) arrayList.get(i)).x.a.peer) == vh7.F1(groupCallParticipant.peer)) {
                    ((pm5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = pl5.u5;
        View view = this.q0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = an.M(328.0f);
        } else if (pl5.t5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = an.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        if (pl5.t5 && !pl5.u5) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        this.r0.setVisibility(i3);
        ya1 ya1Var = this.j0;
        ya1Var.getLayoutParams().height = an.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.h0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.i0;
        textView2.measure(makeMeasureSpec2, i2);
        ViewGroup.LayoutParams layoutParams = ya1Var.getLayoutParams();
        int M = an.M(46.0f);
        if (!this.f) {
            measuredWidth = textView.getMeasuredWidth();
        } else {
            measuredWidth = textView2.getMeasuredWidth();
        }
        layoutParams.width = M + measuredWidth;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.M.getLayoutParams();
        if (pl5.t5) {
            i4 = an.M(45.0f);
        } else {
            i4 = 0;
        }
        marginLayoutParams.rightMargin = i4;
        for (int i6 = 0; i6 < 2; i6++) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.O0[i6].getLayoutParams();
            if (this.Q0) {
                marginLayoutParams2.rightMargin = an.M(344.0f);
            } else {
                if (pl5.t5) {
                    i5 = an.M(180.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qn5.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setGroupCall(wg2 wg2Var) {
        this.m0 = wg2Var;
    }

    public void setIsTablet(boolean z) {
        int i;
        int i2;
        int i3;
        if (this.Q0 != z) {
            this.Q0 = z;
            x61 x61Var = this.o0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) x61Var.getLayoutParams();
            if (z) {
                i = 85;
            } else {
                i = 51;
            }
            layoutParams.gravity = i;
            if (z) {
                i2 = an.M(328.0f);
            } else {
                i2 = 0;
            }
            layoutParams.rightMargin = i2;
            if (z) {
                i3 = -an.M(8.0f);
            } else {
                i3 = 0;
            }
            layoutParams.bottomMargin = i3;
            if (this.Q0) {
                x61Var.setImageDrawable(getContext().getDrawable(2131232099));
                return;
            }
            yf0 yf0Var = new yf0(false);
            yf0Var.a(-1);
            x61Var.setImageDrawable(yf0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.d0 != f) {
            this.d0 = f;
            invalidate();
            pm5 pm5Var = this.H;
            if (pm5Var != null) {
                pm5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        bf0 bf0Var;
        boolean z2;
        boolean z3;
        int i;
        long j;
        TLRPC.Chat O0;
        TLRPC.User user;
        int i2 = 0;
        if (this.b && !this.Q0 && this.e != null && this.r == null && this.m0 != null) {
            int i3 = this.n0.a;
            long j2 = 500;
            if (System.currentTimeMillis() - this.S0 < 500) {
                if (this.T0 == null) {
                    lb5 lb5Var = new lb5(this, (byte) 16);
                    this.T0 = lb5Var;
                    an.i3(lb5Var, (System.currentTimeMillis() - this.S0) + 50);
                    return;
                }
                return;
            }
            this.S0 = System.currentTimeMillis();
            int i4 = 0;
            int i5 = 0;
            SpannableStringBuilder spannableStringBuilder = null;
            while (true) {
                int m = this.m0.P.m();
                bf0Var = this.N;
                if (i4 >= m) {
                    break;
                }
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.m0.P.f(this.m0.P.j(i4));
                if (!groupCallParticipant.self && !groupCallParticipant.muted_by_you) {
                    j = j2;
                    if (vh7.F1(this.e.a.peer) == vh7.F1(groupCallParticipant.peer)) {
                        i = i4;
                    } else {
                        long F1 = vh7.F1(groupCallParticipant.peer);
                        i = i4;
                        if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime >= j) {
                            continue;
                        } else {
                            if (spannableStringBuilder == null) {
                                spannableStringBuilder = new SpannableStringBuilder();
                            }
                            if (i5 == 0) {
                                this.Q = vh7.F1(groupCallParticipant.peer);
                            }
                            if (i5 < 3) {
                                if (F1 > 0) {
                                    user = kq7.w1(i3).b2(Long.valueOf(F1));
                                    O0 = null;
                                } else {
                                    O0 = kq7.w1(i3).O0(Long.valueOf(F1));
                                    user = null;
                                }
                                if (user != null || O0 != null) {
                                    bf0Var.b(i5, i3, groupCallParticipant);
                                    if (i5 != 0) {
                                        spannableStringBuilder.append((CharSequence) ", ");
                                    }
                                    if (user != null) {
                                        spannableStringBuilder.append(zfe.k(user, true), new ice(an.o()), 0);
                                    } else {
                                        spannableStringBuilder.append(O0.title, new ice(an.o()), 0);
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
            boolean z4 = this.P;
            TextView textView = this.O;
            if (!z4 && z2) {
                z3 = false;
            } else if (!z2 && z4) {
                this.P = z2;
                invalidate();
                return;
            } else {
                if (z4 && z2) {
                    pga pgaVar = this.M;
                    this.T = pgaVar.getLeft();
                    this.V = pgaVar.getRight();
                    this.U = textView.getLeft();
                    this.S = 0.0f;
                }
                z3 = z;
            }
            if (!z2) {
                this.P = z2;
                invalidate();
                return;
            }
            String J0 = qo6.J0(i5, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            textView.setText(spannableStringBuilder2);
            if (i5 != 0) {
                if (i5 == 1) {
                    i2 = an.M(40.0f);
                } else if (i5 == 2) {
                    i2 = an.M(64.0f);
                } else {
                    i2 = an.M(88.0f);
                }
            }
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i2;
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = an.M(16.0f);
            this.P = z2;
            invalidate();
            while (i5 < 3) {
                bf0Var.b(i5, i3, null);
                i5++;
            }
            bf0Var.a(z3);
        } else if (this.P) {
            this.P = false;
            this.R = 0.0f;
        }
    }
}
