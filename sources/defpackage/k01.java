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
public abstract class k01 extends jz0 {
    public static final int Q1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public boolean E1;
    public boolean F1;
    public hn G1;
    public boolean H1;
    public boolean I1;
    public zy3 J1;
    public boolean K1;
    public boolean L1;
    public float M1;
    public int N1;
    public int O1;
    public int P1;
    public final Drawable k1;
    public final zs l1;
    public final bn9 m1;
    public final g01 n1;
    public boolean o1;
    public int p1;
    public final e q1;
    public final boolean r1;
    public final e01 s1;
    public float t1;
    public boolean u1;
    public float v1;
    public boolean w1;
    public boolean x1;
    public final RectF y1;
    public int z1;

    public k01(Context context, e eVar, j01 j01Var) {
        super(j01Var.b, j01Var.g, context, j01Var.a);
        e01 e01Var;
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
        boolean z = j01Var.c;
        boolean z2 = j01Var.d;
        boolean z3 = j01Var.e;
        int i = j01Var.f;
        this.q1 = eVar;
        this.r1 = z;
        this.k1 = context.getDrawable(2131231245).mutate();
        if (z2) {
            e01 e01Var2 = new e01(this, context, z3, z);
            this.s1 = e01Var2;
            e01Var = e01Var2;
        } else {
            e01Var = new f01(this, context, z3, z);
        }
        bn9 C0 = C0(context);
        this.m1 = C0;
        zs zsVar = new zs((byte) 1);
        this.l1 = zsVar;
        if (z3) {
            zsVar.k1(true);
        }
        C0.setLayoutManager(zsVar);
        e01 e01Var3 = this.s1;
        if (e01Var3 != null) {
            e01Var3.setBottomSheetContainerView(this.c);
            this.s1.setTargetListView(C0);
        }
        if (z) {
            C0.setHasFixedSize(true);
            C0.setAdapter(B0(C0));
            this.Q = e01Var;
            e01Var.addView(C0, zdf.c(-2.0f, -1));
        } else {
            C0.setAdapter(new i01(this, B0(C0), context));
            this.b = e01Var;
            g01 g01Var = new g01(this, context, e01Var);
            this.n1 = g01Var;
            m7c.h(j6c.b5, this.K0, g01Var);
            m7c.l(g01Var, 5, j6c.A6, this.K0);
            m7c.l(g01Var, 3, j6c.t8, this.K0);
            g01Var.setBackButtonImage(2131231248);
            m7c.l(g01Var, 1, j6c.s8, this.K0);
            g01Var.setCastShadows(true);
            g01Var.setTitle(E0());
            g01Var.setActionBarMenuOnItemClick(new u8(this, (byte) 12));
            e01Var.addView(C0);
            e01Var.addView(g01Var, zdf.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
            C0.l(new x(e01Var, (byte) 9));
        }
        if (i == 2) {
            O0();
        }
        K0(e01Var);
        Q0();
    }

    public final void A0() {
        sc scVar = this.b0;
        if (scVar != null && this.b != null && this.t0 != null && P0() && !this.r1) {
            Rect bounds = this.t0.getBounds();
            if (this.b.getMeasuredWidth() >= this.c.getMeasuredWidth()) {
                scVar.d(((this.b.getMeasuredHeight() - bounds.top) - cm.M(30.0f)) - ((int) this.b.getTranslationY()));
            } else {
                scVar.d(0);
            }
        }
    }

    public an9 B0(bn9 bn9Var) {
        return new kz0(this, (byte) 0);
    }

    public bn9 C0(Context context) {
        return new ev(this, context, this.K0, (byte) 2);
    }

    public int D0() {
        return cm.M(56.0f);
    }

    public CharSequence E0() {
        return on6.M0(2131753275, null);
    }

    public final boolean F0() {
        if (lq2.h(j6c.u0(j6c.b5, this.K0)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void L0(Canvas canvas, FrameLayout frameLayout) {
        int i = this.P1;
        Drawable drawable = this.k1;
        g01 g01Var = this.n1;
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
            if (g01Var != null && g01Var.getVisibility() == 0 && g01Var.getAlpha() != 0.0f && this.v1 != 0.0f) {
                drawable.setBounds(this.v0, g01Var.getBottom(), frameLayout.getMeasuredWidth() - this.v0, drawable.getIntrinsicHeight() + g01Var.getBottom());
                drawable.setAlpha((int) (g01Var.getAlpha() * 255.0f * this.v1));
                drawable.draw(canvas);
                if (drawable.getAlpha() < 255) {
                    frameLayout.invalidate();
                }
            }
            this.o1 = true;
        } else if (i == 2 && ((int) (this.v1 * 255.0f)) != 0 && this.u1) {
            drawable.setBounds(this.v0, g01Var.getBottom() + ((int) g01Var.getTranslationY()), frameLayout.getMeasuredWidth() - this.v0, drawable.getIntrinsicHeight() + g01Var.getBottom() + ((int) g01Var.getTranslationY()));
            drawable.setAlpha((int) (this.v1 * 255.0f));
            drawable.draw(canvas);
        }
        if (this.L1) {
            canvas.restore();
            this.L1 = false;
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
        this.L1 = false;
        if (!this.r1) {
            boolean z2 = this.I1;
            bn9 bn9Var = this.m1;
            if (z2) {
                int height = bn9Var.getHeight();
                for (int i3 = 0; i3 < bn9Var.getChildCount(); i3++) {
                    View childAt = bn9Var.getChildAt(i3);
                    int U = RecyclerView.U(childAt);
                    if (U != -1 && U != bn9Var.getAdapter().b() - 1) {
                        int top = childAt.getTop();
                        if (this.H1) {
                            i2 = (int) childAt.getTranslationY();
                        } else {
                            i2 = 0;
                        }
                        height = Math.min(height, top + i2);
                    }
                }
                i = height - cm.M(16.0f);
            } else {
                co9 N = bn9Var.N(0);
                int i4 = -cm.M(16.0f);
                if (N != null) {
                    View view2 = N.a;
                    i4 = view2.getBottom() - cm.M(16.0f);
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
                i5 -= cm.M(f2);
            }
            float f3 = i5;
            this.M1 = f3;
            J0(f3);
            int i6 = this.P1;
            float f4 = 1.0f;
            g01 g01Var = this.n1;
            if (i6 == 1) {
                float M = 1.0f - ((cm.M(16.0f) + i5) / D0());
                if (M < 0.0f) {
                    M = 0.0f;
                }
                if (M != 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                cm.W3(g01Var, z, 1.0f, true, this.o1);
            } else if (i6 == 2) {
                float max = Math.max(((cm.M(8.0f) + (i5 - this.D1)) + this.B1) - cm.m, 0.0f);
                hn hnVar = this.G1;
                if (max == 0.0f) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float e = hnVar.e(false, f);
                if (e != 0.0f && e != 1.0f) {
                    canvas.save();
                    canvas.clipRect(0.0f, max, this.b.getMeasuredWidth(), this.b.getMeasuredHeight());
                    this.L1 = true;
                }
                this.v1 = e;
                f4 = cm.U1(1.0f, 0.5f, e);
                g01Var.e.setAlpha(e);
                G0(e);
                g01Var.e.setScaleX(e);
                g01Var.e.setPivotY(imageView.getMeasuredHeight() / 2.0f);
                g01Var.e.setScaleY(e);
                t3b titleTextView = g01Var.getTitleTextView();
                titleTextView.setTranslationX(cm.U1(cm.M(21.0f) - titleTextView.getLeft(), 0.0f, e) + 0.0f);
                if (this.K1) {
                    titleTextView.setTranslationX(((g01Var.getMeasuredWidth() - titleTextView.getTextWidth()) / 2.0f) - titleTextView.getLeft());
                }
                g01Var.setTranslationY(max);
                i5 -= cm.X1(e, 0, cm.M(13.0f) + (((this.z1 - this.A1) - this.B1) - this.C1));
                g01Var.getBackground().setBounds(0, cm.X1(e, g01Var.getHeight(), 0), g01Var.getWidth(), g01Var.getHeight());
                int i7 = (e > 0.5f ? 1 : (e == 0.5f ? 0 : -1));
                boolean z3 = this.F1;
                if (i7 > 0) {
                    if (z3) {
                        this.F1 = false;
                        g01Var.setTag(1);
                    }
                } else if (!z3) {
                    this.F1 = true;
                    g01Var.setTag(null);
                }
            }
            if (P0()) {
                boolean z4 = this instanceof zp0;
                Drawable drawable = this.t0;
                if (!z4) {
                    drawable.setBounds(0, i5, view.getMeasuredWidth(), view.getMeasuredHeight());
                } else {
                    drawable.setBounds(-cm.M(6.0f), i5, cm.M(6.0f) + view.getMeasuredWidth(), view.getMeasuredHeight());
                }
                A0();
                this.t0.draw(canvas);
                if (this.w1 && f4 > 0.0f) {
                    int M2 = cm.M(36.0f);
                    int M3 = cm.M(20.0f) + i5;
                    RectF rectF = this.y1;
                    rectF.set((view.getMeasuredWidth() - M2) / 2.0f, M3, (view.getMeasuredWidth() + M2) / 2.0f, cm.M(4.0f) + M3);
                    j6c.q0.setColor(j6c.u0(j6c.rj, this.K0));
                    j6c.q0.setAlpha((int) (paint.getAlpha() * f4));
                    canvas.drawRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), j6c.q0);
                }
            }
            H0(canvas, i5);
        }
    }

    public final void N0() {
        bn9 bn9Var = this.m1;
        if (bn9Var != null && this.l1 != null && bn9Var.getChildCount() > 0) {
            View view = null;
            int i = -1;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < bn9Var.getChildCount(); i3++) {
                View childAt = bn9Var.getChildAt(i3);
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

    public final void O0() {
        if (this.r1) {
            return;
        }
        this.P1 = 2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        this.A1 = currentActionBarHeight;
        this.z1 = currentActionBarHeight + cm.m;
        this.B1 = cm.M(16.0f);
        this.C1 = cm.M(-20.0f);
        this.G1 = new hn(this.b, 0L, 350L, i83.h);
        this.n1.e.setPivotX(0.0f);
        this.m1.setClipToPadding(true);
    }

    public boolean P0() {
        return true;
    }

    public final void Q0() {
        if (this.i1 != null) {
            LaunchActivity.L1.G(true, true, true);
            return;
        }
        g01 g01Var = this.n1;
        if (g01Var != null && g01Var.getTag() != null) {
            cm.o3(this, F0());
            return;
        }
        e eVar = this.q1;
        if (eVar != null) {
            cm.o3(this, eVar.isLightStatusBar());
        }
    }

    public void R0() {
        g01 g01Var = this.n1;
        if (g01Var != null) {
            g01Var.setTitle(E0());
        }
    }

    public final void S0() {
        g01 g01Var = this.n1;
        if (g01Var != null && !TextUtils.equals(E0(), g01Var.getTitle())) {
            g01Var.Q(E0(), false, 350L, i83.h);
        }
    }

    @Override
    public void a0() {
        J0(this.M1);
        A0();
    }

    @Override
    public final boolean f() {
        g01 g01Var = this.n1;
        if (g01Var != null && g01Var.getTag() != null) {
            return F0();
        }
        e eVar = this.q1;
        if (eVar != null) {
            return eVar.isLightStatusBar();
        }
        return F0();
    }

    public final void x0() {
        bn9 bn9Var = this.m1;
        if (bn9Var != null && bn9Var.getLayoutManager() != null && this.N1 >= 0) {
            int top = (this.O1 - this.b.getTop()) - bn9Var.getPaddingTop();
            if (bn9Var.getLayoutManager() instanceof ug6) {
                ((ug6) bn9Var.getLayoutManager()).g1(this.N1, top);
            }
            this.N1 = -1;
        }
    }

    public boolean y0(View view, float f, float f2) {
        return true;
    }

    @Override
    public boolean z() {
        return false;
    }

    public void G0(float f) {
    }

    public void J0(float f) {
    }

    public void K0(l4b l4bVar) {
    }

    public void H0(Canvas canvas, int i) {
    }

    public void I0(int i, int i2) {
    }

    public k01(org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, defpackage.f6c r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k01.<init>(org.telegram.ui.ActionBar.e, boolean, boolean, f6c):void");
    }

    public k01(android.content.Context r2, org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, defpackage.f6c r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k01.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, boolean, f6c):void");
    }

    public k01(int r2, defpackage.f6c r3, android.content.Context r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k01.<init>(int, f6c, android.content.Context, boolean):void");
    }

    public k01(android.content.Context r2, org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, int r6, defpackage.f6c r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k01.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, boolean, int, f6c):void");
    }

    public k01(defpackage.f6c r3, android.content.Context r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k01.<init>(f6c, android.content.Context, boolean):void");
    }

    public k01(org.telegram.ui.ActionBar.e r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k01.<init>(org.telegram.ui.ActionBar.e, boolean):void");
    }
}
