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
public final class sw6 extends m5d implements f38, hg4 {
    public static final int[] f0 = {1, 0, 2, 3, 4, 5};
    public uvc J;
    public c75 K;
    public FrameLayout L;
    public uw6 M;
    public io0 N;
    public pw6 O;
    public Integer P;
    public gq3 Q;
    public ob5[] R;
    public int S;
    public int T;
    public int U;
    public qra V;
    public boolean W;
    public ws5 X;
    public boolean Y;
    public final hb5 Z;
    public final lb5 a0;
    public final lb5 b0;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] H = new boolean[4];
    public final fp0 I = new fp0(0, this, m93.h, 380, true);
    public final RectF c0 = new RectF();
    public final RectF d0 = new RectF();
    public final nw6 e0 = new nw6(this, (byte) 0);

    public sw6() {
        if (Build.VERSION.SDK_INT >= 31) {
            lb5 lb5Var = new lb5(null);
            n61 n61Var = new n61(this, false);
            if (lb5Var.c == null) {
                lb5Var.c = new wr9(lb5Var.b, n61Var);
            }
            this.a0 = lb5Var;
            lb5 lb5Var2 = new lb5(null);
            n61 n61Var2 = new n61(this, true);
            if (lb5Var2.c == null) {
                lb5Var2.c = new wr9(lb5Var2.b, n61Var2);
            }
            this.b0 = lb5Var2;
        } else {
            this.a0 = null;
            this.b0 = null;
        }
        this.Z = new hb5();
        this.w = getMessagesController().J3();
        this.x = getMessagesController().w();
        k00 k00Var = new k00(this, (byte) 13);
        setBulletinDelegate(k00Var);
        w51.a(this.b, k00Var);
    }

    public final boolean A0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sw6.A0(android.view.View):boolean");
    }

    public final gq3 B0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        gq3 gq3Var = new gq3(bundle);
        this.Q = gq3Var;
        gq3Var.N3 = new oo4(this, (byte) 15);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new k5d(gq3Var));
        return this.Q;
    }

    public final void C0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            ob5[] ob5VarArr = this.R;
            if (i2 < ob5VarArr.length) {
                ob5 ob5Var = ob5VarArr[i2];
                if (u0(i2) == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ob5Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void D0(boolean z, float f) {
        for (int i = 0; i < this.R.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(u0(i) - f));
            ob5 ob5Var = this.R[i];
            ob5Var.N = max;
            ob5Var.M = z;
            ob5Var.invalidate();
        }
        this.M.invalidate();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.b5));
        hashSet.add(Integer.valueOf(l8c.X5));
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
        uw6 uw6Var = new uw6(context, this.resourceProvider);
        this.M = uw6Var;
        uw6Var.setClipChildren(false);
        this.M.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
        this.M.setMaxWidth(cn.M(344.0f));
        ob5[] ob5VarArr = new ob5[6];
        this.R = ob5VarArr;
        ob5VarArr[0] = ob5.c(context, this.resourceProvider, nb5.r, 2131748343);
        this.R[1] = ob5.c(context, this.resourceProvider, nb5.h, 2131747828);
        this.R[2] = ob5.c(context, this.resourceProvider, nb5.f, 2131748342);
        this.R[3] = ob5.c(context, this.resourceProvider, nb5.s, 2131745048);
        this.R[4] = ob5.c(context, this.resourceProvider, nb5.n, 2131748344);
        ob5[] ob5VarArr2 = this.R;
        h8c h8cVar = this.resourceProvider;
        int i = this.currentAccount;
        ob5 ob5Var = new ob5(context);
        ob5Var.a.setText(xo6.M0(2131748341, null));
        ob5Var.b.setVisibility(8);
        TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(hwc.h(i).e()));
        le0 le0Var = new le0(0, a2);
        yg0 yg0Var = new yg0(context);
        yg0Var.g(a2, le0Var);
        yg0Var.setRoundRadius(cn.M(11.0f));
        ob5Var.c = yg0Var;
        ob5Var.addView(yg0Var, mgf.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        ob5Var.x = l8c.u0(l8c.Ll, h8cVar);
        ob5Var.s = l8c.u0(l8c.Jl, h8cVar);
        ob5Var.w = l8c.u0(l8c.Kl, h8cVar);
        ob5Var.a();
        ob5VarArr2[5] = ob5Var;
        this.R[0].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final sw6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                sw6 sw6Var = this.b;
                switch (b) {
                    case 0:
                        return sw6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = sw6Var.a;
                        if (sw6Var.getParentActivity() == null || sw6Var.getParentActivity() == null || !sw6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((k5d) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof c18) {
                                    c18 c18Var = (c18) eVar;
                                    c18Var.presentFragment(new b28(new ei3(c18Var)));
                                } else {
                                    i2++;
                                }
                            } else {
                                sw6Var.presentFragment(new b28(null));
                            }
                        }
                        return true;
                    case 2:
                        if (sw6Var.getParentActivity() == null || sw6Var.getParentActivity() == null) {
                            return false;
                        }
                        g76 K = g76.K(sw6Var, view);
                        K.b(2131232114, xo6.M0(2131747914, null), new nw6(sw6Var, (byte) 5), false);
                        K.b(2131232098, xo6.M0(2131742881, null), new nw6(sw6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -cn.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = l8c.Z(cn.M(28.0f), sw6Var.getThemedColor(l8c.X5));
                        Z.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), l8c.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (sw6Var.getParentActivity() == null || sw6Var.getParentActivity() == null) {
                            return false;
                        }
                        g76 K2 = g76.K(sw6Var, view);
                        K2.b(2131231783, xo6.M0(2131749129, null), new nw6(sw6Var, (byte) 3), false);
                        K2.b(2131232068, xo6.M0(2131748961, null), new nw6(sw6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -cn.M(4.0f));
                        ShapeDrawable Z2 = l8c.Z(cn.M(28.0f), sw6Var.getThemedColor(l8c.X5));
                        Z2.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), l8c.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        sw6Var.z0(view);
                        return true;
                }
            }
        });
        this.R[1].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final sw6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                sw6 sw6Var = this.b;
                switch (b) {
                    case 0:
                        return sw6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = sw6Var.a;
                        if (sw6Var.getParentActivity() == null || sw6Var.getParentActivity() == null || !sw6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((k5d) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof c18) {
                                    c18 c18Var = (c18) eVar;
                                    c18Var.presentFragment(new b28(new ei3(c18Var)));
                                } else {
                                    i2++;
                                }
                            } else {
                                sw6Var.presentFragment(new b28(null));
                            }
                        }
                        return true;
                    case 2:
                        if (sw6Var.getParentActivity() == null || sw6Var.getParentActivity() == null) {
                            return false;
                        }
                        g76 K = g76.K(sw6Var, view);
                        K.b(2131232114, xo6.M0(2131747914, null), new nw6(sw6Var, (byte) 5), false);
                        K.b(2131232098, xo6.M0(2131742881, null), new nw6(sw6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -cn.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = l8c.Z(cn.M(28.0f), sw6Var.getThemedColor(l8c.X5));
                        Z.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), l8c.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (sw6Var.getParentActivity() == null || sw6Var.getParentActivity() == null) {
                            return false;
                        }
                        g76 K2 = g76.K(sw6Var, view);
                        K2.b(2131231783, xo6.M0(2131749129, null), new nw6(sw6Var, (byte) 3), false);
                        K2.b(2131232068, xo6.M0(2131748961, null), new nw6(sw6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -cn.M(4.0f));
                        ShapeDrawable Z2 = l8c.Z(cn.M(28.0f), sw6Var.getThemedColor(l8c.X5));
                        Z2.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), l8c.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        sw6Var.z0(view);
                        return true;
                }
            }
        });
        this.R[2].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final sw6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                sw6 sw6Var = this.b;
                switch (b) {
                    case 0:
                        return sw6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = sw6Var.a;
                        if (sw6Var.getParentActivity() == null || sw6Var.getParentActivity() == null || !sw6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((k5d) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof c18) {
                                    c18 c18Var = (c18) eVar;
                                    c18Var.presentFragment(new b28(new ei3(c18Var)));
                                } else {
                                    i2++;
                                }
                            } else {
                                sw6Var.presentFragment(new b28(null));
                            }
                        }
                        return true;
                    case 2:
                        if (sw6Var.getParentActivity() == null || sw6Var.getParentActivity() == null) {
                            return false;
                        }
                        g76 K = g76.K(sw6Var, view);
                        K.b(2131232114, xo6.M0(2131747914, null), new nw6(sw6Var, (byte) 5), false);
                        K.b(2131232098, xo6.M0(2131742881, null), new nw6(sw6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -cn.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = l8c.Z(cn.M(28.0f), sw6Var.getThemedColor(l8c.X5));
                        Z.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), l8c.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (sw6Var.getParentActivity() == null || sw6Var.getParentActivity() == null) {
                            return false;
                        }
                        g76 K2 = g76.K(sw6Var, view);
                        K2.b(2131231783, xo6.M0(2131749129, null), new nw6(sw6Var, (byte) 3), false);
                        K2.b(2131232068, xo6.M0(2131748961, null), new nw6(sw6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -cn.M(4.0f));
                        ShapeDrawable Z2 = l8c.Z(cn.M(28.0f), sw6Var.getThemedColor(l8c.X5));
                        Z2.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), l8c.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        sw6Var.z0(view);
                        return true;
                }
            }
        });
        this.R[4].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final sw6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                sw6 sw6Var = this.b;
                switch (b) {
                    case 0:
                        return sw6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = sw6Var.a;
                        if (sw6Var.getParentActivity() == null || sw6Var.getParentActivity() == null || !sw6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((k5d) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof c18) {
                                    c18 c18Var = (c18) eVar;
                                    c18Var.presentFragment(new b28(new ei3(c18Var)));
                                } else {
                                    i2++;
                                }
                            } else {
                                sw6Var.presentFragment(new b28(null));
                            }
                        }
                        return true;
                    case 2:
                        if (sw6Var.getParentActivity() == null || sw6Var.getParentActivity() == null) {
                            return false;
                        }
                        g76 K = g76.K(sw6Var, view);
                        K.b(2131232114, xo6.M0(2131747914, null), new nw6(sw6Var, (byte) 5), false);
                        K.b(2131232098, xo6.M0(2131742881, null), new nw6(sw6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -cn.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = l8c.Z(cn.M(28.0f), sw6Var.getThemedColor(l8c.X5));
                        Z.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), l8c.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (sw6Var.getParentActivity() == null || sw6Var.getParentActivity() == null) {
                            return false;
                        }
                        g76 K2 = g76.K(sw6Var, view);
                        K2.b(2131231783, xo6.M0(2131749129, null), new nw6(sw6Var, (byte) 3), false);
                        K2.b(2131232068, xo6.M0(2131748961, null), new nw6(sw6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -cn.M(4.0f));
                        ShapeDrawable Z2 = l8c.Z(cn.M(28.0f), sw6Var.getThemedColor(l8c.X5));
                        Z2.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), l8c.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        sw6Var.z0(view);
                        return true;
                }
            }
        });
        this.R[5].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final sw6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                sw6 sw6Var = this.b;
                switch (b) {
                    case 0:
                        return sw6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = sw6Var.a;
                        if (sw6Var.getParentActivity() == null || sw6Var.getParentActivity() == null || !sw6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((k5d) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof c18) {
                                    c18 c18Var = (c18) eVar;
                                    c18Var.presentFragment(new b28(new ei3(c18Var)));
                                } else {
                                    i2++;
                                }
                            } else {
                                sw6Var.presentFragment(new b28(null));
                            }
                        }
                        return true;
                    case 2:
                        if (sw6Var.getParentActivity() == null || sw6Var.getParentActivity() == null) {
                            return false;
                        }
                        g76 K = g76.K(sw6Var, view);
                        K.b(2131232114, xo6.M0(2131747914, null), new nw6(sw6Var, (byte) 5), false);
                        K.b(2131232098, xo6.M0(2131742881, null), new nw6(sw6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -cn.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = l8c.Z(cn.M(28.0f), sw6Var.getThemedColor(l8c.X5));
                        Z.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), l8c.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (sw6Var.getParentActivity() == null || sw6Var.getParentActivity() == null) {
                            return false;
                        }
                        g76 K2 = g76.K(sw6Var, view);
                        K2.b(2131231783, xo6.M0(2131749129, null), new nw6(sw6Var, (byte) 3), false);
                        K2.b(2131232068, xo6.M0(2131748961, null), new nw6(sw6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -cn.M(4.0f));
                        ShapeDrawable Z2 = l8c.Z(cn.M(28.0f), sw6Var.getThemedColor(l8c.X5));
                        Z2.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), l8c.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        sw6Var.z0(view);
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
            ob5 ob5Var2 = this.R[i3];
            ob5Var2.setOnClickListener(new v0(this, i3, (byte) 11));
            this.M.addView(this.R[i3]);
            this.M.j(ob5Var2, true, false);
        }
        r0(false);
        C0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(l8c.X5);
        hb5 hb5Var = this.Z;
        hb5Var.a(themedColor);
        c6d c6dVar = new c6d(this.b);
        cb5 cb5Var = this.a0;
        if (cb5Var == null) {
            cb5Var = hb5Var;
        }
        cb5 cb5Var2 = this.b0;
        if (cb5Var2 == null) {
            cb5Var2 = hb5Var;
        }
        ko0 ko0Var = new ko0(cb5Var, cb5Var2, hb5Var);
        if6 if6Var = this.b;
        ko0Var.h = c6dVar;
        ko0Var.i = if6Var;
        ko0Var.k = true;
        io0 c = ko0Var.c(this.M, fie.g(this.resourceProvider), false);
        this.N = c;
        c.s(cn.M(28.0f));
        this.N.r(cn.M(7.666f));
        this.M.setBackground(this.N);
        ko0 ko0Var2 = new ko0(hb5Var, hb5Var, hb5Var);
        if6 if6Var2 = this.b;
        ko0Var2.h = c6dVar;
        ko0Var2.i = if6Var2;
        this.O = new View(context);
        ro0 ro0Var = new ro0(ko0Var2.c(this.O, null, false));
        ro0Var.b(cn.M(60.0f), true);
        this.O.setBackground(ro0Var);
        this.b.addView(this.O, mgf.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setOnClickListener(new q30((byte) 1));
        this.L.addView(this.M, mgf.e(-1, 72, 81));
        this.L.setClipToPadding(false);
        this.b.addView(this.L, mgf.e(-1, -2, 80));
        c75 c75Var = new c75(context, (byte) 1);
        this.K = c75Var;
        this.b.addView(c75Var, mgf.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        c75 c75Var2 = this.K;
        ((ApplicationLoaderImpl) aVar).getClass();
        uvc uvcVar = new uvc(parentActivity, c75Var2);
        this.J = uvcVar;
        uvcVar.updateAppUpdateViews(this.currentAccount, false);
        t0(false);
        return this.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ob5 ob5Var;
        LaunchActivity launchActivity;
        boolean z = true;
        if (i != j38.P4 && i != 2) {
            if (i == j38.a5) {
                uvc uvcVar = this.J;
                if (uvcVar != null) {
                    uvcVar.updateFileProgress(null);
                    this.J.updateAppUpdateViews(this.currentAccount, true);
                    return;
                }
                return;
            } else if (i == j38.a2) {
                String str = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate = yxa.f1;
                if (tL_help_appUpdate != null && tL_help_appUpdate.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == j38.b2) {
                String str2 = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate2 = yxa.f1;
                if (tL_help_appUpdate2 != null && tL_help_appUpdate2.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == j38.Z1) {
                uvc uvcVar2 = this.J;
                if (uvcVar2 != null) {
                    uvcVar2.updateFileProgress(objArr);
                    return;
                }
                return;
            } else if (i == j38.Z4) {
                uvc uvcVar3 = this.J;
                if (uvcVar3 != null && (launchActivity = LaunchActivity.O1) != null) {
                    int i3 = this.currentAccount;
                    if (launchActivity.h0.size() != 1) {
                        z = false;
                    }
                    uvcVar3.updateAppUpdateViews(i3, z);
                    return;
                }
                return;
            } else if (i == j38.C4) {
                int currentPosition = this.c.getCurrentPosition();
                SparseArray sparseArray = this.a;
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    k5d k5dVar = (k5d) sparseArray.valueAt(i4);
                    if (sparseArray.keyAt(i4) != currentPosition && k5dVar != null) {
                        k5dVar.a.clearViews();
                    }
                }
                return;
            } else if (i == j38.l0) {
                ob5[] ob5VarArr = this.R;
                if (ob5VarArr != null && (ob5Var = ob5VarArr[5]) != null) {
                    int i5 = this.currentAccount;
                    TLRPC.User a2 = pq7.v1(i5).a2(Long.valueOf(hwc.h(i5).e()));
                    ob5Var.c.g(a2, new le0(0, a2));
                    return;
                }
                return;
            } else if (i == j38.Y5) {
                n0();
                return;
            } else if (i != j38.W3 && i != j38.o5 && i != j38.X5) {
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
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        e j0 = j0();
        if (j0 != null) {
            return j0.getCustomSlideTransition(z, z2, f);
        }
        return null;
    }

    @Override
    public final f04 getEdgeToEdgeSupportMode() {
        return f04.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    @Override
    public final e h0(int i) {
        boolean z = this.w;
        if (i == (!z)) {
            if (z) {
                return new c18();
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
                return new mc1(bundle2);
            }
            return new rua(ax2.m("hasMainTabs", true));
        } else if (i == z) {
            gq3 gq3Var = new gq3(ax2.m("hasMainTabs", true));
            this.Q = gq3Var;
            gq3Var.N3 = new oo4(this, (byte) 15);
            return gq3Var;
        } else if (i != 3) {
            return null;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("user_id", hwc.h(this.currentAccount).e());
            bundle3.putBoolean("my_profile", true);
            bundle3.putBoolean("hasMainTabs", true);
            return new ProfileActivity(bundle3, null);
        }
    }

    public final void k0() {
        lb5 lb5Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && (lb5Var = this.a0) != null && (view = this.fragmentView) != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            m0();
            bb5 f = ka5.f();
            if (!f.a) {
                lb5Var = null;
            } else if (!f.b || i < 33) {
                lb5Var = this.b0;
            }
            if (lb5Var != null) {
                lb5Var.o(measuredWidth, measuredHeight);
                lb5Var.c.a();
            }
        }
    }

    public final void l0() {
        float f;
        int themedColor = getThemedColor(l8c.U6);
        int themedColor2 = getThemedColor(l8c.X5);
        l5d l5dVar = this.c;
        if (l5dVar != null) {
            f = l5dVar.p(this.w ? 1 : 0);
        } else {
            f = 1.0f;
        }
        this.Z.a(or2.f(f, themedColor, themedColor2));
        pw6 pw6Var = this.O;
        if (pw6Var != null) {
            pw6Var.invalidate();
        }
        io0 io0Var = this.N;
        if (io0Var != null) {
            io0Var.updateColors();
        }
        k0();
        pw6 pw6Var2 = this.O;
        if (pw6Var2 != null) {
            pw6Var2.invalidate();
        }
        uw6 uw6Var = this.M;
        if (uw6Var != null) {
            uw6Var.invalidate();
        }
        ob5[] ob5VarArr = this.R;
        if (ob5VarArr != null) {
            for (ob5 ob5Var : ob5VarArr) {
                ob5Var.g();
            }
        }
    }

    public final void m0() {
        int i;
        int height;
        if (Build.VERSION.SDK_INT >= 31 && this.a0 != null && this.b != null) {
            c75 c75Var = this.K;
            if (c75Var != null && c75Var.a()) {
                i = cn.M(44.0f);
            } else {
                i = 0;
            }
            int height2 = (((this.b.getHeight() - this.S) - i) - cn.M(8.0f)) - cn.M(56.0f);
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = ((k5d) sparseArray.valueAt(i2)).a;
                View view = eVar.fragmentView;
                if (view != null && view.getWidth() > 0) {
                    if (height2 >= view.getHeight()) {
                        eVar.setParentGlass(null, null);
                    } else {
                        RectF rectF = this.d0;
                        rectF.set(0.0f, height2 - cn.M(1.0f), view.getWidth(), cn.M(1.0f) + height);
                        eVar.setParentGlass(rectF, this.e0);
                    }
                }
            }
        }
    }

    public final void n0() {
        ob5 ob5Var;
        if (this.M != null && (ob5Var = this.R[2]) != null) {
            if (this.w) {
                ob5Var.e(null, true, false);
                return;
            }
            boolean w = j03.w();
            if (w) {
                pq7.g1().edit().putBoolean("askAboutContacts2", true).apply();
            }
            if (hwc.h(this.currentAccount).Y && !w && pq7.g1().getBoolean("askAboutContacts2", true)) {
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
        l5d l5dVar;
        boolean J3 = getMessagesController().J3();
        boolean w = getMessagesController().w();
        if (J3 != this.w) {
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
        if (objArr != null && this.fragmentView != null && (l5dVar = this.c) != null && (l5dVar.L || l5dVar.s())) {
            this.y = true;
            return;
        }
        this.w = J3;
        this.x = w;
        boolean[] zArr = this.H;
        if (objArr != null) {
            SparseArray sparseArray = this.a;
            k5d k5dVar = (k5d) sparseArray.get(0);
            k5d k5dVar2 = (k5d) sparseArray.get(1);
            sparseArray.remove(0);
            sparseArray.remove(1);
            if (k5dVar != null) {
                sparseArray.put(1, k5dVar);
            }
            if (k5dVar2 != null) {
                sparseArray.put(0, k5dVar2);
            }
            int i2 = this.d;
            if (i2 == 0) {
                this.d = 1;
            } else if (i2 == 1) {
                this.d = 0;
            }
            l5d l5dVar2 = this.c;
            if (l5dVar2 != null && this.fragmentView != null && ((currentPosition = l5dVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
                l5d l5dVar3 = this.c;
                if (currentPosition == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                l5dVar3.setPosition(i);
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
                C0(this.c.getCurrentPosition(), false);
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
        e j0 = j0();
        if (j0 != null) {
            j0.onBeginSlide();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        qra qraVar = new qra(j38.f(this.currentAccount), this);
        qraVar.b(j38.a2);
        qraVar.b(j38.Z1);
        qraVar.b(j38.b2);
        qraVar.b(j38.P4);
        qraVar.b(2);
        qraVar.b(j38.l0);
        qraVar.b(j38.Y5);
        qraVar.b(j38.W3);
        qraVar.b(j38.o5);
        qraVar.b(j38.X5);
        qraVar.d(j38.Z4);
        qraVar.d(j38.a5);
        qraVar.d(j38.C4);
        this.V = qraVar;
        o0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.W = true;
        setBulletinDelegate(null);
        w51.h(this.b);
        qra qraVar = this.V;
        if (qraVar != null) {
            qraVar.a();
            this.V = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ws5 ws5Var = this.X;
        if (ws5Var != null) {
            ws5Var.f(true);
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
        if (!this.Y && hwc.c() >= 2) {
            if (this.X == null && ys5.r.c()) {
                cn.h3(new nw6(this, (byte) 9), 1500L);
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
            tk4.g(e, true);
        }
    }

    public final void p0(boolean z) {
        l5d l5dVar;
        View view = this.fragmentView;
        boolean[] zArr = this.H;
        if (view != null && (l5dVar = this.c) != null) {
            if (!l5dVar.L && !l5dVar.s() && this.c.getViewPages()[1] == null) {
                int currentPosition = this.c.getCurrentPosition();
                for (int i = 0; i < zArr.length; i++) {
                    if (zArr[i]) {
                        if (currentPosition != i) {
                            i0(i);
                            zArr[i] = false;
                        } else if (z) {
                            cn.g3(new nw6(this, (byte) 8));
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
        l5d l5dVar = this.c;
        if (l5dVar != null && this.O != null) {
            float a = 1.0f - qhf.a(Math.abs(3.0f - l5dVar.getPositionAnimated()), 0.0f, 1.0f);
            float V1 = (1.0f - ((1.0f - cn.V1(0.0f, 1.0f, cn.T0(this.S))) * a)) * this.I.e;
            this.O.setAlpha(V1);
            this.O.setTranslationY(a * cn.M(48.0f));
            pw6 pw6Var = this.O;
            if (V1 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            pw6Var.setVisibility(i);
        }
    }

    public final void r0(boolean z) {
        uw6 uw6Var = this.M;
        if (uw6Var != null) {
            uw6Var.j(this.R[1], this.w, z);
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
            i = cn.M(44.0f);
        } else {
            i = 0;
        }
        int i3 = -i;
        float f = this.I.e;
        this.L.setTranslationY(cn.Y1(f, cn.M(40.0f) + i3, i3));
        uw6 uw6Var = this.M;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        boolean z2 = true;
        if (i4 > 0) {
            z = true;
        } else {
            z = false;
        }
        uw6Var.setClickable(z);
        uw6 uw6Var2 = this.M;
        if (i4 <= 0) {
            z2 = false;
        }
        uw6Var2.setEnabled(z2);
        this.M.setAlpha(f);
        uw6 uw6Var3 = this.M;
        if (f <= 0.0f) {
            i2 = 8;
        }
        uw6Var3.setVisibility(i2);
    }

    public final void t0(boolean z) {
        if (this.M == null) {
            return;
        }
        int i = et7.a0(this.currentAccount).O;
        if (i > 0) {
            this.R[0].e(xo6.E(i, ','), false, z);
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

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 0) {
            s0();
            q0();
        }
    }

    public final void w0(int i, g76 g76Var) {
        if (this.currentAccount != i) {
            g76Var.v();
            LaunchActivity launchActivity = LaunchActivity.O1;
            if (launchActivity != null) {
                launchActivity.P0(i);
            }
        }
    }

    public final void x0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!hwc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!hwc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new ev6(num.intValue()));
        } else if (!hwc.n()) {
            showDialog(new rh6(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    public final void y0() {
        hwc userConfig = getUserConfig();
        if (userConfig.a0) {
            userConfig.a0 = false;
            userConfig.u(false);
        }
        j38.f(this.currentAccount).k(j38.X5, new Object[0]);
    }

    public final void z0(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (hwc.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList, new jm6((byte) 2));
        g76 K = g76.K(this, view);
        if (hwc.c() < 4) {
            K.b(2131232059, xo6.M0(2131754477, null), new nw6(this, (byte) 2), false);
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
                int i4 = l8c.c6;
                Drawable W = l8c.W(getThemedColor(i4), i, i);
                j9c M = n9c.M(i4);
                h8c resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                n9c.j(linearLayout, W, null, M, resourceProvider);
                TLRPC.User f = hwc.h(intValue).f();
                le0 le0Var = new le0((h8c) null);
                le0Var.q(f);
                sp3 sp3Var = new sp3(this, getParentActivity(), z);
                linearLayout.addView(sp3Var, mgf.t(34, 34, 16, 12, 0, 0, 0));
                yg0 yg0Var = new yg0(getParentActivity());
                if (z != 0) {
                    yg0Var.setScaleX(0.833f);
                    yg0Var.setScaleY(0.833f);
                }
                yg0Var.setRoundRadius(cn.M(16.0f));
                yg0Var.getImageReceiver().d = intValue;
                yg0Var.g(f, le0Var);
                sp3Var.addView(yg0Var, mgf.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                n9c.X(textView, l8c.d5, getResourceProvider());
                textView.setText(uwc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, mgf.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new wf(this, intValue, K, (byte) 9));
                K.r(linearLayout, mgf.o(230, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -cn.M(4.0f));
        ShapeDrawable Z = l8c.Z(cn.M(28.0f), getThemedColor(l8c.X5));
        Z.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), l8c.q1(0.15f, -16777216));
        K.Z(Z);
        K.c0();
        ys5.r.a();
    }

    @Override
    public final void v0(float f, int i) {
    }
}
