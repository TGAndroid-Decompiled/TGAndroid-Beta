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
public final class bp6 extends pqc implements nu7, za4 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public qic G;
    public z05 H;
    public FrameLayout I;
    public ep6 J;
    public rm0 K;
    public yo6 L;
    public Integer M;
    public am3 N;
    public y45[] O;
    public int P;
    public int Q;
    public int R;
    public k7d S;
    public boolean T;
    public xl5 U;
    public boolean V;
    public final s45 W;
    public final v45 X;
    public final v45 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final on0 F = new on0(0, this, r63.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final wo6 b0 = new wo6(this, (byte) 0);

    public bp6() {
        if (Build.VERSION.SDK_INT >= 31) {
            v45 v45Var = new v45(null);
            w41 w41Var = new w41(this, false);
            if (v45Var.c == null) {
                v45Var.c = new ai9(v45Var.b, w41Var);
            }
            this.X = v45Var;
            v45 v45Var2 = new v45(null);
            w41 w41Var2 = new w41(this, true);
            if (v45Var2.c == null) {
                v45Var2.c = new ai9(v45Var2.b, w41Var2);
            }
            this.Y = v45Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new s45();
        this.w = getMessagesController().F3();
        this.x = getMessagesController().w();
        cz czVar = new cz(this, (byte) 12);
        setBulletinDelegate(czVar);
        e41.a(this.b, czVar);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.h5));
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    @Override
    public final e b0(int i) {
        boolean z = this.w;
        if (i == (!z)) {
            if (z) {
                return new ms7();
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
            return new mja(ku2.k("hasMainTabs", true));
        } else if (i == z) {
            am3 am3Var = new am3(ku2.k("hasMainTabs", true));
            this.N = am3Var;
            am3Var.K3 = new av4(this);
            return am3Var;
        } else if (i != 3) {
            return null;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("user_id", djc.h(this.currentAccount).e());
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
        ep6 ep6Var = new ep6(context, this.resourceProvider);
        this.J = ep6Var;
        ep6Var.setClipChildren(false);
        this.J.setPadding(am.M(12.0f), am.M(12.0f), am.M(12.0f), am.M(12.0f));
        this.J.setMaxWidth(am.M(344.0f));
        y45[] y45VarArr = new y45[6];
        this.O = y45VarArr;
        y45VarArr[0] = y45.c(context, this.resourceProvider, x45.r, 2131748434);
        this.O[1] = y45.c(context, this.resourceProvider, x45.h, 2131747924);
        this.O[2] = y45.c(context, this.resourceProvider, x45.f, 2131748433);
        this.O[3] = y45.c(context, this.resourceProvider, x45.s, 2131745145);
        this.O[4] = y45.c(context, this.resourceProvider, x45.n, 2131748435);
        y45[] y45VarArr2 = this.O;
        ewb ewbVar = this.resourceProvider;
        int i = this.currentAccount;
        y45 y45Var = new y45(context);
        y45Var.a.setText(jh6.M0(2131748432, null));
        y45Var.b.setVisibility(8);
        TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(djc.h(i).e()));
        zc0 zc0Var = new zc0(0, X1);
        lf0 lf0Var = new lf0(context);
        lf0Var.g(X1, zc0Var);
        lf0Var.setRoundRadius(am.M(11.0f));
        y45Var.c = lf0Var;
        y45Var.addView(lf0Var, b1f.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        y45Var.x = jwb.w0(jwb.Rl, ewbVar);
        y45Var.s = jwb.w0(jwb.Pl, ewbVar);
        y45Var.w = jwb.w0(jwb.Ql, ewbVar);
        y45Var.a();
        y45VarArr2[5] = y45Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final bp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                bp6 bp6Var = this.b;
                switch (b) {
                    case 0:
                        return bp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = bp6Var.a;
                        if (bp6Var.getParentActivity() == null || bp6Var.getParentActivity() == null || !bp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((nqc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof ms7) {
                                    ms7 ms7Var = (ms7) eVar;
                                    ms7Var.presentFragment(new lt7(new fj4(ms7Var, (byte) 21)));
                                } else {
                                    i2++;
                                }
                            } else {
                                bp6Var.presentFragment(new lt7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (bp6Var.getParentActivity() == null || bp6Var.getParentActivity() == null) {
                            return false;
                        }
                        uz5 K = uz5.K(bp6Var, view);
                        K.b(2131232109, jh6.M0(2131748010, null), new wo6(bp6Var, (byte) 5), false);
                        K.b(2131232093, jh6.M0(2131743010, null), new wo6(bp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -am.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                        b0.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 3:
                        if (bp6Var.getParentActivity() == null || bp6Var.getParentActivity() == null) {
                            return false;
                        }
                        uz5 K2 = uz5.K(bp6Var, view);
                        K2.b(2131231778, jh6.M0(2131749220, null), new wo6(bp6Var, (byte) 3), false);
                        K2.b(2131232063, jh6.M0(2131749052, null), new wo6(bp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -am.M(4.0f));
                        ShapeDrawable b02 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                        b02.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        bp6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[1].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final bp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                bp6 bp6Var = this.b;
                switch (b) {
                    case 0:
                        return bp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = bp6Var.a;
                        if (bp6Var.getParentActivity() == null || bp6Var.getParentActivity() == null || !bp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((nqc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof ms7) {
                                    ms7 ms7Var = (ms7) eVar;
                                    ms7Var.presentFragment(new lt7(new fj4(ms7Var, (byte) 21)));
                                } else {
                                    i2++;
                                }
                            } else {
                                bp6Var.presentFragment(new lt7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (bp6Var.getParentActivity() == null || bp6Var.getParentActivity() == null) {
                            return false;
                        }
                        uz5 K = uz5.K(bp6Var, view);
                        K.b(2131232109, jh6.M0(2131748010, null), new wo6(bp6Var, (byte) 5), false);
                        K.b(2131232093, jh6.M0(2131743010, null), new wo6(bp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -am.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                        b0.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 3:
                        if (bp6Var.getParentActivity() == null || bp6Var.getParentActivity() == null) {
                            return false;
                        }
                        uz5 K2 = uz5.K(bp6Var, view);
                        K2.b(2131231778, jh6.M0(2131749220, null), new wo6(bp6Var, (byte) 3), false);
                        K2.b(2131232063, jh6.M0(2131749052, null), new wo6(bp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -am.M(4.0f));
                        ShapeDrawable b02 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                        b02.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        bp6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final bp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                bp6 bp6Var = this.b;
                switch (b) {
                    case 0:
                        return bp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = bp6Var.a;
                        if (bp6Var.getParentActivity() == null || bp6Var.getParentActivity() == null || !bp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((nqc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof ms7) {
                                    ms7 ms7Var = (ms7) eVar;
                                    ms7Var.presentFragment(new lt7(new fj4(ms7Var, (byte) 21)));
                                } else {
                                    i2++;
                                }
                            } else {
                                bp6Var.presentFragment(new lt7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (bp6Var.getParentActivity() == null || bp6Var.getParentActivity() == null) {
                            return false;
                        }
                        uz5 K = uz5.K(bp6Var, view);
                        K.b(2131232109, jh6.M0(2131748010, null), new wo6(bp6Var, (byte) 5), false);
                        K.b(2131232093, jh6.M0(2131743010, null), new wo6(bp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -am.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                        b0.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 3:
                        if (bp6Var.getParentActivity() == null || bp6Var.getParentActivity() == null) {
                            return false;
                        }
                        uz5 K2 = uz5.K(bp6Var, view);
                        K2.b(2131231778, jh6.M0(2131749220, null), new wo6(bp6Var, (byte) 3), false);
                        K2.b(2131232063, jh6.M0(2131749052, null), new wo6(bp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -am.M(4.0f));
                        ShapeDrawable b02 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                        b02.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        bp6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final bp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                bp6 bp6Var = this.b;
                switch (b) {
                    case 0:
                        return bp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = bp6Var.a;
                        if (bp6Var.getParentActivity() == null || bp6Var.getParentActivity() == null || !bp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((nqc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof ms7) {
                                    ms7 ms7Var = (ms7) eVar;
                                    ms7Var.presentFragment(new lt7(new fj4(ms7Var, (byte) 21)));
                                } else {
                                    i2++;
                                }
                            } else {
                                bp6Var.presentFragment(new lt7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (bp6Var.getParentActivity() == null || bp6Var.getParentActivity() == null) {
                            return false;
                        }
                        uz5 K = uz5.K(bp6Var, view);
                        K.b(2131232109, jh6.M0(2131748010, null), new wo6(bp6Var, (byte) 5), false);
                        K.b(2131232093, jh6.M0(2131743010, null), new wo6(bp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -am.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                        b0.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 3:
                        if (bp6Var.getParentActivity() == null || bp6Var.getParentActivity() == null) {
                            return false;
                        }
                        uz5 K2 = uz5.K(bp6Var, view);
                        K2.b(2131231778, jh6.M0(2131749220, null), new wo6(bp6Var, (byte) 3), false);
                        K2.b(2131232063, jh6.M0(2131749052, null), new wo6(bp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -am.M(4.0f));
                        ShapeDrawable b02 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                        b02.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        bp6Var.s0(view);
                        return true;
                }
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final bp6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                bp6 bp6Var = this.b;
                switch (b) {
                    case 0:
                        return bp6Var.t0(view);
                    case 1:
                        SparseArray sparseArray = bp6Var.a;
                        if (bp6Var.getParentActivity() == null || bp6Var.getParentActivity() == null || !bp6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((nqc) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof ms7) {
                                    ms7 ms7Var = (ms7) eVar;
                                    ms7Var.presentFragment(new lt7(new fj4(ms7Var, (byte) 21)));
                                } else {
                                    i2++;
                                }
                            } else {
                                bp6Var.presentFragment(new lt7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (bp6Var.getParentActivity() == null || bp6Var.getParentActivity() == null) {
                            return false;
                        }
                        uz5 K = uz5.K(bp6Var, view);
                        K.b(2131232109, jh6.M0(2131748010, null), new wo6(bp6Var, (byte) 5), false);
                        K.b(2131232093, jh6.M0(2131743010, null), new wo6(bp6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -am.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                        b0.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 3:
                        if (bp6Var.getParentActivity() == null || bp6Var.getParentActivity() == null) {
                            return false;
                        }
                        uz5 K2 = uz5.K(bp6Var, view);
                        K2.b(2131231778, jh6.M0(2131749220, null), new wo6(bp6Var, (byte) 3), false);
                        K2.b(2131232063, jh6.M0(2131749052, null), new wo6(bp6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -am.M(4.0f));
                        ShapeDrawable b02 = jwb.b0(am.M(28.0f), bp6Var.getThemedColor(jwb.d6));
                        b02.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        bp6Var.s0(view);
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
            y45 y45Var2 = this.O[i3];
            y45Var2.setOnClickListener(new w0(this, i3, (byte) 11));
            this.J.addView(this.O[i3]);
            this.J.j(y45Var2, true, false);
        }
        l0(false);
        v0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(jwb.d6);
        s45 s45Var = this.W;
        s45Var.a(themedColor);
        frc frcVar = new frc(this.b);
        q45 q45Var = this.X;
        if (q45Var == null) {
            q45Var = s45Var;
        }
        q45 q45Var2 = this.Y;
        if (q45Var2 == null) {
            q45Var2 = s45Var;
        }
        tm0 tm0Var = new tm0(q45Var, q45Var2, s45Var);
        u76 u76Var = this.b;
        tm0Var.h = frcVar;
        tm0Var.i = u76Var;
        tm0Var.k = true;
        rm0 c = tm0Var.c(this.J, o2e.g(this.resourceProvider), false);
        this.K = c;
        c.s(am.M(28.0f));
        this.K.r(am.M(7.666f));
        this.J.setBackground(this.K);
        tm0 tm0Var2 = new tm0(s45Var, s45Var, s45Var);
        u76 u76Var2 = this.b;
        tm0Var2.h = frcVar;
        tm0Var2.i = u76Var2;
        this.L = new View(context);
        an0 an0Var = new an0(tm0Var2.c(this.L, null, false));
        an0Var.b(am.M(60.0f), true);
        this.L.setBackground(an0Var);
        this.b.addView(this.L, b1f.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new f20((byte) 1));
        this.I.addView(this.J, b1f.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, b1f.e(-1, -2, 80));
        z05 z05Var = new z05(context, (byte) 1);
        this.H = z05Var;
        this.b.addView(z05Var, b1f.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        z05 z05Var2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        qic qicVar = new qic(parentActivity, z05Var2);
        this.G = qicVar;
        qicVar.updateAppUpdateViews(this.currentAccount, false);
        n0(false);
        return this.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        y45 y45Var;
        LaunchActivity launchActivity;
        boolean z = true;
        if (i != ru7.L4 && i != 2) {
            if (i == ru7.W4) {
                qic qicVar = this.G;
                if (qicVar != null) {
                    qicVar.updateFileProgress(null);
                    this.G.updateAppUpdateViews(this.currentAccount, true);
                    return;
                }
                return;
            } else if (i == ru7.a2) {
                String str = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate = uma.e1;
                if (tL_help_appUpdate != null && tL_help_appUpdate.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == ru7.b2) {
                String str2 = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate2 = uma.e1;
                if (tL_help_appUpdate2 != null && tL_help_appUpdate2.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == ru7.Z1) {
                qic qicVar2 = this.G;
                if (qicVar2 != null) {
                    qicVar2.updateFileProgress(objArr);
                    return;
                }
                return;
            } else if (i == ru7.V4) {
                qic qicVar3 = this.G;
                if (qicVar3 != null && (launchActivity = LaunchActivity.I1) != null) {
                    int i3 = this.currentAccount;
                    if (launchActivity.e0.size() != 1) {
                        z = false;
                    }
                    qicVar3.updateAppUpdateViews(i3, z);
                    return;
                }
                return;
            } else if (i == ru7.y4) {
                int currentPosition = this.c.getCurrentPosition();
                SparseArray sparseArray = this.a;
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    nqc nqcVar = (nqc) sparseArray.valueAt(i4);
                    if (sparseArray.keyAt(i4) != currentPosition && nqcVar != null) {
                        nqcVar.a.clearViews();
                    }
                }
                return;
            } else if (i == ru7.l0) {
                y45[] y45VarArr = this.O;
                if (y45VarArr != null && (y45Var = y45VarArr[5]) != null) {
                    int i5 = this.currentAccount;
                    TLRPC.User X1 = li7.s1(i5).X1(Long.valueOf(djc.h(i5).e()));
                    y45Var.c.g(X1, new zc0(0, X1));
                    return;
                }
                return;
            } else if (i == ru7.U5) {
                h0();
                return;
            } else if (i != ru7.T3 && i != ru7.k5 && i != ru7.T5) {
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
        v45 v45Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && (v45Var = this.X) != null && (view = this.fragmentView) != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            g0();
            p45 f = y35.f();
            if (!f.a) {
                v45Var = null;
            } else if (!f.b || i < 33) {
                v45Var = this.Y;
            }
            if (v45Var != null) {
                v45Var.m(measuredWidth, measuredHeight);
                v45Var.c.a();
            }
        }
    }

    public final void f0() {
        float f;
        int themedColor = getThemedColor(jwb.a7);
        int themedColor2 = getThemedColor(jwb.d6);
        oqc oqcVar = this.c;
        if (oqcVar != null) {
            f = oqcVar.n(this.w ? 1 : 0);
        } else {
            f = 1.0f;
        }
        this.W.a(vo2.f(f, themedColor, themedColor2));
        yo6 yo6Var = this.L;
        if (yo6Var != null) {
            yo6Var.invalidate();
        }
        rm0 rm0Var = this.K;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        e0();
        yo6 yo6Var2 = this.L;
        if (yo6Var2 != null) {
            yo6Var2.invalidate();
        }
        ep6 ep6Var = this.J;
        if (ep6Var != null) {
            ep6Var.invalidate();
        }
        y45[] y45VarArr = this.O;
        if (y45VarArr != null) {
            for (y45 y45Var : y45VarArr) {
                y45Var.g();
            }
        }
    }

    public final void g0() {
        int i;
        int height;
        if (Build.VERSION.SDK_INT >= 31 && this.X != null && this.b != null) {
            z05 z05Var = this.H;
            if (z05Var != null && z05Var.a()) {
                i = am.M(44.0f);
            } else {
                i = 0;
            }
            int height2 = (((this.b.getHeight() - this.P) - i) - am.M(8.0f)) - am.M(56.0f);
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = ((nqc) sparseArray.valueAt(i2)).a;
                View view = eVar.fragmentView;
                if (view != null && view.getWidth() > 0) {
                    if (height2 >= view.getHeight()) {
                        eVar.setParentGlass(null, null);
                    } else {
                        RectF rectF = this.a0;
                        rectF.set(0.0f, height2 - am.M(1.0f), view.getWidth(), am.M(1.0f) + height);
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
    public final tv3 getEdgeToEdgeSupportMode() {
        return tv3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    public final void h0() {
        y45 y45Var;
        if (this.J != null && (y45Var = this.O[2]) != null) {
            if (this.w) {
                y45Var.e(null, true, false);
                return;
            }
            boolean w = px2.w();
            if (w) {
                li7.f1().edit().putBoolean("askAboutContacts2", true).apply();
            }
            if (djc.h(this.currentAccount).V && !w && li7.f1().getBoolean("askAboutContacts2", true)) {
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
        oqc oqcVar;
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
        if (objArr != null && this.fragmentView != null && (oqcVar = this.c) != null && (oqcVar.I || oqcVar.p())) {
            this.y = true;
            return;
        }
        this.w = F3;
        this.x = w;
        boolean[] zArr = this.E;
        if (objArr != null) {
            SparseArray sparseArray = this.a;
            nqc nqcVar = (nqc) sparseArray.get(0);
            nqc nqcVar2 = (nqc) sparseArray.get(1);
            sparseArray.remove(0);
            sparseArray.remove(1);
            if (nqcVar != null) {
                sparseArray.put(1, nqcVar);
            }
            if (nqcVar2 != null) {
                sparseArray.put(0, nqcVar2);
            }
            int i2 = this.d;
            if (i2 == 0) {
                this.d = 1;
            } else if (i2 == 1) {
                this.d = 0;
            }
            oqc oqcVar2 = this.c;
            if (oqcVar2 != null && this.fragmentView != null && ((currentPosition = oqcVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
                oqc oqcVar3 = this.c;
                if (currentPosition == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                oqcVar3.setPosition(i);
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
        oqc oqcVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view != null && (oqcVar = this.c) != null) {
            if (!oqcVar.I && !oqcVar.p() && this.c.getViewPages()[1] == null) {
                int currentPosition = this.c.getCurrentPosition();
                for (int i = 0; i < zArr.length; i++) {
                    if (zArr[i]) {
                        if (currentPosition != i) {
                            c0(i);
                            zArr[i] = false;
                        } else if (z) {
                            am.f3(new wo6(this, (byte) 8));
                        } else {
                            this.c.C(this.w ? 1 : 0);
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
        oqc oqcVar = this.c;
        if (oqcVar != null && this.L != null) {
            float a = 1.0f - i2f.a(Math.abs(3.0f - oqcVar.getPositionAnimated()), 0.0f, 1.0f);
            float U1 = (1.0f - ((1.0f - am.U1(0.0f, 1.0f, am.S0(this.P))) * a)) * this.F.e;
            this.L.setAlpha(U1);
            this.L.setTranslationY(a * am.M(48.0f));
            yo6 yo6Var = this.L;
            if (U1 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            yo6Var.setVisibility(i);
        }
    }

    public final void l0(boolean z) {
        ep6 ep6Var = this.J;
        if (ep6Var != null) {
            ep6Var.j(this.O[1], this.w, z);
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
            i = am.M(44.0f);
        } else {
            i = 0;
        }
        int i3 = -i;
        float f = this.F.e;
        this.I.setTranslationY(am.X1(f, am.M(40.0f) + i3, i3));
        ep6 ep6Var = this.J;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        boolean z2 = true;
        if (i4 > 0) {
            z = true;
        } else {
            z = false;
        }
        ep6Var.setClickable(z);
        ep6 ep6Var2 = this.J;
        if (i4 <= 0) {
            z2 = false;
        }
        ep6Var2.setEnabled(z2);
        this.J.setAlpha(f);
        ep6 ep6Var3 = this.J;
        if (f <= 0.0f) {
            i2 = 8;
        }
        ep6Var3.setVisibility(i2);
    }

    public final void n0(boolean z) {
        if (this.J == null) {
            return;
        }
        int i = zk7.a0(this.currentAccount).L;
        if (i > 0) {
            this.O[0].e(jh6.E(i, ','), false, z);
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
                this.c.C(z2 ? 1 : 0);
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
        k7d k7dVar = new k7d(ru7.f(this.currentAccount), this);
        k7dVar.b(ru7.a2);
        k7dVar.b(ru7.Z1);
        k7dVar.b(ru7.b2);
        k7dVar.b(ru7.L4);
        k7dVar.b(2);
        k7dVar.b(ru7.l0);
        k7dVar.b(ru7.U5);
        k7dVar.b(ru7.T3);
        k7dVar.b(ru7.k5);
        k7dVar.b(ru7.T5);
        k7dVar.c(ru7.V4);
        k7dVar.c(ru7.W4);
        k7dVar.c(ru7.y4);
        this.S = k7dVar;
        i0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        e41.h(this.b);
        k7d k7dVar = this.S;
        if (k7dVar != null) {
            k7dVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        xl5 xl5Var = this.U;
        if (xl5Var != null) {
            xl5Var.f(true);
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
        if (this.U == null && zl5.r.c()) {
            am.g3(new wo6(this, (byte) 9), 1500L);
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
            lf4.g(e, true);
        }
    }

    public final void p0(int i, uz5 uz5Var) {
        if (this.currentAccount != i) {
            uz5Var.v();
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

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (i == 0) {
            m0();
            k0();
        }
    }

    public final void q0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!djc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!djc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new nn6(num.intValue()));
        } else if (!djc.n()) {
            showDialog(new da6(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    public final void r0() {
        djc userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        ru7.f(this.currentAccount).k(ru7.T5, new Object[0]);
    }

    public final void s0(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (djc.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList, new ve6((byte) 2));
        uz5 K = uz5.K(this, view);
        if (djc.c() < 4) {
            K.b(2131232054, jh6.M0(2131754477, null), new wo6(this, (byte) 2), false);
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
                int i4 = jwb.i6;
                Drawable Y = jwb.Y(getThemedColor(i4), i, i);
                dxb M = hxb.M(i4);
                ewb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                hxb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = djc.h(intValue).f();
                zc0 zc0Var = new zc0((ewb) null);
                zc0Var.q(f);
                ml3 ml3Var = new ml3(this, getParentActivity(), z);
                linearLayout.addView(ml3Var, b1f.t(34, 34, 16, 12, 0, 0, 0));
                lf0 lf0Var = new lf0(getParentActivity());
                if (z != 0) {
                    lf0Var.setScaleX(0.833f);
                    lf0Var.setScaleY(0.833f);
                }
                lf0Var.setRoundRadius(am.M(16.0f));
                lf0Var.getImageReceiver().d = intValue;
                lf0Var.g(f, zc0Var);
                ml3Var.addView(lf0Var, b1f.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                hxb.X(textView, jwb.j5, getResourceProvider());
                textView.setText(rjc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, b1f.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new te(this, intValue, K, (byte) 9));
                K.r(linearLayout, b1f.o(230, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -am.M(4.0f));
        ShapeDrawable b0 = jwb.b0(am.M(28.0f), getThemedColor(jwb.d6));
        b0.getPaint().setShadowLayer(am.M(6.0f), 0.0f, am.M(1.0f), jwb.r1(0.15f, -16777216));
        K.Z(b0);
        K.c0();
        zl5.r.a();
    }

    public final boolean t0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp6.t0(android.view.View):boolean");
    }

    public final am3 u0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        am3 am3Var = new am3(bundle);
        this.N = am3Var;
        am3Var.K3 = new av4(this);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new nqc(am3Var));
        return this.N;
    }

    public final void v0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            y45[] y45VarArr = this.O;
            if (i2 < y45VarArr.length) {
                y45 y45Var = y45VarArr[i2];
                if (o0(i2) == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                y45Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void w0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(o0(i) - f));
            y45 y45Var = this.O[i];
            y45Var.K = max;
            y45Var.J = z;
            y45Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override
    public final void I(float f, int i) {
    }
}
