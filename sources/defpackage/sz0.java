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
public abstract class sz0 extends ry0 {
    public static final int N1 = 0;
    public int A1;
    public boolean B1;
    public boolean C1;
    public gn D1;
    public boolean E1;
    public boolean F1;
    public nw3 G1;
    public boolean H1;
    public boolean I1;
    public float J1;
    public int K1;
    public int L1;
    public int M1;
    public final Drawable h1;
    public final ys i1;
    public final bi9 j1;
    public final oz0 k1;
    public boolean l1;
    public int m1;
    public final e n1;
    public final boolean o1;
    public final mz0 p1;
    public float q1;
    public boolean r1;
    public float s1;
    public boolean t1;
    public boolean u1;
    public final RectF v1;
    public int w1;
    public int x1;
    public int y1;
    public int z1;

    public sz0(Context context, e eVar, rz0 rz0Var) {
        super(rz0Var.b, rz0Var.g, context, rz0Var.a);
        mz0 mz0Var;
        this.q1 = 0.4f;
        this.r1 = true;
        this.s1 = 1.0f;
        this.t1 = false;
        this.v1 = new RectF();
        this.M1 = 1;
        this.w1 = 0;
        this.x1 = 0;
        this.y1 = 0;
        this.z1 = 0;
        this.A1 = 0;
        this.B1 = true;
        this.C1 = false;
        this.E1 = false;
        this.K1 = -1;
        boolean z = rz0Var.c;
        boolean z2 = rz0Var.d;
        boolean z3 = rz0Var.e;
        int i = rz0Var.f;
        this.n1 = eVar;
        this.o1 = z;
        this.h1 = context.getDrawable(2131231245).mutate();
        if (z2) {
            mz0 mz0Var2 = new mz0(this, context, z3, z);
            this.p1 = mz0Var2;
            mz0Var = mz0Var2;
        } else {
            mz0Var = new nz0(this, context, z3, z);
        }
        bi9 D0 = D0(context);
        this.j1 = D0;
        ys ysVar = new ys((byte) 1);
        this.i1 = ysVar;
        if (z3) {
            ysVar.k1(true);
        }
        D0.setLayoutManager(ysVar);
        mz0 mz0Var3 = this.p1;
        if (mz0Var3 != null) {
            mz0Var3.setBottomSheetContainerView(this.c);
            this.p1.setTargetListView(D0);
        }
        if (z) {
            D0.setHasFixedSize(true);
            D0.setAdapter(C0(D0));
            this.N = mz0Var;
            mz0Var.addView(D0, o6f.c(-2.0f, -1));
        } else {
            D0.setAdapter(new qz0(this, C0(D0), context));
            this.b = mz0Var;
            oz0 oz0Var = new oz0(this, context, mz0Var);
            this.k1 = oz0Var;
            r1c.h(p0c.b5, this.H0, oz0Var);
            r1c.l(oz0Var, 5, p0c.A6, this.H0);
            r1c.l(oz0Var, 3, p0c.t8, this.H0);
            oz0Var.setBackButtonImage(2131231248);
            r1c.l(oz0Var, 1, p0c.s8, this.H0);
            oz0Var.setCastShadows(true);
            oz0Var.setTitle(F0());
            oz0Var.setActionBarMenuOnItemClick(new u8(this, (byte) 12));
            mz0Var.addView(D0);
            mz0Var.addView(oz0Var, o6f.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
            D0.l(new y(mz0Var, (byte) 9));
        }
        if (i == 2) {
            P0();
        }
        L0(mz0Var);
        R0();
    }

    @Override
    public boolean A() {
        return false;
    }

    public boolean A0(View view, float f, float f2) {
        return true;
    }

    public final void B0() {
        sc scVar = this.Y;
        if (scVar != null && this.b != null && this.q0 != null && Q0() && !this.o1) {
            Rect bounds = this.q0.getBounds();
            if (this.b.getMeasuredWidth() >= this.c.getMeasuredWidth()) {
                scVar.c(((this.b.getMeasuredHeight() - bounds.top) - bm.M(30.0f)) - ((int) this.b.getTranslationY()));
            } else {
                scVar.c(0);
            }
        }
    }

    public ai9 C0(bi9 bi9Var) {
        return new sy0(this, (byte) 0);
    }

    public bi9 D0(Context context) {
        return new cv(this, context, this.H0, (byte) 2);
    }

    public int E0() {
        return bm.M(56.0f);
    }

    public CharSequence F0() {
        return wi6.M0(2131744086, null);
    }

    public final boolean G0() {
        if (fp2.h(p0c.u0(p0c.b5, this.H0)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void M0(Canvas canvas, FrameLayout frameLayout) {
        int i = this.M1;
        Drawable drawable = this.h1;
        oz0 oz0Var = this.k1;
        if (i == 1) {
            boolean z = this.r1;
            float f = this.s1;
            if (z) {
                if (f != 1.0f) {
                    this.s1 = f + 0.10666667f;
                    frameLayout.invalidate();
                }
            } else if (f != 0.0f) {
                this.s1 = f - 0.10666667f;
                frameLayout.invalidate();
            }
            this.s1 = Utilities.i(this.s1, 1.0f, 0.0f);
            if (oz0Var != null && oz0Var.getVisibility() == 0 && oz0Var.getAlpha() != 0.0f && this.s1 != 0.0f) {
                drawable.setBounds(this.s0, oz0Var.getBottom(), frameLayout.getMeasuredWidth() - this.s0, drawable.getIntrinsicHeight() + oz0Var.getBottom());
                drawable.setAlpha((int) (oz0Var.getAlpha() * 255.0f * this.s1));
                drawable.draw(canvas);
                if (drawable.getAlpha() < 255) {
                    frameLayout.invalidate();
                }
            }
            this.l1 = true;
        } else if (i == 2 && ((int) (this.s1 * 255.0f)) != 0 && this.r1) {
            drawable.setBounds(this.s0, oz0Var.getBottom() + ((int) oz0Var.getTranslationY()), frameLayout.getMeasuredWidth() - this.s0, drawable.getIntrinsicHeight() + oz0Var.getBottom() + ((int) oz0Var.getTranslationY()));
            drawable.setAlpha((int) (this.s1 * 255.0f));
            drawable.draw(canvas);
        }
        if (this.I1) {
            canvas.restore();
            this.I1 = false;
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
        this.I1 = false;
        if (!this.o1) {
            boolean z2 = this.F1;
            bi9 bi9Var = this.j1;
            if (z2) {
                int height = bi9Var.getHeight();
                for (int i3 = 0; i3 < bi9Var.getChildCount(); i3++) {
                    View childAt = bi9Var.getChildAt(i3);
                    int U = RecyclerView.U(childAt);
                    if (U != -1 && U != bi9Var.getAdapter().b() - 1) {
                        int top = childAt.getTop();
                        if (this.E1) {
                            i2 = (int) childAt.getTranslationY();
                        } else {
                            i2 = 0;
                        }
                        height = Math.min(height, top + i2);
                    }
                }
                i = height - bm.M(16.0f);
            } else {
                cj9 N = bi9Var.N(0);
                int i4 = -bm.M(16.0f);
                if (N != null) {
                    View view2 = N.a;
                    i4 = view2.getBottom() - bm.M(16.0f);
                    if (this.E1) {
                        i = ((int) view2.getTranslationY()) + i4;
                    }
                }
                i = i4;
            }
            int i5 = (i - ((this.x1 + this.y1) + this.z1)) + this.A1;
            if (this.t1 && this.u1) {
                if (this.M1 == 2) {
                    f2 = 8.0f;
                } else {
                    f2 = 16.0f;
                }
                i5 -= bm.M(f2);
            }
            float f3 = i5;
            this.J1 = f3;
            K0(f3);
            int i6 = this.M1;
            float f4 = 1.0f;
            oz0 oz0Var = this.k1;
            if (i6 == 1) {
                float M = 1.0f - ((bm.M(16.0f) + i5) / E0());
                if (M < 0.0f) {
                    M = 0.0f;
                }
                if (M != 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                bm.X3(oz0Var, z, 1.0f, true, this.l1);
            } else if (i6 == 2) {
                float max = Math.max(((bm.M(8.0f) + (i5 - this.A1)) + this.y1) - bm.m, 0.0f);
                gn gnVar = this.D1;
                if (max == 0.0f) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float f5 = gnVar.f(false, f);
                if (f5 != 0.0f && f5 != 1.0f) {
                    canvas.save();
                    canvas.clipRect(0.0f, max, this.b.getMeasuredWidth(), this.b.getMeasuredHeight());
                    this.I1 = true;
                }
                this.s1 = f5;
                f4 = bm.V1(1.0f, 0.5f, f5);
                oz0Var.e.setAlpha(f5);
                H0(f5);
                oz0Var.e.setScaleX(f5);
                oz0Var.e.setPivotY(imageView.getMeasuredHeight() / 2.0f);
                oz0Var.e.setScaleY(f5);
                xxa titleTextView = oz0Var.getTitleTextView();
                titleTextView.setTranslationX(bm.V1(bm.M(21.0f) - titleTextView.getLeft(), 0.0f, f5) + 0.0f);
                if (this.H1) {
                    titleTextView.setTranslationX(((oz0Var.getMeasuredWidth() - titleTextView.getTextWidth()) / 2.0f) - titleTextView.getLeft());
                }
                oz0Var.setTranslationY(max);
                i5 -= bm.Y1(f5, 0, bm.M(13.0f) + (((this.w1 - this.x1) - this.y1) - this.z1));
                oz0Var.getBackground().setBounds(0, bm.Y1(f5, oz0Var.getHeight(), 0), oz0Var.getWidth(), oz0Var.getHeight());
                int i7 = (f5 > 0.5f ? 1 : (f5 == 0.5f ? 0 : -1));
                boolean z3 = this.C1;
                if (i7 > 0) {
                    if (z3) {
                        this.C1 = false;
                        oz0Var.setTag(1);
                    }
                } else if (!z3) {
                    this.C1 = true;
                    oz0Var.setTag(null);
                }
            }
            if (Q0()) {
                boolean z4 = this instanceof hp0;
                Drawable drawable = this.q0;
                if (!z4) {
                    drawable.setBounds(0, i5, view.getMeasuredWidth(), view.getMeasuredHeight());
                } else {
                    drawable.setBounds(-bm.M(6.0f), i5, bm.M(6.0f) + view.getMeasuredWidth(), view.getMeasuredHeight());
                }
                B0();
                this.q0.draw(canvas);
                if (this.t1 && f4 > 0.0f) {
                    int M2 = bm.M(36.0f);
                    int M3 = bm.M(20.0f) + i5;
                    RectF rectF = this.v1;
                    rectF.set((view.getMeasuredWidth() - M2) / 2.0f, M3, (view.getMeasuredWidth() + M2) / 2.0f, bm.M(4.0f) + M3);
                    p0c.q0.setColor(p0c.u0(p0c.rj, this.H0));
                    p0c.q0.setAlpha((int) (paint.getAlpha() * f4));
                    canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), p0c.q0);
                }
            }
            I0(canvas, i5);
        }
    }

    public final void O0() {
        bi9 bi9Var = this.j1;
        if (bi9Var != null && this.i1 != null && bi9Var.getChildCount() > 0) {
            View view = null;
            int i = -1;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < bi9Var.getChildCount(); i3++) {
                View childAt = bi9Var.getChildAt(i3);
                int U = RecyclerView.U(childAt);
                if (U >= 0 && childAt.getTop() < i2) {
                    i2 = childAt.getTop();
                    view = childAt;
                    i = U;
                }
            }
            if (view != null) {
                this.K1 = i;
                this.L1 = this.b.getTop() + view.getTop();
                this.e1 = System.currentTimeMillis() + 80;
            }
        }
    }

    public final void P0() {
        if (this.o1) {
            return;
        }
        this.M1 = 2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        this.x1 = currentActionBarHeight;
        this.w1 = currentActionBarHeight + bm.m;
        this.y1 = bm.M(16.0f);
        this.z1 = bm.M(-20.0f);
        this.D1 = new gn(this.b, 0L, 350L, a73.h);
        this.k1.e.setPivotX(0.0f);
        this.j1.setClipToPadding(true);
    }

    public boolean Q0() {
        return true;
    }

    public final void R0() {
        if (this.f1 != null) {
            LaunchActivity.L1.I(true, true, true);
            return;
        }
        oz0 oz0Var = this.k1;
        if (oz0Var != null && oz0Var.getTag() != null) {
            bm.p3(this, G0());
            return;
        }
        e eVar = this.n1;
        if (eVar != null) {
            bm.p3(this, eVar.isLightStatusBar());
        }
    }

    public void S0() {
        oz0 oz0Var = this.k1;
        if (oz0Var != null) {
            oz0Var.setTitle(F0());
        }
    }

    public final void T0() {
        oz0 oz0Var = this.k1;
        if (oz0Var != null && !TextUtils.equals(F0(), oz0Var.getTitle())) {
            oz0Var.Q(F0(), false, 350L, a73.h);
        }
    }

    @Override
    public void b0() {
        K0(this.J1);
        B0();
    }

    @Override
    public final boolean f() {
        oz0 oz0Var = this.k1;
        if (oz0Var != null && oz0Var.getTag() != null) {
            return G0();
        }
        e eVar = this.n1;
        if (eVar != null) {
            return eVar.isLightStatusBar();
        }
        return G0();
    }

    public final void z0() {
        bi9 bi9Var = this.j1;
        if (bi9Var != null && bi9Var.getLayoutManager() != null && this.K1 >= 0) {
            int top = (this.L1 - this.b.getTop()) - bi9Var.getPaddingTop();
            if (bi9Var.getLayoutManager() instanceof cc6) {
                ((cc6) bi9Var.getLayoutManager()).g1(this.K1, top);
            }
            this.K1 = -1;
        }
    }

    public void H0(float f) {
    }

    public void K0(float f) {
    }

    public void L0(oya oyaVar) {
    }

    public void I0(Canvas canvas, int i) {
    }

    public void J0(int i, int i2) {
    }

    public sz0(org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, defpackage.k0c r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz0.<init>(org.telegram.ui.ActionBar.e, boolean, boolean, k0c):void");
    }

    public sz0(android.content.Context r2, org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, defpackage.k0c r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz0.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, boolean, k0c):void");
    }

    public sz0(int r2, defpackage.k0c r3, android.content.Context r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz0.<init>(int, k0c, android.content.Context, boolean):void");
    }

    public sz0(android.content.Context r2, org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, int r6, defpackage.k0c r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz0.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, boolean, int, k0c):void");
    }

    public sz0(int r1, int r2, defpackage.k0c r3, android.content.Context r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz0.<init>(int, int, k0c, android.content.Context, boolean):void");
    }

    public sz0(org.telegram.ui.ActionBar.e r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sz0.<init>(org.telegram.ui.ActionBar.e, boolean):void");
    }
}
