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
public abstract class oy0 extends nx0 {
    public static final int R1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public boolean F1;
    public boolean G1;
    public lm H1;
    public boolean I1;
    public boolean J1;
    public vt3 K1;
    public boolean L1;
    public boolean M1;
    public float N1;
    public int O1;
    public int P1;
    public int Q1;
    public final Drawable l1;
    public final zr m1;
    public final l99 n1;
    public final ky0 o1;
    public boolean p1;
    public int q1;
    public final e r1;
    public final boolean s1;
    public final iy0 t1;
    public float u1;
    public boolean v1;
    public float w1;
    public boolean x1;
    public boolean y1;
    public final RectF z1;

    public oy0(Context context, e eVar, ny0 ny0Var) {
        super(ny0Var.b, ny0Var.g, context, ny0Var.a);
        iy0 iy0Var;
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
        boolean z = ny0Var.c;
        boolean z2 = ny0Var.d;
        boolean z3 = ny0Var.e;
        int i = ny0Var.f;
        this.r1 = eVar;
        this.s1 = z;
        this.l1 = context.getDrawable(2131231243).mutate();
        if (z2) {
            iy0 iy0Var2 = new iy0(this, context, z3, z);
            this.t1 = iy0Var2;
            iy0Var = iy0Var2;
        } else {
            iy0Var = new jy0(this, context, z3, z);
        }
        l99 I0 = I0(context);
        this.n1 = I0;
        zr zrVar = new zr((byte) 1);
        this.m1 = zrVar;
        if (z3) {
            zrVar.k1(true);
        }
        I0.setLayoutManager(zrVar);
        iy0 iy0Var3 = this.t1;
        if (iy0Var3 != null) {
            iy0Var3.setBottomSheetContainerView(this.c);
            this.t1.setTargetListView(I0);
        }
        if (z) {
            I0.setHasFixedSize(true);
            I0.setAdapter(H0(I0));
            this.O = iy0Var;
            iy0Var.addView(I0, que.c(-2.0f, -1));
        } else {
            I0.setAdapter(new my0(this, H0(I0), context));
            this.b = iy0Var;
            ky0 ky0Var = new ky0(this, context, iy0Var);
            this.o1 = ky0Var;
            nrb.h(pqb.h5, this.J0, ky0Var);
            nrb.l(ky0Var, 5, pqb.G6, this.J0);
            nrb.l(ky0Var, 3, pqb.z8, this.J0);
            ky0Var.setBackButtonImage(2131231246);
            nrb.l(ky0Var, 1, pqb.y8, this.J0);
            ky0Var.setCastShadows(true);
            ky0Var.setTitle(K0());
            ky0Var.setActionBarMenuOnItemClick(new r8(this, (byte) 11));
            iy0Var.addView(I0);
            iy0Var.addView(ky0Var, que.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
            I0.j(new y(iy0Var, (byte) 9));
        }
        if (i == 2) {
            U0();
        }
        Q0(iy0Var);
        W0();
    }

    @Override
    public boolean D() {
        return false;
    }

    public final void E0() {
        l99 l99Var = this.n1;
        if (l99Var != null && l99Var.getLayoutManager() != null && this.O1 >= 0) {
            int top = (this.P1 - this.b.getTop()) - l99Var.getPaddingTop();
            if (l99Var.getLayoutManager() instanceof a66) {
                ((a66) l99Var.getLayoutManager()).g1(this.O1, top);
            }
            this.O1 = -1;
        }
    }

    public boolean F0(View view, float f, float f2) {
        return true;
    }

    public final void G0() {
        gc gcVar = this.Z;
        if (gcVar != null && this.b != null && this.s0 != null && V0() && !this.s1) {
            Rect bounds = this.s0.getBounds();
            if (this.b.getMeasuredWidth() >= this.c.getMeasuredWidth()) {
                gcVar.c(((this.b.getMeasuredHeight() - bounds.top) - gl.M(30.0f)) - ((int) this.b.getTranslationY()));
            } else {
                gcVar.c(0);
            }
        }
    }

    public k99 H0(l99 l99Var) {
        return new ox0(this, (byte) 6);
    }

    public l99 I0(Context context) {
        return new fu(this, context, this.J0, (byte) 2);
    }

    public int J0() {
        return gl.M(56.0f);
    }

    public CharSequence K0() {
        return sc6.M0(2131743876, null);
    }

    public final boolean L0() {
        if (en2.h(pqb.v0(pqb.h5, this.J0)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void R0(Canvas canvas, FrameLayout frameLayout) {
        int i = this.Q1;
        Drawable drawable = this.l1;
        ky0 ky0Var = this.o1;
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
            if (ky0Var != null && ky0Var.getVisibility() == 0 && ky0Var.getAlpha() != 0.0f && this.w1 != 0.0f) {
                drawable.setBounds(this.u0, ky0Var.getBottom(), frameLayout.getMeasuredWidth() - this.u0, drawable.getIntrinsicHeight() + ky0Var.getBottom());
                drawable.setAlpha((int) (ky0Var.getAlpha() * 255.0f * this.w1));
                drawable.draw(canvas);
                if (drawable.getAlpha() < 255) {
                    frameLayout.invalidate();
                }
            }
            this.p1 = true;
        } else if (i == 2 && ((int) (this.w1 * 255.0f)) != 0 && this.v1) {
            drawable.setBounds(this.u0, ky0Var.getBottom() + ((int) ky0Var.getTranslationY()), frameLayout.getMeasuredWidth() - this.u0, drawable.getIntrinsicHeight() + ky0Var.getBottom() + ((int) ky0Var.getTranslationY()));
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
            l99 l99Var = this.n1;
            if (z2) {
                int height = l99Var.getHeight();
                for (int i3 = 0; i3 < l99Var.getChildCount(); i3++) {
                    View childAt = l99Var.getChildAt(i3);
                    int S = RecyclerView.S(childAt);
                    if (S != -1 && S != l99Var.getAdapter().b() - 1) {
                        int top = childAt.getTop();
                        if (this.I1) {
                            i2 = (int) childAt.getTranslationY();
                        } else {
                            i2 = 0;
                        }
                        height = Math.min(height, top + i2);
                    }
                }
                i = height - gl.M(16.0f);
            } else {
                na9 L = l99Var.L(0);
                int i4 = -gl.M(16.0f);
                if (L != null) {
                    View view2 = L.a;
                    i4 = view2.getBottom() - gl.M(16.0f);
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
                i5 -= gl.M(f2);
            }
            float f3 = i5;
            this.N1 = f3;
            P0(f3);
            int i6 = this.Q1;
            float f4 = 1.0f;
            ky0 ky0Var = this.o1;
            if (i6 == 1) {
                float M = 1.0f - ((gl.M(16.0f) + i5) / J0());
                if (M < 0.0f) {
                    M = 0.0f;
                }
                if (M != 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                gl.U3(ky0Var, z, 1.0f, true, this.p1);
            } else if (i6 == 2) {
                float max = Math.max(((gl.M(8.0f) + (i5 - this.E1)) + this.C1) - gl.m, 0.0f);
                lm lmVar = this.H1;
                if (max == 0.0f) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float e = lmVar.e(false, f);
                if (e != 0.0f && e != 1.0f) {
                    canvas.save();
                    canvas.clipRect(0.0f, max, this.b.getMeasuredWidth(), this.b.getMeasuredHeight());
                    this.M1 = true;
                }
                this.w1 = e;
                f4 = gl.S1(1.0f, 0.5f, e);
                ky0Var.e.setAlpha(e);
                M0(e);
                ky0Var.e.setScaleX(e);
                ky0Var.e.setPivotY(imageView.getMeasuredHeight() / 2.0f);
                ky0Var.e.setScaleY(e);
                qoa titleTextView = ky0Var.getTitleTextView();
                titleTextView.setTranslationX(gl.S1(gl.M(21.0f) - titleTextView.getLeft(), 0.0f, e) + 0.0f);
                if (this.L1) {
                    titleTextView.setTranslationX(((ky0Var.getMeasuredWidth() - titleTextView.getTextWidth()) / 2.0f) - titleTextView.getLeft());
                }
                ky0Var.setTranslationY(max);
                i5 -= gl.V1(e, 0, gl.M(13.0f) + (((this.A1 - this.B1) - this.C1) - this.D1));
                ky0Var.getBackground().setBounds(0, gl.V1(e, ky0Var.getHeight(), 0), ky0Var.getWidth(), ky0Var.getHeight());
                int i7 = (e > 0.5f ? 1 : (e == 0.5f ? 0 : -1));
                boolean z3 = this.G1;
                if (i7 > 0) {
                    if (z3) {
                        this.G1 = false;
                        ky0Var.setTag(1);
                    }
                } else if (!z3) {
                    this.G1 = true;
                    ky0Var.setTag(null);
                }
            }
            if (V0()) {
                boolean z4 = this instanceof ao0;
                Drawable drawable = this.s0;
                if (!z4) {
                    drawable.setBounds(0, i5, view.getMeasuredWidth(), view.getMeasuredHeight());
                } else {
                    drawable.setBounds(-gl.M(6.0f), i5, gl.M(6.0f) + view.getMeasuredWidth(), view.getMeasuredHeight());
                }
                G0();
                this.s0.draw(canvas);
                if (this.x1 && f4 > 0.0f) {
                    int M2 = gl.M(36.0f);
                    int M3 = gl.M(20.0f) + i5;
                    RectF rectF = this.z1;
                    rectF.set((view.getMeasuredWidth() - M2) / 2.0f, M3, (view.getMeasuredWidth() + M2) / 2.0f, gl.M(4.0f) + M3);
                    pqb.s0.setColor(pqb.v0(pqb.zj, this.J0));
                    pqb.s0.setAlpha((int) (paint.getAlpha() * f4));
                    canvas.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), pqb.s0);
                }
            }
            N0(canvas, i5);
        }
    }

    public final void T0() {
        l99 l99Var = this.n1;
        if (l99Var != null && this.m1 != null && l99Var.getChildCount() > 0) {
            View view = null;
            int i = -1;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < l99Var.getChildCount(); i3++) {
                View childAt = l99Var.getChildAt(i3);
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
        this.A1 = currentActionBarHeight + gl.m;
        this.C1 = gl.M(16.0f);
        this.D1 = gl.M(-20.0f);
        this.H1 = new lm(this.b, 0L, 350L, t43.h);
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
        ky0 ky0Var = this.o1;
        if (ky0Var != null && ky0Var.getTag() != null) {
            gl.m3(this, L0());
            return;
        }
        e eVar = this.r1;
        if (eVar != null) {
            gl.m3(this, eVar.isLightStatusBar());
        }
    }

    public void X0() {
        ky0 ky0Var = this.o1;
        if (ky0Var != null) {
            ky0Var.setTitle(K0());
        }
    }

    public final void Y0() {
        ky0 ky0Var = this.o1;
        if (ky0Var != null && !TextUtils.equals(K0(), ky0Var.getTitle())) {
            ky0Var.N(K0(), false, 350L, t43.h);
        }
    }

    @Override
    public void e0() {
        P0(this.N1);
        G0();
    }

    @Override
    public final boolean f() {
        ky0 ky0Var = this.o1;
        if (ky0Var != null && ky0Var.getTag() != null) {
            return L0();
        }
        e eVar = this.r1;
        if (eVar != null) {
            return eVar.isLightStatusBar();
        }
        return L0();
    }

    public void M0(float f) {
    }

    public void P0(float f) {
    }

    public void Q0(jpa jpaVar) {
    }

    public void N0(Canvas canvas, int i) {
    }

    public void O0(int i, int i2) {
    }

    public oy0(org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, defpackage.kqb r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy0.<init>(org.telegram.ui.ActionBar.e, boolean, boolean, kqb):void");
    }

    public oy0(android.content.Context r2, org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, defpackage.kqb r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy0.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, boolean, kqb):void");
    }

    public oy0(int r2, defpackage.kqb r3, android.content.Context r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy0.<init>(int, kqb, android.content.Context, boolean):void");
    }

    public oy0(android.content.Context r2, org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, int r6, defpackage.kqb r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy0.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, boolean, int, kqb):void");
    }

    public oy0(defpackage.kqb r3, android.content.Context r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy0.<init>(kqb, android.content.Context, boolean):void");
    }

    public oy0(org.telegram.ui.ActionBar.e r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oy0.<init>(org.telegram.ui.ActionBar.e, boolean):void");
    }
}
