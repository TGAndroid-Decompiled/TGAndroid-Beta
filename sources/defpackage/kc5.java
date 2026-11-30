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
public abstract class kc5 extends FrameLayout {
    public boolean A0;
    public boolean B0;
    public ValueAnimator C0;
    public long D0;
    public hb5 E;
    public boolean E0;
    public hb5 F;
    public float F0;
    public final q95 G;
    public float G0;
    public final z75 H;
    public boolean H0;
    public final ArrayList I;
    public boolean I0;
    public final st J;
    public float J0;
    public final jc0 K;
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
    public ib5 Q0;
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
    public final l43 d0;
    public ed2 e;
    public final TextView e0;
    public boolean f;
    public final TextView f0;
    public final b81 g0;
    public long h;
    public boolean h0;
    public final i04 i0;
    public dd2 j0;
    public final ha5 k0;
    public final e41 l0;
    public final c7 m0;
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
    public final on y;
    public int y0;
    public float z0;

    public kc5(LaunchActivity launchActivity, q95 q95Var, z75 z75Var, ArrayList arrayList, dd2 dd2Var, ha5 ha5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new on(null);
        this.P = 1.0f;
        this.W = true;
        final d85 d85Var = (d85) this;
        this.i0 = new i04(d85Var, (byte) 13);
        this.z0 = 1.0f;
        this.L0 = new UndoView[2];
        this.G = q95Var;
        this.H = z75Var;
        this.I = arrayList;
        this.j0 = dd2Var;
        this.k0 = ha5Var;
        e41 e41Var = new e41(launchActivity, (byte) 2);
        this.l0 = e41Var;
        gd0 gd0Var = new gd0(false);
        gd0Var.a(-1);
        e41Var.setImageDrawable(gd0Var);
        e41Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        e41Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        e41Var.setBackground(pqb.f0(en2.o(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.n0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, en2.o(-16777216, 114)});
        this.b0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, que.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.o0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, en2.o(-16777216, 114)});
        this.c0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, que.e(160, -1, 5));
        addView(e41Var, que.e(56, -1, 51));
        e41Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                d85 d85Var2 = d85Var;
                switch (b) {
                    case 0:
                        d85Var2.R0.onBackPressed();
                        return;
                    default:
                        if (d85Var2.b) {
                            boolean z = !d85Var2.f;
                            d85Var2.f = z;
                            d85Var2.d0.a(z, true);
                            d85Var2.requestLayout();
                            return;
                        }
                        return;
                }
            }
        });
        c7 c7Var = new c7((byte) 2, launchActivity, d85Var);
        this.m0 = c7Var;
        int M = gl.M(20.0f);
        int o = en2.o(-1, 100);
        hf0 i0 = pqb.i0(M, M, M, M, 0, o, o);
        b81 b81Var = new b81(d85Var, launchActivity, i0, (byte) 9);
        this.g0 = b81Var;
        b81Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                d85 d85Var2 = d85Var;
                switch (b) {
                    case 0:
                        d85Var2.R0.onBackPressed();
                        return;
                    default:
                        if (d85Var2.b) {
                            boolean z = !d85Var2.f;
                            d85Var2.f = z;
                            d85Var2.d0.a(z, true);
                            d85Var2.requestLayout();
                            return;
                        }
                        return;
                }
            }
        });
        i0.setCallback(b81Var);
        addView(b81Var);
        l43 l43Var = new l43(launchActivity, 2131232303, -1);
        this.d0 = l43Var;
        l43Var.i = -gl.M(1.0f);
        l43Var.j = gl.M(2.0f);
        l43Var.k = gl.M(1.0f);
        l43Var.invalidateSelf();
        c7Var.setImageDrawable(l43Var);
        c7Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        addView(c7Var, que.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.e0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(gl.o());
        textView.setText(sc6.M0(2131752572, null));
        TextView textView2 = new TextView(launchActivity);
        this.f0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(gl.o());
        textView2.setText(sc6.M0(2131752571, null));
        addView(textView, que.e(-2, -2, 51));
        addView(textView2, que.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(2131231280);
        imageView.setContentDescription(sc6.M0(2131754803, null));
        int M2 = gl.M(4.0f);
        imageView.setPadding(M2, M2, M2, M2);
        imageView.setBackground(pqb.f0(en2.o(-1, 55), 1, -1));
        imageView.setOnClickListener(new se3(d85Var, ha5Var, (byte) 25));
        addView(imageView, que.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        st stVar = new st(d85Var, launchActivity, pqb.b0(gl.M(18.0f), en2.o(pqb.w0(null, pqb.kh, false), 204)), (byte) 18);
        this.J = stVar;
        jc0 jc0Var = new jc0(launchActivity, true);
        this.K = jc0Var;
        jc0Var.setStyle(10);
        stVar.setClipChildren(false);
        stVar.setClipToPadding(false);
        stVar.addView(jc0Var, que.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.L = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        stVar.addView(textView3, que.e(-2, -2, 16));
        addView(stVar, que.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.L0[i] = new ns1(d85Var, launchActivity);
            this.L0[i].setHideAnimationType(2);
            this.L0[i].setAdditionalTranslationY(gl.M(10.0f));
            addView(this.L0[i], que.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.g0.setVisibility(8);
        setIsTablet(ha5.v5);
    }

    public void setUiVisible(boolean z) {
        if (this.W != z) {
            this.W = z;
            ha5 ha5Var = ((d85) this).R0;
            d85 d85Var = ha5Var.T3;
            if (d85Var != null) {
                ha5Var.o5.a(!d85Var.W, true);
            }
            i04 i04Var = this.i0;
            if (z && this.b) {
                if (!this.h0) {
                    this.h0 = true;
                    gl.e3(i04Var, 3000L);
                }
            } else {
                this.h0 = false;
                gl.r(i04Var);
            }
            hb5 hb5Var = this.E;
            if (hb5Var != null) {
                hb5Var.requestLayout();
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
            ofFloat.addUpdateListener(new hc5(this, (byte) 0));
            this.K0.addListener(new jc5(this, (byte) 1));
            ValueAnimator valueAnimator = this.K0;
            t43 t43Var = t43.f;
            valueAnimator.setInterpolator(t43Var);
            ValueAnimator valueAnimator2 = this.K0;
            if (z) {
                j = 350;
            } else {
                j = 200;
            }
            valueAnimator2.setDuration(j);
            this.K0.setInterpolator(t43Var);
            hb5 hb5Var = this.E;
            if (hb5Var != null) {
                db5 db5Var = hb5Var.a;
                ValueAnimator valueAnimator3 = this.K0;
                if (db5Var.F) {
                    db5Var.H.add(valueAnimator3);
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
        hb5 hb5Var = this.E;
        if (hb5Var != null) {
            if (hb5Var.o0 || hb5Var.p0 != 0.0f) {
                hb5Var.o0 = false;
                hb5Var.p0 = 0.0f;
                hb5Var.a.invalidate();
                hb5Var.invalidate();
            }
            this.E.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        int i;
        hb5 hb5Var;
        int i2;
        hb5 hb5Var2;
        hb5 hb5Var3;
        float f;
        float alpha;
        float f2;
        int M;
        int M2;
        UndoView[] undoViewArr;
        if (ha5.v5) {
            this.T = true;
            super.dispatchDraw(canvas);
            this.T = false;
        }
        this.U = true;
        super.dispatchDraw(canvas);
        this.U = false;
        if (this.F != null || this.E != null) {
            q95 q95Var = this.G;
            float y = q95Var.getY() - getTop();
            float measuredHeight = (q95Var.getMeasuredHeight() + y) - q95Var.getTranslationY();
            float f3 = this.c;
            canvas.save();
            boolean z3 = ha5.v5;
            if (!z3 && (hb5Var = this.E) != null && !hb5Var.P && hb5Var.c != null) {
                float f4 = 1.0f - f3;
                canvas.clipRect(0.0f, y * f4, getMeasuredWidth(), (getMeasuredHeight() * f3) + (measuredHeight * f4));
            } else if (z3) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            hb5 hb5Var4 = this.F;
            if (hb5Var4 != null && hb5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.F.getX(), this.F.getY());
                this.F.draw(canvas);
                canvas.restore();
            }
            hb5 hb5Var5 = this.E;
            if (hb5Var5 != null && hb5Var5.getParent() != null) {
                if (this.E.getAlpha() != 1.0f) {
                    RectF rectF = gl.P;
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
                    if (!ha5.u5 && !ha5.v5) {
                        i = gl.M(90.0f);
                    } else {
                        i = 0;
                    }
                    canvas.clipRect(0, 0, measuredWidth, measuredHeight2 - i);
                }
                canvas.translate(this.E.getX(), this.E.getY());
                hb5 hb5Var6 = this.E;
                float f5 = this.J0;
                if (hb5Var6.o0 != z || hb5Var6.p0 != f5) {
                    hb5Var6.o0 = z;
                    hb5Var6.p0 = f5;
                    hb5Var6.a.invalidate();
                    hb5Var6.invalidate();
                }
                hb5 hb5Var7 = this.E;
                if (!this.A0 && this.C0 == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                hb5Var7.i(this.z0, this.v0, this.w0, this.s0, this.t0, z2);
                this.E.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        for (int i3 = 0; i3 < 2; i3++) {
            UndoView[] undoViewArr2 = this.L0;
            if (undoViewArr2[i3].getVisibility() == 0) {
                canvas.save();
                if (ha5.u5) {
                    f2 = 0.0f;
                } else {
                    f2 = (1.0f - this.a0) * (-gl.M(90.0f));
                }
                float measuredWidth2 = getMeasuredWidth();
                int measuredHeight3 = getMeasuredHeight();
                if (ha5.u5) {
                    M = 0;
                } else {
                    M = gl.M(90.0f);
                }
                canvas.clipRect(0.0f, 0.0f, measuredWidth2, ((measuredHeight3 - M) + f2) - gl.M(18.0f));
                if (this.N0) {
                    canvas.translate(undoViewArr2[i3].getX() - gl.M(8.0f), undoViewArr2[i3].getY() - gl.M(8.0f));
                } else {
                    float x = undoViewArr2[i3].getX() - gl.M(8.0f);
                    float y2 = undoViewArr2[i3].getY();
                    if (ha5.u5) {
                        M2 = 0;
                    } else {
                        M2 = gl.M(90.0f);
                    }
                    canvas.translate(x, ((y2 - M2) + f2) - gl.M(26.0f));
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
        if (valueAnimator != null && (hb5Var2 = this.F) != null && (hb5Var3 = this.E) != null) {
            boolean z4 = hb5Var2.W;
            boolean z5 = hb5Var3.W;
            if (z4 != z5) {
                if (!z5) {
                    alpha = 1.0f - hb5Var3.getAlpha();
                } else {
                    alpha = hb5Var3.getAlpha();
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
            hb5 hb5Var8 = this.E;
            float f7 = 255.0f * f6;
            if (hb5Var8 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - hb5Var8.a0) * f7));
                gradientDrawable2.setAlpha((int) ((1.0f - this.E.a0) * f7));
            } else {
                int i5 = (int) f7;
                gradientDrawable.setAlpha(i5);
                gradientDrawable2.setAlpha(i5);
            }
        }
        this.l0.setAlpha(f6);
        dd2 dd2Var = this.j0;
        c7 c7Var = this.m0;
        ImageView imageView = this.w;
        if (dd2Var != null && dd2Var.b.rtmp_stream) {
            c7Var.setAlpha(0.0f);
            c7Var.setVisibility(4);
            imageView.setAlpha(f6);
            imageView.setVisibility(0);
            if (ha5.u5) {
                imageView.setTranslationX((1.0f - this.a0) * (-gl.M(72.0f)));
            } else {
                imageView.setTranslationX(0.0f);
            }
        } else {
            c7Var.setAlpha(f6);
            c7Var.setVisibility(0);
            imageView.setAlpha(0.0f);
            imageView.setVisibility(4);
        }
        int measuredWidth3 = getMeasuredWidth();
        TextView textView = this.e0;
        int measuredWidth4 = getMeasuredWidth();
        TextView textView2 = this.f0;
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - gl.M(1.0f);
        l43 l43Var = this.d0;
        float f8 = l43Var.g;
        float A = me4.A(1.0f, f8, measuredWidth3 - textView.getMeasuredWidth(), (measuredWidth4 - textView2.getMeasuredWidth()) * f8) - gl.M(21.0f);
        if (ha5.v5) {
            i2 = gl.M(328.0f);
        } else if (ha5.u5) {
            i2 = gl.M(180.0f);
        } else {
            i2 = 0;
        }
        float f9 = A - i2;
        textView.setTranslationX(f9);
        textView2.setTranslationX(f9);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        b81 b81Var = this.g0;
        b81Var.setTranslationX(f9 - gl.M(36.0f));
        b81Var.setTranslationY((a.getCurrentActionBarHeight() - b81Var.getMeasuredHeight()) / 2.0f);
        c7Var.setTranslationX(f9 - gl.M(44.0f));
        textView.setAlpha((1.0f - l43Var.g) * f6);
        textView2.setAlpha(l43Var.g * f6);
        b81Var.setAlpha(f6);
        float f10 = this.P;
        int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
        st stVar = this.J;
        if (i6 != 0) {
            float f11 = f10 + 0.07272727f;
            this.P = f11;
            if (f11 > 1.0f) {
                this.P = 1.0f;
            } else {
                invalidate();
            }
            stVar.invalidate();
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
        if (ha5.u5) {
            stVar.setTranslationY(gl.M(16.0f));
        } else {
            stVar.setTranslationY((gl.M(8.0f) * this.a0) + ((1.0f - this.a0) * a.getCurrentActionBarHeight()) + gl.M(8.0f));
        }
        stVar.setAlpha(this.O * this.c);
        stVar.setScaleX((this.O * 0.5f) + 0.5f);
        stVar.setScaleY((this.O * 0.5f) + 0.5f);
        if (ha5.v5) {
            this.V = true;
            super.dispatchDraw(canvas);
            this.V = false;
        } else {
            super.dispatchDraw(canvas);
        }
        z75 z75Var = this.H;
        if (z75Var.getVisibility() == 0) {
            for (int i7 = 0; i7 < z75Var.getChildCount(); i7++) {
                ma5 ma5Var = (ma5) z75Var.getChildAt(i7);
                if (ma5Var.getVisibility() == 0 && ma5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(z75Var.getX() + ma5Var.getX(), z75Var.getY() + ma5Var.getY());
                    canvas.scale(ma5Var.getScaleX(), ma5Var.getScaleY(), ma5Var.getMeasuredWidth() / 2.0f, ma5Var.getMeasuredHeight() / 2.0f);
                    ma5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.U;
        q95 q95Var = this.G;
        if (z) {
            if ((view instanceof hb5) && ((hb5) view).y0) {
                float y = q95Var.getY() - getTop();
                float measuredHeight = (q95Var.getMeasuredHeight() + y) - q95Var.getTranslationY();
                canvas.save();
                canvas.clipRect(0.0f, y, getMeasuredWidth(), measuredHeight);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
        } else {
            UndoView[] undoViewArr = this.L0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof hb5) {
                    hb5 hb5Var = (hb5) view;
                    if (hb5Var != this.E && hb5Var != this.F && !this.V && !hb5Var.y0) {
                        if (hb5Var.c != null) {
                            float y2 = q95Var.getY() - getTop();
                            float measuredHeight2 = (q95Var.getMeasuredHeight() + y2) - q95Var.getTranslationY();
                            float f = this.c;
                            if (hb5Var.d == null) {
                                f = 0.0f;
                            }
                            canvas.save();
                            float f2 = 1.0f - f;
                            canvas.clipRect(0.0f, y2 * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight2 * f2));
                            boolean drawChild2 = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild2;
                        } else if (ha5.v5) {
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

    public final void e(hb5 hb5Var) {
        this.I.remove(hb5Var);
        long B1 = y57.B1(hb5Var.x.a.peer);
        LongSparseIntArray longSparseIntArray = this.x;
        longSparseIntArray.put(B1, longSparseIntArray.get(B1, 0) - 1);
    }

    public final void f() {
        kc5 kc5Var;
        if (this.A0) {
            this.A0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.C0 = ofFloat;
            kc5Var = this;
            ofFloat.addUpdateListener(new yt4(kc5Var, this.z0, this.s0, this.t0, (byte) 1));
            kc5Var.C0.addListener(new jc5(kc5Var, (byte) 2));
            kc5Var.C0.setDuration(350L);
            kc5Var.C0.setInterpolator(t43.f);
            kc5Var.C0.start();
            kc5Var.h = System.currentTimeMillis();
        } else {
            kc5Var = this;
        }
        kc5Var.B0 = false;
        kc5Var.u0 = false;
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

    public final void h(defpackage.ed2 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc5.h(ed2):void");
    }

    public final void i(TLRPC.GroupCallParticipant groupCallParticipant, float f) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.I;
            if (i < arrayList.size()) {
                if (y57.B1(((hb5) arrayList.get(i)).x.a.peer) == y57.B1(groupCallParticipant.peer)) {
                    ((hb5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = ha5.v5;
        View view = this.n0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = gl.M(328.0f);
        } else if (ha5.u5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = gl.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        if (ha5.u5 && !ha5.v5) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        this.o0.setVisibility(i3);
        b81 b81Var = this.g0;
        b81Var.getLayoutParams().height = gl.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.e0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.f0;
        textView2.measure(makeMeasureSpec2, i2);
        ViewGroup.LayoutParams layoutParams = b81Var.getLayoutParams();
        int M = gl.M(46.0f);
        if (!this.f) {
            measuredWidth = textView.getMeasuredWidth();
        } else {
            measuredWidth = textView2.getMeasuredWidth();
        }
        layoutParams.width = M + measuredWidth;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.J.getLayoutParams();
        if (ha5.u5) {
            i4 = gl.M(45.0f);
        } else {
            i4 = 0;
        }
        marginLayoutParams.rightMargin = i4;
        for (int i6 = 0; i6 < 2; i6++) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.L0[i6].getLayoutParams();
            if (this.N0) {
                marginLayoutParams2.rightMargin = gl.M(344.0f);
            } else {
                if (ha5.u5) {
                    i5 = gl.M(180.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc5.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setGroupCall(dd2 dd2Var) {
        this.j0 = dd2Var;
    }

    public void setIsTablet(boolean z) {
        int i;
        int i2;
        int i3;
        if (this.N0 != z) {
            this.N0 = z;
            e41 e41Var = this.l0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) e41Var.getLayoutParams();
            if (z) {
                i = 85;
            } else {
                i = 51;
            }
            layoutParams.gravity = i;
            if (z) {
                i2 = gl.M(328.0f);
            } else {
                i2 = 0;
            }
            layoutParams.rightMargin = i2;
            if (z) {
                i3 = -gl.M(8.0f);
            } else {
                i3 = 0;
            }
            layoutParams.bottomMargin = i3;
            if (this.N0) {
                e41Var.setImageDrawable(getContext().getDrawable(2131232092));
                return;
            }
            gd0 gd0Var = new gd0(false);
            gd0Var.a(-1);
            e41Var.setImageDrawable(gd0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.a0 != f) {
            this.a0 = f;
            invalidate();
            hb5 hb5Var = this.E;
            if (hb5Var != null) {
                hb5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        jc0 jc0Var;
        boolean z2;
        boolean z3;
        TLRPC.Chat M0;
        TLRPC.User user;
        int i = 0;
        if (this.b && !this.N0 && this.e != null && this.r == null && this.j0 != null) {
            int i2 = this.k0.a;
            long j = 500;
            if (System.currentTimeMillis() - this.P0 < 500) {
                if (this.Q0 == null) {
                    ib5 ib5Var = new ib5(this, (byte) 2);
                    this.Q0 = ib5Var;
                    gl.e3(ib5Var, (System.currentTimeMillis() - this.P0) + 50);
                    return;
                }
                return;
            }
            this.P0 = System.currentTimeMillis();
            int i3 = 0;
            int i4 = 0;
            SpannableStringBuilder spannableStringBuilder = null;
            while (true) {
                int m = this.j0.P.m();
                jc0Var = this.K;
                if (i3 >= m) {
                    break;
                }
                long j2 = j;
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.j0.P.f(this.j0.P.j(i3));
                if (!groupCallParticipant.self && !groupCallParticipant.muted_by_you && y57.B1(this.e.a.peer) != y57.B1(groupCallParticipant.peer)) {
                    long B1 = y57.B1(groupCallParticipant.peer);
                    if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime < j2) {
                        if (spannableStringBuilder == null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                        }
                        if (i4 == 0) {
                            this.N = y57.B1(groupCallParticipant.peer);
                        }
                        if (i4 < 3) {
                            if (B1 > 0) {
                                user = ce7.s1(i2).X1(Long.valueOf(B1));
                                M0 = null;
                            } else {
                                M0 = ce7.s1(i2).M0(Long.valueOf(B1));
                                user = null;
                            }
                            if (user != null || M0 != null) {
                                jc0Var.b(i4, i2, groupCallParticipant);
                                if (i4 != 0) {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                                if (user != null) {
                                    spannableStringBuilder.append(cec.k(user, true), new qac(gl.o()), 0);
                                } else {
                                    spannableStringBuilder.append(M0.title, new qac(gl.o()), 0);
                                }
                            }
                        }
                        i4++;
                        if (i4 == 3) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
                i3++;
                j = j2;
            }
            if (i4 == 0) {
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
                    st stVar = this.J;
                    this.Q = stVar.getLeft();
                    this.S = stVar.getRight();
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
            String J0 = sc6.J0(i4, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            textView.setText(spannableStringBuilder2);
            if (i4 != 0) {
                if (i4 == 1) {
                    i = gl.M(40.0f);
                } else if (i4 == 2) {
                    i = gl.M(64.0f);
                } else {
                    i = gl.M(88.0f);
                }
            }
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i;
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = gl.M(16.0f);
            this.M = z2;
            invalidate();
            while (i4 < 3) {
                jc0Var.b(i4, i2, null);
                i4++;
            }
            jc0Var.a(z3);
        } else if (this.M) {
            this.M = false;
            this.O = 0.0f;
        }
    }
}
