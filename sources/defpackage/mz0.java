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
public abstract class mz0 extends ly0 {
    public static final int N1 = 0;
    public int A1;
    public boolean B1;
    public boolean C1;
    public um D1;
    public boolean E1;
    public boolean F1;
    public pv3 G1;
    public boolean H1;
    public boolean I1;
    public float J1;
    public int K1;
    public int L1;
    public int M1;
    public final Drawable h1;
    public final ms i1;
    public final td9 j1;
    public final iz0 k1;
    public boolean l1;
    public int m1;
    public final e n1;
    public final boolean o1;
    public final gz0 p1;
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

    public mz0(Context context, e eVar, lz0 lz0Var) {
        super(lz0Var.b, lz0Var.g, context, lz0Var.a);
        gz0 gz0Var;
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
        boolean z = lz0Var.c;
        boolean z2 = lz0Var.d;
        boolean z3 = lz0Var.e;
        int i = lz0Var.f;
        this.n1 = eVar;
        this.o1 = z;
        this.h1 = context.getDrawable(2131231243).mutate();
        if (z2) {
            gz0 gz0Var2 = new gz0(this, context, z3, z);
            this.p1 = gz0Var2;
            gz0Var = gz0Var2;
        } else {
            gz0Var = new hz0(this, context, z3, z);
        }
        td9 C0 = C0(context);
        this.j1 = C0;
        ms msVar = new ms((byte) 1);
        this.i1 = msVar;
        if (z3) {
            msVar.k1(true);
        }
        C0.setLayoutManager(msVar);
        gz0 gz0Var3 = this.p1;
        if (gz0Var3 != null) {
            gz0Var3.setBottomSheetContainerView(this.c);
            this.p1.setTargetListView(C0);
        }
        if (z) {
            C0.setHasFixedSize(true);
            C0.setAdapter(B0(C0));
            this.N = gz0Var;
            gz0Var.addView(C0, j0f.c(-2.0f, -1));
        } else {
            C0.setAdapter(new kz0(this, B0(C0), context));
            this.b = gz0Var;
            iz0 iz0Var = new iz0(this, context, gz0Var);
            this.k1 = iz0Var;
            jwb.h(lvb.h5, this.H0, iz0Var);
            jwb.l(iz0Var, 5, lvb.G6, this.H0);
            jwb.l(iz0Var, 3, lvb.z8, this.H0);
            iz0Var.setBackButtonImage(2131231246);
            jwb.l(iz0Var, 1, lvb.y8, this.H0);
            iz0Var.setCastShadows(true);
            iz0Var.setTitle(E0());
            iz0Var.setActionBarMenuOnItemClick(new s8(this, (byte) 11));
            gz0Var.addView(C0);
            gz0Var.addView(iz0Var, j0f.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
            C0.j(new y(gz0Var, (byte) 9));
        }
        if (i == 2) {
            O0();
        }
        K0(gz0Var);
        Q0();
    }

    public final void A0() {
        pc pcVar = this.Y;
        if (pcVar != null && this.b != null && this.q0 != null && P0() && !this.o1) {
            Rect bounds = this.q0.getBounds();
            if (this.b.getMeasuredWidth() >= this.c.getMeasuredWidth()) {
                pcVar.c(((this.b.getMeasuredHeight() - bounds.top) - pl.M(30.0f)) - ((int) this.b.getTranslationY()));
            } else {
                pcVar.c(0);
            }
        }
    }

    public sd9 B0(td9 td9Var) {
        return new my0(this, (byte) 6);
    }

    public td9 C0(Context context) {
        return new su(this, context, this.H0, (byte) 2);
    }

    public int D0() {
        return pl.M(56.0f);
    }

    public CharSequence E0() {
        return ag6.M0(2131743825, null);
    }

    public final boolean F0() {
        if (mo2.h(lvb.v0(lvb.h5, this.H0)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void L0(Canvas canvas, FrameLayout frameLayout) {
        int i = this.M1;
        Drawable drawable = this.h1;
        iz0 iz0Var = this.k1;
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
            if (iz0Var != null && iz0Var.getVisibility() == 0 && iz0Var.getAlpha() != 0.0f && this.s1 != 0.0f) {
                drawable.setBounds(this.s0, iz0Var.getBottom(), frameLayout.getMeasuredWidth() - this.s0, drawable.getIntrinsicHeight() + iz0Var.getBottom());
                drawable.setAlpha((int) (iz0Var.getAlpha() * 255.0f * this.s1));
                drawable.draw(canvas);
                if (drawable.getAlpha() < 255) {
                    frameLayout.invalidate();
                }
            }
            this.l1 = true;
        } else if (i == 2 && ((int) (this.s1 * 255.0f)) != 0 && this.r1) {
            drawable.setBounds(this.s0, iz0Var.getBottom() + ((int) iz0Var.getTranslationY()), frameLayout.getMeasuredWidth() - this.s0, drawable.getIntrinsicHeight() + iz0Var.getBottom() + ((int) iz0Var.getTranslationY()));
            drawable.setAlpha((int) (this.s1 * 255.0f));
            drawable.draw(canvas);
        }
        if (this.I1) {
            canvas.restore();
            this.I1 = false;
        }
    }

    public void M0(Canvas canvas, View view) {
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
            td9 td9Var = this.j1;
            if (z2) {
                int height = td9Var.getHeight();
                for (int i3 = 0; i3 < td9Var.getChildCount(); i3++) {
                    View childAt = td9Var.getChildAt(i3);
                    int S = RecyclerView.S(childAt);
                    if (S != -1 && S != td9Var.getAdapter().b() - 1) {
                        int top = childAt.getTop();
                        if (this.E1) {
                            i2 = (int) childAt.getTranslationY();
                        } else {
                            i2 = 0;
                        }
                        height = Math.min(height, top + i2);
                    }
                }
                i = height - pl.M(16.0f);
            } else {
                ue9 L = td9Var.L(0);
                int i4 = -pl.M(16.0f);
                if (L != null) {
                    View view2 = L.a;
                    i4 = view2.getBottom() - pl.M(16.0f);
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
                i5 -= pl.M(f2);
            }
            float f3 = i5;
            this.J1 = f3;
            J0(f3);
            int i6 = this.M1;
            float f4 = 1.0f;
            iz0 iz0Var = this.k1;
            if (i6 == 1) {
                float M = 1.0f - ((pl.M(16.0f) + i5) / D0());
                if (M < 0.0f) {
                    M = 0.0f;
                }
                if (M != 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                pl.V3(iz0Var, z, 1.0f, true, this.l1);
            } else if (i6 == 2) {
                float max = Math.max(((pl.M(8.0f) + (i5 - this.A1)) + this.y1) - pl.m, 0.0f);
                um umVar = this.D1;
                if (max == 0.0f) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float e = umVar.e(false, f);
                if (e != 0.0f && e != 1.0f) {
                    canvas.save();
                    canvas.clipRect(0.0f, max, this.b.getMeasuredWidth(), this.b.getMeasuredHeight());
                    this.I1 = true;
                }
                this.s1 = e;
                f4 = pl.T1(1.0f, 0.5f, e);
                iz0Var.e.setAlpha(e);
                G0(e);
                iz0Var.e.setScaleX(e);
                iz0Var.e.setPivotY(imageView.getMeasuredHeight() / 2.0f);
                iz0Var.e.setScaleY(e);
                gta titleTextView = iz0Var.getTitleTextView();
                titleTextView.setTranslationX(pl.T1(pl.M(21.0f) - titleTextView.getLeft(), 0.0f, e) + 0.0f);
                if (this.H1) {
                    titleTextView.setTranslationX(((iz0Var.getMeasuredWidth() - titleTextView.getTextWidth()) / 2.0f) - titleTextView.getLeft());
                }
                iz0Var.setTranslationY(max);
                i5 -= pl.W1(e, 0, pl.M(13.0f) + (((this.w1 - this.x1) - this.y1) - this.z1));
                iz0Var.getBackground().setBounds(0, pl.W1(e, iz0Var.getHeight(), 0), iz0Var.getWidth(), iz0Var.getHeight());
                int i7 = (e > 0.5f ? 1 : (e == 0.5f ? 0 : -1));
                boolean z3 = this.C1;
                if (i7 > 0) {
                    if (z3) {
                        this.C1 = false;
                        iz0Var.setTag(1);
                    }
                } else if (!z3) {
                    this.C1 = true;
                    iz0Var.setTag(null);
                }
            }
            if (P0()) {
                boolean z4 = this instanceof yo0;
                Drawable drawable = this.q0;
                if (!z4) {
                    drawable.setBounds(0, i5, view.getMeasuredWidth(), view.getMeasuredHeight());
                } else {
                    drawable.setBounds(-pl.M(6.0f), i5, pl.M(6.0f) + view.getMeasuredWidth(), view.getMeasuredHeight());
                }
                A0();
                this.q0.draw(canvas);
                if (this.t1 && f4 > 0.0f) {
                    int M2 = pl.M(36.0f);
                    int M3 = pl.M(20.0f) + i5;
                    RectF rectF = this.v1;
                    rectF.set((view.getMeasuredWidth() - M2) / 2.0f, M3, (view.getMeasuredWidth() + M2) / 2.0f, pl.M(4.0f) + M3);
                    lvb.s0.setColor(lvb.v0(lvb.zj, this.H0));
                    lvb.s0.setAlpha((int) (paint.getAlpha() * f4));
                    canvas.drawRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), lvb.s0);
                }
            }
            H0(canvas, i5);
        }
    }

    public final void N0() {
        td9 td9Var = this.j1;
        if (td9Var != null && this.i1 != null && td9Var.getChildCount() > 0) {
            View view = null;
            int i = -1;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < td9Var.getChildCount(); i3++) {
                View childAt = td9Var.getChildAt(i3);
                int S = RecyclerView.S(childAt);
                if (S >= 0 && childAt.getTop() < i2) {
                    i2 = childAt.getTop();
                    view = childAt;
                    i = S;
                }
            }
            if (view != null) {
                this.K1 = i;
                this.L1 = this.b.getTop() + view.getTop();
                this.e1 = System.currentTimeMillis() + 80;
            }
        }
    }

    public final void O0() {
        if (this.o1) {
            return;
        }
        this.M1 = 2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        this.x1 = currentActionBarHeight;
        this.w1 = currentActionBarHeight + pl.m;
        this.y1 = pl.M(16.0f);
        this.z1 = pl.M(-20.0f);
        this.D1 = new um(this.b, 0L, 350L, j63.h);
        this.k1.e.setPivotX(0.0f);
        this.j1.setClipToPadding(true);
    }

    public boolean P0() {
        return true;
    }

    public final void Q0() {
        if (this.f1 != null) {
            LaunchActivity.H1.H(true, true, true);
            return;
        }
        iz0 iz0Var = this.k1;
        if (iz0Var != null && iz0Var.getTag() != null) {
            pl.n3(this, F0());
            return;
        }
        e eVar = this.n1;
        if (eVar != null) {
            pl.n3(this, eVar.isLightStatusBar());
        }
    }

    public void R0() {
        iz0 iz0Var = this.k1;
        if (iz0Var != null) {
            iz0Var.setTitle(E0());
        }
    }

    public final void S0() {
        iz0 iz0Var = this.k1;
        if (iz0Var != null && !TextUtils.equals(E0(), iz0Var.getTitle())) {
            iz0Var.R(E0(), false, 350L, j63.h);
        }
    }

    @Override
    public void b0() {
        J0(this.J1);
        A0();
    }

    @Override
    public final boolean f() {
        iz0 iz0Var = this.k1;
        if (iz0Var != null && iz0Var.getTag() != null) {
            return F0();
        }
        e eVar = this.n1;
        if (eVar != null) {
            return eVar.isLightStatusBar();
        }
        return F0();
    }

    public final void y0() {
        td9 td9Var = this.j1;
        if (td9Var != null && td9Var.getLayoutManager() != null && this.K1 >= 0) {
            int top = (this.L1 - this.b.getTop()) - td9Var.getPaddingTop();
            if (td9Var.getLayoutManager() instanceof g96) {
                ((g96) td9Var.getLayoutManager()).g1(this.K1, top);
            }
            this.K1 = -1;
        }
    }

    @Override
    public boolean z() {
        return false;
    }

    public boolean z0(View view, float f, float f2) {
        return true;
    }

    public void G0(float f) {
    }

    public void J0(float f) {
    }

    public void K0(bua buaVar) {
    }

    public void H0(Canvas canvas, int i) {
    }

    public void I0(int i, int i2) {
    }

    public mz0(org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, defpackage.hvb r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mz0.<init>(org.telegram.ui.ActionBar.e, boolean, boolean, hvb):void");
    }

    public mz0(android.content.Context r2, org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, defpackage.hvb r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mz0.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, boolean, hvb):void");
    }

    public mz0(int r2, defpackage.hvb r3, android.content.Context r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mz0.<init>(int, hvb, android.content.Context, boolean):void");
    }

    public mz0(android.content.Context r2, org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, int r6, defpackage.hvb r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mz0.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, boolean, int, hvb):void");
    }

    public mz0(defpackage.hvb r3, android.content.Context r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mz0.<init>(hvb, android.content.Context, boolean):void");
    }

    public mz0(org.telegram.ui.ActionBar.e r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mz0.<init>(org.telegram.ui.ActionBar.e, boolean):void");
    }
}
