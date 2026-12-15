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
public final class bq6 extends usc implements qv7, qb4 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public ukc G;
    public u15 H;
    public FrameLayout I;
    public dq6 J;
    public rm0 K;
    public yp6 L;
    public Integer M;
    public om3 N;
    public s55[] O;
    public int P;
    public int Q;
    public int R;
    public s9d S;
    public boolean T;
    public xm5 U;
    public boolean V;
    public final l55 W;
    public final p55 X;
    public final p55 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final on0 F = new on0(0, this, f73.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final wp6 b0 = new wp6(this, (byte) 0);

    public bq6() {
        if (Build.VERSION.SDK_INT >= 31) {
            p55 p55Var = new p55(null);
            w41 w41Var = new w41(this, false);
            if (p55Var.c == null) {
                p55Var.c = new ij9(p55Var.b, w41Var);
            }
            this.X = p55Var;
            p55 p55Var2 = new p55(null);
            w41 w41Var2 = new w41(this, true);
            if (p55Var2.c == null) {
                p55Var2.c = new ij9(p55Var2.b, w41Var2);
            }
            this.Y = p55Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new l55();
        this.w = getMessagesController().F3();
        this.x = getMessagesController().w();
        dz dzVar = new dz(this, (byte) 12);
        setBulletinDelegate(dzVar);
        e41.a(this.b, dzVar);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.b5));
        hashSet.add(Integer.valueOf(gyb.X5));
    }

    @Override
    public final e b0(int i) {
        boolean z = this.w;
        if (i == (!z)) {
            if (z) {
                return new pt7();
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
                return new wa1(bundle2);
            }
            return new cla(zu2.j("hasMainTabs", true));
        } else if (i == z) {
            om3 om3Var = new om3(zu2.j("hasMainTabs", true));
            this.N = om3Var;
            om3Var.K3 = new w64(this);
            return om3Var;
        } else if (i != 3) {
            return null;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("user_id", ilc.h(this.currentAccount).e());
            bundle3.putBoolean("my_profile", true);
            bundle3.putBoolean("hasMainTabs", true);
            return new ProfileActivity(bundle3, null);
        }
    }

    @Override
    public final boolean canBeginSlide() {
        e d0 = d0();
        if (d0 != null && d0.canBeginSlide()) {
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        super.createView(context);
        dq6 dq6Var = new dq6(context, this.resourceProvider);
        this.J = dq6Var;
        dq6Var.setClipChildren(false);
        this.J.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
        this.J.setMaxWidth(bm.M(344.0f));
        s55[] s55VarArr = new s55[6];
        this.O = s55VarArr;
        s55VarArr[0] = s55.c(context, this.resourceProvider, r55.r, 2131748425);
        this.O[1] = s55.c(context, this.resourceProvider, r55.h, 2131747908);
        this.O[2] = s55.c(context, this.resourceProvider, r55.f, 2131748424);
        this.O[3] = s55.c(context, this.resourceProvider, r55.s, 2131745129);
        this.O[4] = s55.c(context, this.resourceProvider, r55.n, 2131748426);
        s55[] s55VarArr2 = this.O;
        cyb cybVar = this.resourceProvider;
        int i = this.currentAccount;
        s55 s55Var = new s55(context);
        s55Var.a.setText(ki6.M0(2131748423, null));
        s55Var.b.setVisibility(8);
        TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(ilc.h(i).e()));
        ad0 ad0Var = new ad0(0, X1);
        mf0 mf0Var = new mf0(context);
        mf0Var.g(X1, ad0Var);
        mf0Var.setRoundRadius(bm.M(11.0f));
        s55Var.c = mf0Var;
        s55Var.addView(mf0Var, l3f.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        s55Var.x = gyb.u0(gyb.Ll, cybVar);
        s55Var.s = gyb.u0(gyb.Jl, cybVar);
        s55Var.w = gyb.u0(gyb.Kl, cybVar);
        s55Var.a();
        s55VarArr2[5] = s55Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final bq6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                bq6 bq6Var = this.b;
                switch (b) {
                    case 0:
                        return bq6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = bq6Var.a;
                        if (bq6Var.getParentActivity() == null || bq6Var.getParentActivity() == null || !bq6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((ssc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof pt7) {
                                    pt7 pt7Var = (pt7) eVar;
                                    pt7Var.presentFragment(new ou7(new yl4(pt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                bq6Var.presentFragment(new ou7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (bq6Var.getParentActivity() == null || bq6Var.getParentActivity() == null) {
                            return false;
                        }
                        v06 K = v06.K(bq6Var, view);
                        K.b(2131232109, ki6.M0(2131747994, null), new wp6(bq6Var, (byte) 5), false);
                        K.b(2131232093, ki6.M0(2131742993, null), new wp6(bq6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = gyb.Y(bm.M(28.0f), bq6Var.getThemedColor(gyb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), gyb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (bq6Var.getParentActivity() == null || bq6Var.getParentActivity() == null) {
                            return false;
                        }
                        v06 K2 = v06.K(bq6Var, view);
                        K2.b(2131231778, ki6.M0(2131749211, null), new wp6(bq6Var, (byte) 3), false);
                        K2.b(2131232063, ki6.M0(2131749043, null), new wp6(bq6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = gyb.Y(bm.M(28.0f), bq6Var.getThemedColor(gyb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), gyb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        bq6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[1].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final bq6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                bq6 bq6Var = this.b;
                switch (b) {
                    case 0:
                        return bq6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = bq6Var.a;
                        if (bq6Var.getParentActivity() == null || bq6Var.getParentActivity() == null || !bq6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((ssc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof pt7) {
                                    pt7 pt7Var = (pt7) eVar;
                                    pt7Var.presentFragment(new ou7(new yl4(pt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                bq6Var.presentFragment(new ou7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (bq6Var.getParentActivity() == null || bq6Var.getParentActivity() == null) {
                            return false;
                        }
                        v06 K = v06.K(bq6Var, view);
                        K.b(2131232109, ki6.M0(2131747994, null), new wp6(bq6Var, (byte) 5), false);
                        K.b(2131232093, ki6.M0(2131742993, null), new wp6(bq6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = gyb.Y(bm.M(28.0f), bq6Var.getThemedColor(gyb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), gyb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (bq6Var.getParentActivity() == null || bq6Var.getParentActivity() == null) {
                            return false;
                        }
                        v06 K2 = v06.K(bq6Var, view);
                        K2.b(2131231778, ki6.M0(2131749211, null), new wp6(bq6Var, (byte) 3), false);
                        K2.b(2131232063, ki6.M0(2131749043, null), new wp6(bq6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = gyb.Y(bm.M(28.0f), bq6Var.getThemedColor(gyb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), gyb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        bq6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final bq6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                bq6 bq6Var = this.b;
                switch (b) {
                    case 0:
                        return bq6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = bq6Var.a;
                        if (bq6Var.getParentActivity() == null || bq6Var.getParentActivity() == null || !bq6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((ssc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof pt7) {
                                    pt7 pt7Var = (pt7) eVar;
                                    pt7Var.presentFragment(new ou7(new yl4(pt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                bq6Var.presentFragment(new ou7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (bq6Var.getParentActivity() == null || bq6Var.getParentActivity() == null) {
                            return false;
                        }
                        v06 K = v06.K(bq6Var, view);
                        K.b(2131232109, ki6.M0(2131747994, null), new wp6(bq6Var, (byte) 5), false);
                        K.b(2131232093, ki6.M0(2131742993, null), new wp6(bq6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = gyb.Y(bm.M(28.0f), bq6Var.getThemedColor(gyb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), gyb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (bq6Var.getParentActivity() == null || bq6Var.getParentActivity() == null) {
                            return false;
                        }
                        v06 K2 = v06.K(bq6Var, view);
                        K2.b(2131231778, ki6.M0(2131749211, null), new wp6(bq6Var, (byte) 3), false);
                        K2.b(2131232063, ki6.M0(2131749043, null), new wp6(bq6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = gyb.Y(bm.M(28.0f), bq6Var.getThemedColor(gyb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), gyb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        bq6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final bq6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                bq6 bq6Var = this.b;
                switch (b) {
                    case 0:
                        return bq6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = bq6Var.a;
                        if (bq6Var.getParentActivity() == null || bq6Var.getParentActivity() == null || !bq6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((ssc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof pt7) {
                                    pt7 pt7Var = (pt7) eVar;
                                    pt7Var.presentFragment(new ou7(new yl4(pt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                bq6Var.presentFragment(new ou7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (bq6Var.getParentActivity() == null || bq6Var.getParentActivity() == null) {
                            return false;
                        }
                        v06 K = v06.K(bq6Var, view);
                        K.b(2131232109, ki6.M0(2131747994, null), new wp6(bq6Var, (byte) 5), false);
                        K.b(2131232093, ki6.M0(2131742993, null), new wp6(bq6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = gyb.Y(bm.M(28.0f), bq6Var.getThemedColor(gyb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), gyb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (bq6Var.getParentActivity() == null || bq6Var.getParentActivity() == null) {
                            return false;
                        }
                        v06 K2 = v06.K(bq6Var, view);
                        K2.b(2131231778, ki6.M0(2131749211, null), new wp6(bq6Var, (byte) 3), false);
                        K2.b(2131232063, ki6.M0(2131749043, null), new wp6(bq6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = gyb.Y(bm.M(28.0f), bq6Var.getThemedColor(gyb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), gyb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        bq6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final bq6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                bq6 bq6Var = this.b;
                switch (b) {
                    case 0:
                        return bq6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = bq6Var.a;
                        if (bq6Var.getParentActivity() == null || bq6Var.getParentActivity() == null || !bq6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((ssc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof pt7) {
                                    pt7 pt7Var = (pt7) eVar;
                                    pt7Var.presentFragment(new ou7(new yl4(pt7Var, (byte) 20)));
                                } else {
                                    i2++;
                                }
                            } else {
                                bq6Var.presentFragment(new ou7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (bq6Var.getParentActivity() == null || bq6Var.getParentActivity() == null) {
                            return false;
                        }
                        v06 K = v06.K(bq6Var, view);
                        K.b(2131232109, ki6.M0(2131747994, null), new wp6(bq6Var, (byte) 5), false);
                        K.b(2131232093, ki6.M0(2131742993, null), new wp6(bq6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -bm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = gyb.Y(bm.M(28.0f), bq6Var.getThemedColor(gyb.X5));
                        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), gyb.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (bq6Var.getParentActivity() == null || bq6Var.getParentActivity() == null) {
                            return false;
                        }
                        v06 K2 = v06.K(bq6Var, view);
                        K2.b(2131231778, ki6.M0(2131749211, null), new wp6(bq6Var, (byte) 3), false);
                        K2.b(2131232063, ki6.M0(2131749043, null), new wp6(bq6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -bm.M(4.0f));
                        ShapeDrawable Y2 = gyb.Y(bm.M(28.0f), bq6Var.getThemedColor(gyb.X5));
                        Y2.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), gyb.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        bq6Var.s0(view);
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
            s55 s55Var2 = this.O[i3];
            s55Var2.setOnClickListener(new w0(this, i3, (byte) 11));
            this.J.addView(this.O[i3]);
            this.J.j(s55Var2, true, false);
        }
        l0(false);
        v0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(gyb.X5);
        l55 l55Var = this.W;
        l55Var.a(themedColor);
        ktc ktcVar = new ktc(this.b);
        g55 g55Var = this.X;
        if (g55Var == null) {
            g55Var = l55Var;
        }
        g55 g55Var2 = this.Y;
        if (g55Var2 == null) {
            g55Var2 = l55Var;
        }
        tm0 tm0Var = new tm0(g55Var, g55Var2, l55Var);
        v86 v86Var = this.b;
        tm0Var.h = ktcVar;
        tm0Var.i = v86Var;
        tm0Var.k = true;
        rm0 c = tm0Var.c(this.J, u4e.g(this.resourceProvider), false);
        this.K = c;
        c.s(bm.M(28.0f));
        this.K.r(bm.M(7.666f));
        this.J.setBackground(this.K);
        tm0 tm0Var2 = new tm0(l55Var, l55Var, l55Var);
        v86 v86Var2 = this.b;
        tm0Var2.h = ktcVar;
        tm0Var2.i = v86Var2;
        this.L = new View(context);
        an0 an0Var = new an0(tm0Var2.c(this.L, null, false));
        an0Var.b(bm.M(60.0f), true);
        this.L.setBackground(an0Var);
        this.b.addView(this.L, l3f.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new f20((byte) 1));
        this.I.addView(this.J, l3f.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, l3f.e(-1, -2, 80));
        u15 u15Var = new u15(context, (byte) 1);
        this.H = u15Var;
        this.b.addView(u15Var, l3f.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        u15 u15Var2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        ukc ukcVar = new ukc(parentActivity, u15Var2);
        this.G = ukcVar;
        ukcVar.updateAppUpdateViews(this.currentAccount, false);
        n0(false);
        return this.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        s55 s55Var;
        LaunchActivity launchActivity;
        boolean z = true;
        if (i != uv7.L4 && i != 2) {
            if (i == uv7.W4) {
                ukc ukcVar = this.G;
                if (ukcVar != null) {
                    ukcVar.updateFileProgress(null);
                    this.G.updateAppUpdateViews(this.currentAccount, true);
                    return;
                }
                return;
            } else if (i == uv7.a2) {
                String str = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate = joa.f1;
                if (tL_help_appUpdate != null && tL_help_appUpdate.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == uv7.b2) {
                String str2 = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate2 = joa.f1;
                if (tL_help_appUpdate2 != null && tL_help_appUpdate2.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == uv7.Z1) {
                ukc ukcVar2 = this.G;
                if (ukcVar2 != null) {
                    ukcVar2.updateFileProgress(objArr);
                    return;
                }
                return;
            } else if (i == uv7.V4) {
                ukc ukcVar3 = this.G;
                if (ukcVar3 != null && (launchActivity = LaunchActivity.I1) != null) {
                    int i3 = this.currentAccount;
                    if (launchActivity.e0.size() != 1) {
                        z = false;
                    }
                    ukcVar3.updateAppUpdateViews(i3, z);
                    return;
                }
                return;
            } else if (i == uv7.y4) {
                int currentPosition = this.c.getCurrentPosition();
                SparseArray sparseArray = this.a;
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ssc sscVar = (ssc) sparseArray.valueAt(i4);
                    if (sparseArray.keyAt(i4) != currentPosition && sscVar != null) {
                        sscVar.a.clearViews();
                    }
                }
                return;
            } else if (i == uv7.l0) {
                s55[] s55VarArr = this.O;
                if (s55VarArr != null && (s55Var = s55VarArr[5]) != null) {
                    int i5 = this.currentAccount;
                    TLRPC.User X1 = oj7.s1(i5).X1(Long.valueOf(ilc.h(i5).e()));
                    s55Var.c.g(X1, new ad0(0, X1));
                    return;
                }
                return;
            } else if (i == uv7.U5) {
                h0();
                return;
            } else if (i != uv7.T3 && i != uv7.k5 && i != uv7.T5) {
                return;
            } else {
                i0();
                return;
            }
        }
        View view = this.fragmentView;
        n0((view == null || !view.isAttachedToWindow()) ? false : false);
    }

    public final void e0() {
        p55 p55Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && (p55Var = this.X) != null && (view = this.fragmentView) != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            g0();
            f55 f = o45.f();
            if (!f.a) {
                p55Var = null;
            } else if (!f.b || i < 33) {
                p55Var = this.Y;
            }
            if (p55Var != null) {
                p55Var.m(measuredWidth, measuredHeight);
                p55Var.c.a();
            }
        }
    }

    public final void f0() {
        float f;
        int themedColor = getThemedColor(gyb.U6);
        int themedColor2 = getThemedColor(gyb.X5);
        tsc tscVar = this.c;
        if (tscVar != null) {
            f = tscVar.o(this.w ? 1 : 0);
        } else {
            f = 1.0f;
        }
        this.W.a(hp2.f(f, themedColor, themedColor2));
        yp6 yp6Var = this.L;
        if (yp6Var != null) {
            yp6Var.invalidate();
        }
        rm0 rm0Var = this.K;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        e0();
        yp6 yp6Var2 = this.L;
        if (yp6Var2 != null) {
            yp6Var2.invalidate();
        }
        dq6 dq6Var = this.J;
        if (dq6Var != null) {
            dq6Var.invalidate();
        }
        s55[] s55VarArr = this.O;
        if (s55VarArr != null) {
            for (s55 s55Var : s55VarArr) {
                s55Var.g();
            }
        }
    }

    public final void g0() {
        int i;
        int height;
        if (Build.VERSION.SDK_INT >= 31 && this.X != null && this.b != null) {
            u15 u15Var = this.H;
            if (u15Var != null && u15Var.a()) {
                i = bm.M(44.0f);
            } else {
                i = 0;
            }
            int height2 = (((this.b.getHeight() - this.P) - i) - bm.M(8.0f)) - bm.M(56.0f);
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = ((ssc) sparseArray.valueAt(i2)).a;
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

    @Override
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        e d0 = d0();
        if (d0 != null) {
            return d0.getCustomSlideTransition(z, z2, f);
        }
        return null;
    }

    @Override
    public final kw3 getEdgeToEdgeSupportMode() {
        return kw3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    public final void h0() {
        s55 s55Var;
        if (this.J != null && (s55Var = this.O[2]) != null) {
            if (this.w) {
                s55Var.e(null, true, false);
                return;
            }
            boolean w = by2.w();
            if (w) {
                oj7.f1().edit().putBoolean("askAboutContacts2", true).apply();
            }
            if (ilc.h(this.currentAccount).V && !w && oj7.f1().getBoolean("askAboutContacts2", true)) {
                this.O[2].e("!", true, true);
            } else {
                this.O[2].e(null, true, true);
            }
        }
    }

    public final void i0() {
        Object[] objArr;
        Object[] objArr2;
        int currentPosition;
        int i;
        tsc tscVar;
        boolean F3 = getMessagesController().F3();
        boolean w = getMessagesController().w();
        if (F3 != this.w) {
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
        if (objArr != null && this.fragmentView != null && (tscVar = this.c) != null && (tscVar.I || tscVar.r())) {
            this.y = true;
            return;
        }
        this.w = F3;
        this.x = w;
        boolean[] zArr = this.E;
        if (objArr != null) {
            SparseArray sparseArray = this.a;
            ssc sscVar = (ssc) sparseArray.get(0);
            ssc sscVar2 = (ssc) sparseArray.get(1);
            sparseArray.remove(0);
            sparseArray.remove(1);
            if (sscVar != null) {
                sparseArray.put(1, sscVar);
            }
            if (sscVar2 != null) {
                sparseArray.put(0, sscVar2);
            }
            int i2 = this.d;
            if (i2 == 0) {
                this.d = 1;
            } else if (i2 == 1) {
                this.d = 0;
            }
            tsc tscVar2 = this.c;
            if (tscVar2 != null && this.fragmentView != null && ((currentPosition = tscVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
                tsc tscVar3 = this.c;
                if (currentPosition == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                tscVar3.setPosition(i);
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
            l0(view.isAttachedToWindow());
            h0();
            if (objArr != null) {
                v0(this.c.getCurrentPosition(), false);
            }
        }
        j0(false);
    }

    public final void j0(boolean z) {
        tsc tscVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view != null && (tscVar = this.c) != null) {
            if (!tscVar.I && !tscVar.r() && this.c.getViewPages()[1] == null) {
                int currentPosition = this.c.getCurrentPosition();
                for (int i = 0; i < zArr.length; i++) {
                    if (zArr[i]) {
                        if (currentPosition != i) {
                            c0(i);
                            zArr[i] = false;
                        } else if (z) {
                            bm.f3(new wp6(this, (byte) 8));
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
                c0(i2);
                zArr[i2] = false;
            }
        }
    }

    public final void k0() {
        int i;
        tsc tscVar = this.c;
        if (tscVar != null && this.L != null) {
            float a = 1.0f - q4f.a(Math.abs(3.0f - tscVar.getPositionAnimated()), 0.0f, 1.0f);
            float U1 = (1.0f - ((1.0f - bm.U1(0.0f, 1.0f, bm.S0(this.P))) * a)) * this.F.e;
            this.L.setAlpha(U1);
            this.L.setTranslationY(a * bm.M(48.0f));
            yp6 yp6Var = this.L;
            if (U1 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            yp6Var.setVisibility(i);
        }
    }

    public final void l0(boolean z) {
        dq6 dq6Var = this.J;
        if (dq6Var != null) {
            dq6Var.j(this.O[1], this.w, z);
            this.J.j(this.O[2], !this.w, z);
            this.J.j(this.O[3], !this.x, z);
            this.J.j(this.O[4], this.x, z);
        }
    }

    public final void m0() {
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
        this.I.setTranslationY(bm.X1(f, bm.M(40.0f) + i3, i3));
        dq6 dq6Var = this.J;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        boolean z2 = true;
        if (i4 > 0) {
            z = true;
        } else {
            z = false;
        }
        dq6Var.setClickable(z);
        dq6 dq6Var2 = this.J;
        if (i4 <= 0) {
            z2 = false;
        }
        dq6Var2.setEnabled(z2);
        this.J.setAlpha(f);
        dq6 dq6Var3 = this.J;
        if (f <= 0.0f) {
            i2 = 8;
        }
        dq6Var3.setVisibility(i2);
    }

    public final void n0(boolean z) {
        if (this.J == null) {
            return;
        }
        int i = cm7.a0(this.currentAccount).L;
        if (i > 0) {
            this.O[0].e(ki6.E(i, ','), false, z);
            return;
        }
        this.O[0].e(null, false, z);
    }

    public final int o0(int i) {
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
        e d0 = d0();
        if (d0 != null) {
            d0.onBeginSlide();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        s9d s9dVar = new s9d(uv7.f(this.currentAccount), this);
        s9dVar.b(uv7.a2);
        s9dVar.b(uv7.Z1);
        s9dVar.b(uv7.b2);
        s9dVar.b(uv7.L4);
        s9dVar.b(2);
        s9dVar.b(uv7.l0);
        s9dVar.b(uv7.U5);
        s9dVar.b(uv7.T3);
        s9dVar.b(uv7.k5);
        s9dVar.b(uv7.T5);
        s9dVar.c(uv7.V4);
        s9dVar.c(uv7.W4);
        s9dVar.c(uv7.y4);
        this.S = s9dVar;
        i0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        e41.h(this.b);
        s9d s9dVar = this.S;
        if (s9dVar != null) {
            s9dVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        xm5 xm5Var = this.U;
        if (xm5Var != null) {
            xm5Var.f(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        f0();
        h0();
        n0(true);
        i0();
        j0(false);
        if (this.V) {
            return;
        }
        if (this.U == null && zm5.r.c()) {
            bm.g3(new wp6(this, (byte) 9), 1500L);
        }
        this.V = true;
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        e d0 = d0();
        if (d0 != null) {
            d0.onSlideProgress(z, f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            f0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final void p0(int i, v06 v06Var) {
        if (this.currentAccount != i) {
            v06Var.v();
            LaunchActivity launchActivity = LaunchActivity.I1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        }
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        e d0 = d0();
        if (d0 != null) {
            d0.prepareFragmentToSlide(z, z2);
        }
    }

    public final void q0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!ilc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!ilc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new no6(num.intValue()));
        } else if (!ilc.n()) {
            showDialog(new eb6(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    public final void r0() {
        ilc userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        uv7.f(this.currentAccount).k(uv7.T5, new Object[0]);
    }

    public final void s0(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (ilc.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList, new wf6((byte) 2));
        v06 K = v06.K(this, view);
        if (ilc.c() < 4) {
            K.b(2131232054, ki6.M0(2131754477, null), new wp6(this, (byte) 2), false);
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
                int i4 = gyb.c6;
                Drawable V = gyb.V(getThemedColor(i4), i, i);
                ezb M = izb.M(i4);
                cyb resourceProvider = getResourceProvider();
                linearLayout.setBackground(V);
                izb.j(linearLayout, V, null, M, resourceProvider);
                TLRPC.User f = ilc.h(intValue).f();
                ad0 ad0Var = new ad0((cyb) null);
                ad0Var.q(f);
                am3 am3Var = new am3(this, getParentActivity(), z);
                linearLayout.addView(am3Var, l3f.t(34, 34, 16, 12, 0, 0, 0));
                mf0 mf0Var = new mf0(getParentActivity());
                if (z != 0) {
                    mf0Var.setScaleX(0.833f);
                    mf0Var.setScaleY(0.833f);
                }
                mf0Var.setRoundRadius(bm.M(16.0f));
                mf0Var.getImageReceiver().d = intValue;
                mf0Var.g(f, ad0Var);
                am3Var.addView(mf0Var, l3f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                izb.X(textView, gyb.d5, getResourceProvider());
                textView.setText(wlc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, l3f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ue(this, intValue, K, (byte) 9));
                K.r(linearLayout, l3f.o(230, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -bm.M(4.0f));
        ShapeDrawable Y = gyb.Y(bm.M(28.0f), getThemedColor(gyb.X5));
        Y.getPaint().setShadowLayer(bm.M(6.0f), 0.0f, bm.M(1.0f), gyb.p1(0.15f, -16777216));
        K.Z(Y);
        K.c0();
        zm5.r.a();
    }

    public final boolean t0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bq6.t0(android.view.View):boolean");
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 0) {
            m0();
            k0();
        }
    }

    public final om3 u0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        om3 om3Var = new om3(bundle);
        this.N = om3Var;
        om3Var.K3 = new w64(this);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new ssc(om3Var));
        return this.N;
    }

    public final void v0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            s55[] s55VarArr = this.O;
            if (i2 < s55VarArr.length) {
                s55 s55Var = s55VarArr[i2];
                if (o0(i2) == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                s55Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void w0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(o0(i) - f));
            s55 s55Var = this.O[i];
            s55Var.K = max;
            s55Var.J = z;
            s55Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override
    public final void E(float f, int i) {
    }
}
