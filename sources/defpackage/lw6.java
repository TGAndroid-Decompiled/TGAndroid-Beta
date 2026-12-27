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
public final class lw6 extends soe implements a38, ag4 {
    public static final int[] f0 = {1, 0, 2, 3, 4, 5};
    public zee J;
    public w65 K;
    public FrameLayout L;
    public nw6 M;
    public eo0 N;
    public iw6 O;
    public Integer P;
    public zp3 Q;
    public ib5[] R;
    public int S;
    public int T;
    public int U;
    public t5f V;
    public boolean W;
    public ns5 X;
    public boolean Y;
    public final bb5 Z;
    public final fb5 a0;
    public final fb5 b0;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] H = new boolean[4];
    public final bp0 I = new bp0(0, this, d93.h, 380, true);
    public final RectF c0 = new RectF();
    public final RectF d0 = new RectF();
    public final gw6 e0 = new gw6(this, (byte) 0);

    public lw6() {
        if (Build.VERSION.SDK_INT >= 31) {
            fb5 fb5Var = new fb5(null);
            h61 h61Var = new h61(this, false);
            if (fb5Var.c == null) {
                fb5Var.c = new qr9(fb5Var.b, h61Var);
            }
            this.a0 = fb5Var;
            fb5 fb5Var2 = new fb5(null);
            h61 h61Var2 = new h61(this, true);
            if (fb5Var2.c == null) {
                fb5Var2.c = new qr9(fb5Var2.b, h61Var2);
            }
            this.b0 = fb5Var2;
        } else {
            this.a0 = null;
            this.b0 = null;
        }
        this.Z = new bb5();
        this.w = getMessagesController().K3();
        this.x = getMessagesController().w();
        i00 i00Var = new i00(this, (byte) 13);
        setBulletinDelegate(i00Var);
        q51.a(this.b, i00Var);
    }

    public final boolean A0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lw6.A0(android.view.View):boolean");
    }

    public final zp3 B0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        zp3 zp3Var = new zp3(bundle);
        this.Q = zp3Var;
        zp3Var.N3 = new hk3(this, (byte) 21);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new qoe(zp3Var));
        return this.Q;
    }

    public final void C0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            ib5[] ib5VarArr = this.R;
            if (i2 < ib5VarArr.length) {
                ib5 ib5Var = ib5VarArr[i2];
                if (v0(i2) == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ib5Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void D0(boolean z, float f) {
        for (int i = 0; i < this.R.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(v0(i) - f));
            ib5 ib5Var = this.R[i];
            ib5Var.N = max;
            ib5Var.M = z;
            ib5Var.invalidate();
        }
        this.M.invalidate();
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 0) {
            t0();
            r0();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.b5));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override
    public final boolean canBeginSlide() {
        e k0 = k0();
        if (k0 != null && k0.canBeginSlide()) {
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        super.createView(context);
        nw6 nw6Var = new nw6(context, this.resourceProvider);
        this.M = nw6Var;
        nw6Var.setClipChildren(false);
        this.M.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
        this.M.setMaxWidth(an.M(344.0f));
        ib5[] ib5VarArr = new ib5[6];
        this.R = ib5VarArr;
        ib5VarArr[0] = ib5.c(context, this.resourceProvider, hb5.r, 2131748346);
        this.R[1] = ib5.c(context, this.resourceProvider, hb5.h, 2131747831);
        this.R[2] = ib5.c(context, this.resourceProvider, hb5.f, 2131748345);
        this.R[3] = ib5.c(context, this.resourceProvider, hb5.s, 2131745051);
        this.R[4] = ib5.c(context, this.resourceProvider, hb5.n, 2131748347);
        ib5[] ib5VarArr2 = this.R;
        krd krdVar = this.resourceProvider;
        int i = this.currentAccount;
        ib5 ib5Var = new ib5(context);
        ib5Var.a.setText(qo6.M0(2131748344, null));
        ib5Var.b.setVisibility(8);
        TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(mfe.h(i).e()));
        je0 je0Var = new je0(0, b2);
        vg0 vg0Var = new vg0(context);
        vg0Var.g(b2, je0Var);
        vg0Var.setRoundRadius(an.M(11.0f));
        ib5Var.c = vg0Var;
        ib5Var.addView(vg0Var, tzg.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        ib5Var.x = ord.u0(ord.Ll, krdVar);
        ib5Var.s = ord.u0(ord.Jl, krdVar);
        ib5Var.w = ord.u0(ord.Kl, krdVar);
        ib5Var.a();
        ib5VarArr2[5] = ib5Var;
        this.R[0].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final lw6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                lw6 lw6Var = this.b;
                switch (b) {
                    case 0:
                        return lw6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = lw6Var.a;
                        if (lw6Var.getParentActivity() == null || lw6Var.getParentActivity() == null || !lw6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((qoe) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof y08) {
                                    y08 y08Var = (y08) eVar;
                                    y08Var.presentFragment(new w18(new bl3(y08Var, (byte) 23)));
                                } else {
                                    i2++;
                                }
                            } else {
                                lw6Var.presentFragment(new w18(null));
                            }
                        }
                        return true;
                    case 2:
                        if (lw6Var.getParentActivity() == null || lw6Var.getParentActivity() == null) {
                            return false;
                        }
                        y66 K = y66.K(lw6Var, view);
                        K.b(2131232114, qo6.M0(2131747917, null), new gw6(lw6Var, (byte) 5), false);
                        K.b(2131232098, qo6.M0(2131742884, null), new gw6(lw6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -an.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = ord.Z(an.M(28.0f), lw6Var.getThemedColor(ord.X5));
                        Z.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), ord.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (lw6Var.getParentActivity() == null || lw6Var.getParentActivity() == null) {
                            return false;
                        }
                        y66 K2 = y66.K(lw6Var, view);
                        K2.b(2131231783, qo6.M0(2131749132, null), new gw6(lw6Var, (byte) 3), false);
                        K2.b(2131232068, qo6.M0(2131748964, null), new gw6(lw6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -an.M(4.0f));
                        ShapeDrawable Z2 = ord.Z(an.M(28.0f), lw6Var.getThemedColor(ord.X5));
                        Z2.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), ord.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        lw6Var.z0(view);
                        return true;
                }
            }
        });
        this.R[1].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final lw6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                lw6 lw6Var = this.b;
                switch (b) {
                    case 0:
                        return lw6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = lw6Var.a;
                        if (lw6Var.getParentActivity() == null || lw6Var.getParentActivity() == null || !lw6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((qoe) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof y08) {
                                    y08 y08Var = (y08) eVar;
                                    y08Var.presentFragment(new w18(new bl3(y08Var, (byte) 23)));
                                } else {
                                    i2++;
                                }
                            } else {
                                lw6Var.presentFragment(new w18(null));
                            }
                        }
                        return true;
                    case 2:
                        if (lw6Var.getParentActivity() == null || lw6Var.getParentActivity() == null) {
                            return false;
                        }
                        y66 K = y66.K(lw6Var, view);
                        K.b(2131232114, qo6.M0(2131747917, null), new gw6(lw6Var, (byte) 5), false);
                        K.b(2131232098, qo6.M0(2131742884, null), new gw6(lw6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -an.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = ord.Z(an.M(28.0f), lw6Var.getThemedColor(ord.X5));
                        Z.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), ord.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (lw6Var.getParentActivity() == null || lw6Var.getParentActivity() == null) {
                            return false;
                        }
                        y66 K2 = y66.K(lw6Var, view);
                        K2.b(2131231783, qo6.M0(2131749132, null), new gw6(lw6Var, (byte) 3), false);
                        K2.b(2131232068, qo6.M0(2131748964, null), new gw6(lw6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -an.M(4.0f));
                        ShapeDrawable Z2 = ord.Z(an.M(28.0f), lw6Var.getThemedColor(ord.X5));
                        Z2.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), ord.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        lw6Var.z0(view);
                        return true;
                }
            }
        });
        this.R[2].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final lw6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                lw6 lw6Var = this.b;
                switch (b) {
                    case 0:
                        return lw6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = lw6Var.a;
                        if (lw6Var.getParentActivity() == null || lw6Var.getParentActivity() == null || !lw6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((qoe) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof y08) {
                                    y08 y08Var = (y08) eVar;
                                    y08Var.presentFragment(new w18(new bl3(y08Var, (byte) 23)));
                                } else {
                                    i2++;
                                }
                            } else {
                                lw6Var.presentFragment(new w18(null));
                            }
                        }
                        return true;
                    case 2:
                        if (lw6Var.getParentActivity() == null || lw6Var.getParentActivity() == null) {
                            return false;
                        }
                        y66 K = y66.K(lw6Var, view);
                        K.b(2131232114, qo6.M0(2131747917, null), new gw6(lw6Var, (byte) 5), false);
                        K.b(2131232098, qo6.M0(2131742884, null), new gw6(lw6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -an.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = ord.Z(an.M(28.0f), lw6Var.getThemedColor(ord.X5));
                        Z.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), ord.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (lw6Var.getParentActivity() == null || lw6Var.getParentActivity() == null) {
                            return false;
                        }
                        y66 K2 = y66.K(lw6Var, view);
                        K2.b(2131231783, qo6.M0(2131749132, null), new gw6(lw6Var, (byte) 3), false);
                        K2.b(2131232068, qo6.M0(2131748964, null), new gw6(lw6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -an.M(4.0f));
                        ShapeDrawable Z2 = ord.Z(an.M(28.0f), lw6Var.getThemedColor(ord.X5));
                        Z2.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), ord.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        lw6Var.z0(view);
                        return true;
                }
            }
        });
        this.R[4].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final lw6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                lw6 lw6Var = this.b;
                switch (b) {
                    case 0:
                        return lw6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = lw6Var.a;
                        if (lw6Var.getParentActivity() == null || lw6Var.getParentActivity() == null || !lw6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((qoe) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof y08) {
                                    y08 y08Var = (y08) eVar;
                                    y08Var.presentFragment(new w18(new bl3(y08Var, (byte) 23)));
                                } else {
                                    i2++;
                                }
                            } else {
                                lw6Var.presentFragment(new w18(null));
                            }
                        }
                        return true;
                    case 2:
                        if (lw6Var.getParentActivity() == null || lw6Var.getParentActivity() == null) {
                            return false;
                        }
                        y66 K = y66.K(lw6Var, view);
                        K.b(2131232114, qo6.M0(2131747917, null), new gw6(lw6Var, (byte) 5), false);
                        K.b(2131232098, qo6.M0(2131742884, null), new gw6(lw6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -an.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = ord.Z(an.M(28.0f), lw6Var.getThemedColor(ord.X5));
                        Z.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), ord.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (lw6Var.getParentActivity() == null || lw6Var.getParentActivity() == null) {
                            return false;
                        }
                        y66 K2 = y66.K(lw6Var, view);
                        K2.b(2131231783, qo6.M0(2131749132, null), new gw6(lw6Var, (byte) 3), false);
                        K2.b(2131232068, qo6.M0(2131748964, null), new gw6(lw6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -an.M(4.0f));
                        ShapeDrawable Z2 = ord.Z(an.M(28.0f), lw6Var.getThemedColor(ord.X5));
                        Z2.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), ord.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        lw6Var.z0(view);
                        return true;
                }
            }
        });
        this.R[5].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final lw6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                lw6 lw6Var = this.b;
                switch (b) {
                    case 0:
                        return lw6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = lw6Var.a;
                        if (lw6Var.getParentActivity() == null || lw6Var.getParentActivity() == null || !lw6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((qoe) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof y08) {
                                    y08 y08Var = (y08) eVar;
                                    y08Var.presentFragment(new w18(new bl3(y08Var, (byte) 23)));
                                } else {
                                    i2++;
                                }
                            } else {
                                lw6Var.presentFragment(new w18(null));
                            }
                        }
                        return true;
                    case 2:
                        if (lw6Var.getParentActivity() == null || lw6Var.getParentActivity() == null) {
                            return false;
                        }
                        y66 K = y66.K(lw6Var, view);
                        K.b(2131232114, qo6.M0(2131747917, null), new gw6(lw6Var, (byte) 5), false);
                        K.b(2131232098, qo6.M0(2131742884, null), new gw6(lw6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -an.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = ord.Z(an.M(28.0f), lw6Var.getThemedColor(ord.X5));
                        Z.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), ord.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (lw6Var.getParentActivity() == null || lw6Var.getParentActivity() == null) {
                            return false;
                        }
                        y66 K2 = y66.K(lw6Var, view);
                        K2.b(2131231783, qo6.M0(2131749132, null), new gw6(lw6Var, (byte) 3), false);
                        K2.b(2131232068, qo6.M0(2131748964, null), new gw6(lw6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -an.M(4.0f));
                        ShapeDrawable Z2 = ord.Z(an.M(28.0f), lw6Var.getThemedColor(ord.X5));
                        Z2.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), ord.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        lw6Var.z0(view);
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
            ib5 ib5Var2 = this.R[i3];
            ib5Var2.setOnClickListener(new v0(this, i3, (byte) 11));
            this.M.addView(this.R[i3]);
            this.M.j(ib5Var2, true, false);
        }
        s0(false);
        C0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(ord.X5);
        bb5 bb5Var = this.Z;
        bb5Var.a(themedColor);
        ipe ipeVar = new ipe(this.b);
        wa5 wa5Var = this.a0;
        if (wa5Var == null) {
            wa5Var = bb5Var;
        }
        wa5 wa5Var2 = this.b0;
        if (wa5Var2 == null) {
            wa5Var2 = bb5Var;
        }
        go0 go0Var = new go0(wa5Var, wa5Var2, bb5Var);
        af6 af6Var = this.b;
        go0Var.h = ipeVar;
        go0Var.i = af6Var;
        go0Var.k = true;
        eo0 c = go0Var.c(this.M, r1g.g(this.resourceProvider), false);
        this.N = c;
        c.s(an.M(28.0f));
        this.N.r(an.M(7.666f));
        this.M.setBackground(this.N);
        go0 go0Var2 = new go0(bb5Var, bb5Var, bb5Var);
        af6 af6Var2 = this.b;
        go0Var2.h = ipeVar;
        go0Var2.i = af6Var2;
        this.O = new View(context);
        no0 no0Var = new no0(go0Var2.c(this.O, null, false));
        no0Var.b(an.M(60.0f), true);
        this.O.setBackground(no0Var);
        this.b.addView(this.O, tzg.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setOnClickListener(new o30((byte) 1));
        this.L.addView(this.M, tzg.e(-1, 72, 81));
        this.L.setClipToPadding(false);
        this.b.addView(this.L, tzg.e(-1, -2, 80));
        w65 w65Var = new w65(context, (byte) 1);
        this.K = w65Var;
        this.b.addView(w65Var, tzg.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        w65 w65Var2 = this.K;
        ((ApplicationLoaderImpl) aVar).getClass();
        zee zeeVar = new zee(parentActivity, w65Var2);
        this.J = zeeVar;
        zeeVar.updateAppUpdateViews(this.currentAccount, false);
        u0(false);
        return this.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ib5 ib5Var;
        LaunchActivity launchActivity;
        boolean z = true;
        if (i != e38.P4 && i != 2) {
            if (i == e38.a5) {
                zee zeeVar = this.J;
                if (zeeVar != null) {
                    zeeVar.updateFileProgress(null);
                    this.J.updateAppUpdateViews(this.currentAccount, true);
                    return;
                }
                return;
            } else if (i == e38.a2) {
                String str = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate = pxa.f1;
                if (tL_help_appUpdate != null && tL_help_appUpdate.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == e38.b2) {
                String str2 = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate2 = pxa.f1;
                if (tL_help_appUpdate2 != null && tL_help_appUpdate2.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == e38.Z1) {
                zee zeeVar2 = this.J;
                if (zeeVar2 != null) {
                    zeeVar2.updateFileProgress(objArr);
                    return;
                }
                return;
            } else if (i == e38.Z4) {
                zee zeeVar3 = this.J;
                if (zeeVar3 != null && (launchActivity = LaunchActivity.N1) != null) {
                    int i3 = this.currentAccount;
                    if (launchActivity.h0.size() != 1) {
                        z = false;
                    }
                    zeeVar3.updateAppUpdateViews(i3, z);
                    return;
                }
                return;
            } else if (i == e38.C4) {
                int currentPosition = this.c.getCurrentPosition();
                SparseArray sparseArray = this.a;
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    qoe qoeVar = (qoe) sparseArray.valueAt(i4);
                    if (sparseArray.keyAt(i4) != currentPosition && qoeVar != null) {
                        qoeVar.a.clearViews();
                    }
                }
                return;
            } else if (i == e38.l0) {
                ib5[] ib5VarArr = this.R;
                if (ib5VarArr != null && (ib5Var = ib5VarArr[5]) != null) {
                    int i5 = this.currentAccount;
                    TLRPC.User b2 = kq7.w1(i5).b2(Long.valueOf(mfe.h(i5).e()));
                    ib5Var.c.g(b2, new je0(0, b2));
                    return;
                }
                return;
            } else if (i == e38.Y5) {
                o0();
                return;
            } else if (i != e38.W3 && i != e38.o5 && i != e38.X5) {
                return;
            } else {
                p0();
                return;
            }
        }
        View view = this.fragmentView;
        u0((view == null || !view.isAttachedToWindow()) ? false : false);
    }

    @Override
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        e k0 = k0();
        if (k0 != null) {
            return k0.getCustomSlideTransition(z, z2, f);
        }
        return null;
    }

    @Override
    public final zz3 getEdgeToEdgeSupportMode() {
        return zz3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    @Override
    public final e i0(int i) {
        boolean z = this.w;
        if (i == (!z)) {
            if (z) {
                return new y08();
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
                return new gc1(bundle2);
            }
            return new jua(sw2.m("hasMainTabs", true));
        } else if (i == z) {
            zp3 zp3Var = new zp3(sw2.m("hasMainTabs", true));
            this.Q = zp3Var;
            zp3Var.N3 = new hk3(this, (byte) 21);
            return zp3Var;
        } else if (i != 3) {
            return null;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("user_id", mfe.h(this.currentAccount).e());
            bundle3.putBoolean("my_profile", true);
            bundle3.putBoolean("hasMainTabs", true);
            return new ProfileActivity(bundle3, null);
        }
    }

    public final void l0() {
        fb5 fb5Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && (fb5Var = this.a0) != null && (view = this.fragmentView) != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            n0();
            va5 f = ea5.f();
            if (!f.a) {
                fb5Var = null;
            } else if (!f.b || i < 33) {
                fb5Var = this.b0;
            }
            if (fb5Var != null) {
                fb5Var.o(measuredWidth, measuredHeight);
                fb5Var.c.a();
            }
        }
    }

    public final void m0() {
        float f;
        int themedColor = getThemedColor(ord.U6);
        int themedColor2 = getThemedColor(ord.X5);
        roe roeVar = this.c;
        if (roeVar != null) {
            f = roeVar.o(this.w ? 1 : 0);
        } else {
            f = 1.0f;
        }
        this.Z.a(gr2.f(f, themedColor, themedColor2));
        iw6 iw6Var = this.O;
        if (iw6Var != null) {
            iw6Var.invalidate();
        }
        eo0 eo0Var = this.N;
        if (eo0Var != null) {
            eo0Var.updateColors();
        }
        l0();
        iw6 iw6Var2 = this.O;
        if (iw6Var2 != null) {
            iw6Var2.invalidate();
        }
        nw6 nw6Var = this.M;
        if (nw6Var != null) {
            nw6Var.invalidate();
        }
        ib5[] ib5VarArr = this.R;
        if (ib5VarArr != null) {
            for (ib5 ib5Var : ib5VarArr) {
                ib5Var.g();
            }
        }
    }

    public final void n0() {
        int i;
        int height;
        if (Build.VERSION.SDK_INT >= 31 && this.a0 != null && this.b != null) {
            w65 w65Var = this.K;
            if (w65Var != null && w65Var.a()) {
                i = an.M(44.0f);
            } else {
                i = 0;
            }
            int height2 = (((this.b.getHeight() - this.S) - i) - an.M(8.0f)) - an.M(56.0f);
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = ((qoe) sparseArray.valueAt(i2)).a;
                View view = eVar.fragmentView;
                if (view != null && view.getWidth() > 0) {
                    if (height2 >= view.getHeight()) {
                        eVar.setParentGlass(null, null);
                    } else {
                        RectF rectF = this.d0;
                        rectF.set(0.0f, height2 - an.M(1.0f), view.getWidth(), an.M(1.0f) + height);
                        eVar.setParentGlass(rectF, this.e0);
                    }
                }
            }
        }
    }

    public final void o0() {
        ib5 ib5Var;
        if (this.M != null && (ib5Var = this.R[2]) != null) {
            if (this.w) {
                ib5Var.e(null, true, false);
                return;
            }
            boolean w = b03.w();
            if (w) {
                kq7.h1().edit().putBoolean("askAboutContacts2", true).apply();
            }
            if (mfe.h(this.currentAccount).Y && !w && kq7.h1().getBoolean("askAboutContacts2", true)) {
                this.R[2].e("!", true, true);
            } else {
                this.R[2].e(null, true, true);
            }
        }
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
        e k0 = k0();
        if (k0 != null) {
            k0.onBeginSlide();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        t5f t5fVar = new t5f(e38.f(this.currentAccount), this);
        t5fVar.b(e38.a2);
        t5fVar.b(e38.Z1);
        t5fVar.b(e38.b2);
        t5fVar.b(e38.P4);
        t5fVar.b(2);
        t5fVar.b(e38.l0);
        t5fVar.b(e38.Y5);
        t5fVar.b(e38.W3);
        t5fVar.b(e38.o5);
        t5fVar.b(e38.X5);
        t5fVar.c(e38.Z4);
        t5fVar.c(e38.a5);
        t5fVar.c(e38.C4);
        this.V = t5fVar;
        p0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.W = true;
        setBulletinDelegate(null);
        q51.h(this.b);
        t5f t5fVar = this.V;
        if (t5fVar != null) {
            t5fVar.a();
            this.V = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ns5 ns5Var = this.X;
        if (ns5Var != null) {
            ns5Var.f(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        m0();
        o0();
        u0(true);
        p0();
        q0(false);
        if (!this.Y && mfe.c() >= 2) {
            if (this.X == null && ps5.r.c()) {
                an.i3(new gw6(this, (byte) 9), 1500L);
            }
            this.Y = true;
        }
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        e k0 = k0();
        if (k0 != null) {
            k0.onSlideProgress(z, f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            m0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void p0() {
        Object[] objArr;
        Object[] objArr2;
        int currentPosition;
        int i;
        roe roeVar;
        boolean K3 = getMessagesController().K3();
        boolean w = getMessagesController().w();
        if (K3 != this.w) {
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
        if (objArr != null && this.fragmentView != null && (roeVar = this.c) != null && (roeVar.L || roeVar.r())) {
            this.y = true;
            return;
        }
        this.w = K3;
        this.x = w;
        boolean[] zArr = this.H;
        if (objArr != null) {
            SparseArray sparseArray = this.a;
            qoe qoeVar = (qoe) sparseArray.get(0);
            qoe qoeVar2 = (qoe) sparseArray.get(1);
            sparseArray.remove(0);
            sparseArray.remove(1);
            if (qoeVar != null) {
                sparseArray.put(1, qoeVar);
            }
            if (qoeVar2 != null) {
                sparseArray.put(0, qoeVar2);
            }
            int i2 = this.d;
            if (i2 == 0) {
                this.d = 1;
            } else if (i2 == 1) {
                this.d = 0;
            }
            roe roeVar2 = this.c;
            if (roeVar2 != null && this.fragmentView != null && ((currentPosition = roeVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
                roe roeVar3 = this.c;
                if (currentPosition == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                roeVar3.setPosition(i);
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
            s0(view.isAttachedToWindow());
            o0();
            if (objArr != null) {
                C0(this.c.getCurrentPosition(), false);
            }
        }
        q0(false);
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        e k0 = k0();
        if (k0 != null) {
            k0.prepareFragmentToSlide(z, z2);
        }
    }

    public final void q0(boolean z) {
        roe roeVar;
        View view = this.fragmentView;
        boolean[] zArr = this.H;
        if (view != null && (roeVar = this.c) != null) {
            if (!roeVar.L && !roeVar.r() && this.c.getViewPages()[1] == null) {
                int currentPosition = this.c.getCurrentPosition();
                for (int i = 0; i < zArr.length; i++) {
                    if (zArr[i]) {
                        if (currentPosition != i) {
                            j0(i);
                            zArr[i] = false;
                        } else if (z) {
                            an.h3(new gw6(this, (byte) 8));
                        } else {
                            this.c.E(this.w ? 1 : 0);
                            C0(this.w ? 1 : 0, true);
                        }
                    }
                }
                return;
            }
            return;
        }
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                j0(i2);
                zArr[i2] = false;
            }
        }
    }

    public final void r0() {
        int i;
        roe roeVar = this.c;
        if (roeVar != null && this.O != null) {
            float a = 1.0f - x0h.a(Math.abs(3.0f - roeVar.getPositionAnimated()), 0.0f, 1.0f);
            float V1 = (1.0f - ((1.0f - an.V1(0.0f, 1.0f, an.T0(this.S))) * a)) * this.I.e;
            this.O.setAlpha(V1);
            this.O.setTranslationY(a * an.M(48.0f));
            iw6 iw6Var = this.O;
            if (V1 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            iw6Var.setVisibility(i);
        }
    }

    public final void s0(boolean z) {
        nw6 nw6Var = this.M;
        if (nw6Var != null) {
            nw6Var.j(this.R[1], this.w, z);
            this.M.j(this.R[2], !this.w, z);
            this.M.j(this.R[3], !this.x, z);
            this.M.j(this.R[4], this.x, z);
        }
    }

    public final void t0() {
        int i;
        boolean z;
        int i2 = 0;
        if (this.K.a()) {
            i = an.M(44.0f);
        } else {
            i = 0;
        }
        int i3 = -i;
        float f = this.I.e;
        this.L.setTranslationY(an.Y1(f, an.M(40.0f) + i3, i3));
        nw6 nw6Var = this.M;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        boolean z2 = true;
        if (i4 > 0) {
            z = true;
        } else {
            z = false;
        }
        nw6Var.setClickable(z);
        nw6 nw6Var2 = this.M;
        if (i4 <= 0) {
            z2 = false;
        }
        nw6Var2.setEnabled(z2);
        this.M.setAlpha(f);
        nw6 nw6Var3 = this.M;
        if (f <= 0.0f) {
            i2 = 8;
        }
        nw6Var3.setVisibility(i2);
    }

    public final void u0(boolean z) {
        if (this.M == null) {
            return;
        }
        int i = at7.b0(this.currentAccount).O;
        if (i > 0) {
            this.R[0].e(qo6.E(i, ','), false, z);
            return;
        }
        this.R[0].e(null, false, z);
    }

    public final int v0(int i) {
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

    public final void w0(int i, y66 y66Var) {
        if (this.currentAccount != i) {
            y66Var.v();
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i);
            }
        }
    }

    public final void x0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!mfe.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!mfe.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new xu6(num.intValue()));
        } else if (!mfe.n()) {
            showDialog(new kh6(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    public final void y0() {
        mfe userConfig = getUserConfig();
        if (userConfig.a0) {
            userConfig.a0 = false;
            userConfig.u(false);
        }
        e38.f(this.currentAccount).k(e38.X5, new Object[0]);
    }

    public final void z0(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (mfe.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList, new cm6((byte) 2));
        y66 K = y66.K(this, view);
        if (mfe.c() < 4) {
            K.b(2131232059, qo6.M0(2131754477, null), new gw6(this, (byte) 2), false);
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
                int i4 = ord.c6;
                Drawable W = ord.W(getThemedColor(i4), i, i);
                msd M = qsd.M(i4);
                krd resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                qsd.j(linearLayout, W, null, M, resourceProvider);
                TLRPC.User f = mfe.h(intValue).f();
                je0 je0Var = new je0((krd) null);
                je0Var.q(f);
                lp3 lp3Var = new lp3(this, getParentActivity(), z);
                linearLayout.addView(lp3Var, tzg.t(34, 34, 16, 12, 0, 0, 0));
                vg0 vg0Var = new vg0(getParentActivity());
                if (z != 0) {
                    vg0Var.setScaleX(0.833f);
                    vg0Var.setScaleY(0.833f);
                }
                vg0Var.setRoundRadius(an.M(16.0f));
                vg0Var.getImageReceiver().d = intValue;
                vg0Var.g(f, je0Var);
                lp3Var.addView(vg0Var, tzg.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                qsd.X(textView, ord.d5, getResourceProvider());
                textView.setText(zfe.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, tzg.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new vf(this, intValue, K, (byte) 9));
                K.r(linearLayout, tzg.o(230, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -an.M(4.0f));
        ShapeDrawable Z = ord.Z(an.M(28.0f), getThemedColor(ord.X5));
        Z.getPaint().setShadowLayer(an.M(6.0f), 0.0f, an.M(1.0f), ord.q1(0.15f, -16777216));
        K.Z(Z);
        K.c0();
        ps5.r.a();
    }

    @Override
    public final void e0(float f, int i) {
    }
}
