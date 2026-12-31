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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
public abstract class jf5 extends FrameLayout {
    public int A0;
    public int B0;
    public float C0;
    public boolean D0;
    public boolean E0;
    public ValueAnimator F0;
    public long G0;
    public qe5 H;
    public boolean H0;
    public qe5 I;
    public float I0;
    public final mx J;
    public float J0;
    public final pv K;
    public boolean K0;
    public final ArrayList L;
    public boolean L0;
    public final o2a M;
    public float M0;
    public final de0 N;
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
    public u65 T0;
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
    public fd2 e;
    public final GradientDrawable e0;
    public boolean f;
    public final GradientDrawable f0;
    public final l43 g0;
    public long h;
    public final TextView h0;
    public final TextView i0;
    public final i91 j0;
    public boolean k0;
    public final bt3 l0;
    public ed2 m0;
    public float n;
    public final rd5 n0;
    public final j51 o0;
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
    public final ep y;
    public float y0;
    public float z0;

    public jf5(LaunchActivity launchActivity, mx mxVar, pv pvVar, ArrayList arrayList, ed2 ed2Var, rd5 rd5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new ep((int[]) null);
        this.S = 1.0f;
        this.c0 = true;
        final dc5 dc5Var = (dc5) this;
        this.l0 = new bt3(dc5Var, (byte) 18);
        this.C0 = 1.0f;
        this.O0 = new UndoView[2];
        this.J = mxVar;
        this.K = pvVar;
        this.L = arrayList;
        this.m0 = ed2Var;
        this.n0 = rd5Var;
        j51 j51Var = new j51(launchActivity, (byte) 2);
        this.o0 = j51Var;
        ze0 ze0Var = new ze0(false);
        ze0Var.a(-1);
        j51Var.setImageDrawable(ze0Var);
        j51Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        j51Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        j51Var.setBackground(ave.d0(en2.p(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.q0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, en2.p(-16777216, 114)});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, g2i.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.r0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, en2.p(-16777216, 114)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, g2i.e(160, -1, 5));
        addView(j51Var, g2i.e(56, -1, 51));
        j51Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                dc5 dc5Var2 = dc5Var;
                switch (b) {
                    case 0:
                        dc5Var2.U0.onBackPressed();
                        return;
                    default:
                        if (dc5Var2.b) {
                            boolean z = !dc5Var2.f;
                            dc5Var2.f = z;
                            dc5Var2.g0.a(z, true);
                            dc5Var2.requestLayout();
                            return;
                        }
                        return;
                }
            }
        });
        e7 e7Var = new e7((byte) 3, launchActivity, dc5Var);
        this.p0 = e7Var;
        int M = pm.M(20.0f);
        int p = en2.p(-1, 100);
        rq9 h0 = ave.h0(M, M, M, M, 0, p, p);
        i91 i91Var = new i91(dc5Var, launchActivity, h0, (byte) 8);
        this.j0 = i91Var;
        i91Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                dc5 dc5Var2 = dc5Var;
                switch (b) {
                    case 0:
                        dc5Var2.U0.onBackPressed();
                        return;
                    default:
                        if (dc5Var2.b) {
                            boolean z = !dc5Var2.f;
                            dc5Var2.f = z;
                            dc5Var2.g0.a(z, true);
                            dc5Var2.requestLayout();
                            return;
                        }
                        return;
                }
            }
        });
        h0.setCallback(i91Var);
        addView(i91Var);
        l43 l43Var = new l43(launchActivity, 2131232310);
        this.g0 = l43Var;
        l43Var.i = -pm.M(1.0f);
        l43Var.j = pm.M(2.0f);
        l43Var.k = pm.M(1.0f);
        l43Var.invalidateSelf();
        e7Var.setImageDrawable(l43Var);
        e7Var.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
        addView(e7Var, g2i.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.h0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(pm.o());
        textView.setText(rf6.M0(2131752542, null));
        TextView textView2 = new TextView(launchActivity);
        this.i0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(pm.o());
        textView2.setText(rf6.M0(2131752541, null));
        addView(textView, g2i.e(-2, -2, 51));
        addView(textView2, g2i.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(2131231283);
        imageView.setContentDescription(rf6.M0(2131754803, null));
        int M2 = pm.M(4.0f);
        imageView.setPadding(M2, M2, M2, M2);
        imageView.setBackground(ave.d0(en2.p(-1, 55), 1, -1));
        imageView.setOnClickListener(new ug3(dc5Var, rd5Var, (byte) 27));
        addView(imageView, g2i.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        o2a o2aVar = new o2a(dc5Var, launchActivity, ave.Z(pm.M(18.0f), en2.p(ave.v0(null, ave.ch, false), 204)), (byte) 21);
        this.M = o2aVar;
        de0 de0Var = new de0(launchActivity, true);
        this.N = de0Var;
        de0Var.setStyle(10);
        o2aVar.setClipChildren(false);
        o2aVar.setClipToPadding(false);
        o2aVar.addView(de0Var, g2i.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.O = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        o2aVar.addView(textView3, g2i.e(-2, -2, 16));
        addView(o2aVar, g2i.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.O0[i] = new rs1((byte) 3, launchActivity, dc5Var);
            this.O0[i].setHideAnimationType(2);
            this.O0[i].setAdditionalTranslationY(pm.M(10.0f));
            addView(this.O0[i], g2i.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.j0.setVisibility(8);
        setIsTablet(rd5.u5);
    }

    public void setUiVisible(boolean z) {
        if (this.c0 != z) {
            this.c0 = z;
            rd5 rd5Var = ((dc5) this).U0;
            dc5 dc5Var = rd5Var.S3;
            if (dc5Var != null) {
                rd5Var.n5.a(!dc5Var.c0, true);
            }
            bt3 bt3Var = this.l0;
            if (z && this.b) {
                if (!this.k0) {
                    this.k0 = true;
                    pm.i3(bt3Var, 3000L);
                }
            } else {
                this.k0 = false;
                pm.r(bt3Var);
            }
            qe5 qe5Var = this.H;
            if (qe5Var != null) {
                qe5Var.requestLayout();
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
            ofFloat.addUpdateListener(new gf5(this, (byte) 0));
            this.N0.addListener(new if5(this, (byte) 1));
            ValueAnimator valueAnimator = this.N0;
            t43 t43Var = t43.f;
            valueAnimator.setInterpolator(t43Var);
            ValueAnimator valueAnimator2 = this.N0;
            if (z) {
                j = 350;
            } else {
                j = 200;
            }
            valueAnimator2.setDuration(j);
            this.N0.setInterpolator(t43Var);
            qe5 qe5Var = this.H;
            if (qe5Var != null) {
                me5 me5Var = qe5Var.a;
                ValueAnimator valueAnimator3 = this.N0;
                if (me5Var.I) {
                    me5Var.K.add(valueAnimator3);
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
        qe5 qe5Var = this.H;
        if (qe5Var != null) {
            if (qe5Var.r0 || qe5Var.s0 != 0.0f) {
                qe5Var.r0 = false;
                qe5Var.s0 = 0.0f;
                qe5Var.a.invalidate();
                qe5Var.invalidate();
            }
            this.H.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        int i;
        qe5 qe5Var;
        int i2;
        qe5 qe5Var2;
        qe5 qe5Var3;
        float f;
        float alpha;
        float f2;
        int M;
        int M2;
        UndoView[] undoViewArr;
        if (rd5.u5) {
            this.W = true;
            super.dispatchDraw(canvas);
            this.W = false;
        }
        this.a0 = true;
        super.dispatchDraw(canvas);
        this.a0 = false;
        if (this.I != null || this.H != null) {
            mx mxVar = this.J;
            float y = mxVar.getY() - getTop();
            float measuredHeight = (mxVar.getMeasuredHeight() + y) - mxVar.getTranslationY();
            float f3 = this.c;
            canvas.save();
            boolean z3 = rd5.u5;
            if (!z3 && (qe5Var = this.H) != null && !qe5Var.S && qe5Var.c != null) {
                float f4 = 1.0f - f3;
                canvas.clipRect(0.0f, y * f4, getMeasuredWidth(), (getMeasuredHeight() * f3) + (measuredHeight * f4));
            } else if (z3) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            qe5 qe5Var4 = this.I;
            if (qe5Var4 != null && qe5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.I.getX(), this.I.getY());
                this.I.draw(canvas);
                canvas.restore();
            }
            qe5 qe5Var5 = this.H;
            if (qe5Var5 != null && qe5Var5.getParent() != null) {
                if (this.H.getAlpha() != 1.0f) {
                    RectF rectF = pm.P;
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
                    if (!rd5.t5 && !rd5.u5) {
                        i = pm.M(90.0f);
                    } else {
                        i = 0;
                    }
                    canvas.clipRect(0, 0, measuredWidth, measuredHeight2 - i);
                }
                canvas.translate(this.H.getX(), this.H.getY());
                qe5 qe5Var6 = this.H;
                float f5 = this.M0;
                if (qe5Var6.r0 != z || qe5Var6.s0 != f5) {
                    qe5Var6.r0 = z;
                    qe5Var6.s0 = f5;
                    qe5Var6.a.invalidate();
                    qe5Var6.invalidate();
                }
                qe5 qe5Var7 = this.H;
                if (!this.D0 && this.F0 == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                qe5Var7.i(this.C0, this.y0, this.z0, this.v0, this.w0, z2);
                this.H.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        for (int i3 = 0; i3 < 2; i3++) {
            UndoView[] undoViewArr2 = this.O0;
            if (undoViewArr2[i3].getVisibility() == 0) {
                canvas.save();
                if (rd5.t5) {
                    f2 = 0.0f;
                } else {
                    f2 = (1.0f - this.d0) * (-pm.M(90.0f));
                }
                float measuredWidth2 = getMeasuredWidth();
                int measuredHeight3 = getMeasuredHeight();
                if (rd5.t5) {
                    M = 0;
                } else {
                    M = pm.M(90.0f);
                }
                canvas.clipRect(0.0f, 0.0f, measuredWidth2, ((measuredHeight3 - M) + f2) - pm.M(18.0f));
                if (this.Q0) {
                    canvas.translate(undoViewArr2[i3].getX() - pm.M(8.0f), undoViewArr2[i3].getY() - pm.M(8.0f));
                } else {
                    float x = undoViewArr2[i3].getX() - pm.M(8.0f);
                    float y2 = undoViewArr2[i3].getY();
                    if (rd5.t5) {
                        M2 = 0;
                    } else {
                        M2 = pm.M(90.0f);
                    }
                    canvas.translate(x, ((y2 - M2) + f2) - pm.M(26.0f));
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
        if (valueAnimator != null && (qe5Var2 = this.I) != null && (qe5Var3 = this.H) != null) {
            boolean z4 = qe5Var2.c0;
            boolean z5 = qe5Var3.c0;
            if (z4 != z5) {
                if (!z5) {
                    alpha = 1.0f - qe5Var3.getAlpha();
                } else {
                    alpha = qe5Var3.getAlpha();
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
            qe5 qe5Var8 = this.H;
            float f7 = 255.0f * f6;
            if (qe5Var8 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - qe5Var8.d0) * f7));
                gradientDrawable2.setAlpha((int) ((1.0f - this.H.d0) * f7));
            } else {
                int i5 = (int) f7;
                gradientDrawable.setAlpha(i5);
                gradientDrawable2.setAlpha(i5);
            }
        }
        this.o0.setAlpha(f6);
        ed2 ed2Var = this.m0;
        e7 e7Var = this.p0;
        ImageView imageView = this.w;
        if (ed2Var != null && ed2Var.b.rtmp_stream) {
            e7Var.setAlpha(0.0f);
            e7Var.setVisibility(4);
            imageView.setAlpha(f6);
            imageView.setVisibility(0);
            if (rd5.t5) {
                imageView.setTranslationX((1.0f - this.d0) * (-pm.M(72.0f)));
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
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - pm.M(1.0f);
        l43 l43Var = this.g0;
        float f8 = l43Var.g;
        float A = of4.A(1.0f, f8, measuredWidth3 - textView.getMeasuredWidth(), (measuredWidth4 - textView2.getMeasuredWidth()) * f8) - pm.M(21.0f);
        if (rd5.u5) {
            i2 = pm.M(328.0f);
        } else if (rd5.t5) {
            i2 = pm.M(180.0f);
        } else {
            i2 = 0;
        }
        float f9 = A - i2;
        textView.setTranslationX(f9);
        textView2.setTranslationX(f9);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        i91 i91Var = this.j0;
        i91Var.setTranslationX(f9 - pm.M(36.0f));
        i91Var.setTranslationY((a.getCurrentActionBarHeight() - i91Var.getMeasuredHeight()) / 2.0f);
        e7Var.setTranslationX(f9 - pm.M(44.0f));
        textView.setAlpha((1.0f - l43Var.g) * f6);
        textView2.setAlpha(l43Var.g * f6);
        i91Var.setAlpha(f6);
        float f10 = this.S;
        int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
        o2a o2aVar = this.M;
        if (i6 != 0) {
            float f11 = f10 + 0.07272727f;
            this.S = f11;
            if (f11 > 1.0f) {
                this.S = 1.0f;
            } else {
                invalidate();
            }
            o2aVar.invalidate();
        }
        boolean z6 = this.P;
        float f12 = this.R;
        if (z6) {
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
        if (rd5.t5) {
            o2aVar.setTranslationY(pm.M(16.0f));
        } else {
            o2aVar.setTranslationY((pm.M(8.0f) * this.d0) + ((1.0f - this.d0) * a.getCurrentActionBarHeight()) + pm.M(8.0f));
        }
        o2aVar.setAlpha(this.R * this.c);
        o2aVar.setScaleX((this.R * 0.5f) + 0.5f);
        o2aVar.setScaleY((this.R * 0.5f) + 0.5f);
        if (rd5.u5) {
            this.b0 = true;
            super.dispatchDraw(canvas);
            this.b0 = false;
        } else {
            super.dispatchDraw(canvas);
        }
        pv pvVar = this.K;
        if (pvVar.getVisibility() == 0) {
            for (int i7 = 0; i7 < pvVar.getChildCount(); i7++) {
                vd5 vd5Var = (vd5) pvVar.getChildAt(i7);
                if (vd5Var.getVisibility() == 0 && vd5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(pvVar.getX() + vd5Var.getX(), pvVar.getY() + vd5Var.getY());
                    canvas.scale(vd5Var.getScaleX(), vd5Var.getScaleY(), vd5Var.getMeasuredWidth() / 2.0f, vd5Var.getMeasuredHeight() / 2.0f);
                    vd5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.a0;
        mx mxVar = this.J;
        if (z) {
            if ((view instanceof qe5) && ((qe5) view).B0) {
                float y = mxVar.getY() - getTop();
                float measuredHeight = (mxVar.getMeasuredHeight() + y) - mxVar.getTranslationY();
                canvas.save();
                canvas.clipRect(0.0f, y, getMeasuredWidth(), measuredHeight);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
        } else {
            UndoView[] undoViewArr = this.O0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof qe5) {
                    qe5 qe5Var = (qe5) view;
                    if (qe5Var != this.H && qe5Var != this.I && !this.b0 && !qe5Var.B0) {
                        if (qe5Var.c != null) {
                            float y2 = mxVar.getY() - getTop();
                            float measuredHeight2 = (mxVar.getMeasuredHeight() + y2) - mxVar.getTranslationY();
                            float f = this.c;
                            if (qe5Var.d == null) {
                                f = 0.0f;
                            }
                            canvas.save();
                            float f2 = 1.0f - f;
                            canvas.clipRect(0.0f, y2 * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight2 * f2));
                            boolean drawChild2 = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild2;
                        } else if (rd5.u5) {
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

    public final void e(qe5 qe5Var) {
        this.L.remove(qe5Var);
        long G1 = z77.G1(qe5Var.x.a.peer);
        LongSparseIntArray longSparseIntArray = this.x;
        longSparseIntArray.put(G1, longSparseIntArray.get(G1, 0) - 1);
    }

    public final void f() {
        jf5 jf5Var;
        if (this.D0) {
            this.D0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.F0 = ofFloat;
            jf5Var = this;
            ofFloat.addUpdateListener(new ov4(jf5Var, this.C0, this.v0, this.w0, (byte) 1));
            jf5Var.F0.addListener(new if5(jf5Var, (byte) 2));
            jf5Var.F0.setDuration(350L);
            jf5Var.F0.setInterpolator(t43.f);
            jf5Var.F0.start();
            jf5Var.h = System.currentTimeMillis();
        } else {
            jf5Var = this;
        }
        jf5Var.E0 = false;
        jf5Var.x0 = false;
    }

    public abstract void g(boolean z);

    public UndoView getUndoView() {
        View[] viewArr = this.O0;
        if (viewArr[0].getVisibility() == 0) {
            UndoView undoView = viewArr[0];
            viewArr[0] = viewArr[1];
            viewArr[1] = undoView;
            undoView.d(true, 2);
            removeView(viewArr[0]);
            addView(viewArr[0]);
        }
        return viewArr[0];
    }

    public final void h(defpackage.fd2 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jf5.h(fd2):void");
    }

    public final void i(xyb xybVar, float f) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L;
            if (i < arrayList.size()) {
                if (z77.G1(((qe5) arrayList.get(i)).x.a.peer) == z77.G1(xybVar.peer)) {
                    ((qe5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = rd5.u5;
        View view = this.q0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = pm.M(328.0f);
        } else if (rd5.t5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = pm.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        if (rd5.t5 && !rd5.u5) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        this.r0.setVisibility(i3);
        i91 i91Var = this.j0;
        i91Var.getLayoutParams().height = pm.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.h0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.i0;
        textView2.measure(makeMeasureSpec2, i2);
        ViewGroup.LayoutParams layoutParams = i91Var.getLayoutParams();
        int M = pm.M(46.0f);
        if (!this.f) {
            measuredWidth = textView.getMeasuredWidth();
        } else {
            measuredWidth = textView2.getMeasuredWidth();
        }
        layoutParams.width = M + measuredWidth;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.M.getLayoutParams();
        if (rd5.t5) {
            i4 = pm.M(45.0f);
        } else {
            i4 = 0;
        }
        marginLayoutParams.rightMargin = i4;
        for (int i6 = 0; i6 < 2; i6++) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.O0[i6].getLayoutParams();
            if (this.Q0) {
                marginLayoutParams2.rightMargin = pm.M(344.0f);
            } else {
                if (rd5.t5) {
                    i5 = pm.M(180.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jf5.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setGroupCall(ed2 ed2Var) {
        this.m0 = ed2Var;
    }

    public void setIsTablet(boolean z) {
        int i;
        int i2;
        int i3;
        if (this.Q0 != z) {
            this.Q0 = z;
            j51 j51Var = this.o0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) j51Var.getLayoutParams();
            if (z) {
                i = 85;
            } else {
                i = 51;
            }
            layoutParams.gravity = i;
            if (z) {
                i2 = pm.M(328.0f);
            } else {
                i2 = 0;
            }
            layoutParams.rightMargin = i2;
            if (z) {
                i3 = -pm.M(8.0f);
            } else {
                i3 = 0;
            }
            layoutParams.bottomMargin = i3;
            if (this.Q0) {
                j51Var.setImageDrawable(getContext().getDrawable(2131232099));
                return;
            }
            ze0 ze0Var = new ze0(false);
            ze0Var.a(-1);
            j51Var.setImageDrawable(ze0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.d0 != f) {
            this.d0 = f;
            invalidate();
            qe5 qe5Var = this.H;
            if (qe5Var != null) {
                qe5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        de0 de0Var;
        boolean z2;
        boolean z3;
        int i;
        long j;
        iqb O0;
        s8d s8dVar;
        int i2 = 0;
        if (this.b && !this.Q0 && this.e != null && this.r == null && this.m0 != null) {
            int i3 = this.n0.a;
            long j2 = 500;
            if (System.currentTimeMillis() - this.S0 < 500) {
                if (this.T0 == null) {
                    u65 u65Var = new u65(this, (byte) 15);
                    this.T0 = u65Var;
                    pm.i3(u65Var, (System.currentTimeMillis() - this.S0) + 50);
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
                de0Var = this.N;
                if (i4 >= m) {
                    break;
                }
                xyb xybVar = (xyb) this.m0.P.f(this.m0.P.j(i4));
                if (!xybVar.self && !xybVar.muted_by_you) {
                    j = j2;
                    if (z77.G1(this.e.a.peer) == z77.G1(xybVar.peer)) {
                        i = i4;
                    } else {
                        long G1 = z77.G1(xybVar.peer);
                        i = i4;
                        if (SystemClock.uptimeMillis() - xybVar.lastSpeakTime >= j) {
                            continue;
                        } else {
                            if (spannableStringBuilder == null) {
                                spannableStringBuilder = new SpannableStringBuilder();
                            }
                            if (i5 == 0) {
                                this.Q = z77.G1(xybVar.peer);
                            }
                            if (i5 < 3) {
                                if (G1 > 0) {
                                    s8dVar = gg7.w1(i3).b2(Long.valueOf(G1));
                                    O0 = null;
                                } else {
                                    O0 = gg7.w1(i3).O0(Long.valueOf(G1));
                                    s8dVar = null;
                                }
                                if (s8dVar != null || O0 != null) {
                                    de0Var.b(i5, i3, xybVar);
                                    if (i5 != 0) {
                                        spannableStringBuilder.append((CharSequence) ", ");
                                    }
                                    if (s8dVar != null) {
                                        spannableStringBuilder.append(iif.k(s8dVar, true), new xef(pm.o()), 0);
                                    } else {
                                        spannableStringBuilder.append(O0.title, new xef(pm.o()), 0);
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
                    o2a o2aVar = this.M;
                    this.T = o2aVar.getLeft();
                    this.V = o2aVar.getRight();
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
            String J0 = rf6.J0(i5, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            textView.setText(spannableStringBuilder2);
            if (i5 != 0) {
                if (i5 == 1) {
                    i2 = pm.M(40.0f);
                } else if (i5 == 2) {
                    i2 = pm.M(64.0f);
                } else {
                    i2 = pm.M(88.0f);
                }
            }
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i2;
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = pm.M(16.0f);
            this.P = z2;
            invalidate();
            while (i5 < 3) {
                de0Var.b(i5, i3, null);
                i5++;
            }
            de0Var.a(z3);
        } else if (this.P) {
            this.P = false;
            this.R = 0.0f;
        }
    }
}
