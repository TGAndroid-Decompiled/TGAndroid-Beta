package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class d01 extends dz0 {
    public static final int Q1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public boolean E1;
    public boolean F1;
    public sn G1;
    public boolean H1;
    public boolean I1;
    public bx3 J1;
    public boolean K1;
    public boolean L1;
    public float M1;
    public int N1;
    public int O1;
    public int P1;
    public final Drawable k1;
    public final lt l1;
    public final ch9 m1;
    public final a01 n1;
    public boolean o1;
    public int p1;
    public final e q1;
    public final boolean r1;
    public final yz0 s1;
    public float t1;
    public boolean u1;
    public float v1;
    public boolean w1;
    public boolean x1;
    public final RectF y1;
    public int z1;

    public d01(Context context, e eVar, c01 c01Var) {
        super(c01Var.b, c01Var.g, context, c01Var.a);
        yz0 yz0Var;
        this.t1 = 0.4f;
        this.u1 = true;
        this.v1 = 1.0f;
        this.w1 = false;
        this.y1 = new RectF();
        this.P1 = 1;
        this.z1 = 0;
        this.A1 = 0;
        this.B1 = 0;
        this.C1 = 0;
        this.D1 = 0;
        this.E1 = true;
        this.F1 = false;
        this.H1 = false;
        this.N1 = -1;
        boolean z = c01Var.c;
        boolean z2 = c01Var.d;
        boolean z3 = c01Var.e;
        int i = c01Var.f;
        this.q1 = eVar;
        this.r1 = z;
        this.k1 = context.getDrawable(2131231246).mutate();
        if (z2) {
            yz0 yz0Var2 = new yz0(this, context, z3, z);
            this.s1 = yz0Var2;
            yz0Var = yz0Var2;
        } else {
            yz0Var = new zz0(this, context, z3, z);
        }
        ch9 D0 = D0(context);
        this.m1 = D0;
        lt ltVar = new lt((byte) 1);
        this.l1 = ltVar;
        if (z3) {
            ltVar.k1(true);
        }
        D0.setLayoutManager(ltVar);
        yz0 yz0Var3 = this.s1;
        if (yz0Var3 != null) {
            yz0Var3.setBottomSheetContainerView(this.c);
            this.s1.setTargetListView(D0);
        }
        if (z) {
            D0.setHasFixedSize(true);
            D0.setAdapter(C0(D0));
            this.Q = yz0Var;
            yz0Var.addView(D0, euh.c(-2.0f, -1));
        } else {
            D0.setAdapter(new zq0(this, C0(D0), context));
            this.b = yz0Var;
            a01 a01Var = new a01(this, context, yz0Var, (byte) 0);
            this.n1 = a01Var;
            ane.h(yle.b5, this.K0, a01Var);
            ane.l(a01Var, 5, yle.A6, this.K0);
            ane.l(a01Var, 3, yle.t8, this.K0);
            a01Var.setBackButtonImage(2131231249);
            ane.l(a01Var, 1, yle.s8, this.K0);
            a01Var.setCastShadows(true);
            a01Var.setTitle(F0());
            a01Var.setActionBarMenuOnItemClick(new s8(this, (byte) 12));
            yz0Var.addView(D0);
            yz0Var.addView(a01Var, euh.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
            D0.l(new x(yz0Var, (byte) 10));
        }
        if (i == 2) {
            P0();
        }
        L0(yz0Var);
        R0();
    }

    public boolean A0(View view, float f, float f2) {
        return true;
    }

    public final void B0() {
        qd qdVar = this.b0;
        if (qdVar != null && this.b != null && this.t0 != null && Q0() && !this.r1) {
            Rect bounds = this.t0.getBounds();
            if (this.b.getMeasuredWidth() >= this.c.getMeasuredWidth()) {
                qdVar.d(((this.b.getMeasuredHeight() - bounds.top) - nm.M(30.0f)) - ((int) this.b.getTranslationY()));
            } else {
                qdVar.d(0);
            }
        }
    }

    public bh9 C0(ch9 ch9Var) {
        return new vc(this, (byte) 1);
    }

    public ch9 D0(Context context) {
        return new ov(this, context, this.K0, (byte) 2);
    }

    public int E0() {
        return nm.M(56.0f);
    }

    public CharSequence F0() {
        return fj6.M0(2131744024, null);
    }

    public final boolean G0() {
        if (so2.h(yle.u0(yle.b5, this.K0)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void M0(Canvas canvas, FrameLayout frameLayout) {
        int i = this.P1;
        Drawable drawable = this.k1;
        a01 a01Var = this.n1;
        if (i == 1) {
            boolean z = this.u1;
            float f = this.v1;
            if (z) {
                if (f != 1.0f) {
                    this.v1 = f + 0.10666667f;
                    frameLayout.invalidate();
                }
            } else if (f != 0.0f) {
                this.v1 = f - 0.10666667f;
                frameLayout.invalidate();
            }
            this.v1 = Utilities.i(this.v1, 1.0f, 0.0f);
            if (a01Var != null && a01Var.getVisibility() == 0 && a01Var.getAlpha() != 0.0f && this.v1 != 0.0f) {
                drawable.setBounds(this.v0, a01Var.getBottom(), frameLayout.getMeasuredWidth() - this.v0, drawable.getIntrinsicHeight() + a01Var.getBottom());
                drawable.setAlpha((int) (a01Var.getAlpha() * 255.0f * this.v1));
                drawable.draw(canvas);
                if (drawable.getAlpha() < 255) {
                    frameLayout.invalidate();
                }
            }
            this.o1 = true;
        } else if (i == 2 && ((int) (this.v1 * 255.0f)) != 0 && this.u1) {
            drawable.setBounds(this.v0, a01Var.getBottom() + ((int) a01Var.getTranslationY()), frameLayout.getMeasuredWidth() - this.v0, drawable.getIntrinsicHeight() + a01Var.getBottom() + ((int) a01Var.getTranslationY()));
            drawable.setAlpha((int) (this.v1 * 255.0f));
            drawable.draw(canvas);
        }
        if (this.L1) {
            canvas.restore();
            this.L1 = false;
        }
    }

    public void N0(Canvas canvas, View view) {
        int i;
        float f;
        ImageView imageView;
        Paint paint;
        boolean z;
        float f2;
        int i2;
        this.L1 = false;
        if (!this.r1) {
            boolean z2 = this.I1;
            ch9 ch9Var = this.m1;
            if (z2) {
                int height = ch9Var.getHeight();
                for (int i3 = 0; i3 < ch9Var.getChildCount(); i3++) {
                    View childAt = ch9Var.getChildAt(i3);
                    int U = RecyclerView.U(childAt);
                    if (U != -1 && U != ch9Var.getAdapter().b() - 1) {
                        int top = childAt.getTop();
                        if (this.H1) {
                            i2 = (int) childAt.getTranslationY();
                        } else {
                            i2 = 0;
                        }
                        height = Math.min(height, top + i2);
                    }
                }
                i = height - nm.M(16.0f);
            } else {
                ci9 N = ch9Var.N(0);
                int i4 = -nm.M(16.0f);
                if (N != null) {
                    View view2 = N.a;
                    i4 = view2.getBottom() - nm.M(16.0f);
                    if (this.H1) {
                        i = ((int) view2.getTranslationY()) + i4;
                    }
                }
                i = i4;
            }
            int i5 = (i - ((this.A1 + this.B1) + this.C1)) + this.D1;
            if (this.w1 && this.x1) {
                if (this.P1 == 2) {
                    f2 = 8.0f;
                } else {
                    f2 = 16.0f;
                }
                i5 -= nm.M(f2);
            }
            float f3 = i5;
            this.M1 = f3;
            K0(f3);
            int i6 = this.P1;
            float f4 = 1.0f;
            a01 a01Var = this.n1;
            if (i6 == 1) {
                float M = 1.0f - ((nm.M(16.0f) + i5) / E0());
                if (M < 0.0f) {
                    M = 0.0f;
                }
                if (M != 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                nm.Y3(a01Var, z, 1.0f, true, this.o1);
            } else if (i6 == 2) {
                float max = Math.max(((nm.M(8.0f) + (i5 - this.D1)) + this.B1) - nm.m, 0.0f);
                sn snVar = this.G1;
                if (max == 0.0f) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float f5 = snVar.f(false, f);
                if (f5 != 0.0f && f5 != 1.0f) {
                    canvas.save();
                    canvas.clipRect(0.0f, max, this.b.getMeasuredWidth(), this.b.getMeasuredHeight());
                    this.L1 = true;
                }
                this.v1 = f5;
                f4 = nm.V1(1.0f, 0.5f, f5);
                a01Var.e.setAlpha(f5);
                H0(f5);
                a01Var.e.setScaleX(f5);
                a01Var.e.setPivotY(imageView.getMeasuredHeight() / 2.0f);
                a01Var.e.setScaleY(f5);
                bwa titleTextView = a01Var.getTitleTextView();
                titleTextView.setTranslationX(nm.V1(nm.M(21.0f) - titleTextView.getLeft(), 0.0f, f5) + 0.0f);
                if (this.K1) {
                    titleTextView.setTranslationX(((a01Var.getMeasuredWidth() - titleTextView.getTextWidth()) / 2.0f) - titleTextView.getLeft());
                }
                a01Var.setTranslationY(max);
                i5 -= nm.Y1(f5, 0, nm.M(13.0f) + (((this.z1 - this.A1) - this.B1) - this.C1));
                a01Var.getBackground().setBounds(0, nm.Y1(f5, a01Var.getHeight(), 0), a01Var.getWidth(), a01Var.getHeight());
                int i7 = (f5 > 0.5f ? 1 : (f5 == 0.5f ? 0 : -1));
                boolean z3 = this.F1;
                if (i7 > 0) {
                    if (z3) {
                        this.F1 = false;
                        a01Var.setTag(1);
                    }
                } else if (!z3) {
                    this.F1 = true;
                    a01Var.setTag(null);
                }
            }
            if (Q0()) {
                boolean z4 = this instanceof yp0;
                Drawable drawable = this.t0;
                if (!z4) {
                    drawable.setBounds(0, i5, view.getMeasuredWidth(), view.getMeasuredHeight());
                } else {
                    drawable.setBounds(-nm.M(6.0f), i5, nm.M(6.0f) + view.getMeasuredWidth(), view.getMeasuredHeight());
                }
                B0();
                this.t0.draw(canvas);
                if (this.w1 && f4 > 0.0f) {
                    int M2 = nm.M(36.0f);
                    int M3 = nm.M(20.0f) + i5;
                    RectF rectF = this.y1;
                    rectF.set((view.getMeasuredWidth() - M2) / 2.0f, M3, (view.getMeasuredWidth() + M2) / 2.0f, nm.M(4.0f) + M3);
                    yle.q0.setColor(yle.u0(yle.rj, this.K0));
                    yle.q0.setAlpha((int) (paint.getAlpha() * f4));
                    canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), yle.q0);
                }
            }
            I0(canvas, i5);
        }
    }

    public final void O0() {
        ch9 ch9Var = this.m1;
        if (ch9Var != null && this.l1 != null && ch9Var.getChildCount() > 0) {
            View view = null;
            int i = -1;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < ch9Var.getChildCount(); i3++) {
                View childAt = ch9Var.getChildAt(i3);
                int U = RecyclerView.U(childAt);
                if (U >= 0 && childAt.getTop() < i2) {
                    i2 = childAt.getTop();
                    view = childAt;
                    i = U;
                }
            }
            if (view != null) {
                this.N1 = i;
                this.O1 = this.b.getTop() + view.getTop();
                this.h1 = System.currentTimeMillis() + 80;
            }
        }
    }

    public final void P0() {
        if (this.r1) {
            return;
        }
        this.P1 = 2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        this.A1 = currentActionBarHeight;
        this.z1 = currentActionBarHeight + nm.m;
        this.B1 = nm.M(16.0f);
        this.C1 = nm.M(-20.0f);
        this.G1 = new sn(this.b, 0L, 350L, i63.h);
        this.n1.e.setPivotX(0.0f);
        this.m1.setClipToPadding(true);
    }

    public boolean Q0() {
        return true;
    }

    public final void R0() {
        if (this.i1 != null) {
            LaunchActivity.N1.H(true, true, true);
            return;
        }
        a01 a01Var = this.n1;
        if (a01Var != null && a01Var.getTag() != null) {
            nm.q3(this, G0());
            return;
        }
        e eVar = this.q1;
        if (eVar != null) {
            nm.q3(this, eVar.isLightStatusBar());
        }
    }

    public void S0() {
        a01 a01Var = this.n1;
        if (a01Var != null) {
            a01Var.setTitle(F0());
        }
    }

    public final void T0() {
        a01 a01Var = this.n1;
        if (a01Var != null && !TextUtils.equals(F0(), a01Var.getTitle())) {
            a01Var.S(F0(), false, 350L, i63.h);
        }
    }

    @Override
    public void c0() {
        K0(this.M1);
        B0();
    }

    @Override
    public final boolean f() {
        a01 a01Var = this.n1;
        if (a01Var != null && a01Var.getTag() != null) {
            return G0();
        }
        e eVar = this.q1;
        if (eVar != null) {
            return eVar.isLightStatusBar();
        }
        return G0();
    }

    @Override
    public boolean z() {
        return false;
    }

    public final void z0() {
        ch9 ch9Var = this.m1;
        if (ch9Var != null && ch9Var.getLayoutManager() != null && this.N1 >= 0) {
            int top = (this.O1 - this.b.getTop()) - ch9Var.getPaddingTop();
            if (ch9Var.getLayoutManager() instanceof xb6) {
                ((xb6) ch9Var.getLayoutManager()).g1(this.N1, top);
            }
            this.N1 = -1;
        }
    }

    public void H0(float f) {
    }

    public void K0(float f) {
    }

    public void L0(uwa uwaVar) {
    }

    public void I0(Canvas canvas, int i) {
    }

    public void J0(int i, int i2) {
    }

    public d01(org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, defpackage.ule r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d01.<init>(org.telegram.ui.ActionBar.e, boolean, boolean, ule):void");
    }

    public d01(android.content.Context r2, org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, defpackage.ule r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d01.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, boolean, ule):void");
    }

    public d01(int r2, defpackage.ule r3, android.content.Context r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d01.<init>(int, ule, android.content.Context, boolean):void");
    }

    public d01(android.content.Context r2, org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, int r6, defpackage.ule r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d01.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, boolean, int, ule):void");
    }

    public d01(int r1, int r2, defpackage.ule r3, android.content.Context r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d01.<init>(int, int, ule, android.content.Context, boolean):void");
    }

    public d01(org.telegram.ui.ActionBar.e r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d01.<init>(org.telegram.ui.ActionBar.e, boolean):void");
    }
}
