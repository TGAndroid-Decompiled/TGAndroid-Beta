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
public abstract class gf5 extends FrameLayout {
    public boolean A0;
    public boolean B0;
    public ValueAnimator C0;
    public long D0;
    public ee5 E;
    public boolean E0;
    public ee5 F;
    public float F0;
    public final lc5 G;
    public float G0;
    public final ua5 H;
    public boolean H0;
    public final ArrayList I;
    public boolean I0;
    public final eu J;
    public float J0;
    public final gd0 K;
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
    public qc5 Q0;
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
    public final y81 g0;
    public long h;
    public boolean h0;
    public final fw3 i0;
    public le2 j0;
    public final dd5 k0;
    public final b51 l0;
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
    public final bo y;
    public int y0;
    public float z0;

    public gf5(LaunchActivity launchActivity, lc5 lc5Var, ua5 ua5Var, ArrayList arrayList, le2 le2Var, dd5 dd5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new bo((int[]) null);
        this.P = 1.0f;
        this.W = true;
        final ya5 ya5Var = (ya5) this;
        this.i0 = new fw3(ya5Var, (byte) 15);
        this.z0 = 1.0f;
        this.L0 = new UndoView[2];
        this.G = lc5Var;
        this.H = ua5Var;
        this.I = arrayList;
        this.j0 = le2Var;
        this.k0 = dd5Var;
        b51 b51Var = new b51(launchActivity, (byte) 2);
        this.l0 = b51Var;
        de0 de0Var = new de0(false);
        de0Var.a(-1);
        b51Var.setImageDrawable(de0Var);
        b51Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        b51Var.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        b51Var.setBackground(wtb.f0(lo2.o(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.n0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, lo2.o(-16777216, 114)});
        this.b0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, sye.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.o0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, lo2.o(-16777216, 114)});
        this.c0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, sye.e(160, -1, 5));
        addView(b51Var, sye.e(56, -1, 51));
        b51Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                ya5 ya5Var2 = ya5Var;
                switch (b) {
                    case 0:
                        ya5Var2.R0.onBackPressed();
                        return;
                    default:
                        if (ya5Var2.b) {
                            boolean z = !ya5Var2.f;
                            ya5Var2.f = z;
                            ya5Var2.d0.a(z, true);
                            ya5Var2.requestLayout();
                            return;
                        }
                        return;
                }
            }
        });
        c7 c7Var = new c7((byte) 2, launchActivity, ya5Var);
        this.m0 = c7Var;
        int M = ol.M(20.0f);
        int o = lo2.o(-1, 100);
        eg0 i0 = wtb.i0(M, M, M, M, 0, o, o);
        y81 y81Var = new y81(ya5Var, launchActivity, i0, (byte) 9);
        this.g0 = y81Var;
        y81Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                ya5 ya5Var2 = ya5Var;
                switch (b) {
                    case 0:
                        ya5Var2.R0.onBackPressed();
                        return;
                    default:
                        if (ya5Var2.b) {
                            boolean z = !ya5Var2.f;
                            ya5Var2.f = z;
                            ya5Var2.d0.a(z, true);
                            ya5Var2.requestLayout();
                            return;
                        }
                        return;
                }
            }
        });
        i0.setCallback(y81Var);
        addView(y81Var);
        b63 b63Var = new b63(launchActivity, 2131232303, -1);
        this.d0 = b63Var;
        b63Var.i = -ol.M(1.0f);
        b63Var.j = ol.M(2.0f);
        b63Var.k = ol.M(1.0f);
        b63Var.invalidateSelf();
        c7Var.setImageDrawable(b63Var);
        c7Var.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        addView(c7Var, sye.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.e0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(ol.o());
        textView.setText(of6.M0(2131752572, null));
        TextView textView2 = new TextView(launchActivity);
        this.f0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(ol.o());
        textView2.setText(of6.M0(2131752571, null));
        addView(textView, sye.e(-2, -2, 51));
        addView(textView2, sye.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(2131231280);
        imageView.setContentDescription(of6.M0(2131754803, null));
        int M2 = ol.M(4.0f);
        imageView.setPadding(M2, M2, M2, M2);
        imageView.setBackground(wtb.f0(lo2.o(-1, 55), 1, -1));
        imageView.setOnClickListener(new ig3(ya5Var, dd5Var, (byte) 25));
        addView(imageView, sye.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        eu euVar = new eu(ya5Var, launchActivity, wtb.b0(ol.M(18.0f), lo2.o(wtb.w0(null, wtb.kh, false), 204)), (byte) 18);
        this.J = euVar;
        gd0 gd0Var = new gd0(launchActivity, true);
        this.K = gd0Var;
        gd0Var.setStyle(10);
        euVar.setClipChildren(false);
        euVar.setClipToPadding(false);
        euVar.addView(gd0Var, sye.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.L = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        euVar.addView(textView3, sye.e(-2, -2, 16));
        addView(euVar, sye.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.L0[i] = new mt1(ya5Var, launchActivity);
            this.L0[i].setHideAnimationType(2);
            this.L0[i].setAdditionalTranslationY(ol.M(10.0f));
            addView(this.L0[i], sye.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.g0.setVisibility(8);
        setIsTablet(dd5.r5);
    }

    public void setUiVisible(boolean z) {
        if (this.W != z) {
            this.W = z;
            dd5 dd5Var = ((ya5) this).R0;
            ya5 ya5Var = dd5Var.P3;
            if (ya5Var != null) {
                dd5Var.k5.a(!ya5Var.W, true);
            }
            fw3 fw3Var = this.i0;
            if (z && this.b) {
                if (!this.h0) {
                    this.h0 = true;
                    ol.e3(fw3Var, 3000L);
                }
            } else {
                this.h0 = false;
                ol.r(fw3Var);
            }
            ee5 ee5Var = this.E;
            if (ee5Var != null) {
                ee5Var.requestLayout();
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
            ofFloat.addUpdateListener(new df5(this, (byte) 0));
            this.K0.addListener(new ff5(this, (byte) 1));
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
            ee5 ee5Var = this.E;
            if (ee5Var != null) {
                ae5 ae5Var = ee5Var.a;
                ValueAnimator valueAnimator3 = this.K0;
                if (ae5Var.F) {
                    ae5Var.H.add(valueAnimator3);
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
        ee5 ee5Var = this.E;
        if (ee5Var != null) {
            if (ee5Var.o0 || ee5Var.p0 != 0.0f) {
                ee5Var.o0 = false;
                ee5Var.p0 = 0.0f;
                ee5Var.a.invalidate();
                ee5Var.invalidate();
            }
            this.E.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        int i;
        ee5 ee5Var;
        int i2;
        ee5 ee5Var2;
        ee5 ee5Var3;
        float f;
        float alpha;
        float f2;
        int M;
        int M2;
        UndoView[] undoViewArr;
        if (dd5.r5) {
            this.T = true;
            super.dispatchDraw(canvas);
            this.T = false;
        }
        this.U = true;
        super.dispatchDraw(canvas);
        this.U = false;
        if (this.F != null || this.E != null) {
            lc5 lc5Var = this.G;
            float y = lc5Var.getY() - getTop();
            float measuredHeight = (lc5Var.getMeasuredHeight() + y) - lc5Var.getTranslationY();
            float f3 = this.c;
            canvas.save();
            boolean z3 = dd5.r5;
            if (!z3 && (ee5Var = this.E) != null && !ee5Var.P && ee5Var.c != null) {
                float f4 = 1.0f - f3;
                canvas.clipRect(0.0f, y * f4, getMeasuredWidth(), (getMeasuredHeight() * f3) + (measuredHeight * f4));
            } else if (z3) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            ee5 ee5Var4 = this.F;
            if (ee5Var4 != null && ee5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.F.getX(), this.F.getY());
                this.F.draw(canvas);
                canvas.restore();
            }
            ee5 ee5Var5 = this.E;
            if (ee5Var5 != null && ee5Var5.getParent() != null) {
                if (this.E.getAlpha() != 1.0f) {
                    RectF rectF = ol.P;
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
                    if (!dd5.q5 && !dd5.r5) {
                        i = ol.M(90.0f);
                    } else {
                        i = 0;
                    }
                    canvas.clipRect(0, 0, measuredWidth, measuredHeight2 - i);
                }
                canvas.translate(this.E.getX(), this.E.getY());
                ee5 ee5Var6 = this.E;
                float f5 = this.J0;
                if (ee5Var6.o0 != z || ee5Var6.p0 != f5) {
                    ee5Var6.o0 = z;
                    ee5Var6.p0 = f5;
                    ee5Var6.a.invalidate();
                    ee5Var6.invalidate();
                }
                ee5 ee5Var7 = this.E;
                if (!this.A0 && this.C0 == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                ee5Var7.i(this.z0, this.v0, this.w0, this.s0, this.t0, z2);
                this.E.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        for (int i3 = 0; i3 < 2; i3++) {
            UndoView[] undoViewArr2 = this.L0;
            if (undoViewArr2[i3].getVisibility() == 0) {
                canvas.save();
                if (dd5.q5) {
                    f2 = 0.0f;
                } else {
                    f2 = (1.0f - this.a0) * (-ol.M(90.0f));
                }
                float measuredWidth2 = getMeasuredWidth();
                int measuredHeight3 = getMeasuredHeight();
                if (dd5.q5) {
                    M = 0;
                } else {
                    M = ol.M(90.0f);
                }
                canvas.clipRect(0.0f, 0.0f, measuredWidth2, ((measuredHeight3 - M) + f2) - ol.M(18.0f));
                if (this.N0) {
                    canvas.translate(undoViewArr2[i3].getX() - ol.M(8.0f), undoViewArr2[i3].getY() - ol.M(8.0f));
                } else {
                    float x = undoViewArr2[i3].getX() - ol.M(8.0f);
                    float y2 = undoViewArr2[i3].getY();
                    if (dd5.q5) {
                        M2 = 0;
                    } else {
                        M2 = ol.M(90.0f);
                    }
                    canvas.translate(x, ((y2 - M2) + f2) - ol.M(26.0f));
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
        if (valueAnimator != null && (ee5Var2 = this.F) != null && (ee5Var3 = this.E) != null) {
            boolean z4 = ee5Var2.W;
            boolean z5 = ee5Var3.W;
            if (z4 != z5) {
                if (!z5) {
                    alpha = 1.0f - ee5Var3.getAlpha();
                } else {
                    alpha = ee5Var3.getAlpha();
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
            ee5 ee5Var8 = this.E;
            float f7 = 255.0f * f6;
            if (ee5Var8 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - ee5Var8.a0) * f7));
                gradientDrawable2.setAlpha((int) ((1.0f - this.E.a0) * f7));
            } else {
                int i5 = (int) f7;
                gradientDrawable.setAlpha(i5);
                gradientDrawable2.setAlpha(i5);
            }
        }
        this.l0.setAlpha(f6);
        le2 le2Var = this.j0;
        c7 c7Var = this.m0;
        ImageView imageView = this.w;
        if (le2Var != null && le2Var.b.rtmp_stream) {
            c7Var.setAlpha(0.0f);
            c7Var.setVisibility(4);
            imageView.setAlpha(f6);
            imageView.setVisibility(0);
            if (dd5.q5) {
                imageView.setTranslationX((1.0f - this.a0) * (-ol.M(72.0f)));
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
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - ol.M(1.0f);
        b63 b63Var = this.d0;
        float f8 = b63Var.g;
        float A = ig4.A(1.0f, f8, measuredWidth3 - textView.getMeasuredWidth(), (measuredWidth4 - textView2.getMeasuredWidth()) * f8) - ol.M(21.0f);
        if (dd5.r5) {
            i2 = ol.M(328.0f);
        } else if (dd5.q5) {
            i2 = ol.M(180.0f);
        } else {
            i2 = 0;
        }
        float f9 = A - i2;
        textView.setTranslationX(f9);
        textView2.setTranslationX(f9);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        y81 y81Var = this.g0;
        y81Var.setTranslationX(f9 - ol.M(36.0f));
        y81Var.setTranslationY((a.getCurrentActionBarHeight() - y81Var.getMeasuredHeight()) / 2.0f);
        c7Var.setTranslationX(f9 - ol.M(44.0f));
        textView.setAlpha((1.0f - b63Var.g) * f6);
        textView2.setAlpha(b63Var.g * f6);
        y81Var.setAlpha(f6);
        float f10 = this.P;
        int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
        eu euVar = this.J;
        if (i6 != 0) {
            float f11 = f10 + 0.07272727f;
            this.P = f11;
            if (f11 > 1.0f) {
                this.P = 1.0f;
            } else {
                invalidate();
            }
            euVar.invalidate();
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
        if (dd5.q5) {
            euVar.setTranslationY(ol.M(16.0f));
        } else {
            euVar.setTranslationY((ol.M(8.0f) * this.a0) + ((1.0f - this.a0) * a.getCurrentActionBarHeight()) + ol.M(8.0f));
        }
        euVar.setAlpha(this.O * this.c);
        euVar.setScaleX((this.O * 0.5f) + 0.5f);
        euVar.setScaleY((this.O * 0.5f) + 0.5f);
        if (dd5.r5) {
            this.V = true;
            super.dispatchDraw(canvas);
            this.V = false;
        } else {
            super.dispatchDraw(canvas);
        }
        ua5 ua5Var = this.H;
        if (ua5Var.getVisibility() == 0) {
            for (int i7 = 0; i7 < ua5Var.getChildCount(); i7++) {
                id5 id5Var = (id5) ua5Var.getChildAt(i7);
                if (id5Var.getVisibility() == 0 && id5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(ua5Var.getX() + id5Var.getX(), ua5Var.getY() + id5Var.getY());
                    canvas.scale(id5Var.getScaleX(), id5Var.getScaleY(), id5Var.getMeasuredWidth() / 2.0f, id5Var.getMeasuredHeight() / 2.0f);
                    id5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.U;
        lc5 lc5Var = this.G;
        if (z) {
            if ((view instanceof ee5) && ((ee5) view).y0) {
                float y = lc5Var.getY() - getTop();
                float measuredHeight = (lc5Var.getMeasuredHeight() + y) - lc5Var.getTranslationY();
                canvas.save();
                canvas.clipRect(0.0f, y, getMeasuredWidth(), measuredHeight);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
        } else {
            UndoView[] undoViewArr = this.L0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof ee5) {
                    ee5 ee5Var = (ee5) view;
                    if (ee5Var != this.E && ee5Var != this.F && !this.V && !ee5Var.y0) {
                        if (ee5Var.c != null) {
                            float y2 = lc5Var.getY() - getTop();
                            float measuredHeight2 = (lc5Var.getMeasuredHeight() + y2) - lc5Var.getTranslationY();
                            float f = this.c;
                            if (ee5Var.d == null) {
                                f = 0.0f;
                            }
                            canvas.save();
                            float f2 = 1.0f - f;
                            canvas.clipRect(0.0f, y2 * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight2 * f2));
                            boolean drawChild2 = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild2;
                        } else if (dd5.r5) {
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

    public final void e(ee5 ee5Var) {
        this.I.remove(ee5Var);
        long B1 = s87.B1(ee5Var.x.a.peer);
        LongSparseIntArray longSparseIntArray = this.x;
        longSparseIntArray.put(B1, longSparseIntArray.get(B1, 0) - 1);
    }

    public final void f() {
        gf5 gf5Var;
        if (this.A0) {
            this.A0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.C0 = ofFloat;
            gf5Var = this;
            ofFloat.addUpdateListener(new sv4(gf5Var, this.z0, this.s0, this.t0, (byte) 1));
            gf5Var.C0.addListener(new ff5(gf5Var, (byte) 2));
            gf5Var.C0.setDuration(350L);
            gf5Var.C0.setInterpolator(j63.f);
            gf5Var.C0.start();
            gf5Var.h = System.currentTimeMillis();
        } else {
            gf5Var = this;
        }
        gf5Var.B0 = false;
        gf5Var.u0 = false;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf5.h(me2):void");
    }

    public final void i(TLRPC.GroupCallParticipant groupCallParticipant, float f) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.I;
            if (i < arrayList.size()) {
                if (s87.B1(((ee5) arrayList.get(i)).x.a.peer) == s87.B1(groupCallParticipant.peer)) {
                    ((ee5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = dd5.r5;
        View view = this.n0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = ol.M(328.0f);
        } else if (dd5.q5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = ol.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        if (dd5.q5 && !dd5.r5) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        this.o0.setVisibility(i3);
        y81 y81Var = this.g0;
        y81Var.getLayoutParams().height = ol.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.e0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.f0;
        textView2.measure(makeMeasureSpec2, i2);
        ViewGroup.LayoutParams layoutParams = y81Var.getLayoutParams();
        int M = ol.M(46.0f);
        if (!this.f) {
            measuredWidth = textView.getMeasuredWidth();
        } else {
            measuredWidth = textView2.getMeasuredWidth();
        }
        layoutParams.width = M + measuredWidth;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.J.getLayoutParams();
        if (dd5.q5) {
            i4 = ol.M(45.0f);
        } else {
            i4 = 0;
        }
        marginLayoutParams.rightMargin = i4;
        for (int i6 = 0; i6 < 2; i6++) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.L0[i6].getLayoutParams();
            if (this.N0) {
                marginLayoutParams2.rightMargin = ol.M(344.0f);
            } else {
                if (dd5.q5) {
                    i5 = ol.M(180.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf5.onTouchEvent(android.view.MotionEvent):boolean");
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
            b51 b51Var = this.l0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) b51Var.getLayoutParams();
            if (z) {
                i = 85;
            } else {
                i = 51;
            }
            layoutParams.gravity = i;
            if (z) {
                i2 = ol.M(328.0f);
            } else {
                i2 = 0;
            }
            layoutParams.rightMargin = i2;
            if (z) {
                i3 = -ol.M(8.0f);
            } else {
                i3 = 0;
            }
            layoutParams.bottomMargin = i3;
            if (this.N0) {
                b51Var.setImageDrawable(getContext().getDrawable(2131232092));
                return;
            }
            de0 de0Var = new de0(false);
            de0Var.a(-1);
            b51Var.setImageDrawable(de0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.a0 != f) {
            this.a0 = f;
            invalidate();
            ee5 ee5Var = this.E;
            if (ee5Var != null) {
                ee5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        gd0 gd0Var;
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
                    qc5 qc5Var = new qc5(this, (byte) 6);
                    this.Q0 = qc5Var;
                    ol.e3(qc5Var, (System.currentTimeMillis() - this.P0) + 50);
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
                gd0Var = this.K;
                if (i4 >= m) {
                    break;
                }
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.j0.P.f(this.j0.P.j(i4));
                if (!groupCallParticipant.self && !groupCallParticipant.muted_by_you) {
                    j = j2;
                    if (s87.B1(this.e.a.peer) == s87.B1(groupCallParticipant.peer)) {
                        i = i4;
                    } else {
                        long B1 = s87.B1(groupCallParticipant.peer);
                        i = i4;
                        if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime >= j) {
                            continue;
                        } else {
                            if (spannableStringBuilder == null) {
                                spannableStringBuilder = new SpannableStringBuilder();
                            }
                            if (i5 == 0) {
                                this.N = s87.B1(groupCallParticipant.peer);
                            }
                            if (i5 < 3) {
                                if (B1 > 0) {
                                    user = yg7.s1(i3).X1(Long.valueOf(B1));
                                    M0 = null;
                                } else {
                                    M0 = yg7.s1(i3).M0(Long.valueOf(B1));
                                    user = null;
                                }
                                if (user != null || M0 != null) {
                                    gd0Var.b(i5, i3, groupCallParticipant);
                                    if (i5 != 0) {
                                        spannableStringBuilder.append((CharSequence) ", ");
                                    }
                                    if (user != null) {
                                        spannableStringBuilder.append(lhc.k(user, true), new ydc(ol.o()), 0);
                                    } else {
                                        spannableStringBuilder.append(M0.title, new ydc(ol.o()), 0);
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
                    eu euVar = this.J;
                    this.Q = euVar.getLeft();
                    this.S = euVar.getRight();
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
            String J0 = of6.J0(i5, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            textView.setText(spannableStringBuilder2);
            if (i5 != 0) {
                if (i5 == 1) {
                    i2 = ol.M(40.0f);
                } else if (i5 == 2) {
                    i2 = ol.M(64.0f);
                } else {
                    i2 = ol.M(88.0f);
                }
            }
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i2;
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = ol.M(16.0f);
            this.M = z2;
            invalidate();
            while (i5 < 3) {
                gd0Var.b(i5, i3, null);
                i5++;
            }
            gd0Var.a(z3);
        } else if (this.M) {
            this.M = false;
            this.O = 0.0f;
        }
    }
}
