package defpackage;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class qq6 extends bwc implements tw7, nb4 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public mnc G;
    public b25 H;
    public FrameLayout I;
    public tq6 J;
    public qm0 K;
    public nq6 L;
    public Integer M;
    public om3 N;
    public b65[] O;
    public int P;
    public int Q;
    public int R;
    public xcd S;
    public boolean T;
    public in5 U;
    public boolean V;
    public final u55 W;
    public final y55 X;
    public final y55 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final mn0 F = new mn0(0, this, a73.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final lq6 b0 = new lq6(this, (byte) 0);

    public qq6() {
        if (Build.VERSION.SDK_INT >= 31) {
            y55 y55Var = new y55(null);
            t41 t41Var = new t41(this, false);
            if (y55Var.c == null) {
                y55Var.c = new dl9(y55Var.b, t41Var);
            }
            this.X = y55Var;
            y55 y55Var2 = new y55(null);
            t41 t41Var2 = new t41(this, true);
            if (y55Var2.c == null) {
                y55Var2.c = new dl9(y55Var2.b, t41Var2);
            }
            this.Y = y55Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new u55();
        this.w = getMessagesController().H3();
        this.x = getMessagesController().w();
        dz dzVar = new dz(this, (byte) 13);
        setBulletinDelegate(dzVar);
        b41.a(this.b, dzVar);
    }

    @Override
    public final e a0(int i) {
        boolean z = this.w;
        if (i == (!z)) {
            if (z) {
                return new su7();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("needPhonebook", true);
            bundle.putBoolean("needFinishFragment", false);
            bundle.putBoolean("hasMainTabs", true);
            return new ContactsActivity(bundle);
        } else if (i == 2) {
            if (this.x) {
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("needFinishFragment", false);
                bundle2.putBoolean("hasMainTabs", true);
                return new ta1(bundle2);
            }
            return new bna(xu2.j("hasMainTabs", true));
        } else if (i == z) {
            om3 om3Var = new om3(xu2.j("hasMainTabs", true));
            this.N = om3Var;
            om3Var.K3 = new zd3(this);
            return om3Var;
        } else if (i != 3) {
            return null;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("user_id", znc.h(this.currentAccount).e());
            bundle3.putBoolean("my_profile", true);
            bundle3.putBoolean("hasMainTabs", true);
            return new ProfileActivity(bundle3, null);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.b5));
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    @Override
    public final boolean canBeginSlide() {
        e c02 = c0();
        if (c02 != null && c02.canBeginSlide()) {
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        super.createView(context);
        tq6 tq6Var = new tq6(context, this.resourceProvider);
        this.J = tq6Var;
        tq6Var.setClipChildren(false);
        this.J.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        this.J.setMaxWidth(bm.M(344.0f));
        b65[] b65VarArr = new b65[6];
        this.O = b65VarArr;
        b65VarArr[0] = b65.c(context, this.resourceProvider, a65.r, 2131748376);
        this.O[1] = b65.c(context, this.resourceProvider, a65.h, 2131747859);
        this.O[2] = b65.c(context, this.resourceProvider, a65.f, 2131748375);
        this.O[3] = b65.c(context, this.resourceProvider, a65.s, 2131745079);
        this.O[4] = b65.c(context, this.resourceProvider, a65.n, 2131748377);
        b65[] b65VarArr2 = this.O;
        k0c k0cVar = this.resourceProvider;
        int i = this.currentAccount;
        b65 b65Var = new b65(context);
        b65Var.a.setText(wi6.M0(2131748374, null));
        b65Var.b.setVisibility(8);
        TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(znc.h(i).e()));
        ad0 ad0Var = new ad0(0, Z1);
        mf0 mf0Var = new mf0(context);
        mf0Var.g(Z1, ad0Var);
        mf0Var.setRoundRadius(bm.M(11.0f));
        b65Var.c = mf0Var;
        b65Var.addView(mf0Var, n6f.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        b65Var.x = p0c.u0(p0c.Ll, k0cVar);
        b65Var.s = p0c.u0(p0c.Jl, k0cVar);
        b65Var.w = p0c.u0(p0c.Kl, k0cVar);
        b65Var.a();
        b65VarArr2[5] = b65Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final qq6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                qq6 qq6Var = this.b;
                switch (b) {
                    case 0:
                        return qq6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = qq6Var.a;
                        if (qq6Var.getParentActivity() == null || qq6Var.getParentActivity() == null || !qq6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((zvc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof su7) {
                                    su7 su7Var = (su7) eVar;
                                    su7Var.presentFragment(new rv7(new gm3(su7Var, (byte) 23)));
                                } else {
                                    i2++;
                                }
                            } else {
                                qq6Var.presentFragment(new rv7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (qq6Var.getParentActivity() == null || qq6Var.getParentActivity() == null) {
                            return false;
                        }
                        g16 K = g16.K(qq6Var, view);
                        K.b(2131232113, wi6.M0(2131747945, null), new lq6(qq6Var, (byte) 5), false);
                        K.b(2131232097, wi6.M0(2131742912, null), new lq6(qq6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = p0c.Z(bm.M(28.0f), qq6Var.getThemedColor(p0c.X5));
                        Z.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), p0c.p1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (qq6Var.getParentActivity() == null || qq6Var.getParentActivity() == null) {
                            return false;
                        }
                        g16 K2 = g16.K(qq6Var, view);
                        K2.b(2131231782, wi6.M0(2131749162, null), new lq6(qq6Var, (byte) 3), false);
                        K2.b(2131232067, wi6.M0(2131748994, null), new lq6(qq6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Z2 = p0c.Z(bm.M(28.0f), qq6Var.getThemedColor(p0c.X5));
                        Z2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), p0c.p1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        qq6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[1].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final qq6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                qq6 qq6Var = this.b;
                switch (b) {
                    case 0:
                        return qq6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = qq6Var.a;
                        if (qq6Var.getParentActivity() == null || qq6Var.getParentActivity() == null || !qq6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((zvc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof su7) {
                                    su7 su7Var = (su7) eVar;
                                    su7Var.presentFragment(new rv7(new gm3(su7Var, (byte) 23)));
                                } else {
                                    i2++;
                                }
                            } else {
                                qq6Var.presentFragment(new rv7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (qq6Var.getParentActivity() == null || qq6Var.getParentActivity() == null) {
                            return false;
                        }
                        g16 K = g16.K(qq6Var, view);
                        K.b(2131232113, wi6.M0(2131747945, null), new lq6(qq6Var, (byte) 5), false);
                        K.b(2131232097, wi6.M0(2131742912, null), new lq6(qq6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = p0c.Z(bm.M(28.0f), qq6Var.getThemedColor(p0c.X5));
                        Z.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), p0c.p1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (qq6Var.getParentActivity() == null || qq6Var.getParentActivity() == null) {
                            return false;
                        }
                        g16 K2 = g16.K(qq6Var, view);
                        K2.b(2131231782, wi6.M0(2131749162, null), new lq6(qq6Var, (byte) 3), false);
                        K2.b(2131232067, wi6.M0(2131748994, null), new lq6(qq6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Z2 = p0c.Z(bm.M(28.0f), qq6Var.getThemedColor(p0c.X5));
                        Z2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), p0c.p1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        qq6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final qq6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                qq6 qq6Var = this.b;
                switch (b) {
                    case 0:
                        return qq6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = qq6Var.a;
                        if (qq6Var.getParentActivity() == null || qq6Var.getParentActivity() == null || !qq6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((zvc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof su7) {
                                    su7 su7Var = (su7) eVar;
                                    su7Var.presentFragment(new rv7(new gm3(su7Var, (byte) 23)));
                                } else {
                                    i2++;
                                }
                            } else {
                                qq6Var.presentFragment(new rv7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (qq6Var.getParentActivity() == null || qq6Var.getParentActivity() == null) {
                            return false;
                        }
                        g16 K = g16.K(qq6Var, view);
                        K.b(2131232113, wi6.M0(2131747945, null), new lq6(qq6Var, (byte) 5), false);
                        K.b(2131232097, wi6.M0(2131742912, null), new lq6(qq6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = p0c.Z(bm.M(28.0f), qq6Var.getThemedColor(p0c.X5));
                        Z.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), p0c.p1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (qq6Var.getParentActivity() == null || qq6Var.getParentActivity() == null) {
                            return false;
                        }
                        g16 K2 = g16.K(qq6Var, view);
                        K2.b(2131231782, wi6.M0(2131749162, null), new lq6(qq6Var, (byte) 3), false);
                        K2.b(2131232067, wi6.M0(2131748994, null), new lq6(qq6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Z2 = p0c.Z(bm.M(28.0f), qq6Var.getThemedColor(p0c.X5));
                        Z2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), p0c.p1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        qq6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final qq6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                qq6 qq6Var = this.b;
                switch (b) {
                    case 0:
                        return qq6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = qq6Var.a;
                        if (qq6Var.getParentActivity() == null || qq6Var.getParentActivity() == null || !qq6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((zvc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof su7) {
                                    su7 su7Var = (su7) eVar;
                                    su7Var.presentFragment(new rv7(new gm3(su7Var, (byte) 23)));
                                } else {
                                    i2++;
                                }
                            } else {
                                qq6Var.presentFragment(new rv7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (qq6Var.getParentActivity() == null || qq6Var.getParentActivity() == null) {
                            return false;
                        }
                        g16 K = g16.K(qq6Var, view);
                        K.b(2131232113, wi6.M0(2131747945, null), new lq6(qq6Var, (byte) 5), false);
                        K.b(2131232097, wi6.M0(2131742912, null), new lq6(qq6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = p0c.Z(bm.M(28.0f), qq6Var.getThemedColor(p0c.X5));
                        Z.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), p0c.p1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (qq6Var.getParentActivity() == null || qq6Var.getParentActivity() == null) {
                            return false;
                        }
                        g16 K2 = g16.K(qq6Var, view);
                        K2.b(2131231782, wi6.M0(2131749162, null), new lq6(qq6Var, (byte) 3), false);
                        K2.b(2131232067, wi6.M0(2131748994, null), new lq6(qq6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Z2 = p0c.Z(bm.M(28.0f), qq6Var.getThemedColor(p0c.X5));
                        Z2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), p0c.p1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        qq6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final qq6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                qq6 qq6Var = this.b;
                switch (b) {
                    case 0:
                        return qq6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = qq6Var.a;
                        if (qq6Var.getParentActivity() == null || qq6Var.getParentActivity() == null || !qq6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((zvc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof su7) {
                                    su7 su7Var = (su7) eVar;
                                    su7Var.presentFragment(new rv7(new gm3(su7Var, (byte) 23)));
                                } else {
                                    i2++;
                                }
                            } else {
                                qq6Var.presentFragment(new rv7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (qq6Var.getParentActivity() == null || qq6Var.getParentActivity() == null) {
                            return false;
                        }
                        g16 K = g16.K(qq6Var, view);
                        K.b(2131232113, wi6.M0(2131747945, null), new lq6(qq6Var, (byte) 5), false);
                        K.b(2131232097, wi6.M0(2131742912, null), new lq6(qq6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = p0c.Z(bm.M(28.0f), qq6Var.getThemedColor(p0c.X5));
                        Z.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), p0c.p1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (qq6Var.getParentActivity() == null || qq6Var.getParentActivity() == null) {
                            return false;
                        }
                        g16 K2 = g16.K(qq6Var, view);
                        K2.b(2131231782, wi6.M0(2131749162, null), new lq6(qq6Var, (byte) 3), false);
                        K2.b(2131232067, wi6.M0(2131748994, null), new lq6(qq6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Z2 = p0c.Z(bm.M(28.0f), qq6Var.getThemedColor(p0c.X5));
                        Z2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), p0c.p1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        qq6Var.s0(view);
                        return true;
                }
            }
        });
        this.J.Q.add(this.O[0]);
        this.J.Q.add(this.O[1]);
        this.J.Q.add(this.O[2]);
        this.J.Q.add(this.O[4]);
        this.J.Q.add(this.O[5]);
        for (int i2 = 0; i2 < 6; i2++) {
            int i3 = c0[i2];
            b65 b65Var2 = this.O[i3];
            b65Var2.setOnClickListener(new w0(this, i3, (byte) 11));
            this.J.addView(this.O[i3]);
            this.J.j(b65Var2, true, false);
        }
        k0(false);
        v0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(p0c.X5);
        u55 u55Var = this.W;
        u55Var.a(themedColor);
        rwc rwcVar = new rwc(this.b);
        p55 p55Var = this.X;
        if (p55Var == null) {
            p55Var = u55Var;
        }
        p55 p55Var2 = this.Y;
        if (p55Var2 == null) {
            p55Var2 = u55Var;
        }
        sm0 sm0Var = new sm0(p55Var, p55Var2, u55Var);
        bm6 bm6Var = this.b;
        sm0Var.h = rwcVar;
        sm0Var.i = bm6Var;
        sm0Var.k = true;
        qm0 c = sm0Var.c(this.J, v7e.g(this.resourceProvider), false);
        this.K = c;
        c.s(bm.M(28.0f));
        this.K.r(bm.M(7.666f));
        this.J.setBackground(this.K);
        sm0 sm0Var2 = new sm0(u55Var, u55Var, u55Var);
        bm6 bm6Var2 = this.b;
        sm0Var2.h = rwcVar;
        sm0Var2.i = bm6Var2;
        this.L = new View(context);
        ym0 ym0Var = new ym0(sm0Var2.c(this.L, null, false));
        ym0Var.b(bm.M(60.0f), true);
        this.L.setBackground(ym0Var);
        this.b.addView(this.L, n6f.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new f20((byte) 1));
        this.I.addView(this.J, n6f.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, n6f.e(-1, -2, 80));
        b25 b25Var = new b25(context, (byte) 1);
        this.H = b25Var;
        this.b.addView(b25Var, n6f.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        b25 b25Var2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        mnc mncVar = new mnc(parentActivity, b25Var2);
        this.G = mncVar;
        mncVar.updateAppUpdateViews(this.currentAccount, false);
        m0(false);
        return this.b;
    }

    public final void d0() {
        y55 y55Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && (y55Var = this.X) != null && (view = this.fragmentView) != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            f0();
            o55 f = x45.f();
            if (!f.a) {
                y55Var = null;
            } else if (!f.b || i < 33) {
                y55Var = this.Y;
            }
            if (y55Var != null) {
                y55Var.o(measuredWidth, measuredHeight);
                y55Var.c.a();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        b65 b65Var;
        LaunchActivity launchActivity;
        boolean z = true;
        if (i != xw7.O4 && i != 2) {
            if (i == xw7.Z4) {
                mnc mncVar = this.G;
                if (mncVar != null) {
                    mncVar.updateFileProgress(null);
                    this.G.updateAppUpdateViews(this.currentAccount, true);
                    return;
                }
                return;
            } else if (i == xw7.a2) {
                String str = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate = hqa.g1;
                if (tL_help_appUpdate != null && tL_help_appUpdate.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == xw7.b2) {
                String str2 = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate2 = hqa.g1;
                if (tL_help_appUpdate2 != null && tL_help_appUpdate2.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == xw7.Z1) {
                mnc mncVar2 = this.G;
                if (mncVar2 != null) {
                    mncVar2.updateFileProgress(objArr);
                    return;
                }
                return;
            } else if (i == xw7.Y4) {
                mnc mncVar3 = this.G;
                if (mncVar3 != null && (launchActivity = LaunchActivity.L1) != null) {
                    int i3 = this.currentAccount;
                    if (launchActivity.e0.size() != 1) {
                        z = false;
                    }
                    mncVar3.updateAppUpdateViews(i3, z);
                    return;
                }
                return;
            } else if (i == xw7.B4) {
                int currentPosition = this.c.getCurrentPosition();
                SparseArray sparseArray = this.a;
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    zvc zvcVar = (zvc) sparseArray.valueAt(i4);
                    if (sparseArray.keyAt(i4) != currentPosition && zvcVar != null) {
                        zvcVar.a.clearViews();
                    }
                }
                return;
            } else if (i == xw7.l0) {
                b65[] b65VarArr = this.O;
                if (b65VarArr != null && (b65Var = b65VarArr[5]) != null) {
                    int i5 = this.currentAccount;
                    TLRPC.User Z1 = pk7.u1(i5).Z1(Long.valueOf(znc.h(i5).e()));
                    b65Var.c.g(Z1, new ad0(0, Z1));
                    return;
                }
                return;
            } else if (i == xw7.X5) {
                g0();
                return;
            } else if (i != xw7.W3 && i != xw7.n5 && i != xw7.W5) {
                return;
            } else {
                h0();
                return;
            }
        }
        View view = this.fragmentView;
        m0((view == null || !view.isAttachedToWindow()) ? false : false);
    }

    public final void e0() {
        float f;
        int themedColor = getThemedColor(p0c.U6);
        int themedColor2 = getThemedColor(p0c.X5);
        awc awcVar = this.c;
        if (awcVar != null) {
            f = awcVar.q(this.w ? 1 : 0);
        } else {
            f = 1.0f;
        }
        this.W.a(fp2.f(f, themedColor, themedColor2));
        nq6 nq6Var = this.L;
        if (nq6Var != null) {
            nq6Var.invalidate();
        }
        qm0 qm0Var = this.K;
        if (qm0Var != null) {
            qm0Var.updateColors();
        }
        d0();
        nq6 nq6Var2 = this.L;
        if (nq6Var2 != null) {
            nq6Var2.invalidate();
        }
        tq6 tq6Var = this.J;
        if (tq6Var != null) {
            tq6Var.invalidate();
        }
        b65[] b65VarArr = this.O;
        if (b65VarArr != null) {
            for (b65 b65Var : b65VarArr) {
                b65Var.g();
            }
        }
    }

    public final void f0() {
        int i;
        int height;
        if (Build.VERSION.SDK_INT >= 31 && this.X != null && this.b != null) {
            b25 b25Var = this.H;
            if (b25Var != null && b25Var.a()) {
                i = bm.M(44.0f);
            } else {
                i = 0;
            }
            int height2 = (((this.b.getHeight() - this.P) - i) - bm.M(8.0f)) - bm.M(56.0f);
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = ((zvc) sparseArray.valueAt(i2)).a;
                View view = eVar.fragmentView;
                if (view != null && view.getWidth() > 0) {
                    if (height2 >= view.getHeight()) {
                        eVar.setParentGlass(null, null);
                    } else {
                        RectF rectF = this.a0;
                        rectF.set(0.0f, height2 - bm.M(1.0f), view.getWidth(), bm.M(1.0f) + height);
                        eVar.setParentGlass(rectF, this.b0);
                    }
                }
            }
        }
    }

    public final void g0() {
        b65 b65Var;
        if (this.J != null && (b65Var = this.O[2]) != null) {
            if (this.w) {
                b65Var.e(null, true, false);
                return;
            }
            boolean w = yx2.w();
            if (w) {
                pk7.f1().edit().putBoolean("askAboutContacts2", true).apply();
            }
            if (znc.h(this.currentAccount).V && !w && pk7.f1().getBoolean("askAboutContacts2", true)) {
                this.O[2].e("!", true, true);
            } else {
                this.O[2].e(null, true, true);
            }
        }
    }

    @Override
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        e c02 = c0();
        if (c02 != null) {
            return c02.getCustomSlideTransition(z, z2, f);
        }
        return null;
    }

    @Override
    public final lw3 getEdgeToEdgeSupportMode() {
        return lw3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    public final void h0() {
        Object[] objArr;
        Object[] objArr2;
        int currentPosition;
        int i;
        awc awcVar;
        boolean H3 = getMessagesController().H3();
        boolean w = getMessagesController().w();
        if (H3 != this.w) {
            objArr = 1;
        } else {
            objArr = null;
        }
        if (w != this.x) {
            objArr2 = 1;
        } else {
            objArr2 = null;
        }
        if ((objArr == null && objArr2 == null) || this.T) {
            return;
        }
        if (objArr != null && this.fragmentView != null && (awcVar = this.c) != null && (awcVar.I || awcVar.s())) {
            this.y = true;
            return;
        }
        this.w = H3;
        this.x = w;
        boolean[] zArr = this.E;
        if (objArr != null) {
            SparseArray sparseArray = this.a;
            zvc zvcVar = (zvc) sparseArray.get(0);
            zvc zvcVar2 = (zvc) sparseArray.get(1);
            sparseArray.remove(0);
            sparseArray.remove(1);
            if (zvcVar != null) {
                sparseArray.put(1, zvcVar);
            }
            if (zvcVar2 != null) {
                sparseArray.put(0, zvcVar2);
            }
            int i2 = this.d;
            if (i2 == 0) {
                this.d = 1;
            } else if (i2 == 1) {
                this.d = 0;
            }
            awc awcVar2 = this.c;
            if (awcVar2 != null && this.fragmentView != null && ((currentPosition = awcVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
                awc awcVar3 = this.c;
                if (currentPosition == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                awcVar3.setPosition(i);
            }
            boolean z = zArr[0];
            zArr[0] = zArr[1];
            zArr[1] = z;
            zArr[!this.w ? 1 : 0] = true;
        }
        if (objArr2 != null) {
            zArr[2] = true;
        }
        View view = this.fragmentView;
        if (view != null && this.J != null) {
            k0(view.isAttachedToWindow());
            g0();
            if (objArr != null) {
                v0(this.c.getCurrentPosition(), false);
            }
        }
        i0(false);
    }

    public final void i0(boolean z) {
        awc awcVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view != null && (awcVar = this.c) != null) {
            if (!awcVar.I && !awcVar.s() && this.c.getViewPages()[1] == null) {
                int currentPosition = this.c.getCurrentPosition();
                for (int i = 0; i < zArr.length; i++) {
                    if (zArr[i]) {
                        if (currentPosition != i) {
                            b0(i);
                            zArr[i] = false;
                        } else if (z) {
                            bm.g3(new lq6(this, (byte) 8));
                        } else {
                            this.c.E(this.w ? 1 : 0);
                            v0(this.w ? 1 : 0, true);
                        }
                    }
                }
                return;
            }
            return;
        }
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                b0(i2);
                zArr[i2] = false;
            }
        }
    }

    public final void j0() {
        int i;
        awc awcVar = this.c;
        if (awcVar != null && this.L != null) {
            float a = 1.0f - t7f.a(Math.abs(3.0f - awcVar.getPositionAnimated()), 0.0f, 1.0f);
            float V1 = (1.0f - ((1.0f - bm.V1(0.0f, 1.0f, bm.T0(this.P))) * a)) * this.F.e;
            this.L.setAlpha(V1);
            this.L.setTranslationY(a * bm.M(48.0f));
            nq6 nq6Var = this.L;
            if (V1 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            nq6Var.setVisibility(i);
        }
    }

    public final void k0(boolean z) {
        tq6 tq6Var = this.J;
        if (tq6Var != null) {
            tq6Var.j(this.O[1], this.w, z);
            this.J.j(this.O[2], !this.w, z);
            this.J.j(this.O[3], !this.x, z);
            this.J.j(this.O[4], this.x, z);
        }
    }

    public final void l0() {
        int i;
        boolean z;
        int i2 = 0;
        if (this.H.a()) {
            i = bm.M(44.0f);
        } else {
            i = 0;
        }
        int i3 = -i;
        float f = this.F.e;
        this.I.setTranslationY(bm.Y1(f, bm.M(40.0f) + i3, i3));
        tq6 tq6Var = this.J;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        boolean z2 = true;
        if (i4 > 0) {
            z = true;
        } else {
            z = false;
        }
        tq6Var.setClickable(z);
        tq6 tq6Var2 = this.J;
        if (i4 <= 0) {
            z2 = false;
        }
        tq6Var2.setEnabled(z2);
        this.J.setAlpha(f);
        tq6 tq6Var3 = this.J;
        if (f <= 0.0f) {
            i2 = 8;
        }
        tq6Var3.setVisibility(i2);
    }

    public final void m0(boolean z) {
        if (this.J == null) {
            return;
        }
        int i = en7.a0(this.currentAccount).L;
        if (i > 0) {
            this.O[0].e(wi6.E(i, ','), false, z);
            return;
        }
        this.O[0].e(null, false, z);
    }

    public final int n0(int i) {
        if (i != 0) {
            if (i != 1 && i != 2) {
                if (i == 3 || i == 4) {
                    return 2;
                }
                return 3;
            }
            return !this.w ? 1 : 0;
        }
        return this.w ? 1 : 0;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        boolean z2;
        boolean onBackPressed = super.onBackPressed(z);
        if (onBackPressed && this.c.getCurrentPosition() != (z2 = this.w)) {
            if (z) {
                this.c.E(z2 ? 1 : 0);
                return false;
            }
            return false;
        }
        return onBackPressed;
    }

    @Override
    public final void onBeginSlide() {
        super.onBeginSlide();
        e c02 = c0();
        if (c02 != null) {
            c02.onBeginSlide();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        xcd xcdVar = new xcd(xw7.f(this.currentAccount), this);
        xcdVar.b(xw7.a2);
        xcdVar.b(xw7.Z1);
        xcdVar.b(xw7.b2);
        xcdVar.b(xw7.O4);
        xcdVar.b(2);
        xcdVar.b(xw7.l0);
        xcdVar.b(xw7.X5);
        xcdVar.b(xw7.W3);
        xcdVar.b(xw7.n5);
        xcdVar.b(xw7.W5);
        xcdVar.c(xw7.Y4);
        xcdVar.c(xw7.Z4);
        xcdVar.c(xw7.B4);
        this.S = xcdVar;
        h0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        b41.h(this.b);
        xcd xcdVar = this.S;
        if (xcdVar != null) {
            xcdVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        in5 in5Var = this.U;
        if (in5Var != null) {
            in5Var.f(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        e0();
        g0();
        m0(true);
        h0();
        i0(false);
        if (!this.V && znc.c() >= 2) {
            if (this.U == null && kn5.r.c()) {
                bm.h3(new lq6(this, (byte) 9), 1500L);
            }
            this.V = true;
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        e c02 = c0();
        if (c02 != null) {
            c02.onSlideProgress(z, f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void p0(int i, g16 g16Var) {
        if (this.currentAccount != i) {
            g16Var.v();
            LaunchActivity launchActivity = LaunchActivity.L1;
            if (launchActivity != null) {
                launchActivity.P0(i);
            }
        }
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        e c02 = c0();
        if (c02 != null) {
            c02.prepareFragmentToSlide(z, z2);
        }
    }

    public final void q0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!znc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!znc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new cp6(num.intValue()));
        } else if (!znc.n()) {
            showDialog(new qb6(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    public final void r0() {
        znc userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        xw7.f(this.currentAccount).k(xw7.W5, new Object[0]);
    }

    public final void s0(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (znc.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList, new ig6((byte) 2));
        g16 K = g16.K(this, view);
        if (znc.c() < 4) {
            K.b(2131232058, wi6.M0(2131754477, null), new lq6(this, (byte) 2), false);
        }
        if (arrayList.size() > 0) {
            if (K.A() > 0) {
                K.k();
            }
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                int intValue = ((Integer) obj).intValue();
                if (this.currentAccount == intValue) {
                    z = 1;
                } else {
                    z = i;
                }
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(i);
                int i4 = p0c.c6;
                Drawable W = p0c.W(getThemedColor(i4), i, i);
                n1c M = r1c.M(i4);
                k0c resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                r1c.j(linearLayout, W, null, M, resourceProvider);
                TLRPC.User f = znc.h(intValue).f();
                ad0 ad0Var = new ad0((k0c) null);
                ad0Var.q(f);
                zl3 zl3Var = new zl3(this, getParentActivity(), z);
                linearLayout.addView(zl3Var, n6f.t(34, 34, 16, 12, 0, 0, 0));
                mf0 mf0Var = new mf0(getParentActivity());
                if (z != 0) {
                    mf0Var.setScaleX(0.833f);
                    mf0Var.setScaleY(0.833f);
                }
                mf0Var.setRoundRadius(bm.M(16.0f));
                mf0Var.getImageReceiver().d = intValue;
                mf0Var.g(f, ad0Var);
                zl3Var.addView(mf0Var, n6f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                r1c.X(textView, p0c.d5, getResourceProvider());
                textView.setText(moc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, n6f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ue(this, intValue, K, (byte) 9));
                K.r(linearLayout, n6f.o(230, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -bm.M(4.0f));
        ShapeDrawable Z = p0c.Z(bm.M(28.0f), getThemedColor(p0c.X5));
        Z.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), p0c.p1(0.15f, -16777216));
        K.Z(Z);
        K.c0();
        kn5.r.a();
    }

    public final boolean t0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qq6.t0(android.view.View):boolean");
    }

    public final om3 u0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        om3 om3Var = new om3(bundle);
        this.N = om3Var;
        om3Var.K3 = new zd3(this);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new zvc(om3Var));
        return this.N;
    }

    public final void v0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            b65[] b65VarArr = this.O;
            if (i2 < b65VarArr.length) {
                b65 b65Var = b65VarArr[i2];
                if (n0(i2) == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                b65Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void w0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(n0(i) - f));
            b65 b65Var = this.O[i];
            b65Var.K = max;
            b65Var.J = z;
            b65Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            l0();
            j0();
        }
    }

    @Override
    public final void o0(float f, int i) {
    }
}
