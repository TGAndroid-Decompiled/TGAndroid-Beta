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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class hn6 extends hrf implements ss7, ka4 {
    public static final int[] f0 = {1, 0, 2, 3, 4, 5};
    public lhf J;
    public g05 K;
    public FrameLayout L;
    public jn6 M;
    public cn0 N;
    public en6 O;
    public Integer P;
    public jl3 Q;
    public n45[] R;
    public int S;
    public int T;
    public int U;
    public r7g V;
    public boolean W;
    public wj5 X;
    public boolean Y;
    public final g45 Z;
    public final k45 a0;
    public final k45 b0;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] H = new boolean[4];
    public final zn0 I = new zn0(0, this, t43.h, 380, true);
    public final RectF c0 = new RectF();
    public final RectF d0 = new RectF();
    public final cn6 e0 = new cn6(this, (byte) 0);

    public hn6() {
        if (Build.VERSION.SDK_INT >= 31) {
            k45 k45Var = new k45(null);
            t41 t41Var = new t41((Object) this, false, (byte) 10);
            if (k45Var.c == null) {
                k45Var.c = new te9(k45Var.b, t41Var);
            }
            this.a0 = k45Var;
            k45 k45Var2 = new k45(null);
            t41 t41Var2 = new t41((Object) this, true, (byte) 10);
            if (k45Var2.c == null) {
                k45Var2.c = new te9(k45Var2.b, t41Var2);
            }
            this.b0 = k45Var2;
        } else {
            this.a0 = null;
            this.b0 = null;
        }
        this.Z = new g45();
        this.w = getMessagesController().I3();
        this.x = getMessagesController().w();
        pz pzVar = new pz(this, (byte) 13);
        setBulletinDelegate(pzVar);
        c41.a(this.b, pzVar);
    }

    public final jl3 A0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        jl3 jl3Var = new jl3(bundle);
        this.Q = jl3Var;
        jl3Var.N3 = new lh3(this, (byte) 20);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new frf(jl3Var));
        return this.Q;
    }

    public final void B0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            n45[] n45VarArr = this.R;
            if (i2 < n45VarArr.length) {
                n45 n45Var = n45VarArr[i2];
                if (u0(i2) == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                n45Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void C0(boolean z, float f) {
        for (int i = 0; i < this.R.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(u0(i) - f));
            n45 n45Var = this.R[i];
            n45Var.N = max;
            n45Var.M = z;
            n45Var.invalidate();
        }
        this.M.invalidate();
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        if (i == 0) {
            s0();
            q0();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.b5));
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override
    public final boolean canBeginSlide() {
        e j0 = j0();
        if (j0 != null && j0.canBeginSlide()) {
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        super.createView(context);
        jn6 jn6Var = new jn6(context, this.resourceProvider);
        this.M = jn6Var;
        jn6Var.setClipChildren(false);
        this.M.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
        this.M.setMaxWidth(pm.M(344.0f));
        n45[] n45VarArr = new n45[6];
        this.R = n45VarArr;
        n45VarArr[0] = n45.c(context, this.resourceProvider, m45.r, 2131748313);
        this.R[1] = n45.c(context, this.resourceProvider, m45.h, 2131747798);
        this.R[2] = n45.c(context, this.resourceProvider, m45.f, 2131748312);
        this.R[3] = n45.c(context, this.resourceProvider, m45.s, 2131745018);
        this.R[4] = n45.c(context, this.resourceProvider, m45.n, 2131748314);
        n45[] n45VarArr2 = this.R;
        wue wueVar = this.resourceProvider;
        int i = this.currentAccount;
        n45 n45Var = new n45(context);
        n45Var.a.setText(rf6.M0(2131748311, null));
        n45Var.b.setVisibility(8);
        s8d b2 = gg7.w1(i).b2(Long.valueOf(zhf.h(i).e()));
        nd0 nd0Var = new nd0(0, b2);
        wf0 wf0Var = new wf0(context);
        wf0Var.g(b2, nd0Var);
        wf0Var.setRoundRadius(pm.M(11.0f));
        n45Var.c = wf0Var;
        n45Var.addView(wf0Var, g2i.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        n45Var.x = ave.u0(ave.Ll, wueVar);
        n45Var.s = ave.u0(ave.Jl, wueVar);
        n45Var.w = ave.u0(ave.Kl, wueVar);
        n45Var.a();
        n45VarArr2[5] = n45Var;
        this.R[0].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final hn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                hn6 hn6Var = this.b;
                switch (b) {
                    case 0:
                        return hn6Var.z0(view);
                    case 1:
                        SparseArray sparseArray = hn6Var.a;
                        if (hn6Var.getParentActivity() == null || hn6Var.getParentActivity() == null || !hn6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((frf) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof rq7) {
                                    rq7 rq7Var = (rq7) eVar;
                                    rq7Var.presentFragment(new pr7(new lh3(rq7Var, (byte) 26)));
                                } else {
                                    i2++;
                                }
                            } else {
                                hn6Var.presentFragment(new pr7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (hn6Var.getParentActivity() == null || hn6Var.getParentActivity() == null) {
                            return false;
                        }
                        wx5 K = wx5.K(hn6Var, view);
                        K.b(2131232114, rf6.M0(2131747884, null), new cn6(hn6Var, (byte) 5), false);
                        K.b(2131232098, rf6.M0(2131742847, null), new cn6(hn6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -pm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = ave.Z(pm.M(28.0f), hn6Var.getThemedColor(ave.X5));
                        Z.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), ave.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (hn6Var.getParentActivity() == null || hn6Var.getParentActivity() == null) {
                            return false;
                        }
                        wx5 K2 = wx5.K(hn6Var, view);
                        K2.b(2131231783, rf6.M0(2131749132, null), new cn6(hn6Var, (byte) 3), false);
                        K2.b(2131232068, rf6.M0(2131748964, null), new cn6(hn6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -pm.M(4.0f));
                        ShapeDrawable Z2 = ave.Z(pm.M(28.0f), hn6Var.getThemedColor(ave.X5));
                        Z2.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), ave.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        hn6Var.y0(view);
                        return true;
                }
            }
        });
        this.R[1].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final hn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                hn6 hn6Var = this.b;
                switch (b) {
                    case 0:
                        return hn6Var.z0(view);
                    case 1:
                        SparseArray sparseArray = hn6Var.a;
                        if (hn6Var.getParentActivity() == null || hn6Var.getParentActivity() == null || !hn6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((frf) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof rq7) {
                                    rq7 rq7Var = (rq7) eVar;
                                    rq7Var.presentFragment(new pr7(new lh3(rq7Var, (byte) 26)));
                                } else {
                                    i2++;
                                }
                            } else {
                                hn6Var.presentFragment(new pr7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (hn6Var.getParentActivity() == null || hn6Var.getParentActivity() == null) {
                            return false;
                        }
                        wx5 K = wx5.K(hn6Var, view);
                        K.b(2131232114, rf6.M0(2131747884, null), new cn6(hn6Var, (byte) 5), false);
                        K.b(2131232098, rf6.M0(2131742847, null), new cn6(hn6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -pm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = ave.Z(pm.M(28.0f), hn6Var.getThemedColor(ave.X5));
                        Z.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), ave.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (hn6Var.getParentActivity() == null || hn6Var.getParentActivity() == null) {
                            return false;
                        }
                        wx5 K2 = wx5.K(hn6Var, view);
                        K2.b(2131231783, rf6.M0(2131749132, null), new cn6(hn6Var, (byte) 3), false);
                        K2.b(2131232068, rf6.M0(2131748964, null), new cn6(hn6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -pm.M(4.0f));
                        ShapeDrawable Z2 = ave.Z(pm.M(28.0f), hn6Var.getThemedColor(ave.X5));
                        Z2.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), ave.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        hn6Var.y0(view);
                        return true;
                }
            }
        });
        this.R[2].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final hn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                hn6 hn6Var = this.b;
                switch (b) {
                    case 0:
                        return hn6Var.z0(view);
                    case 1:
                        SparseArray sparseArray = hn6Var.a;
                        if (hn6Var.getParentActivity() == null || hn6Var.getParentActivity() == null || !hn6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((frf) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof rq7) {
                                    rq7 rq7Var = (rq7) eVar;
                                    rq7Var.presentFragment(new pr7(new lh3(rq7Var, (byte) 26)));
                                } else {
                                    i2++;
                                }
                            } else {
                                hn6Var.presentFragment(new pr7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (hn6Var.getParentActivity() == null || hn6Var.getParentActivity() == null) {
                            return false;
                        }
                        wx5 K = wx5.K(hn6Var, view);
                        K.b(2131232114, rf6.M0(2131747884, null), new cn6(hn6Var, (byte) 5), false);
                        K.b(2131232098, rf6.M0(2131742847, null), new cn6(hn6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -pm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = ave.Z(pm.M(28.0f), hn6Var.getThemedColor(ave.X5));
                        Z.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), ave.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (hn6Var.getParentActivity() == null || hn6Var.getParentActivity() == null) {
                            return false;
                        }
                        wx5 K2 = wx5.K(hn6Var, view);
                        K2.b(2131231783, rf6.M0(2131749132, null), new cn6(hn6Var, (byte) 3), false);
                        K2.b(2131232068, rf6.M0(2131748964, null), new cn6(hn6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -pm.M(4.0f));
                        ShapeDrawable Z2 = ave.Z(pm.M(28.0f), hn6Var.getThemedColor(ave.X5));
                        Z2.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), ave.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        hn6Var.y0(view);
                        return true;
                }
            }
        });
        this.R[4].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final hn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                hn6 hn6Var = this.b;
                switch (b) {
                    case 0:
                        return hn6Var.z0(view);
                    case 1:
                        SparseArray sparseArray = hn6Var.a;
                        if (hn6Var.getParentActivity() == null || hn6Var.getParentActivity() == null || !hn6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((frf) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof rq7) {
                                    rq7 rq7Var = (rq7) eVar;
                                    rq7Var.presentFragment(new pr7(new lh3(rq7Var, (byte) 26)));
                                } else {
                                    i2++;
                                }
                            } else {
                                hn6Var.presentFragment(new pr7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (hn6Var.getParentActivity() == null || hn6Var.getParentActivity() == null) {
                            return false;
                        }
                        wx5 K = wx5.K(hn6Var, view);
                        K.b(2131232114, rf6.M0(2131747884, null), new cn6(hn6Var, (byte) 5), false);
                        K.b(2131232098, rf6.M0(2131742847, null), new cn6(hn6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -pm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = ave.Z(pm.M(28.0f), hn6Var.getThemedColor(ave.X5));
                        Z.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), ave.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (hn6Var.getParentActivity() == null || hn6Var.getParentActivity() == null) {
                            return false;
                        }
                        wx5 K2 = wx5.K(hn6Var, view);
                        K2.b(2131231783, rf6.M0(2131749132, null), new cn6(hn6Var, (byte) 3), false);
                        K2.b(2131232068, rf6.M0(2131748964, null), new cn6(hn6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -pm.M(4.0f));
                        ShapeDrawable Z2 = ave.Z(pm.M(28.0f), hn6Var.getThemedColor(ave.X5));
                        Z2.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), ave.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        hn6Var.y0(view);
                        return true;
                }
            }
        });
        this.R[5].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final hn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                hn6 hn6Var = this.b;
                switch (b) {
                    case 0:
                        return hn6Var.z0(view);
                    case 1:
                        SparseArray sparseArray = hn6Var.a;
                        if (hn6Var.getParentActivity() == null || hn6Var.getParentActivity() == null || !hn6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((frf) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof rq7) {
                                    rq7 rq7Var = (rq7) eVar;
                                    rq7Var.presentFragment(new pr7(new lh3(rq7Var, (byte) 26)));
                                } else {
                                    i2++;
                                }
                            } else {
                                hn6Var.presentFragment(new pr7(null));
                            }
                        }
                        return true;
                    case 2:
                        if (hn6Var.getParentActivity() == null || hn6Var.getParentActivity() == null) {
                            return false;
                        }
                        wx5 K = wx5.K(hn6Var, view);
                        K.b(2131232114, rf6.M0(2131747884, null), new cn6(hn6Var, (byte) 5), false);
                        K.b(2131232098, rf6.M0(2131742847, null), new cn6(hn6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -pm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = ave.Z(pm.M(28.0f), hn6Var.getThemedColor(ave.X5));
                        Z.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), ave.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (hn6Var.getParentActivity() == null || hn6Var.getParentActivity() == null) {
                            return false;
                        }
                        wx5 K2 = wx5.K(hn6Var, view);
                        K2.b(2131231783, rf6.M0(2131749132, null), new cn6(hn6Var, (byte) 3), false);
                        K2.b(2131232068, rf6.M0(2131748964, null), new cn6(hn6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -pm.M(4.0f));
                        ShapeDrawable Z2 = ave.Z(pm.M(28.0f), hn6Var.getThemedColor(ave.X5));
                        Z2.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), ave.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        hn6Var.y0(view);
                        return true;
                }
            }
        });
        this.M.T.add(this.R[0]);
        this.M.T.add(this.R[1]);
        this.M.T.add(this.R[2]);
        this.M.T.add(this.R[4]);
        this.M.T.add(this.R[5]);
        for (int i2 = 0; i2 < 6; i2++) {
            int i3 = f0[i2];
            n45 n45Var2 = this.R[i3];
            n45Var2.setOnClickListener(new v0(this, i3, (byte) 11));
            this.M.addView(this.R[i3]);
            this.M.j(n45Var2, true, false);
        }
        r0(false);
        B0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(ave.X5);
        g45 g45Var = this.Z;
        g45Var.a(themedColor);
        xrf xrfVar = new xrf(this.b);
        b45 b45Var = this.a0;
        if (b45Var == null) {
            b45Var = g45Var;
        }
        b45 b45Var2 = this.b0;
        if (b45Var2 == null) {
            b45Var2 = g45Var;
        }
        en0 en0Var = new en0(b45Var, b45Var2, g45Var);
        ju5 ju5Var = this.b;
        en0Var.h = xrfVar;
        en0Var.i = ju5Var;
        en0Var.k = true;
        cn0 c = en0Var.c(this.M, u3h.g(this.resourceProvider), false);
        this.N = c;
        c.s(pm.M(28.0f));
        this.N.r(pm.M(7.666f));
        this.M.setBackground(this.N);
        en0 en0Var2 = new en0(g45Var, g45Var, g45Var);
        ju5 ju5Var2 = this.b;
        en0Var2.h = xrfVar;
        en0Var2.i = ju5Var2;
        this.O = new View(context);
        ln0 ln0Var = new ln0(en0Var2.c(this.O, null, false));
        ln0Var.b(pm.M(60.0f), true);
        this.O.setBackground(ln0Var);
        this.b.addView(this.O, g2i.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setOnClickListener(new u20((byte) 1));
        this.L.addView(this.M, g2i.e(-1, 72, 81));
        this.L.setClipToPadding(false);
        this.b.addView(this.L, g2i.e(-1, -2, 80));
        g05 g05Var = new g05(context, (byte) 1);
        this.K = g05Var;
        this.b.addView(g05Var, g2i.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        g05 g05Var2 = this.K;
        ((ApplicationLoaderImpl) aVar).getClass();
        lhf lhfVar = new lhf(parentActivity, g05Var2);
        this.J = lhfVar;
        lhfVar.updateAppUpdateViews(this.currentAccount, false);
        t0(false);
        return this.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        n45 n45Var;
        LaunchActivity launchActivity;
        boolean z = true;
        if (i != ws7.P4 && i != 2) {
            if (i == ws7.a5) {
                lhf lhfVar = this.J;
                if (lhfVar != null) {
                    lhfVar.updateFileProgress(null);
                    this.J.updateAppUpdateViews(this.currentAccount, true);
                    return;
                }
                return;
            } else if (i == ws7.a2) {
                String str = (String) objArr[0];
                ljd ljdVar = oia.f1;
                if (ljdVar != null && ljdVar.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == ws7.b2) {
                String str2 = (String) objArr[0];
                ljd ljdVar2 = oia.f1;
                if (ljdVar2 != null && ljdVar2.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == ws7.Z1) {
                lhf lhfVar2 = this.J;
                if (lhfVar2 != null) {
                    lhfVar2.updateFileProgress(objArr);
                    return;
                }
                return;
            } else if (i == ws7.Z4) {
                lhf lhfVar3 = this.J;
                if (lhfVar3 != null && (launchActivity = LaunchActivity.N1) != null) {
                    int i3 = this.currentAccount;
                    if (launchActivity.h0.size() != 1) {
                        z = false;
                    }
                    lhfVar3.updateAppUpdateViews(i3, z);
                    return;
                }
                return;
            } else if (i == ws7.C4) {
                int currentPosition = this.c.getCurrentPosition();
                SparseArray sparseArray = this.a;
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    frf frfVar = (frf) sparseArray.valueAt(i4);
                    if (sparseArray.keyAt(i4) != currentPosition && frfVar != null) {
                        frfVar.a.clearViews();
                    }
                }
                return;
            } else if (i == ws7.l0) {
                n45[] n45VarArr = this.R;
                if (n45VarArr != null && (n45Var = n45VarArr[5]) != null) {
                    int i5 = this.currentAccount;
                    s8d b2 = gg7.w1(i5).b2(Long.valueOf(zhf.h(i5).e()));
                    n45Var.c.g(b2, new nd0(0, b2));
                    return;
                }
                return;
            } else if (i == ws7.Y5) {
                n0();
                return;
            } else if (i != ws7.W3 && i != ws7.o5 && i != ws7.X5) {
                return;
            } else {
                o0();
                return;
            }
        }
        View view = this.fragmentView;
        t0((view == null || !view.isAttachedToWindow()) ? false : false);
    }

    @Override
    public final e f0(int i) {
        boolean z = this.w;
        if (i == (!z)) {
            if (z) {
                return new rq7();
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
                return new la1(bundle2);
            }
            return new jfa(os2.m("hasMainTabs", true));
        } else if (i == z) {
            jl3 jl3Var = new jl3(os2.m("hasMainTabs", true));
            this.Q = jl3Var;
            jl3Var.N3 = new lh3(this, (byte) 20);
            return jl3Var;
        } else if (i != 3) {
            return null;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("user_id", zhf.h(this.currentAccount).e());
            bundle3.putBoolean("my_profile", true);
            bundle3.putBoolean("hasMainTabs", true);
            return new ProfileActivity(bundle3, null);
        }
    }

    @Override
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        e j0 = j0();
        if (j0 != null) {
            return j0.getCustomSlideTransition(z, z2, f);
        }
        return null;
    }

    @Override
    public final jv3 getEdgeToEdgeSupportMode() {
        return jv3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    public final void k0() {
        k45 k45Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && (k45Var = this.a0) != null && (view = this.fragmentView) != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            m0();
            a45 f = j35.f();
            if (!f.a) {
                k45Var = null;
            } else if (!f.b || i < 33) {
                k45Var = this.b0;
            }
            if (k45Var != null) {
                k45Var.o(measuredWidth, measuredHeight);
                k45Var.c.a();
            }
        }
    }

    public final void l0() {
        float f;
        int themedColor = getThemedColor(ave.U6);
        int themedColor2 = getThemedColor(ave.X5);
        grf grfVar = this.c;
        if (grfVar != null) {
            f = grfVar.o(this.w ? 1 : 0);
        } else {
            f = 1.0f;
        }
        this.Z.a(en2.f(f, themedColor, themedColor2));
        en6 en6Var = this.O;
        if (en6Var != null) {
            en6Var.invalidate();
        }
        cn0 cn0Var = this.N;
        if (cn0Var != null) {
            cn0Var.updateColors();
        }
        k0();
        en6 en6Var2 = this.O;
        if (en6Var2 != null) {
            en6Var2.invalidate();
        }
        jn6 jn6Var = this.M;
        if (jn6Var != null) {
            jn6Var.invalidate();
        }
        n45[] n45VarArr = this.R;
        if (n45VarArr != null) {
            for (n45 n45Var : n45VarArr) {
                n45Var.g();
            }
        }
    }

    public final void m0() {
        int i;
        int height;
        if (Build.VERSION.SDK_INT >= 31 && this.a0 != null && this.b != null) {
            g05 g05Var = this.K;
            if (g05Var != null && g05Var.a()) {
                i = pm.M(44.0f);
            } else {
                i = 0;
            }
            int height2 = (((this.b.getHeight() - this.S) - i) - pm.M(8.0f)) - pm.M(56.0f);
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = ((frf) sparseArray.valueAt(i2)).a;
                View view = eVar.fragmentView;
                if (view != null && view.getWidth() > 0) {
                    if (height2 >= view.getHeight()) {
                        eVar.setParentGlass(null, null);
                    } else {
                        RectF rectF = this.d0;
                        rectF.set(0.0f, height2 - pm.M(1.0f), view.getWidth(), pm.M(1.0f) + height);
                        eVar.setParentGlass(rectF, this.e0);
                    }
                }
            }
        }
    }

    public final void n0() {
        n45 n45Var;
        if (this.M != null && (n45Var = this.R[2]) != null) {
            if (this.w) {
                n45Var.e(null, true, false);
                return;
            }
            boolean w = uv2.w();
            if (w) {
                gg7.h1().edit().putBoolean("askAboutContacts2", true).apply();
            }
            if (zhf.h(this.currentAccount).Y && !w && gg7.h1().getBoolean("askAboutContacts2", true)) {
                this.R[2].e("!", true, true);
            } else {
                this.R[2].e(null, true, true);
            }
        }
    }

    public final void o0() {
        Object[] objArr;
        Object[] objArr2;
        int currentPosition;
        int i;
        grf grfVar;
        boolean I3 = getMessagesController().I3();
        boolean w = getMessagesController().w();
        if (I3 != this.w) {
            objArr = 1;
        } else {
            objArr = null;
        }
        if (w != this.x) {
            objArr2 = 1;
        } else {
            objArr2 = null;
        }
        if ((objArr == null && objArr2 == null) || this.W) {
            return;
        }
        if (objArr != null && this.fragmentView != null && (grfVar = this.c) != null && (grfVar.L || grfVar.q())) {
            this.y = true;
            return;
        }
        this.w = I3;
        this.x = w;
        boolean[] zArr = this.H;
        if (objArr != null) {
            SparseArray sparseArray = this.a;
            frf frfVar = (frf) sparseArray.get(0);
            frf frfVar2 = (frf) sparseArray.get(1);
            sparseArray.remove(0);
            sparseArray.remove(1);
            if (frfVar != null) {
                sparseArray.put(1, frfVar);
            }
            if (frfVar2 != null) {
                sparseArray.put(0, frfVar2);
            }
            int i2 = this.d;
            if (i2 == 0) {
                this.d = 1;
            } else if (i2 == 1) {
                this.d = 0;
            }
            grf grfVar2 = this.c;
            if (grfVar2 != null && this.fragmentView != null && ((currentPosition = grfVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
                grf grfVar3 = this.c;
                if (currentPosition == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                grfVar3.setPosition(i);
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
        if (view != null && this.M != null) {
            r0(view.isAttachedToWindow());
            n0();
            if (objArr != null) {
                B0(this.c.getCurrentPosition(), false);
            }
        }
        p0(false);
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
        e j0 = j0();
        if (j0 != null) {
            j0.onBeginSlide();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        r7g r7gVar = new r7g(ws7.f(this.currentAccount), this);
        r7gVar.b(ws7.a2);
        r7gVar.b(ws7.Z1);
        r7gVar.b(ws7.b2);
        r7gVar.b(ws7.P4);
        r7gVar.b(2);
        r7gVar.b(ws7.l0);
        r7gVar.b(ws7.Y5);
        r7gVar.b(ws7.W3);
        r7gVar.b(ws7.o5);
        r7gVar.b(ws7.X5);
        r7gVar.d(ws7.Z4);
        r7gVar.d(ws7.a5);
        r7gVar.d(ws7.C4);
        this.V = r7gVar;
        o0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.W = true;
        setBulletinDelegate(null);
        c41.h(this.b);
        r7g r7gVar = this.V;
        if (r7gVar != null) {
            r7gVar.a();
            this.V = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        wj5 wj5Var = this.X;
        if (wj5Var != null) {
            wj5Var.f(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        l0();
        n0();
        t0(true);
        o0();
        p0(false);
        if (!this.Y && zhf.c() >= 2) {
            if (this.X == null && yj5.r.c()) {
                pm.i3(new cn6(this, (byte) 9), 1500L);
            }
            this.Y = true;
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        e j0 = j0();
        if (j0 != null) {
            j0.onSlideProgress(z, f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            l0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void p0(boolean z) {
        grf grfVar;
        View view = this.fragmentView;
        boolean[] zArr = this.H;
        if (view != null && (grfVar = this.c) != null) {
            if (!grfVar.L && !grfVar.q() && this.c.getViewPages()[1] == null) {
                int currentPosition = this.c.getCurrentPosition();
                for (int i = 0; i < zArr.length; i++) {
                    if (zArr[i]) {
                        if (currentPosition != i) {
                            i0(i);
                            zArr[i] = false;
                        } else if (z) {
                            pm.h3(new cn6(this, (byte) 8));
                        } else {
                            this.c.C(this.w ? 1 : 0);
                            B0(this.w ? 1 : 0, true);
                        }
                    }
                }
                return;
            }
            return;
        }
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                i0(i2);
                zArr[i2] = false;
            }
        }
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        e j0 = j0();
        if (j0 != null) {
            j0.prepareFragmentToSlide(z, z2);
        }
    }

    public final void q0() {
        int i;
        grf grfVar = this.c;
        if (grfVar != null && this.O != null) {
            float a = 1.0f - o3i.a(Math.abs(3.0f - grfVar.getPositionAnimated()), 0.0f, 1.0f);
            float V1 = (1.0f - ((1.0f - pm.V1(0.0f, 1.0f, pm.T0(this.S))) * a)) * this.I.e;
            this.O.setAlpha(V1);
            this.O.setTranslationY(a * pm.M(48.0f));
            en6 en6Var = this.O;
            if (V1 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            en6Var.setVisibility(i);
        }
    }

    public final void r0(boolean z) {
        jn6 jn6Var = this.M;
        if (jn6Var != null) {
            jn6Var.j(this.R[1], this.w, z);
            this.M.j(this.R[2], !this.w, z);
            this.M.j(this.R[3], !this.x, z);
            this.M.j(this.R[4], this.x, z);
        }
    }

    public final void s0() {
        int i;
        boolean z;
        int i2 = 0;
        if (this.K.a()) {
            i = pm.M(44.0f);
        } else {
            i = 0;
        }
        int i3 = -i;
        float f = this.I.e;
        this.L.setTranslationY(pm.Y1(f, pm.M(40.0f) + i3, i3));
        jn6 jn6Var = this.M;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        boolean z2 = true;
        if (i4 > 0) {
            z = true;
        } else {
            z = false;
        }
        jn6Var.setClickable(z);
        jn6 jn6Var2 = this.M;
        if (i4 <= 0) {
            z2 = false;
        }
        jn6Var2.setEnabled(z2);
        this.M.setAlpha(f);
        jn6 jn6Var3 = this.M;
        if (f <= 0.0f) {
            i2 = 8;
        }
        jn6Var3.setVisibility(i2);
    }

    public final void t0(boolean z) {
        if (this.M == null) {
            return;
        }
        int i = wi7.c0(this.currentAccount).O;
        if (i > 0) {
            this.R[0].e(rf6.E(i, ','), false, z);
            return;
        }
        this.R[0].e(null, false, z);
    }

    public final int u0(int i) {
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

    public final void v0(int i, wx5 wx5Var) {
        if (this.currentAccount != i) {
            wx5Var.v();
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i);
            }
        }
    }

    public final void w0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!zhf.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!zhf.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new tl6(num.intValue()));
        } else if (!zhf.n()) {
            showDialog(new z76(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    public final void x0() {
        zhf userConfig = getUserConfig();
        if (userConfig.a0) {
            userConfig.a0 = false;
            userConfig.u(false);
        }
        ws7.f(this.currentAccount).k(ws7.X5, new Object[0]);
    }

    public final void y0(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (zhf.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList, new ic6((byte) 6));
        wx5 K = wx5.K(this, view);
        if (zhf.c() < 4) {
            K.b(2131232059, rf6.M0(2131754477, null), new cn6(this, (byte) 2), false);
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
                int i4 = ave.c6;
                Drawable W = ave.W(getThemedColor(i4), i, i);
                xve M = bwe.M(i4);
                wue resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                bwe.j(linearLayout, W, null, M, resourceProvider);
                s8d f = zhf.h(intValue).f();
                nd0 nd0Var = new nd0((wue) null);
                nd0Var.p(f);
                wk3 wk3Var = new wk3(this, getParentActivity(), z);
                linearLayout.addView(wk3Var, g2i.t(34, 34, 16, 12, 0, 0, 0));
                wf0 wf0Var = new wf0(getParentActivity());
                if (z != 0) {
                    wf0Var.setScaleX(0.833f);
                    wf0Var.setScaleY(0.833f);
                }
                wf0Var.setRoundRadius(pm.M(16.0f));
                wf0Var.getImageReceiver().d = intValue;
                wf0Var.g(f, nd0Var);
                wk3Var.addView(wf0Var, g2i.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                bwe.X(textView, ave.d5, getResourceProvider());
                textView.setText(iif.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, g2i.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ag(this, intValue, K, (byte) 9));
                K.r(linearLayout, g2i.o(230, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -pm.M(4.0f));
        ShapeDrawable Z = ave.Z(pm.M(28.0f), getThemedColor(ave.X5));
        Z.getPaint().setShadowLayer(pm.M(6.0f), 0.0f, pm.M(1.0f), ave.q1(0.15f, -16777216));
        K.Z(Z);
        K.c0();
        yj5.r.a();
    }

    public final boolean z0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hn6.z0(android.view.View):boolean");
    }

    @Override
    public final void G0(float f, int i) {
    }
}
