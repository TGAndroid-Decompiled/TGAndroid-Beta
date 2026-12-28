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
public abstract class fi5 extends FrameLayout {
    public int A0;
    public int B0;
    public float C0;
    public boolean D0;
    public boolean E0;
    public ValueAnimator F0;
    public long G0;
    public lh5 H;
    public boolean H0;
    public lh5 I;
    public float I0;
    public final qx J;
    public float J0;
    public final ov K;
    public boolean K0;
    public final ArrayList L;
    public boolean L0;
    public final u6a M;
    public float M0;
    public final ie0 N;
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
    public r45 T0;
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
    public oe2 e;
    public final GradientDrawable e0;
    public boolean f;
    public final GradientDrawable f0;
    public final z53 g0;
    public long h;
    public final TextView h0;
    public final TextView i0;
    public final t91 j0;
    public boolean k0;
    public final qu3 l0;
    public ne2 m0;
    public float n;
    public final mg5 n0;
    public final u51 o0;
    public final c7 p0;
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
    public final cp y;
    public float y0;
    public float z0;

    public fi5(LaunchActivity launchActivity, qx qxVar, ov ovVar, ArrayList arrayList, ne2 ne2Var, mg5 mg5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new cp((int[]) null);
        this.S = 1.0f;
        this.c0 = true;
        final we5 we5Var = (we5) this;
        this.l0 = new qu3(we5Var, (byte) 18);
        this.C0 = 1.0f;
        this.O0 = new UndoView[2];
        this.J = qxVar;
        this.K = ovVar;
        this.L = arrayList;
        this.m0 = ne2Var;
        this.n0 = mg5Var;
        u51 u51Var = new u51(launchActivity, (byte) 2);
        this.o0 = u51Var;
        ff0 ff0Var = new ff0(false);
        ff0Var.a(-1);
        u51Var.setImageDrawable(ff0Var);
        u51Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        u51Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        u51Var.setBackground(aje.d0(ro2.p(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.q0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, ro2.p(-16777216, 114)});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, nqh.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.r0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, ro2.p(-16777216, 114)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, nqh.e(160, -1, 5));
        addView(u51Var, nqh.e(56, -1, 51));
        u51Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                we5 we5Var2 = we5Var;
                switch (b) {
                    case 0:
                        we5Var2.U0.onBackPressed();
                        return;
                    default:
                        if (we5Var2.b) {
                            boolean z = !we5Var2.f;
                            we5Var2.f = z;
                            we5Var2.g0.a(z, true);
                            we5Var2.requestLayout();
                            return;
                        }
                        return;
                }
            }
        });
        c7 c7Var = new c7((byte) 3, launchActivity, we5Var);
        this.p0 = c7Var;
        int M = nm.M(20.0f);
        int p = ro2.p(-1, 100);
        wu9 h0 = aje.h0(M, M, M, M, 0, p, p);
        t91 t91Var = new t91(we5Var, launchActivity, h0, (byte) 8);
        this.j0 = t91Var;
        t91Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                we5 we5Var2 = we5Var;
                switch (b) {
                    case 0:
                        we5Var2.U0.onBackPressed();
                        return;
                    default:
                        if (we5Var2.b) {
                            boolean z = !we5Var2.f;
                            we5Var2.f = z;
                            we5Var2.g0.a(z, true);
                            we5Var2.requestLayout();
                            return;
                        }
                        return;
                }
            }
        });
        h0.setCallback(t91Var);
        addView(t91Var);
        z53 z53Var = new z53(launchActivity, 2131232310);
        this.g0 = z53Var;
        z53Var.i = -nm.M(1.0f);
        z53Var.j = nm.M(2.0f);
        z53Var.k = nm.M(1.0f);
        z53Var.invalidateSelf();
        c7Var.setImageDrawable(z53Var);
        c7Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        addView(c7Var, nqh.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.h0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(nm.o());
        textView.setText(ki6.M0(2131752542, null));
        TextView textView2 = new TextView(launchActivity);
        this.i0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(nm.o());
        textView2.setText(ki6.M0(2131752541, null));
        addView(textView, nqh.e(-2, -2, 51));
        addView(textView2, nqh.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(2131231283);
        imageView.setContentDescription(ki6.M0(2131754803, null));
        int M2 = nm.M(4.0f);
        imageView.setPadding(M2, M2, M2, M2);
        imageView.setBackground(aje.d0(ro2.p(-1, 55), 1, -1));
        imageView.setOnClickListener(new uh3(we5Var, mg5Var, (byte) 28));
        addView(imageView, nqh.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        u6a u6aVar = new u6a(we5Var, launchActivity, aje.Z(nm.M(18.0f), ro2.p(aje.v0(null, aje.ch, false), 204)), (byte) 21);
        this.M = u6aVar;
        ie0 ie0Var = new ie0(launchActivity, true);
        this.N = ie0Var;
        ie0Var.setStyle(10);
        u6aVar.setClipChildren(false);
        u6aVar.setClipToPadding(false);
        u6aVar.addView(ie0Var, nqh.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.O = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        u6aVar.addView(textView3, nqh.e(-2, -2, 16));
        addView(u6aVar, nqh.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.O0[i] = new nt1(we5Var, launchActivity, (byte) 3);
            this.O0[i].setHideAnimationType(2);
            this.O0[i].setAdditionalTranslationY(nm.M(10.0f));
            addView(this.O0[i], nqh.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.j0.setVisibility(8);
        setIsTablet(mg5.u5);
    }

    public void setUiVisible(boolean z) {
        if (this.c0 != z) {
            this.c0 = z;
            mg5 mg5Var = ((we5) this).U0;
            we5 we5Var = mg5Var.S3;
            if (we5Var != null) {
                mg5Var.n5.a(!we5Var.c0, true);
            }
            qu3 qu3Var = this.l0;
            if (z && this.b) {
                if (!this.k0) {
                    this.k0 = true;
                    nm.i3(qu3Var, 3000L);
                }
            } else {
                this.k0 = false;
                nm.r(qu3Var);
            }
            lh5 lh5Var = this.H;
            if (lh5Var != null) {
                lh5Var.requestLayout();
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
            ofFloat.addUpdateListener(new ci5(this, (byte) 0));
            this.N0.addListener(new ei5(this, (byte) 1));
            ValueAnimator valueAnimator = this.N0;
            h63 h63Var = h63.f;
            valueAnimator.setInterpolator(h63Var);
            ValueAnimator valueAnimator2 = this.N0;
            if (z) {
                j = 350;
            } else {
                j = 200;
            }
            valueAnimator2.setDuration(j);
            this.N0.setInterpolator(h63Var);
            lh5 lh5Var = this.H;
            if (lh5Var != null) {
                hh5 hh5Var = lh5Var.a;
                ValueAnimator valueAnimator3 = this.N0;
                if (hh5Var.I) {
                    hh5Var.K.add(valueAnimator3);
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
        lh5 lh5Var = this.H;
        if (lh5Var != null) {
            if (lh5Var.r0 || lh5Var.s0 != 0.0f) {
                lh5Var.r0 = false;
                lh5Var.s0 = 0.0f;
                lh5Var.a.invalidate();
                lh5Var.invalidate();
            }
            this.H.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        int i;
        lh5 lh5Var;
        int i2;
        lh5 lh5Var2;
        lh5 lh5Var3;
        float f;
        float alpha;
        float f2;
        int M;
        int M2;
        UndoView[] undoViewArr;
        if (mg5.u5) {
            this.W = true;
            super.dispatchDraw(canvas);
            this.W = false;
        }
        this.a0 = true;
        super.dispatchDraw(canvas);
        this.a0 = false;
        if (this.I != null || this.H != null) {
            qx qxVar = this.J;
            float y = qxVar.getY() - getTop();
            float measuredHeight = (qxVar.getMeasuredHeight() + y) - qxVar.getTranslationY();
            float f3 = this.c;
            canvas.save();
            boolean z3 = mg5.u5;
            if (!z3 && (lh5Var = this.H) != null && !lh5Var.S && lh5Var.c != null) {
                float f4 = 1.0f - f3;
                canvas.clipRect(0.0f, y * f4, getMeasuredWidth(), (getMeasuredHeight() * f3) + (measuredHeight * f4));
            } else if (z3) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            lh5 lh5Var4 = this.I;
            if (lh5Var4 != null && lh5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.I.getX(), this.I.getY());
                this.I.draw(canvas);
                canvas.restore();
            }
            lh5 lh5Var5 = this.H;
            if (lh5Var5 != null && lh5Var5.getParent() != null) {
                if (this.H.getAlpha() != 1.0f) {
                    RectF rectF = nm.P;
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
                    if (!mg5.t5 && !mg5.u5) {
                        i = nm.M(90.0f);
                    } else {
                        i = 0;
                    }
                    canvas.clipRect(0, 0, measuredWidth, measuredHeight2 - i);
                }
                canvas.translate(this.H.getX(), this.H.getY());
                lh5 lh5Var6 = this.H;
                float f5 = this.M0;
                if (lh5Var6.r0 != z || lh5Var6.s0 != f5) {
                    lh5Var6.r0 = z;
                    lh5Var6.s0 = f5;
                    lh5Var6.a.invalidate();
                    lh5Var6.invalidate();
                }
                lh5 lh5Var7 = this.H;
                if (!this.D0 && this.F0 == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                lh5Var7.i(this.C0, this.y0, this.z0, this.v0, this.w0, z2);
                this.H.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        for (int i3 = 0; i3 < 2; i3++) {
            UndoView[] undoViewArr2 = this.O0;
            if (undoViewArr2[i3].getVisibility() == 0) {
                canvas.save();
                if (mg5.t5) {
                    f2 = 0.0f;
                } else {
                    f2 = (1.0f - this.d0) * (-nm.M(90.0f));
                }
                float measuredWidth2 = getMeasuredWidth();
                int measuredHeight3 = getMeasuredHeight();
                if (mg5.t5) {
                    M = 0;
                } else {
                    M = nm.M(90.0f);
                }
                canvas.clipRect(0.0f, 0.0f, measuredWidth2, ((measuredHeight3 - M) + f2) - nm.M(18.0f));
                if (this.Q0) {
                    canvas.translate(undoViewArr2[i3].getX() - nm.M(8.0f), undoViewArr2[i3].getY() - nm.M(8.0f));
                } else {
                    float x = undoViewArr2[i3].getX() - nm.M(8.0f);
                    float y2 = undoViewArr2[i3].getY();
                    if (mg5.t5) {
                        M2 = 0;
                    } else {
                        M2 = nm.M(90.0f);
                    }
                    canvas.translate(x, ((y2 - M2) + f2) - nm.M(26.0f));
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
        if (valueAnimator != null && (lh5Var2 = this.I) != null && (lh5Var3 = this.H) != null) {
            boolean z4 = lh5Var2.c0;
            boolean z5 = lh5Var3.c0;
            if (z4 != z5) {
                if (!z5) {
                    alpha = 1.0f - lh5Var3.getAlpha();
                } else {
                    alpha = lh5Var3.getAlpha();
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
            lh5 lh5Var8 = this.H;
            float f7 = 255.0f * f6;
            if (lh5Var8 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - lh5Var8.d0) * f7));
                gradientDrawable2.setAlpha((int) ((1.0f - this.H.d0) * f7));
            } else {
                int i5 = (int) f7;
                gradientDrawable.setAlpha(i5);
                gradientDrawable2.setAlpha(i5);
            }
        }
        this.o0.setAlpha(f6);
        ne2 ne2Var = this.m0;
        c7 c7Var = this.p0;
        ImageView imageView = this.w;
        if (ne2Var != null && ne2Var.b.rtmp_stream) {
            c7Var.setAlpha(0.0f);
            c7Var.setVisibility(4);
            imageView.setAlpha(f6);
            imageView.setVisibility(0);
            if (mg5.t5) {
                imageView.setTranslationX((1.0f - this.d0) * (-nm.M(72.0f)));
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
        TextView textView = this.h0;
        int measuredWidth4 = getMeasuredWidth();
        TextView textView2 = this.i0;
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - nm.M(1.0f);
        z53 z53Var = this.g0;
        float f8 = z53Var.g;
        float z6 = rh4.z(1.0f, f8, measuredWidth3 - textView.getMeasuredWidth(), (measuredWidth4 - textView2.getMeasuredWidth()) * f8) - nm.M(21.0f);
        if (mg5.u5) {
            i2 = nm.M(328.0f);
        } else if (mg5.t5) {
            i2 = nm.M(180.0f);
        } else {
            i2 = 0;
        }
        float f9 = z6 - i2;
        textView.setTranslationX(f9);
        textView2.setTranslationX(f9);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        t91 t91Var = this.j0;
        t91Var.setTranslationX(f9 - nm.M(36.0f));
        t91Var.setTranslationY((a.getCurrentActionBarHeight() - t91Var.getMeasuredHeight()) / 2.0f);
        c7Var.setTranslationX(f9 - nm.M(44.0f));
        textView.setAlpha((1.0f - z53Var.g) * f6);
        textView2.setAlpha(z53Var.g * f6);
        t91Var.setAlpha(f6);
        float f10 = this.S;
        int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
        u6a u6aVar = this.M;
        if (i6 != 0) {
            float f11 = f10 + 0.07272727f;
            this.S = f11;
            if (f11 > 1.0f) {
                this.S = 1.0f;
            } else {
                invalidate();
            }
            u6aVar.invalidate();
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
        if (mg5.t5) {
            u6aVar.setTranslationY(nm.M(16.0f));
        } else {
            u6aVar.setTranslationY((nm.M(8.0f) * this.d0) + ((1.0f - this.d0) * a.getCurrentActionBarHeight()) + nm.M(8.0f));
        }
        u6aVar.setAlpha(this.R * this.c);
        u6aVar.setScaleX((this.R * 0.5f) + 0.5f);
        u6aVar.setScaleY((this.R * 0.5f) + 0.5f);
        if (mg5.u5) {
            this.b0 = true;
            super.dispatchDraw(canvas);
            this.b0 = false;
        } else {
            super.dispatchDraw(canvas);
        }
        ov ovVar = this.K;
        if (ovVar.getVisibility() == 0) {
            for (int i7 = 0; i7 < ovVar.getChildCount(); i7++) {
                qg5 qg5Var = (qg5) ovVar.getChildAt(i7);
                if (qg5Var.getVisibility() == 0 && qg5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(ovVar.getX() + qg5Var.getX(), ovVar.getY() + qg5Var.getY());
                    canvas.scale(qg5Var.getScaleX(), qg5Var.getScaleY(), qg5Var.getMeasuredWidth() / 2.0f, qg5Var.getMeasuredHeight() / 2.0f);
                    qg5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.a0;
        qx qxVar = this.J;
        if (z) {
            if ((view instanceof lh5) && ((lh5) view).B0) {
                float y = qxVar.getY() - getTop();
                float measuredHeight = (qxVar.getMeasuredHeight() + y) - qxVar.getTranslationY();
                canvas.save();
                canvas.clipRect(0.0f, y, getMeasuredWidth(), measuredHeight);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
        } else {
            UndoView[] undoViewArr = this.O0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof lh5) {
                    lh5 lh5Var = (lh5) view;
                    if (lh5Var != this.H && lh5Var != this.I && !this.b0 && !lh5Var.B0) {
                        if (lh5Var.c != null) {
                            float y2 = qxVar.getY() - getTop();
                            float measuredHeight2 = (qxVar.getMeasuredHeight() + y2) - qxVar.getTranslationY();
                            float f = this.c;
                            if (lh5Var.d == null) {
                                f = 0.0f;
                            }
                            canvas.save();
                            float f2 = 1.0f - f;
                            canvas.clipRect(0.0f, y2 * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight2 * f2));
                            boolean drawChild2 = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild2;
                        } else if (mg5.u5) {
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

    public final void e(lh5 lh5Var) {
        this.L.remove(lh5Var);
        long G1 = xa7.G1(lh5Var.x.a.peer);
        LongSparseIntArray longSparseIntArray = this.x;
        longSparseIntArray.put(G1, longSparseIntArray.get(G1, 0) - 1);
    }

    public final void f() {
        fi5 fi5Var;
        if (this.D0) {
            this.D0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.F0 = ofFloat;
            fi5Var = this;
            ofFloat.addUpdateListener(new dy4(fi5Var, this.C0, this.v0, this.w0, (byte) 1));
            fi5Var.F0.addListener(new ei5(fi5Var, (byte) 2));
            fi5Var.F0.setDuration(350L);
            fi5Var.F0.setInterpolator(h63.f);
            fi5Var.F0.start();
            fi5Var.h = System.currentTimeMillis();
        } else {
            fi5Var = this;
        }
        fi5Var.E0 = false;
        fi5Var.x0 = false;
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

    public final void h(defpackage.oe2 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi5.h(oe2):void");
    }

    public final void i(d1c d1cVar, float f) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.L;
            if (i < arrayList.size()) {
                if (xa7.G1(((lh5) arrayList.get(i)).x.a.peer) == xa7.G1(d1cVar.peer)) {
                    ((lh5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = mg5.u5;
        View view = this.q0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = nm.M(328.0f);
        } else if (mg5.t5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = nm.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        if (mg5.t5 && !mg5.u5) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        this.r0.setVisibility(i3);
        t91 t91Var = this.j0;
        t91Var.getLayoutParams().height = nm.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.h0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.i0;
        textView2.measure(makeMeasureSpec2, i2);
        ViewGroup.LayoutParams layoutParams = t91Var.getLayoutParams();
        int M = nm.M(46.0f);
        if (!this.f) {
            measuredWidth = textView.getMeasuredWidth();
        } else {
            measuredWidth = textView2.getMeasuredWidth();
        }
        layoutParams.width = M + measuredWidth;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.M.getLayoutParams();
        if (mg5.t5) {
            i4 = nm.M(45.0f);
        } else {
            i4 = 0;
        }
        marginLayoutParams.rightMargin = i4;
        for (int i6 = 0; i6 < 2; i6++) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.O0[i6].getLayoutParams();
            if (this.Q0) {
                marginLayoutParams2.rightMargin = nm.M(344.0f);
            } else {
                if (mg5.t5) {
                    i5 = nm.M(180.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fi5.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setGroupCall(ne2 ne2Var) {
        this.m0 = ne2Var;
    }

    public void setIsTablet(boolean z) {
        int i;
        int i2;
        int i3;
        if (this.Q0 != z) {
            this.Q0 = z;
            u51 u51Var = this.o0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) u51Var.getLayoutParams();
            if (z) {
                i = 85;
            } else {
                i = 51;
            }
            layoutParams.gravity = i;
            if (z) {
                i2 = nm.M(328.0f);
            } else {
                i2 = 0;
            }
            layoutParams.rightMargin = i2;
            if (z) {
                i3 = -nm.M(8.0f);
            } else {
                i3 = 0;
            }
            layoutParams.bottomMargin = i3;
            if (this.Q0) {
                u51Var.setImageDrawable(getContext().getDrawable(2131232099));
                return;
            }
            ff0 ff0Var = new ff0(false);
            ff0Var.a(-1);
            u51Var.setImageDrawable(ff0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.d0 != f) {
            this.d0 = f;
            invalidate();
            lh5 lh5Var = this.H;
            if (lh5Var != null) {
                lh5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        ie0 ie0Var;
        boolean z2;
        boolean z3;
        int i;
        long j;
        tub O0;
        qzc qzcVar;
        int i2 = 0;
        if (this.b && !this.Q0 && this.e != null && this.r == null && this.m0 != null) {
            int i3 = this.n0.a;
            long j2 = 500;
            if (System.currentTimeMillis() - this.S0 < 500) {
                if (this.T0 == null) {
                    r45 r45Var = new r45(this, (byte) 18);
                    this.T0 = r45Var;
                    nm.i3(r45Var, (System.currentTimeMillis() - this.S0) + 50);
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
                ie0Var = this.N;
                if (i4 >= m) {
                    break;
                }
                d1c d1cVar = (d1c) this.m0.P.f(this.m0.P.j(i4));
                if (!d1cVar.self && !d1cVar.muted_by_you) {
                    j = j2;
                    if (xa7.G1(this.e.a.peer) == xa7.G1(d1cVar.peer)) {
                        i = i4;
                    } else {
                        long G1 = xa7.G1(d1cVar.peer);
                        i = i4;
                        if (SystemClock.uptimeMillis() - d1cVar.lastSpeakTime >= j) {
                            continue;
                        } else {
                            if (spannableStringBuilder == null) {
                                spannableStringBuilder = new SpannableStringBuilder();
                            }
                            if (i5 == 0) {
                                this.Q = xa7.G1(d1cVar.peer);
                            }
                            if (i5 < 3) {
                                if (G1 > 0) {
                                    qzcVar = gj7.w1(i3).b2(Long.valueOf(G1));
                                    O0 = null;
                                } else {
                                    O0 = gj7.w1(i3).O0(Long.valueOf(G1));
                                    qzcVar = null;
                                }
                                if (qzcVar != null || O0 != null) {
                                    ie0Var.b(i5, i3, d1cVar);
                                    if (i5 != 0) {
                                        spannableStringBuilder.append((CharSequence) ", ");
                                    }
                                    if (qzcVar != null) {
                                        spannableStringBuilder.append(n6f.k(qzcVar, true), new a3f(nm.o()), 0);
                                    } else {
                                        spannableStringBuilder.append(O0.title, new a3f(nm.o()), 0);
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
                    u6a u6aVar = this.M;
                    this.T = u6aVar.getLeft();
                    this.V = u6aVar.getRight();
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
            String J0 = ki6.J0(i5, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            textView.setText(spannableStringBuilder2);
            if (i5 != 0) {
                if (i5 == 1) {
                    i2 = nm.M(40.0f);
                } else if (i5 == 2) {
                    i2 = nm.M(64.0f);
                } else {
                    i2 = nm.M(88.0f);
                }
            }
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i2;
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = nm.M(16.0f);
            this.P = z2;
            invalidate();
            while (i5 < 3) {
                ie0Var.b(i5, i3, null);
                i5++;
            }
            ie0Var.a(z3);
        } else if (this.P) {
            this.P = false;
            this.R = 0.0f;
        }
    }
}
