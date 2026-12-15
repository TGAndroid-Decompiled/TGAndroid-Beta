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
public abstract class uh5 extends FrameLayout {
    public boolean A0;
    public boolean B0;
    public ValueAnimator C0;
    public long D0;
    public tg5 E;
    public boolean E0;
    public tg5 F;
    public float F0;
    public final bf5 G;
    public float G0;
    public final kd5 H;
    public boolean H0;
    public final ArrayList I;
    public boolean I0;
    public final j7a J;
    public float J0;
    public final sd0 K;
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
    public ub5 Q0;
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
    public final x63 d0;
    public af2 e;
    public final TextView e0;
    public boolean f;
    public final TextView f0;
    public final n91 g0;
    public long h;
    public boolean h0;
    public final bx3 i0;
    public ze2 j0;
    public final sf5 k0;
    public final m51 l0;
    public final e7 m0;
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
    public final qo y;
    public int y0;
    public float z0;

    public uh5(LaunchActivity launchActivity, bf5 bf5Var, kd5 kd5Var, ArrayList arrayList, ze2 ze2Var, sf5 sf5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new qo((int[]) null);
        this.P = 1.0f;
        this.W = true;
        final od5 od5Var = (od5) this;
        this.i0 = new bx3(od5Var, (byte) 15);
        this.z0 = 1.0f;
        this.L0 = new UndoView[2];
        this.G = bf5Var;
        this.H = kd5Var;
        this.I = arrayList;
        this.j0 = ze2Var;
        this.k0 = sf5Var;
        m51 m51Var = new m51(launchActivity, (byte) 2);
        this.l0 = m51Var;
        pe0 pe0Var = new pe0(false);
        pe0Var.a(-1);
        m51Var.setImageDrawable(pe0Var);
        m51Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        m51Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        m51Var.setBackground(vxb.c0(hp2.o(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.n0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, hp2.o(-16777216, 114)});
        this.b0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, x2f.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.o0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, hp2.o(-16777216, 114)});
        this.c0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, x2f.e(160, -1, 5));
        addView(m51Var, x2f.e(56, -1, 51));
        m51Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                od5 od5Var2 = od5Var;
                switch (b) {
                    case 0:
                        od5Var2.R0.onBackPressed();
                        return;
                    default:
                        if (od5Var2.b) {
                            boolean z = !od5Var2.f;
                            od5Var2.f = z;
                            od5Var2.d0.a(z, true);
                            od5Var2.requestLayout();
                            return;
                        }
                        return;
                }
            }
        });
        e7 e7Var = new e7((byte) 2, launchActivity, od5Var);
        this.m0 = e7Var;
        int M = bm.M(20.0f);
        int o = hp2.o(-1, 100);
        tv9 g0 = vxb.g0(M, M, M, M, 0, o, o);
        n91 n91Var = new n91(od5Var, launchActivity, g0, (byte) 8);
        this.g0 = n91Var;
        n91Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                od5 od5Var2 = od5Var;
                switch (b) {
                    case 0:
                        od5Var2.R0.onBackPressed();
                        return;
                    default:
                        if (od5Var2.b) {
                            boolean z = !od5Var2.f;
                            od5Var2.f = z;
                            od5Var2.d0.a(z, true);
                            od5Var2.requestLayout();
                            return;
                        }
                        return;
                }
            }
        });
        g0.setCallback(n91Var);
        addView(n91Var);
        x63 x63Var = new x63(launchActivity, 2131232305, -1);
        this.d0 = x63Var;
        x63Var.i = -bm.M(1.0f);
        x63Var.j = bm.M(2.0f);
        x63Var.k = bm.M(1.0f);
        x63Var.invalidateSelf();
        e7Var.setImageDrawable(x63Var);
        e7Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        addView(e7Var, x2f.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.e0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.o());
        textView.setText(fi6.M0(2131752574, null));
        TextView textView2 = new TextView(launchActivity);
        this.f0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(bm.o());
        textView2.setText(fi6.M0(2131752573, null));
        addView(textView, x2f.e(-2, -2, 51));
        addView(textView2, x2f.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(2131231280);
        imageView.setContentDescription(fi6.M0(2131754803, null));
        int M2 = bm.M(4.0f);
        imageView.setPadding(M2, M2, M2, M2);
        imageView.setBackground(vxb.c0(hp2.o(-1, 55), 1, -1));
        imageView.setOnClickListener(new eh3(od5Var, sf5Var, (byte) 28));
        addView(imageView, x2f.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        j7a j7aVar = new j7a(od5Var, launchActivity, vxb.Y(bm.M(18.0f), hp2.o(vxb.v0(null, vxb.ch, false), 204)), (byte) 19);
        this.J = j7aVar;
        sd0 sd0Var = new sd0(launchActivity, true);
        this.K = sd0Var;
        sd0Var.setStyle(10);
        j7aVar.setClipChildren(false);
        j7aVar.setClipToPadding(false);
        j7aVar.addView(sd0Var, x2f.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.L = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        j7aVar.addView(textView3, x2f.e(-2, -2, 16));
        addView(j7aVar, x2f.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.L0[i] = new st1(od5Var, launchActivity);
            this.L0[i].setHideAnimationType(2);
            this.L0[i].setAdditionalTranslationY(bm.M(10.0f));
            addView(this.L0[i], x2f.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.g0.setVisibility(8);
        setIsTablet(sf5.r5);
    }

    public void setUiVisible(boolean z) {
        if (this.W != z) {
            this.W = z;
            sf5 sf5Var = ((od5) this).R0;
            od5 od5Var = sf5Var.P3;
            if (od5Var != null) {
                sf5Var.k5.a(!od5Var.W, true);
            }
            bx3 bx3Var = this.i0;
            if (z && this.b) {
                if (!this.h0) {
                    this.h0 = true;
                    bm.g3(bx3Var, 3000L);
                }
            } else {
                this.h0 = false;
                bm.r(bx3Var);
            }
            tg5 tg5Var = this.E;
            if (tg5Var != null) {
                tg5Var.requestLayout();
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
            ofFloat.addUpdateListener(new rh5(this, (byte) 0));
            this.K0.addListener(new th5(this, (byte) 1));
            ValueAnimator valueAnimator = this.K0;
            f73 f73Var = f73.f;
            valueAnimator.setInterpolator(f73Var);
            ValueAnimator valueAnimator2 = this.K0;
            if (z) {
                j = 350;
            } else {
                j = 200;
            }
            valueAnimator2.setDuration(j);
            this.K0.setInterpolator(f73Var);
            tg5 tg5Var = this.E;
            if (tg5Var != null) {
                pg5 pg5Var = tg5Var.a;
                ValueAnimator valueAnimator3 = this.K0;
                if (pg5Var.F) {
                    pg5Var.H.add(valueAnimator3);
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
        tg5 tg5Var = this.E;
        if (tg5Var != null) {
            if (tg5Var.o0 || tg5Var.p0 != 0.0f) {
                tg5Var.o0 = false;
                tg5Var.p0 = 0.0f;
                tg5Var.a.invalidate();
                tg5Var.invalidate();
            }
            this.E.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        int i;
        tg5 tg5Var;
        int i2;
        tg5 tg5Var2;
        tg5 tg5Var3;
        float f;
        float alpha;
        float f2;
        int M;
        int M2;
        UndoView[] undoViewArr;
        if (sf5.r5) {
            this.T = true;
            super.dispatchDraw(canvas);
            this.T = false;
        }
        this.U = true;
        super.dispatchDraw(canvas);
        this.U = false;
        if (this.F != null || this.E != null) {
            bf5 bf5Var = this.G;
            float y = bf5Var.getY() - getTop();
            float measuredHeight = (bf5Var.getMeasuredHeight() + y) - bf5Var.getTranslationY();
            float f3 = this.c;
            canvas.save();
            boolean z3 = sf5.r5;
            if (!z3 && (tg5Var = this.E) != null && !tg5Var.P && tg5Var.c != null) {
                float f4 = 1.0f - f3;
                canvas.clipRect(0.0f, y * f4, getMeasuredWidth(), (getMeasuredHeight() * f3) + (measuredHeight * f4));
            } else if (z3) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            tg5 tg5Var4 = this.F;
            if (tg5Var4 != null && tg5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.F.getX(), this.F.getY());
                this.F.draw(canvas);
                canvas.restore();
            }
            tg5 tg5Var5 = this.E;
            if (tg5Var5 != null && tg5Var5.getParent() != null) {
                if (this.E.getAlpha() != 1.0f) {
                    RectF rectF = bm.P;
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
                    if (!sf5.q5 && !sf5.r5) {
                        i = bm.M(90.0f);
                    } else {
                        i = 0;
                    }
                    canvas.clipRect(0, 0, measuredWidth, measuredHeight2 - i);
                }
                canvas.translate(this.E.getX(), this.E.getY());
                tg5 tg5Var6 = this.E;
                float f5 = this.J0;
                if (tg5Var6.o0 != z || tg5Var6.p0 != f5) {
                    tg5Var6.o0 = z;
                    tg5Var6.p0 = f5;
                    tg5Var6.a.invalidate();
                    tg5Var6.invalidate();
                }
                tg5 tg5Var7 = this.E;
                if (!this.A0 && this.C0 == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                tg5Var7.i(this.z0, this.v0, this.w0, this.s0, this.t0, z2);
                this.E.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        for (int i3 = 0; i3 < 2; i3++) {
            UndoView[] undoViewArr2 = this.L0;
            if (undoViewArr2[i3].getVisibility() == 0) {
                canvas.save();
                if (sf5.q5) {
                    f2 = 0.0f;
                } else {
                    f2 = (1.0f - this.a0) * (-bm.M(90.0f));
                }
                float measuredWidth2 = getMeasuredWidth();
                int measuredHeight3 = getMeasuredHeight();
                if (sf5.q5) {
                    M = 0;
                } else {
                    M = bm.M(90.0f);
                }
                canvas.clipRect(0.0f, 0.0f, measuredWidth2, ((measuredHeight3 - M) + f2) - bm.M(18.0f));
                if (this.N0) {
                    canvas.translate(undoViewArr2[i3].getX() - bm.M(8.0f), undoViewArr2[i3].getY() - bm.M(8.0f));
                } else {
                    float x = undoViewArr2[i3].getX() - bm.M(8.0f);
                    float y2 = undoViewArr2[i3].getY();
                    if (sf5.q5) {
                        M2 = 0;
                    } else {
                        M2 = bm.M(90.0f);
                    }
                    canvas.translate(x, ((y2 - M2) + f2) - bm.M(26.0f));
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
        if (valueAnimator != null && (tg5Var2 = this.F) != null && (tg5Var3 = this.E) != null) {
            boolean z4 = tg5Var2.W;
            boolean z5 = tg5Var3.W;
            if (z4 != z5) {
                if (!z5) {
                    alpha = 1.0f - tg5Var3.getAlpha();
                } else {
                    alpha = tg5Var3.getAlpha();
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
            tg5 tg5Var8 = this.E;
            float f7 = 255.0f * f6;
            if (tg5Var8 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - tg5Var8.a0) * f7));
                gradientDrawable2.setAlpha((int) ((1.0f - this.E.a0) * f7));
            } else {
                int i5 = (int) f7;
                gradientDrawable.setAlpha(i5);
                gradientDrawable2.setAlpha(i5);
            }
        }
        this.l0.setAlpha(f6);
        ze2 ze2Var = this.j0;
        e7 e7Var = this.m0;
        ImageView imageView = this.w;
        if (ze2Var != null && ze2Var.b.rtmp_stream) {
            e7Var.setAlpha(0.0f);
            e7Var.setVisibility(4);
            imageView.setAlpha(f6);
            imageView.setVisibility(0);
            if (sf5.q5) {
                imageView.setTranslationX((1.0f - this.a0) * (-bm.M(72.0f)));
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
        TextView textView = this.e0;
        int measuredWidth4 = getMeasuredWidth();
        TextView textView2 = this.f0;
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - bm.M(1.0f);
        x63 x63Var = this.d0;
        float f8 = x63Var.g;
        float z6 = go4.z(1.0f, f8, measuredWidth3 - textView.getMeasuredWidth(), (measuredWidth4 - textView2.getMeasuredWidth()) * f8) - bm.M(21.0f);
        if (sf5.r5) {
            i2 = bm.M(328.0f);
        } else if (sf5.q5) {
            i2 = bm.M(180.0f);
        } else {
            i2 = 0;
        }
        float f9 = z6 - i2;
        textView.setTranslationX(f9);
        textView2.setTranslationX(f9);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        n91 n91Var = this.g0;
        n91Var.setTranslationX(f9 - bm.M(36.0f));
        n91Var.setTranslationY((a.getCurrentActionBarHeight() - n91Var.getMeasuredHeight()) / 2.0f);
        e7Var.setTranslationX(f9 - bm.M(44.0f));
        textView.setAlpha((1.0f - x63Var.g) * f6);
        textView2.setAlpha(x63Var.g * f6);
        n91Var.setAlpha(f6);
        float f10 = this.P;
        int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
        j7a j7aVar = this.J;
        if (i6 != 0) {
            float f11 = f10 + 0.07272727f;
            this.P = f11;
            if (f11 > 1.0f) {
                this.P = 1.0f;
            } else {
                invalidate();
            }
            j7aVar.invalidate();
        }
        boolean z7 = this.M;
        float f12 = this.O;
        if (z7) {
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
        if (sf5.q5) {
            j7aVar.setTranslationY(bm.M(16.0f));
        } else {
            j7aVar.setTranslationY((bm.M(8.0f) * this.a0) + ((1.0f - this.a0) * a.getCurrentActionBarHeight()) + bm.M(8.0f));
        }
        j7aVar.setAlpha(this.O * this.c);
        j7aVar.setScaleX((this.O * 0.5f) + 0.5f);
        j7aVar.setScaleY((this.O * 0.5f) + 0.5f);
        if (sf5.r5) {
            this.V = true;
            super.dispatchDraw(canvas);
            this.V = false;
        } else {
            super.dispatchDraw(canvas);
        }
        kd5 kd5Var = this.H;
        if (kd5Var.getVisibility() == 0) {
            for (int i7 = 0; i7 < kd5Var.getChildCount(); i7++) {
                xf5 xf5Var = (xf5) kd5Var.getChildAt(i7);
                if (xf5Var.getVisibility() == 0 && xf5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(kd5Var.getX() + xf5Var.getX(), kd5Var.getY() + xf5Var.getY());
                    canvas.scale(xf5Var.getScaleX(), xf5Var.getScaleY(), xf5Var.getMeasuredWidth() / 2.0f, xf5Var.getMeasuredHeight() / 2.0f);
                    xf5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.U;
        bf5 bf5Var = this.G;
        if (z) {
            if ((view instanceof tg5) && ((tg5) view).y0) {
                float y = bf5Var.getY() - getTop();
                float measuredHeight = (bf5Var.getMeasuredHeight() + y) - bf5Var.getTranslationY();
                canvas.save();
                canvas.clipRect(0.0f, y, getMeasuredWidth(), measuredHeight);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
        } else {
            UndoView[] undoViewArr = this.L0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof tg5) {
                    tg5 tg5Var = (tg5) view;
                    if (tg5Var != this.E && tg5Var != this.F && !this.V && !tg5Var.y0) {
                        if (tg5Var.c != null) {
                            float y2 = bf5Var.getY() - getTop();
                            float measuredHeight2 = (bf5Var.getMeasuredHeight() + y2) - bf5Var.getTranslationY();
                            float f = this.c;
                            if (tg5Var.d == null) {
                                f = 0.0f;
                            }
                            canvas.save();
                            float f2 = 1.0f - f;
                            canvas.clipRect(0.0f, y2 * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight2 * f2));
                            boolean drawChild2 = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild2;
                        } else if (sf5.r5) {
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

    public final void e(tg5 tg5Var) {
        this.I.remove(tg5Var);
        long C1 = xa7.C1(tg5Var.x.a.peer);
        LongSparseIntArray longSparseIntArray = this.x;
        longSparseIntArray.put(C1, longSparseIntArray.get(C1, 0) - 1);
    }

    public final void f() {
        uh5 uh5Var;
        if (this.A0) {
            this.A0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.C0 = ofFloat;
            uh5Var = this;
            ofFloat.addUpdateListener(new xw4(uh5Var, this.z0, this.s0, this.t0, (byte) 1));
            uh5Var.C0.addListener(new th5(uh5Var, (byte) 2));
            uh5Var.C0.setDuration(350L);
            uh5Var.C0.setInterpolator(f73.f);
            uh5Var.C0.start();
            uh5Var.h = System.currentTimeMillis();
        } else {
            uh5Var = this;
        }
        uh5Var.B0 = false;
        uh5Var.u0 = false;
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

    public final void h(defpackage.af2 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh5.h(af2):void");
    }

    public final void i(TLRPC.GroupCallParticipant groupCallParticipant, float f) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.I;
            if (i < arrayList.size()) {
                if (xa7.C1(((tg5) arrayList.get(i)).x.a.peer) == xa7.C1(groupCallParticipant.peer)) {
                    ((tg5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = sf5.r5;
        View view = this.n0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = bm.M(328.0f);
        } else if (sf5.q5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = bm.M(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        if (sf5.q5 && !sf5.r5) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        this.o0.setVisibility(i3);
        n91 n91Var = this.g0;
        n91Var.getLayoutParams().height = bm.M(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.e0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.f0;
        textView2.measure(makeMeasureSpec2, i2);
        ViewGroup.LayoutParams layoutParams = n91Var.getLayoutParams();
        int M = bm.M(46.0f);
        if (!this.f) {
            measuredWidth = textView.getMeasuredWidth();
        } else {
            measuredWidth = textView2.getMeasuredWidth();
        }
        layoutParams.width = M + measuredWidth;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.J.getLayoutParams();
        if (sf5.q5) {
            i4 = bm.M(45.0f);
        } else {
            i4 = 0;
        }
        marginLayoutParams.rightMargin = i4;
        for (int i6 = 0; i6 < 2; i6++) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.L0[i6].getLayoutParams();
            if (this.N0) {
                marginLayoutParams2.rightMargin = bm.M(344.0f);
            } else {
                if (sf5.q5) {
                    i5 = bm.M(180.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh5.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setGroupCall(ze2 ze2Var) {
        this.j0 = ze2Var;
    }

    public void setIsTablet(boolean z) {
        int i;
        int i2;
        int i3;
        if (this.N0 != z) {
            this.N0 = z;
            m51 m51Var = this.l0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) m51Var.getLayoutParams();
            if (z) {
                i = 85;
            } else {
                i = 51;
            }
            layoutParams.gravity = i;
            if (z) {
                i2 = bm.M(328.0f);
            } else {
                i2 = 0;
            }
            layoutParams.rightMargin = i2;
            if (z) {
                i3 = -bm.M(8.0f);
            } else {
                i3 = 0;
            }
            layoutParams.bottomMargin = i3;
            if (this.N0) {
                m51Var.setImageDrawable(getContext().getDrawable(2131232094));
                return;
            }
            pe0 pe0Var = new pe0(false);
            pe0Var.a(-1);
            m51Var.setImageDrawable(pe0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.a0 != f) {
            this.a0 = f;
            invalidate();
            tg5 tg5Var = this.E;
            if (tg5Var != null) {
                tg5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        sd0 sd0Var;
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
                    ub5 ub5Var = new ub5(this, (byte) 9);
                    this.Q0 = ub5Var;
                    bm.g3(ub5Var, (System.currentTimeMillis() - this.P0) + 50);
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
                sd0Var = this.K;
                if (i4 >= m) {
                    break;
                }
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.j0.P.f(this.j0.P.j(i4));
                if (!groupCallParticipant.self && !groupCallParticipant.muted_by_you) {
                    j = j2;
                    if (xa7.C1(this.e.a.peer) == xa7.C1(groupCallParticipant.peer)) {
                        i = i4;
                    } else {
                        long C1 = xa7.C1(groupCallParticipant.peer);
                        i = i4;
                        if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime >= j) {
                            continue;
                        } else {
                            if (spannableStringBuilder == null) {
                                spannableStringBuilder = new SpannableStringBuilder();
                            }
                            if (i5 == 0) {
                                this.N = xa7.C1(groupCallParticipant.peer);
                            }
                            if (i5 < 3) {
                                if (C1 > 0) {
                                    user = ij7.s1(i3).X1(Long.valueOf(C1));
                                    M0 = null;
                                } else {
                                    M0 = ij7.s1(i3).M0(Long.valueOf(C1));
                                    user = null;
                                }
                                if (user != null || M0 != null) {
                                    sd0Var.b(i5, i3, groupCallParticipant);
                                    if (i5 != 0) {
                                        spannableStringBuilder.append((CharSequence) ", ");
                                    }
                                    if (user != null) {
                                        spannableStringBuilder.append(klc.k(user, true), new whc(bm.o()), 0);
                                    } else {
                                        spannableStringBuilder.append(M0.title, new whc(bm.o()), 0);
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
                    j7a j7aVar = this.J;
                    this.Q = j7aVar.getLeft();
                    this.S = j7aVar.getRight();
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
            String J0 = fi6.J0(i5, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            textView.setText(spannableStringBuilder2);
            if (i5 != 0) {
                if (i5 == 1) {
                    i2 = bm.M(40.0f);
                } else if (i5 == 2) {
                    i2 = bm.M(64.0f);
                } else {
                    i2 = bm.M(88.0f);
                }
            }
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i2;
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = bm.M(16.0f);
            this.M = z2;
            invalidate();
            while (i5 < 3) {
                sd0Var.b(i5, i3, null);
                i5++;
            }
            sd0Var.a(z3);
        } else if (this.M) {
            this.M = false;
            this.O = 0.0f;
        }
    }
}
