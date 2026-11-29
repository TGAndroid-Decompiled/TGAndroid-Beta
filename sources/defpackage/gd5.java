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
public abstract class gd5 extends FrameLayout {
    public boolean A0;
    public boolean B0;
    public ValueAnimator C0;
    public long D0;
    public ec5 E;
    public boolean E0;
    public ec5 F;
    public float F0;
    public final la5 G;
    public float G0;
    public final u85 H;
    public boolean H0;
    public final ArrayList I;
    public boolean I0;
    public final su J;
    public float J0;
    public final jd0 K;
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
    public na5 Q0;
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
    public final j53 d0;
    public ce2 e;
    public final TextView e0;
    public boolean f;
    public final TextView f0;
    public final b91 g0;
    public long h;
    public boolean h0;
    public final e14 i0;
    public be2 j0;
    public final db5 k0;
    public final d51 l0;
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
    public final qo y;
    public int y0;
    public float z0;

    public gd5(LaunchActivity launchActivity, la5 la5Var, u85 u85Var, ArrayList arrayList, be2 be2Var, db5 db5Var) {
        super(launchActivity);
        this.x = new LongSparseIntArray();
        this.y = new qo((int[]) null);
        this.P = 1.0f;
        this.W = true;
        final y85 y85Var = (y85) this;
        this.i0 = new e14(y85Var, (byte) 13);
        this.z0 = 1.0f;
        this.L0 = new UndoView[2];
        this.G = la5Var;
        this.H = u85Var;
        this.I = arrayList;
        this.j0 = be2Var;
        this.k0 = db5Var;
        d51 d51Var = new d51(launchActivity, (byte) 2);
        this.l0 = d51Var;
        ge0 ge0Var = new ge0(false);
        ge0Var.a(-1);
        d51Var.setImageDrawable(ge0Var);
        d51Var.setScaleType(ImageView.ScaleType.FIT_CENTER);
        d51Var.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        d51Var.setBackground(brb.f0(co2.p(-1, 55), 1, -1));
        View view = new View(launchActivity);
        this.n0 = view;
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{0, co2.p(-16777216, 114)});
        this.b0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, dve.c(120.0f, -1));
        View view2 = new View(launchActivity);
        this.o0 = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0, co2.p(-16777216, 114)});
        this.c0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        view2.setVisibility(8);
        addView(view2, dve.e(160, -1, 5));
        addView(d51Var, dve.e(56, -1, 51));
        d51Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                y85 y85Var2 = y85Var;
                switch (b) {
                    case 0:
                        y85Var2.R0.onBackPressed();
                        return;
                    default:
                        if (y85Var2.b) {
                            boolean z = !y85Var2.f;
                            y85Var2.f = z;
                            y85Var2.d0.a(z, true);
                            y85Var2.requestLayout();
                            return;
                        }
                        return;
                }
            }
        });
        c7 c7Var = new c7((byte) 2, launchActivity, y85Var);
        this.m0 = c7Var;
        int L = hm.L(20.0f);
        int p = co2.p(-1, 100);
        hg0 i0 = brb.i0(L, L, L, L, 0, p, p);
        b91 b91Var = new b91(y85Var, launchActivity, i0, (byte) 9);
        this.g0 = b91Var;
        b91Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                y85 y85Var2 = y85Var;
                switch (b) {
                    case 0:
                        y85Var2.R0.onBackPressed();
                        return;
                    default:
                        if (y85Var2.b) {
                            boolean z = !y85Var2.f;
                            y85Var2.f = z;
                            y85Var2.d0.a(z, true);
                            y85Var2.requestLayout();
                            return;
                        }
                        return;
                }
            }
        });
        i0.setCallback(b91Var);
        addView(b91Var);
        j53 j53Var = new j53(launchActivity, 2131232301, -1);
        this.d0 = j53Var;
        j53Var.i = -hm.L(1.0f);
        j53Var.j = hm.L(2.0f);
        j53Var.k = hm.L(1.0f);
        j53Var.invalidateSelf();
        c7Var.setImageDrawable(j53Var);
        c7Var.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
        addView(c7Var, dve.e(56, -1, 51));
        TextView textView = new TextView(launchActivity);
        this.e0 = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(hm.o());
        textView.setText(nd6.M0(2131752548, null));
        TextView textView2 = new TextView(launchActivity);
        this.f0 = textView2;
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 15.0f);
        textView2.setTypeface(hm.o());
        textView2.setText(nd6.M0(2131752547, null));
        addView(textView, dve.e(-2, -2, 51));
        addView(textView2, dve.e(-2, -2, 51));
        ImageView imageView = new ImageView(launchActivity);
        this.w = imageView;
        imageView.setVisibility(4);
        imageView.setAlpha(0.0f);
        imageView.setImageResource(2131231278);
        imageView.setContentDescription(nd6.M0(2131754803, null));
        int L2 = hm.L(4.0f);
        imageView.setPadding(L2, L2, L2, L2);
        imageView.setBackground(brb.f0(co2.p(-1, 55), 1, -1));
        imageView.setOnClickListener(new sf3(y85Var, db5Var, (byte) 25));
        addView(imageView, dve.d(32, 32.0f, 53, 12.0f, 12.0f, 12.0f, 12.0f));
        su suVar = new su(y85Var, launchActivity, brb.b0(hm.L(18.0f), co2.p(brb.w0(null, brb.kh, false), 204)), (byte) 18);
        this.J = suVar;
        jd0 jd0Var = new jd0(launchActivity, true);
        this.K = jd0Var;
        jd0Var.setStyle(10);
        suVar.setClipChildren(false);
        suVar.setClipToPadding(false);
        suVar.addView(jd0Var, dve.d(100, 32.0f, 16, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(launchActivity);
        this.L = textView3;
        textView3.setTextSize(1, 14.0f);
        textView3.setTextColor(-1);
        textView3.setLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        suVar.addView(textView3, dve.e(-2, -2, 16));
        addView(suVar, dve.d(-2, 36.0f, 1, 0.0f, 0.0f, 0.0f, 0.0f));
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        for (int i = 0; i < 2; i++) {
            this.L0[i] = new lt1(y85Var, launchActivity);
            this.L0[i].setHideAnimationType(2);
            this.L0[i].setAdditionalTranslationY(hm.L(10.0f));
            addView(this.L0[i], dve.d(-1, -2.0f, 80, 16.0f, 0.0f, 0.0f, 8.0f));
        }
        this.g0.setVisibility(8);
        setIsTablet(db5.v5);
    }

    public void setUiVisible(boolean z) {
        if (this.W != z) {
            this.W = z;
            db5 db5Var = ((y85) this).R0;
            y85 y85Var = db5Var.T3;
            if (y85Var != null) {
                db5Var.o5.a(!y85Var.W, true);
            }
            e14 e14Var = this.i0;
            if (z && this.b) {
                if (!this.h0) {
                    this.h0 = true;
                    hm.d3(e14Var, 3000L);
                }
            } else {
                this.h0 = false;
                hm.r(e14Var);
            }
            ec5 ec5Var = this.E;
            if (ec5Var != null) {
                ec5Var.requestLayout();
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
            ofFloat.addUpdateListener(new dd5(this, (byte) 0));
            this.K0.addListener(new fd5(this, (byte) 1));
            ValueAnimator valueAnimator = this.K0;
            r53 r53Var = r53.f;
            valueAnimator.setInterpolator(r53Var);
            ValueAnimator valueAnimator2 = this.K0;
            if (z) {
                j = 350;
            } else {
                j = 200;
            }
            valueAnimator2.setDuration(j);
            this.K0.setInterpolator(r53Var);
            ec5 ec5Var = this.E;
            if (ec5Var != null) {
                ac5 ac5Var = ec5Var.a;
                ValueAnimator valueAnimator3 = this.K0;
                if (ac5Var.F) {
                    ac5Var.H.add(valueAnimator3);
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
        ec5 ec5Var = this.E;
        if (ec5Var != null) {
            if (ec5Var.o0 || ec5Var.p0 != 0.0f) {
                ec5Var.o0 = false;
                ec5Var.p0 = 0.0f;
                ec5Var.a.invalidate();
                ec5Var.invalidate();
            }
            this.E.i(1.0f, 0.0f, 0.0f, 0.0f, 0.0f, false);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        int i;
        ec5 ec5Var;
        int i2;
        ec5 ec5Var2;
        ec5 ec5Var3;
        float f;
        float alpha;
        float f2;
        int L;
        int L2;
        UndoView[] undoViewArr;
        if (db5.v5) {
            this.T = true;
            super.dispatchDraw(canvas);
            this.T = false;
        }
        this.U = true;
        super.dispatchDraw(canvas);
        this.U = false;
        if (this.F != null || this.E != null) {
            la5 la5Var = this.G;
            float y = la5Var.getY() - getTop();
            float measuredHeight = (la5Var.getMeasuredHeight() + y) - la5Var.getTranslationY();
            float f3 = this.c;
            canvas.save();
            boolean z3 = db5.v5;
            if (!z3 && (ec5Var = this.E) != null && !ec5Var.P && ec5Var.c != null) {
                float f4 = 1.0f - f3;
                canvas.clipRect(0.0f, y * f4, getMeasuredWidth(), (getMeasuredHeight() * f3) + (measuredHeight * f4));
            } else if (z3) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            ec5 ec5Var4 = this.F;
            if (ec5Var4 != null && ec5Var4.getParent() != null) {
                canvas.save();
                canvas.translate(this.F.getX(), this.F.getY());
                this.F.draw(canvas);
                canvas.restore();
            }
            ec5 ec5Var5 = this.E;
            if (ec5Var5 != null && ec5Var5.getParent() != null) {
                if (this.E.getAlpha() != 1.0f) {
                    RectF rectF = hm.P;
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
                    if (!db5.u5 && !db5.v5) {
                        i = hm.L(90.0f);
                    } else {
                        i = 0;
                    }
                    canvas.clipRect(0, 0, measuredWidth, measuredHeight2 - i);
                }
                canvas.translate(this.E.getX(), this.E.getY());
                ec5 ec5Var6 = this.E;
                float f5 = this.J0;
                if (ec5Var6.o0 != z || ec5Var6.p0 != f5) {
                    ec5Var6.o0 = z;
                    ec5Var6.p0 = f5;
                    ec5Var6.a.invalidate();
                    ec5Var6.invalidate();
                }
                ec5 ec5Var7 = this.E;
                if (!this.A0 && this.C0 == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                ec5Var7.i(this.z0, this.v0, this.w0, this.s0, this.t0, z2);
                this.E.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
        for (int i3 = 0; i3 < 2; i3++) {
            UndoView[] undoViewArr2 = this.L0;
            if (undoViewArr2[i3].getVisibility() == 0) {
                canvas.save();
                if (db5.u5) {
                    f2 = 0.0f;
                } else {
                    f2 = (1.0f - this.a0) * (-hm.L(90.0f));
                }
                float measuredWidth2 = getMeasuredWidth();
                int measuredHeight3 = getMeasuredHeight();
                if (db5.u5) {
                    L = 0;
                } else {
                    L = hm.L(90.0f);
                }
                canvas.clipRect(0.0f, 0.0f, measuredWidth2, ((measuredHeight3 - L) + f2) - hm.L(18.0f));
                if (this.N0) {
                    canvas.translate(undoViewArr2[i3].getX() - hm.L(8.0f), undoViewArr2[i3].getY() - hm.L(8.0f));
                } else {
                    float x = undoViewArr2[i3].getX() - hm.L(8.0f);
                    float y2 = undoViewArr2[i3].getY();
                    if (db5.u5) {
                        L2 = 0;
                    } else {
                        L2 = hm.L(90.0f);
                    }
                    canvas.translate(x, ((y2 - L2) + f2) - hm.L(26.0f));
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
        if (valueAnimator != null && (ec5Var2 = this.F) != null && (ec5Var3 = this.E) != null) {
            boolean z4 = ec5Var2.W;
            boolean z5 = ec5Var3.W;
            if (z4 != z5) {
                if (!z5) {
                    alpha = 1.0f - ec5Var3.getAlpha();
                } else {
                    alpha = ec5Var3.getAlpha();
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
            ec5 ec5Var8 = this.E;
            float f7 = 255.0f * f6;
            if (ec5Var8 != null) {
                gradientDrawable.setAlpha((int) ((1.0f - ec5Var8.a0) * f7));
                gradientDrawable2.setAlpha((int) ((1.0f - this.E.a0) * f7));
            } else {
                int i5 = (int) f7;
                gradientDrawable.setAlpha(i5);
                gradientDrawable2.setAlpha(i5);
            }
        }
        this.l0.setAlpha(f6);
        be2 be2Var = this.j0;
        c7 c7Var = this.m0;
        ImageView imageView = this.w;
        if (be2Var != null && be2Var.b.rtmp_stream) {
            c7Var.setAlpha(0.0f);
            c7Var.setVisibility(4);
            imageView.setAlpha(f6);
            imageView.setVisibility(0);
            if (db5.u5) {
                imageView.setTranslationX((1.0f - this.a0) * (-hm.L(72.0f)));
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
        float currentActionBarHeight = ((a.getCurrentActionBarHeight() - textView.getMeasuredHeight()) / 2.0f) - hm.L(1.0f);
        j53 j53Var = this.d0;
        float f8 = j53Var.g;
        float A = te4.A(1.0f, f8, measuredWidth3 - textView.getMeasuredWidth(), (measuredWidth4 - textView2.getMeasuredWidth()) * f8) - hm.L(21.0f);
        if (db5.v5) {
            i2 = hm.L(328.0f);
        } else if (db5.u5) {
            i2 = hm.L(180.0f);
        } else {
            i2 = 0;
        }
        float f9 = A - i2;
        textView.setTranslationX(f9);
        textView2.setTranslationX(f9);
        textView.setTranslationY(currentActionBarHeight);
        textView2.setTranslationY(currentActionBarHeight);
        b91 b91Var = this.g0;
        b91Var.setTranslationX(f9 - hm.L(36.0f));
        b91Var.setTranslationY((a.getCurrentActionBarHeight() - b91Var.getMeasuredHeight()) / 2.0f);
        c7Var.setTranslationX(f9 - hm.L(44.0f));
        textView.setAlpha((1.0f - j53Var.g) * f6);
        textView2.setAlpha(j53Var.g * f6);
        b91Var.setAlpha(f6);
        float f10 = this.P;
        int i6 = (f10 > 1.0f ? 1 : (f10 == 1.0f ? 0 : -1));
        su suVar = this.J;
        if (i6 != 0) {
            float f11 = f10 + 0.07272727f;
            this.P = f11;
            if (f11 > 1.0f) {
                this.P = 1.0f;
            } else {
                invalidate();
            }
            suVar.invalidate();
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
        if (db5.u5) {
            suVar.setTranslationY(hm.L(16.0f));
        } else {
            suVar.setTranslationY((hm.L(8.0f) * this.a0) + ((1.0f - this.a0) * a.getCurrentActionBarHeight()) + hm.L(8.0f));
        }
        suVar.setAlpha(this.O * this.c);
        suVar.setScaleX((this.O * 0.5f) + 0.5f);
        suVar.setScaleY((this.O * 0.5f) + 0.5f);
        if (db5.v5) {
            this.V = true;
            super.dispatchDraw(canvas);
            this.V = false;
        } else {
            super.dispatchDraw(canvas);
        }
        u85 u85Var = this.H;
        if (u85Var.getVisibility() == 0) {
            for (int i7 = 0; i7 < u85Var.getChildCount(); i7++) {
                ib5 ib5Var = (ib5) u85Var.getChildAt(i7);
                if (ib5Var.getVisibility() == 0 && ib5Var.getAlpha() != 0.0f) {
                    canvas.save();
                    canvas.translate(u85Var.getX() + ib5Var.getX(), u85Var.getY() + ib5Var.getY());
                    canvas.scale(ib5Var.getScaleX(), ib5Var.getScaleY(), ib5Var.getMeasuredWidth() / 2.0f, ib5Var.getMeasuredHeight() / 2.0f);
                    ib5Var.c(canvas);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.U;
        la5 la5Var = this.G;
        if (z) {
            if ((view instanceof ec5) && ((ec5) view).y0) {
                float y = la5Var.getY() - getTop();
                float measuredHeight = (la5Var.getMeasuredHeight() + y) - la5Var.getTranslationY();
                canvas.save();
                canvas.clipRect(0.0f, y, getMeasuredWidth(), measuredHeight);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restore();
                return drawChild;
            }
        } else {
            UndoView[] undoViewArr = this.L0;
            if (view != undoViewArr[0] && view != undoViewArr[1]) {
                if (view instanceof ec5) {
                    ec5 ec5Var = (ec5) view;
                    if (ec5Var != this.E && ec5Var != this.F && !this.V && !ec5Var.y0) {
                        if (ec5Var.c != null) {
                            float y2 = la5Var.getY() - getTop();
                            float measuredHeight2 = (la5Var.getMeasuredHeight() + y2) - la5Var.getTranslationY();
                            float f = this.c;
                            if (ec5Var.d == null) {
                                f = 0.0f;
                            }
                            canvas.save();
                            float f2 = 1.0f - f;
                            canvas.clipRect(0.0f, y2 * f2, getMeasuredWidth(), (getMeasuredHeight() * f) + (measuredHeight2 * f2));
                            boolean drawChild2 = super.drawChild(canvas, view, j);
                            canvas.restore();
                            return drawChild2;
                        } else if (db5.v5) {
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

    public final void e(ec5 ec5Var) {
        this.I.remove(ec5Var);
        long B1 = s67.B1(ec5Var.x.a.peer);
        LongSparseIntArray longSparseIntArray = this.x;
        longSparseIntArray.put(B1, longSparseIntArray.get(B1, 0) - 1);
    }

    public final void f() {
        gd5 gd5Var;
        if (this.A0) {
            this.A0 = false;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.C0 = ofFloat;
            gd5Var = this;
            ofFloat.addUpdateListener(new du4(gd5Var, this.z0, this.s0, this.t0, (byte) 1));
            gd5Var.C0.addListener(new fd5(gd5Var, (byte) 2));
            gd5Var.C0.setDuration(350L);
            gd5Var.C0.setInterpolator(r53.f);
            gd5Var.C0.start();
            gd5Var.h = System.currentTimeMillis();
        } else {
            gd5Var = this;
        }
        gd5Var.B0 = false;
        gd5Var.u0 = false;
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

    public final void h(defpackage.ce2 r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gd5.h(ce2):void");
    }

    public final void i(TLRPC.GroupCallParticipant groupCallParticipant, float f) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.I;
            if (i < arrayList.size()) {
                if (s67.B1(((ec5) arrayList.get(i)).x.a.peer) == s67.B1(groupCallParticipant.peer)) {
                    ((ec5) arrayList.get(i)).setAmplitude(f);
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
        boolean z = db5.v5;
        View view = this.n0;
        if (z) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = hm.L(328.0f);
        } else if (db5.u5) {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = hm.L(90.0f);
        } else {
            ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin = 0;
        }
        if (db5.u5 && !db5.v5) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        this.o0.setVisibility(i3);
        b91 b91Var = this.g0;
        b91Var.getLayoutParams().height = hm.L(40.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView = this.e0;
        textView.measure(makeMeasureSpec, i2);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        TextView textView2 = this.f0;
        textView2.measure(makeMeasureSpec2, i2);
        ViewGroup.LayoutParams layoutParams = b91Var.getLayoutParams();
        int L = hm.L(46.0f);
        if (!this.f) {
            measuredWidth = textView.getMeasuredWidth();
        } else {
            measuredWidth = textView2.getMeasuredWidth();
        }
        layoutParams.width = L + measuredWidth;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.J.getLayoutParams();
        if (db5.u5) {
            i4 = hm.L(45.0f);
        } else {
            i4 = 0;
        }
        marginLayoutParams.rightMargin = i4;
        for (int i6 = 0; i6 < 2; i6++) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.L0[i6].getLayoutParams();
            if (this.N0) {
                marginLayoutParams2.rightMargin = hm.L(344.0f);
            } else {
                if (db5.u5) {
                    i5 = hm.L(180.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gd5.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setGroupCall(be2 be2Var) {
        this.j0 = be2Var;
    }

    public void setIsTablet(boolean z) {
        int i;
        int i2;
        int i3;
        if (this.N0 != z) {
            this.N0 = z;
            d51 d51Var = this.l0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) d51Var.getLayoutParams();
            if (z) {
                i = 85;
            } else {
                i = 51;
            }
            layoutParams.gravity = i;
            if (z) {
                i2 = hm.L(328.0f);
            } else {
                i2 = 0;
            }
            layoutParams.rightMargin = i2;
            if (z) {
                i3 = -hm.L(8.0f);
            } else {
                i3 = 0;
            }
            layoutParams.bottomMargin = i3;
            if (this.N0) {
                d51Var.setImageDrawable(getContext().getDrawable(2131232090));
                return;
            }
            ge0 ge0Var = new ge0(false);
            ge0Var.a(-1);
            d51Var.setImageDrawable(ge0Var);
        }
    }

    public void setProgressToHideUi(float f) {
        if (this.a0 != f) {
            this.a0 = f;
            invalidate();
            ec5 ec5Var = this.E;
            if (ec5Var != null) {
                ec5Var.invalidate();
            }
        }
    }

    public void setVisibleParticipant(boolean z) {
        jd0 jd0Var;
        boolean z2;
        boolean z3;
        int i;
        long j;
        TLRPC.Chat N0;
        TLRPC.User user;
        int i2 = 0;
        if (this.b && !this.N0 && this.e != null && this.r == null && this.j0 != null) {
            int i3 = this.k0.a;
            long j2 = 500;
            if (System.currentTimeMillis() - this.P0 < 500) {
                if (this.Q0 == null) {
                    na5 na5Var = new na5(this, (byte) 7);
                    this.Q0 = na5Var;
                    hm.d3(na5Var, (System.currentTimeMillis() - this.P0) + 50);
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
                jd0Var = this.K;
                if (i4 >= m) {
                    break;
                }
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.j0.P.f(this.j0.P.j(i4));
                if (!groupCallParticipant.self && !groupCallParticipant.muted_by_you) {
                    j = j2;
                    if (s67.B1(this.e.a.peer) == s67.B1(groupCallParticipant.peer)) {
                        i = i4;
                    } else {
                        long B1 = s67.B1(groupCallParticipant.peer);
                        i = i4;
                        if (SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime >= j) {
                            continue;
                        } else {
                            if (spannableStringBuilder == null) {
                                spannableStringBuilder = new SpannableStringBuilder();
                            }
                            if (i5 == 0) {
                                this.N = s67.B1(groupCallParticipant.peer);
                            }
                            if (i5 < 3) {
                                if (B1 > 0) {
                                    user = ye7.t1(i3).Y1(Long.valueOf(B1));
                                    N0 = null;
                                } else {
                                    N0 = ye7.t1(i3).N0(Long.valueOf(B1));
                                    user = null;
                                }
                                if (user != null || N0 != null) {
                                    jd0Var.b(i5, i3, groupCallParticipant);
                                    if (i5 != 0) {
                                        spannableStringBuilder.append((CharSequence) ", ");
                                    }
                                    if (user != null) {
                                        spannableStringBuilder.append(nec.k(user, true), new bbc(hm.o()), 0);
                                    } else {
                                        spannableStringBuilder.append(N0.title, new bbc(hm.o()), 0);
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
                    su suVar = this.J;
                    this.Q = suVar.getLeft();
                    this.S = suVar.getRight();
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
            String J0 = nd6.J0(i5, "MembersAreSpeakingToast");
            int indexOf = J0.indexOf("un1");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(J0);
            spannableStringBuilder2.replace(indexOf, indexOf + 3, (CharSequence) spannableStringBuilder);
            textView.setText(spannableStringBuilder2);
            if (i5 != 0) {
                if (i5 == 1) {
                    i2 = hm.L(40.0f);
                } else if (i5 == 2) {
                    i2 = hm.L(64.0f);
                } else {
                    i2 = hm.L(88.0f);
                }
            }
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).leftMargin = i2;
            ((FrameLayout.LayoutParams) textView.getLayoutParams()).rightMargin = hm.L(16.0f);
            this.M = z2;
            invalidate();
            while (i5 < 3) {
                jd0Var.b(i5, i3, null);
                i5++;
            }
            jd0Var.a(z3);
        } else if (this.M) {
            this.M = false;
            this.O = 0.0f;
        }
    }
}
