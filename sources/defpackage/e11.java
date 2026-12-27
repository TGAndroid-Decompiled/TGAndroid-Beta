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
public abstract class e11 extends d01 {
    public static final int Q1 = 0;
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public boolean E1;
    public boolean F1;
    public go G1;
    public boolean H1;
    public boolean I1;
    public b04 J1;
    public boolean K1;
    public boolean L1;
    public float M1;
    public int N1;
    public int O1;
    public int P1;
    public final Drawable k1;
    public final yt l1;
    public final oo9 m1;
    public final a11 n1;
    public boolean o1;
    public int p1;
    public final e q1;
    public final boolean r1;
    public final y01 s1;
    public float t1;
    public boolean u1;
    public float v1;
    public boolean w1;
    public boolean x1;
    public final RectF y1;
    public int z1;

    public e11(Context context, e eVar, d11 d11Var) {
        super(d11Var.b, d11Var.g, context, d11Var.a);
        y01 y01Var;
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
        boolean z = d11Var.c;
        boolean z2 = d11Var.d;
        boolean z3 = d11Var.e;
        int i = d11Var.f;
        this.q1 = eVar;
        this.r1 = z;
        this.k1 = context.getDrawable(2131231246).mutate();
        if (z2) {
            y01 y01Var2 = new y01(this, context, z3, z);
            this.s1 = y01Var2;
            y01Var = y01Var2;
        } else {
            y01Var = new z01(this, context, z3, z);
        }
        oo9 D0 = D0(context);
        this.m1 = D0;
        yt ytVar = new yt((byte) 1);
        this.l1 = ytVar;
        if (z3) {
            ytVar.k1(true);
        }
        D0.setLayoutManager(ytVar);
        y01 y01Var3 = this.s1;
        if (y01Var3 != null) {
            y01Var3.setBottomSheetContainerView(this.c);
            this.s1.setTargetListView(D0);
        }
        if (z) {
            D0.setHasFixedSize(true);
            D0.setAdapter(C0(D0));
            this.Q = y01Var;
            y01Var.addView(D0, tzg.c(-2.0f, -1));
        } else {
            D0.setAdapter(new c11(this, C0(D0), context));
            this.b = y01Var;
            a11 a11Var = new a11(this, context, y01Var);
            this.n1 = a11Var;
            qsd.h(ord.b5, this.K0, a11Var);
            qsd.l(a11Var, 5, ord.A6, this.K0);
            qsd.l(a11Var, 3, ord.t8, this.K0);
            a11Var.setBackButtonImage(2131231249);
            qsd.l(a11Var, 1, ord.s8, this.K0);
            a11Var.setCastShadows(true);
            a11Var.setTitle(F0());
            a11Var.setActionBarMenuOnItemClick(new u8(this, (byte) 12));
            y01Var.addView(D0);
            y01Var.addView(a11Var, tzg.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
            D0.l(new x(y01Var, (byte) 10));
        }
        if (i == 2) {
            P0();
        }
        L0(y01Var);
        R0();
    }

    public boolean A0(View view, float f, float f2) {
        return true;
    }

    public final void B0() {
        ud udVar = this.b0;
        if (udVar != null && this.b != null && this.t0 != null && Q0() && !this.r1) {
            Rect bounds = this.t0.getBounds();
            if (this.b.getMeasuredWidth() >= this.c.getMeasuredWidth()) {
                udVar.d(((this.b.getMeasuredHeight() - bounds.top) - an.M(30.0f)) - ((int) this.b.getTranslationY()));
            } else {
                udVar.d(0);
            }
        }
    }

    public no9 C0(oo9 oo9Var) {
        return new zc(this, (byte) 1);
    }

    public oo9 D0(Context context) {
        return new cw(this, context, this.K0, (byte) 2);
    }

    public int E0() {
        return an.M(56.0f);
    }

    public CharSequence F0() {
        return qo6.M0(2131753243, null);
    }

    public final boolean G0() {
        if (gr2.h(ord.u0(ord.b5, this.K0)) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void M0(Canvas canvas, FrameLayout frameLayout) {
        int i = this.P1;
        Drawable drawable = this.k1;
        a11 a11Var = this.n1;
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
            if (a11Var != null && a11Var.getVisibility() == 0 && a11Var.getAlpha() != 0.0f && this.v1 != 0.0f) {
                drawable.setBounds(this.v0, a11Var.getBottom(), frameLayout.getMeasuredWidth() - this.v0, drawable.getIntrinsicHeight() + a11Var.getBottom());
                drawable.setAlpha((int) (a11Var.getAlpha() * 255.0f * this.v1));
                drawable.draw(canvas);
                if (drawable.getAlpha() < 255) {
                    frameLayout.invalidate();
                }
            }
            this.o1 = true;
        } else if (i == 2 && ((int) (this.v1 * 255.0f)) != 0 && this.u1) {
            drawable.setBounds(this.v0, a11Var.getBottom() + ((int) a11Var.getTranslationY()), frameLayout.getMeasuredWidth() - this.v0, drawable.getIntrinsicHeight() + a11Var.getBottom() + ((int) a11Var.getTranslationY()));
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
            oo9 oo9Var = this.m1;
            if (z2) {
                int height = oo9Var.getHeight();
                for (int i3 = 0; i3 < oo9Var.getChildCount(); i3++) {
                    View childAt = oo9Var.getChildAt(i3);
                    int U = RecyclerView.U(childAt);
                    if (U != -1 && U != oo9Var.getAdapter().b() - 1) {
                        int top = childAt.getTop();
                        if (this.H1) {
                            i2 = (int) childAt.getTranslationY();
                        } else {
                            i2 = 0;
                        }
                        height = Math.min(height, top + i2);
                    }
                }
                i = height - an.M(16.0f);
            } else {
                pp9 N = oo9Var.N(0);
                int i4 = -an.M(16.0f);
                if (N != null) {
                    View view2 = N.a;
                    i4 = view2.getBottom() - an.M(16.0f);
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
                i5 -= an.M(f2);
            }
            float f3 = i5;
            this.M1 = f3;
            K0(f3);
            int i6 = this.P1;
            float f4 = 1.0f;
            a11 a11Var = this.n1;
            if (i6 == 1) {
                float M = 1.0f - ((an.M(16.0f) + i5) / E0());
                if (M < 0.0f) {
                    M = 0.0f;
                }
                if (M != 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                an.Y3(a11Var, z, 1.0f, true, this.o1);
            } else if (i6 == 2) {
                float max = Math.max(((an.M(8.0f) + (i5 - this.D1)) + this.B1) - an.m, 0.0f);
                go goVar = this.G1;
                if (max == 0.0f) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                float f5 = goVar.f(false, f);
                if (f5 != 0.0f && f5 != 1.0f) {
                    canvas.save();
                    canvas.clipRect(0.0f, max, this.b.getMeasuredWidth(), this.b.getMeasuredHeight());
                    this.L1 = true;
                }
                this.v1 = f5;
                f4 = an.V1(1.0f, 0.5f, f5);
                a11Var.e.setAlpha(f5);
                H0(f5);
                a11Var.e.setScaleX(f5);
                a11Var.e.setPivotY(imageView.getMeasuredHeight() / 2.0f);
                a11Var.e.setScaleY(f5);
                i5b titleTextView = a11Var.getTitleTextView();
                titleTextView.setTranslationX(an.V1(an.M(21.0f) - titleTextView.getLeft(), 0.0f, f5) + 0.0f);
                if (this.K1) {
                    titleTextView.setTranslationX(((a11Var.getMeasuredWidth() - titleTextView.getTextWidth()) / 2.0f) - titleTextView.getLeft());
                }
                a11Var.setTranslationY(max);
                i5 -= an.Y1(f5, 0, an.M(13.0f) + (((this.z1 - this.A1) - this.B1) - this.C1));
                a11Var.getBackground().setBounds(0, an.Y1(f5, a11Var.getHeight(), 0), a11Var.getWidth(), a11Var.getHeight());
                int i7 = (f5 > 0.5f ? 1 : (f5 == 0.5f ? 0 : -1));
                boolean z3 = this.F1;
                if (i7 > 0) {
                    if (z3) {
                        this.F1 = false;
                        a11Var.setTag(1);
                    }
                } else if (!z3) {
                    this.F1 = true;
                    a11Var.setTag(null);
                }
            }
            if (Q0()) {
                boolean z4 = this instanceof vq0;
                Drawable drawable = this.t0;
                if (!z4) {
                    drawable.setBounds(0, i5, view.getMeasuredWidth(), view.getMeasuredHeight());
                } else {
                    drawable.setBounds(-an.M(6.0f), i5, an.M(6.0f) + view.getMeasuredWidth(), view.getMeasuredHeight());
                }
                B0();
                this.t0.draw(canvas);
                if (this.w1 && f4 > 0.0f) {
                    int M2 = an.M(36.0f);
                    int M3 = an.M(20.0f) + i5;
                    RectF rectF = this.y1;
                    rectF.set((view.getMeasuredWidth() - M2) / 2.0f, M3, (view.getMeasuredWidth() + M2) / 2.0f, an.M(4.0f) + M3);
                    ord.q0.setColor(ord.u0(ord.rj, this.K0));
                    ord.q0.setAlpha((int) (paint.getAlpha() * f4));
                    canvas.drawRoundRect(rectF, an.M(2.0f), an.M(2.0f), ord.q0);
                }
            }
            I0(canvas, i5);
        }
    }

    public final void O0() {
        oo9 oo9Var = this.m1;
        if (oo9Var != null && this.l1 != null && oo9Var.getChildCount() > 0) {
            View view = null;
            int i = -1;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < oo9Var.getChildCount(); i3++) {
                View childAt = oo9Var.getChildAt(i3);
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
        this.z1 = currentActionBarHeight + an.m;
        this.B1 = an.M(16.0f);
        this.C1 = an.M(-20.0f);
        this.G1 = new go(this.b, 0L, 350L, d93.h);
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
        a11 a11Var = this.n1;
        if (a11Var != null && a11Var.getTag() != null) {
            an.q3(this, G0());
            return;
        }
        e eVar = this.q1;
        if (eVar != null) {
            an.q3(this, eVar.isLightStatusBar());
        }
    }

    public void S0() {
        a11 a11Var = this.n1;
        if (a11Var != null) {
            a11Var.setTitle(F0());
        }
    }

    public final void T0() {
        a11 a11Var = this.n1;
        if (a11Var != null && !TextUtils.equals(F0(), a11Var.getTitle())) {
            a11Var.S(F0(), false, 350L, d93.h);
        }
    }

    @Override
    public void b0() {
        K0(this.M1);
        B0();
    }

    @Override
    public final boolean f() {
        a11 a11Var = this.n1;
        if (a11Var != null && a11Var.getTag() != null) {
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
        oo9 oo9Var = this.m1;
        if (oo9Var != null && oo9Var.getLayoutManager() != null && this.N1 >= 0) {
            int top = (this.O1 - this.b.getTop()) - oo9Var.getPaddingTop();
            if (oo9Var.getLayoutManager() instanceof xh6) {
                ((xh6) oo9Var.getLayoutManager()).g1(this.N1, top);
            }
            this.N1 = -1;
        }
    }

    public void H0(float f) {
    }

    public void K0(float f) {
    }

    public void L0(b6b b6bVar) {
    }

    public void I0(Canvas canvas, int i) {
    }

    public void J0(int i, int i2) {
    }

    public e11(org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, defpackage.krd r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e11.<init>(org.telegram.ui.ActionBar.e, boolean, boolean, krd):void");
    }

    public e11(android.content.Context r2, org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, defpackage.krd r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e11.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, boolean, krd):void");
    }

    public e11(int r2, defpackage.krd r3, android.content.Context r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e11.<init>(int, krd, android.content.Context, boolean):void");
    }

    public e11(android.content.Context r2, org.telegram.ui.ActionBar.e r3, boolean r4, boolean r5, int r6, defpackage.krd r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e11.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, boolean, int, krd):void");
    }

    public e11(int r1, int r2, defpackage.krd r3, android.content.Context r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e11.<init>(int, int, krd, android.content.Context, boolean):void");
    }

    public e11(org.telegram.ui.ActionBar.e r4, boolean r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e11.<init>(org.telegram.ui.ActionBar.e, boolean):void");
    }
}
