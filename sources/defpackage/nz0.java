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
public abstract class nz0 extends my0 {
    public static final int R1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public boolean F1;
    public boolean G1;
    public mn H1;
    public boolean I1;
    public boolean J1;
    public uu3 K1;
    public boolean L1;
    public boolean M1;
    public float N1;
    public int O1;
    public int P1;
    public int Q1;
    public final Drawable l1;
    public final zs m1;
    public final u99 n1;
    public final jz0 o1;
    public boolean p1;
    public int q1;
    public final e r1;
    public final boolean s1;
    public final hz0 t1;
    public float u1;
    public boolean v1;
    public float w1;
    public boolean x1;
    public boolean y1;
    public final RectF z1;

    public nz0(Context context, e eVar, mz0 mz0Var) {
        super(mz0Var.b, mz0Var.g, context, mz0Var.a);
        hz0 hz0Var;
        this.u1 = 0.4f;
        this.v1 = true;
        this.w1 = 1.0f;
        this.x1 = false;
        this.z1 = new RectF();
        this.Q1 = 1;
        this.A1 = 0;
        this.B1 = 0;
        this.C1 = 0;
        this.D1 = 0;
        this.E1 = 0;
        this.F1 = true;
        this.G1 = false;
        this.I1 = false;
        this.O1 = -1;
        boolean z = mz0Var.c;
        boolean z2 = mz0Var.d;
        boolean z3 = mz0Var.e;
        int i = mz0Var.f;
        this.r1 = eVar;
        this.s1 = z;
        this.l1 = context.getDrawable(2131231241).mutate();
        if (z2) {
            hz0 hz0Var2 = new hz0(this, context, z3, z);
            this.t1 = hz0Var2;
            hz0Var = hz0Var2;
        } else {
            hz0Var = new iz0(this, context, z3, z);
        }
        u99 I0 = I0(context);
        this.n1 = I0;
        zs zsVar = new zs((byte) 1);
        this.m1 = zsVar;
        if (z3) {
            zsVar.k1(true);
        }
        I0.setLayoutManager(zsVar);
        hz0 hz0Var3 = this.t1;
        if (hz0Var3 != null) {
            hz0Var3.setBottomSheetContainerView(this.c);
            this.t1.setTargetListView(I0);
        }
        if (z) {
            I0.setHasFixedSize(true);
            I0.setAdapter(H0(I0));
            this.O = hz0Var;
            hz0Var.addView(I0, dve.c(-2.0f, -1));
        } else {
            I0.setAdapter(new lz0(this, H0(I0), context));
            this.b = hz0Var;
            jz0 jz0Var = new jz0(this, context, hz0Var);
            this.o1 = jz0Var;
            asb.h(brb.h5, this.J0, jz0Var);
            asb.l(jz0Var, 5, brb.G6, this.J0);
            asb.l(jz0Var, 3, brb.z8, this.J0);
            jz0Var.setBackButtonImage(2131231244);
            asb.l(jz0Var, 1, brb.y8, this.J0);
            jz0Var.setCastShadows(true);
            jz0Var.setTitle(K0());
            jz0Var.setActionBarMenuOnItemClick(new r8(this, (byte) 11));
            hz0Var.addView(I0);
            hz0Var.addView(jz0Var, dve.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
            I0.j(new y(hz0Var, (byte) 10));
        }
        if (i == 2) {
            U0();
        }
        Q0(hz0Var);
        W0();
    }

    @Override
    public boolean D() {
        return false;
    }

    public final void E0() {
        u99 u99Var = this.n1;
        if (u99Var != null && u99Var.getLayoutManager() != null && this.O1 >= 0) {
            int top = (this.P1 - this.b.getTop()) - u99Var.getPaddingTop();
            if (u99Var.getLayoutManager() instanceof v66) {
                ((v66) u99Var.getLayoutManager()).g1(this.O1, top);
            }
            this.O1 = -1;
        }
    }

    public boolean F0(View view, float f, float f2) {
        return true;
    }

    public final void G0() {
        id idVar = this.Z;
        if (idVar != null && this.b != null && this.s0 != null && V0() && !this.s1) {
            Rect bounds = this.s0.getBounds();
            if (this.b.getMeasuredWidth() >= this.c.getMeasuredWidth()) {
                idVar.c(((this.b.getMeasuredHeight() - bounds.top) - hm.L(30.0f)) - ((int) this.b.getTranslationY()));
            } else {
                idVar.c(0);
            }
        }
    }

    public t99 H0(u99 u99Var) {
        return new ny0(this, (byte) 6);
    }

    public u99 I0(Context context) {
        return new fv(this, context, this.J0, (byte) 2);
    }

    public int J0() {
        return hm.L(56.0f);
    }

    public CharSequence K0() {
        return nd6.M0(2131743852, null);
    }

    public final boolean L0() {
        if (co2.h(brb.v0(brb.h5, this.J0)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void R0(Canvas canvas, FrameLayout frameLayout) {
        int i = this.Q1;
        Drawable drawable = this.l1;
        jz0 jz0Var = this.o1;
        if (i == 1) {
            boolean z = this.v1;
            float f = this.w1;
            if (z) {
                if (f != 1.0f) {
                    this.w1 = f + 0.10666667f;
                    frameLayout.invalidate();
                }
            } else if (f != 0.0f) {
                this.w1 = f - 0.10666667f;
                frameLayout.invalidate();
            }
            this.w1 = Utilities.i(this.w1, 1.0f, 0.0f);
            if (jz0Var != null && jz0Var.getVisibility() == 0 && jz0Var.getAlpha() != 0.0f && this.w1 != 0.0f) {
                drawable.setBounds(this.u0, jz0Var.getBottom(), frameLayout.getMeasuredWidth() - this.u0, drawable.getIntrinsicHeight() + jz0Var.getBottom());
                drawable.setAlpha((int) (jz0Var.getAlpha() * 255.0f * this.w1));
                drawable.draw(canvas);
                if (drawable.getAlpha() < 255) {
                    frameLayout.invalidate();
                }
            }
            this.p1 = true;
        } else if (i == 2 && ((int) (this.w1 * 255.0f)) != 0 && this.v1) {
            drawable.setBounds(this.u0, jz0Var.getBottom() + ((int) jz0Var.getTranslationY()), frameLayout.getMeasuredWidth() - this.u0, drawable.getIntrinsicHeight() + jz0Var.getBottom() + ((int) jz0Var.getTranslationY()));
            drawable.setAlpha((int) (this.w1 * 255.0f));
            drawable.draw(canvas);
        }
        if (this.M1) {
            canvas.restore();
            this.M1 = false;
        }
    }

    public void S0(Canvas canvas, View view) {
        int i;
        float f;
        ImageView imageView;
        Paint paint;
        boolean z;
        float f2;
        int i2;
        this.M1 = false;
        if (!this.s1) {
            boolean z2 = this.J1;
            u99 u99Var = this.n1;
            if (z2) {
                int height = u99Var.getHeight();
                for (int i3 = 0; i3 < u99Var.getChildCount(); i3++) {
                    View childAt = u99Var.getChildAt(i3);
                    int S = RecyclerView.S(childAt);
                    if (S != -1 && S != u99Var.getAdapter().b() - 1) {
                        int top = childAt.getTop();
                        if (this.I1) {
                            i2 = (int) childAt.getTranslationY();
                        } else {
                            i2 = 0;
                        }
                        height = Math.min(height, top + i2);
                    }
                }
                i = height - hm.L(16.0f);
            } else {
                xa9 L = u99Var.L(0);
                int i4 = -hm.L(16.0f);
                if (L != null) {
                    View view2 = L.a;
                    i4 = view2.getBottom() - hm.L(16.0f);
                    if (this.I1) {
                        i = ((int) view2.getTranslationY()) + i4;
                    }
                }
                i = i4;
            }
            int i5 = (i - ((this.B1 + this.C1) + this.D1)) + this.E1;
            if (this.x1 && this.y1) {
                if (this.Q1 == 2) {
                    f2 = 8.0f;
                } else {
                    f2 = 16.0f;
                }
                i5 -= hm.L(f2);
            }
            float f3 = i5;
            this.N1 = f3;
            P0(f3);
            int i6 = this.Q1;
            float f4 = 1.0f;
            jz0 jz0Var = this.o1;
            if (i6 == 1) {
                float L2 = 1.0f - ((hm.L(16.0f) + i5) / J0());
                if (L2 < 0.0f) {
                    L2 = 0.0f;
                }
                if (L2 != 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                hm.T3(jz0Var, z, 1.0f, true, this.p1);
            } else if (i6 == 2) {
                float max = Math.max(((hm.L(8.0f) + (i5 - this.E1)) + this.C1) - hm.m, 0.0f);
                mn mnVar = this.H1;
                if (max == 0.0f) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float e = mnVar.e(false, f);
                if (e != 0.0f && e != 1.0f) {
                    canvas.save();
                    canvas.clipRect(0.0f, max, this.b.getMeasuredWidth(), this.b.getMeasuredHeight());
                    this.M1 = true;
                }
                this.w1 = e;
                f4 = hm.R1(1.0f, 0.5f, e);
                jz0Var.e.setAlpha(e);
                M0(e);
                jz0Var.e.setScaleX(e);
                jz0Var.e.setPivotY(imageView.getMeasuredHeight() / 2.0f);
                jz0Var.e.setScaleY(e);
                yoa titleTextView = jz0Var.getTitleTextView();
                titleTextView.setTranslationX(hm.R1(hm.L(21.0f) - titleTextView.getLeft(), 0.0f, e) + 0.0f);
                if (this.L1) {
                    titleTextView.setTranslationX(((jz0Var.getMeasuredWidth() - titleTextView.getTextWidth()) / 2.0f) - titleTextView.getLeft());
                }
                jz0Var.setTranslationY(max);
                i5 -= hm.U1(e, 0, hm.L(13.0f) + (((this.A1 - this.B1) - this.C1) - this.D1));
                jz0Var.getBackground().setBounds(0, hm.U1(e, jz0Var.getHeight(), 0), jz0Var.getWidth(), jz0Var.getHeight());
                int i7 = (e > 0.5f ? 1 : (e == 0.5f ? 0 : -1));
                boolean z3 = this.G1;
                if (i7 > 0) {
                    if (z3) {
                        this.G1 = false;
                        jz0Var.setTag(1);
                    }
                } else if (!z3) {
                    this.G1 = true;
                    jz0Var.setTag(null);
                }
            }
            if (V0()) {
                boolean z4 = this instanceof ap0;
                Drawable drawable = this.s0;
                if (!z4) {
                    drawable.setBounds(0, i5, view.getMeasuredWidth(), view.getMeasuredHeight());
                } else {
                    drawable.setBounds(-hm.L(6.0f), i5, hm.L(6.0f) + view.getMeasuredWidth(), view.getMeasuredHeight());
                }
                G0();
                this.s0.draw(canvas);
                if (this.x1 && f4 > 0.0f) {
                    int L3 = hm.L(36.0f);
                    int L4 = hm.L(20.0f) + i5;
                    RectF rectF = this.z1;
                    rectF.set((view.getMeasuredWidth() - L3) / 2.0f, L4, (view.getMeasuredWidth() + L3) / 2.0f, hm.L(4.0f) + L4);
                    brb.s0.setColor(brb.v0(brb.zj, this.J0));
                    brb.s0.setAlpha((int) (paint.getAlpha() * f4));
                    canvas.drawRoundRect(rectF, hm.L(2.0f), hm.L(2.0f), brb.s0);
                }
            }
            N0(canvas, i5);
        }
    }

    public final void T0() {
        u99 u99Var = this.n1;
        if (u99Var != null && this.m1 != null && u99Var.getChildCount() > 0) {
            View view = null;
            int i = -1;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < u99Var.getChildCount(); i3++) {
                View childAt = u99Var.getChildAt(i3);
                int S = RecyclerView.S(childAt);
                if (S >= 0 && childAt.getTop() < i2) {
                    i2 = childAt.getTop();
                    view = childAt;
                    i = S;
                }
            }
            if (view != null) {
                this.O1 = i;
                this.P1 = this.b.getTop() + view.getTop();
                this.h1 = System.currentTimeMillis() + 80;
            }
        }
    }

    public final void U0() {
        if (this.s1) {
            return;
        }
        this.Q1 = 2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        this.B1 = currentActionBarHeight;
        this.A1 = currentActionBarHeight + hm.m;
        this.C1 = hm.L(16.0f);
        this.D1 = hm.L(-20.0f);
        this.H1 = new mn(this.b, 0L, 350L, r53.h);
        this.o1.e.setPivotX(0.0f);
        this.n1.setClipToPadding(true);
    }

    public boolean V0() {
        return true;
    }

    public final void W0() {
        if (this.i1 != null) {
            LaunchActivity.H1.H(true, true, true);
            return;
        }
        jz0 jz0Var = this.o1;
        if (jz0Var != null && jz0Var.getTag() != null) {
            hm.l3(this, L0());
            return;
        }
        e eVar = this.r1;
        if (eVar != null) {
            hm.l3(this, eVar.isLightStatusBar());
        }
    }

    public void X0() {
        jz0 jz0Var = this.o1;
        if (jz0Var != null) {
            jz0Var.setTitle(K0());
        }
    }

    public final void Y0() {
        jz0 jz0Var = this.o1;
        if (jz0Var != null && !TextUtils.equals(K0(), jz0Var.getTitle())) {
            jz0Var.O(K0(), false, 350L, r53.h);
        }
    }

    @Override
    public final boolean f() {
        jz0 jz0Var = this.o1;
        if (jz0Var != null && jz0Var.getTag() != null) {
            return L0();
        }
        e eVar = this.r1;
        if (eVar != null) {
            return eVar.isLightStatusBar();
        }
        return L0();
    }

    @Override
    public void f0() {
        P0(this.N1);
        G0();
    }

    public void M0(float f) {
    }

    public void P0(float f) {
    }

    public void Q0(rpa rpaVar) {
    }

    public void N0(Canvas canvas, int i) {
    }

    public void O0(int i, int i2) {
    }

    public nz0(org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, defpackage.wqb r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz0.<init>(org.telegram.ui.ActionBar.e, boolean, boolean, wqb):void");
    }

    public nz0(android.content.Context r2, org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, defpackage.wqb r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz0.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, boolean, wqb):void");
    }

    public nz0(int r2, defpackage.wqb r3, android.content.Context r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz0.<init>(int, wqb, android.content.Context, boolean):void");
    }

    public nz0(android.content.Context r2, org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, int r6, defpackage.wqb r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz0.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, boolean, int, wqb):void");
    }

    public nz0(defpackage.wqb r3, android.content.Context r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz0.<init>(wqb, android.content.Context, boolean):void");
    }

    public nz0(org.telegram.ui.ActionBar.e r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz0.<init>(org.telegram.ui.ActionBar.e, boolean):void");
    }
}
