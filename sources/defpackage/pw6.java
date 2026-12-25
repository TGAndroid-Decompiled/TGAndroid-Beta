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
public final class pw6 extends b4d implements r28, fg4 {
    public static final int[] f0 = {1, 0, 2, 3, 4, 5};
    public luc J;
    public z65 K;
    public FrameLayout L;
    public rw6 M;
    public ho0 N;
    public mw6 O;
    public Integer P;
    public eq3 Q;
    public mb5[] R;
    public int S;
    public int T;
    public int U;
    public qqa V;
    public boolean W;
    public ss5 X;
    public boolean Y;
    public final fb5 Z;
    public final jb5 a0;
    public final jb5 b0;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] H = new boolean[4];
    public final ep0 I = new ep0(0, this, k93.h, 380, true);
    public final RectF c0 = new RectF();
    public final RectF d0 = new RectF();
    public final kw6 e0 = new kw6(this, (byte) 0);

    public pw6() {
        if (Build.VERSION.SDK_INT >= 31) {
            jb5 jb5Var = new jb5(null);
            l61 l61Var = new l61(this, false);
            if (jb5Var.c == null) {
                jb5Var.c = new wq9(jb5Var.b, l61Var);
            }
            this.a0 = jb5Var;
            jb5 jb5Var2 = new jb5(null);
            l61 l61Var2 = new l61(this, true);
            if (jb5Var2.c == null) {
                jb5Var2.c = new wq9(jb5Var2.b, l61Var2);
            }
            this.b0 = jb5Var2;
        } else {
            this.a0 = null;
            this.b0 = null;
        }
        this.Z = new fb5();
        this.w = getMessagesController().K3();
        this.x = getMessagesController().w();
        k00 k00Var = new k00(this, (byte) 13);
        setBulletinDelegate(k00Var);
        u51.a(this.b, k00Var);
    }

    public final boolean A0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw6.A0(android.view.View):boolean");
    }

    public final eq3 B0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        eq3 eq3Var = new eq3(bundle);
        this.Q = eq3Var;
        eq3Var.N3 = new mo4(this, (byte) 15);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new z3d(eq3Var));
        return this.Q;
    }

    public final void C0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            mb5[] mb5VarArr = this.R;
            if (i2 < mb5VarArr.length) {
                mb5 mb5Var = mb5VarArr[i2];
                if (v0(i2) == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                mb5Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void D0(boolean z, float f) {
        for (int i = 0; i < this.R.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(v0(i) - f));
            mb5 mb5Var = this.R[i];
            mb5Var.N = max;
            mb5Var.M = z;
            mb5Var.invalidate();
        }
        this.M.invalidate();
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.b5));
        hashSet.add(Integer.valueOf(d7c.X5));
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
        rw6 rw6Var = new rw6(context, this.resourceProvider);
        this.M = rw6Var;
        rw6Var.setClipChildren(false);
        this.M.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
        this.M.setMaxWidth(cn.M(344.0f));
        mb5[] mb5VarArr = new mb5[6];
        this.R = mb5VarArr;
        mb5VarArr[0] = mb5.c(context, this.resourceProvider, lb5.r, 2131748346);
        this.R[1] = mb5.c(context, this.resourceProvider, lb5.h, 2131747831);
        this.R[2] = mb5.c(context, this.resourceProvider, lb5.f, 2131748345);
        this.R[3] = mb5.c(context, this.resourceProvider, lb5.s, 2131745051);
        this.R[4] = mb5.c(context, this.resourceProvider, lb5.n, 2131748347);
        mb5[] mb5VarArr2 = this.R;
        z6c z6cVar = this.resourceProvider;
        int i = this.currentAccount;
        mb5 mb5Var = new mb5(context);
        mb5Var.a.setText(uo6.M0(2131748344, null));
        mb5Var.b.setVisibility(8);
        TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(yuc.h(i).e()));
        le0 le0Var = new le0(0, b2);
        yg0 yg0Var = new yg0(context);
        yg0Var.g(b2, le0Var);
        yg0Var.setRoundRadius(cn.M(11.0f));
        mb5Var.c = yg0Var;
        mb5Var.addView(yg0Var, eff.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        mb5Var.x = d7c.u0(d7c.Ll, z6cVar);
        mb5Var.s = d7c.u0(d7c.Jl, z6cVar);
        mb5Var.w = d7c.u0(d7c.Kl, z6cVar);
        mb5Var.a();
        mb5VarArr2[5] = mb5Var;
        this.R[0].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final pw6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                pw6 pw6Var = this.b;
                switch (b) {
                    case 0:
                        return pw6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = pw6Var.a;
                        if (pw6Var.getParentActivity() == null || pw6Var.getParentActivity() == null || !pw6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((z3d) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof o08) {
                                    o08 o08Var = (o08) eVar;
                                    o08Var.presentFragment(new n18(new ci3(o08Var)));
                                } else {
                                    i2++;
                                }
                            } else {
                                pw6Var.presentFragment(new n18(null));
                            }
                        }
                        return true;
                    case 2:
                        if (pw6Var.getParentActivity() == null || pw6Var.getParentActivity() == null) {
                            return false;
                        }
                        d76 K = d76.K(pw6Var, view);
                        K.b(2131232114, uo6.M0(2131747917, null), new kw6(pw6Var, (byte) 5), false);
                        K.b(2131232098, uo6.M0(2131742884, null), new kw6(pw6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -cn.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = d7c.Z(cn.M(28.0f), pw6Var.getThemedColor(d7c.X5));
                        Z.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), d7c.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (pw6Var.getParentActivity() == null || pw6Var.getParentActivity() == null) {
                            return false;
                        }
                        d76 K2 = d76.K(pw6Var, view);
                        K2.b(2131231783, uo6.M0(2131749132, null), new kw6(pw6Var, (byte) 3), false);
                        K2.b(2131232068, uo6.M0(2131748964, null), new kw6(pw6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -cn.M(4.0f));
                        ShapeDrawable Z2 = d7c.Z(cn.M(28.0f), pw6Var.getThemedColor(d7c.X5));
                        Z2.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), d7c.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        pw6Var.z0(view);
                        return true;
                }
            }
        });
        this.R[1].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final pw6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                pw6 pw6Var = this.b;
                switch (b) {
                    case 0:
                        return pw6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = pw6Var.a;
                        if (pw6Var.getParentActivity() == null || pw6Var.getParentActivity() == null || !pw6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((z3d) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof o08) {
                                    o08 o08Var = (o08) eVar;
                                    o08Var.presentFragment(new n18(new ci3(o08Var)));
                                } else {
                                    i2++;
                                }
                            } else {
                                pw6Var.presentFragment(new n18(null));
                            }
                        }
                        return true;
                    case 2:
                        if (pw6Var.getParentActivity() == null || pw6Var.getParentActivity() == null) {
                            return false;
                        }
                        d76 K = d76.K(pw6Var, view);
                        K.b(2131232114, uo6.M0(2131747917, null), new kw6(pw6Var, (byte) 5), false);
                        K.b(2131232098, uo6.M0(2131742884, null), new kw6(pw6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -cn.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = d7c.Z(cn.M(28.0f), pw6Var.getThemedColor(d7c.X5));
                        Z.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), d7c.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (pw6Var.getParentActivity() == null || pw6Var.getParentActivity() == null) {
                            return false;
                        }
                        d76 K2 = d76.K(pw6Var, view);
                        K2.b(2131231783, uo6.M0(2131749132, null), new kw6(pw6Var, (byte) 3), false);
                        K2.b(2131232068, uo6.M0(2131748964, null), new kw6(pw6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -cn.M(4.0f));
                        ShapeDrawable Z2 = d7c.Z(cn.M(28.0f), pw6Var.getThemedColor(d7c.X5));
                        Z2.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), d7c.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        pw6Var.z0(view);
                        return true;
                }
            }
        });
        this.R[2].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final pw6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                pw6 pw6Var = this.b;
                switch (b) {
                    case 0:
                        return pw6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = pw6Var.a;
                        if (pw6Var.getParentActivity() == null || pw6Var.getParentActivity() == null || !pw6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((z3d) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof o08) {
                                    o08 o08Var = (o08) eVar;
                                    o08Var.presentFragment(new n18(new ci3(o08Var)));
                                } else {
                                    i2++;
                                }
                            } else {
                                pw6Var.presentFragment(new n18(null));
                            }
                        }
                        return true;
                    case 2:
                        if (pw6Var.getParentActivity() == null || pw6Var.getParentActivity() == null) {
                            return false;
                        }
                        d76 K = d76.K(pw6Var, view);
                        K.b(2131232114, uo6.M0(2131747917, null), new kw6(pw6Var, (byte) 5), false);
                        K.b(2131232098, uo6.M0(2131742884, null), new kw6(pw6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -cn.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = d7c.Z(cn.M(28.0f), pw6Var.getThemedColor(d7c.X5));
                        Z.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), d7c.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (pw6Var.getParentActivity() == null || pw6Var.getParentActivity() == null) {
                            return false;
                        }
                        d76 K2 = d76.K(pw6Var, view);
                        K2.b(2131231783, uo6.M0(2131749132, null), new kw6(pw6Var, (byte) 3), false);
                        K2.b(2131232068, uo6.M0(2131748964, null), new kw6(pw6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -cn.M(4.0f));
                        ShapeDrawable Z2 = d7c.Z(cn.M(28.0f), pw6Var.getThemedColor(d7c.X5));
                        Z2.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), d7c.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        pw6Var.z0(view);
                        return true;
                }
            }
        });
        this.R[4].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final pw6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                pw6 pw6Var = this.b;
                switch (b) {
                    case 0:
                        return pw6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = pw6Var.a;
                        if (pw6Var.getParentActivity() == null || pw6Var.getParentActivity() == null || !pw6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((z3d) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof o08) {
                                    o08 o08Var = (o08) eVar;
                                    o08Var.presentFragment(new n18(new ci3(o08Var)));
                                } else {
                                    i2++;
                                }
                            } else {
                                pw6Var.presentFragment(new n18(null));
                            }
                        }
                        return true;
                    case 2:
                        if (pw6Var.getParentActivity() == null || pw6Var.getParentActivity() == null) {
                            return false;
                        }
                        d76 K = d76.K(pw6Var, view);
                        K.b(2131232114, uo6.M0(2131747917, null), new kw6(pw6Var, (byte) 5), false);
                        K.b(2131232098, uo6.M0(2131742884, null), new kw6(pw6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -cn.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = d7c.Z(cn.M(28.0f), pw6Var.getThemedColor(d7c.X5));
                        Z.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), d7c.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (pw6Var.getParentActivity() == null || pw6Var.getParentActivity() == null) {
                            return false;
                        }
                        d76 K2 = d76.K(pw6Var, view);
                        K2.b(2131231783, uo6.M0(2131749132, null), new kw6(pw6Var, (byte) 3), false);
                        K2.b(2131232068, uo6.M0(2131748964, null), new kw6(pw6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -cn.M(4.0f));
                        ShapeDrawable Z2 = d7c.Z(cn.M(28.0f), pw6Var.getThemedColor(d7c.X5));
                        Z2.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), d7c.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        pw6Var.z0(view);
                        return true;
                }
            }
        });
        this.R[5].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final pw6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                pw6 pw6Var = this.b;
                switch (b) {
                    case 0:
                        return pw6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = pw6Var.a;
                        if (pw6Var.getParentActivity() == null || pw6Var.getParentActivity() == null || !pw6Var.w) {
                            return false;
                        }
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((z3d) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof o08) {
                                    o08 o08Var = (o08) eVar;
                                    o08Var.presentFragment(new n18(new ci3(o08Var)));
                                } else {
                                    i2++;
                                }
                            } else {
                                pw6Var.presentFragment(new n18(null));
                            }
                        }
                        return true;
                    case 2:
                        if (pw6Var.getParentActivity() == null || pw6Var.getParentActivity() == null) {
                            return false;
                        }
                        d76 K = d76.K(pw6Var, view);
                        K.b(2131232114, uo6.M0(2131747917, null), new kw6(pw6Var, (byte) 5), false);
                        K.b(2131232098, uo6.M0(2131742884, null), new kw6(pw6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -cn.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Z = d7c.Z(cn.M(28.0f), pw6Var.getThemedColor(d7c.X5));
                        Z.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), d7c.q1(0.15f, -16777216));
                        K.Z(Z);
                        K.c0();
                        return true;
                    case 3:
                        if (pw6Var.getParentActivity() == null || pw6Var.getParentActivity() == null) {
                            return false;
                        }
                        d76 K2 = d76.K(pw6Var, view);
                        K2.b(2131231783, uo6.M0(2131749132, null), new kw6(pw6Var, (byte) 3), false);
                        K2.b(2131232068, uo6.M0(2131748964, null), new kw6(pw6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -cn.M(4.0f));
                        ShapeDrawable Z2 = d7c.Z(cn.M(28.0f), pw6Var.getThemedColor(d7c.X5));
                        Z2.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), d7c.q1(0.15f, -16777216));
                        K2.Z(Z2);
                        K2.c0();
                        return true;
                    default:
                        pw6Var.z0(view);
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
            mb5 mb5Var2 = this.R[i3];
            mb5Var2.setOnClickListener(new v0(this, i3, (byte) 11));
            this.M.addView(this.R[i3]);
            this.M.j(mb5Var2, true, false);
        }
        r0(false);
        C0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(d7c.X5);
        fb5 fb5Var = this.Z;
        fb5Var.a(themedColor);
        r4d r4dVar = new r4d(this.b);
        ab5 ab5Var = this.a0;
        if (ab5Var == null) {
            ab5Var = fb5Var;
        }
        ab5 ab5Var2 = this.b0;
        if (ab5Var2 == null) {
            ab5Var2 = fb5Var;
        }
        jo0 jo0Var = new jo0(ab5Var, ab5Var2, fb5Var);
        ff6 ff6Var = this.b;
        jo0Var.h = r4dVar;
        jo0Var.i = ff6Var;
        jo0Var.k = true;
        ho0 c = jo0Var.c(this.M, che.g(this.resourceProvider), false);
        this.N = c;
        c.s(cn.M(28.0f));
        this.N.r(cn.M(7.666f));
        this.M.setBackground(this.N);
        jo0 jo0Var2 = new jo0(fb5Var, fb5Var, fb5Var);
        ff6 ff6Var2 = this.b;
        jo0Var2.h = r4dVar;
        jo0Var2.i = ff6Var2;
        this.O = new View(context);
        qo0 qo0Var = new qo0(jo0Var2.c(this.O, null, false));
        qo0Var.b(cn.M(60.0f), true);
        this.O.setBackground(qo0Var);
        this.b.addView(this.O, eff.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setOnClickListener(new q30((byte) 1));
        this.L.addView(this.M, eff.e(-1, 72, 81));
        this.L.setClipToPadding(false);
        this.b.addView(this.L, eff.e(-1, -2, 80));
        z65 z65Var = new z65(context, (byte) 1);
        this.K = z65Var;
        this.b.addView(z65Var, eff.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        z65 z65Var2 = this.K;
        ((ApplicationLoaderImpl) aVar).getClass();
        luc lucVar = new luc(parentActivity, z65Var2);
        this.J = lucVar;
        lucVar.updateAppUpdateViews(this.currentAccount, false);
        t0(false);
        return this.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mb5 mb5Var;
        LaunchActivity launchActivity;
        boolean z = true;
        if (i != v28.P4 && i != 2) {
            if (i == v28.a5) {
                luc lucVar = this.J;
                if (lucVar != null) {
                    lucVar.updateFileProgress(null);
                    this.J.updateAppUpdateViews(this.currentAccount, true);
                    return;
                }
                return;
            } else if (i == v28.a2) {
                String str = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate = xwa.f1;
                if (tL_help_appUpdate != null && tL_help_appUpdate.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == v28.b2) {
                String str2 = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate2 = xwa.f1;
                if (tL_help_appUpdate2 != null && tL_help_appUpdate2.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == v28.Z1) {
                luc lucVar2 = this.J;
                if (lucVar2 != null) {
                    lucVar2.updateFileProgress(objArr);
                    return;
                }
                return;
            } else if (i == v28.Z4) {
                luc lucVar3 = this.J;
                if (lucVar3 != null && (launchActivity = LaunchActivity.N1) != null) {
                    int i3 = this.currentAccount;
                    if (launchActivity.h0.size() != 1) {
                        z = false;
                    }
                    lucVar3.updateAppUpdateViews(i3, z);
                    return;
                }
                return;
            } else if (i == v28.C4) {
                int currentPosition = this.c.getCurrentPosition();
                SparseArray sparseArray = this.a;
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    z3d z3dVar = (z3d) sparseArray.valueAt(i4);
                    if (sparseArray.keyAt(i4) != currentPosition && z3dVar != null) {
                        z3dVar.a.clearViews();
                    }
                }
                return;
            } else if (i == v28.l0) {
                mb5[] mb5VarArr = this.R;
                if (mb5VarArr != null && (mb5Var = mb5VarArr[5]) != null) {
                    int i5 = this.currentAccount;
                    TLRPC.User b2 = cq7.w1(i5).b2(Long.valueOf(yuc.h(i5).e()));
                    mb5Var.c.g(b2, new le0(0, b2));
                    return;
                }
                return;
            } else if (i == v28.Y5) {
                n0();
                return;
            } else if (i != v28.W3 && i != v28.o5 && i != v28.X5) {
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
    public final d04 getEdgeToEdgeSupportMode() {
        return d04.c;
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
                return new o08();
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
                return new kc1(bundle2);
            }
            return new rta(yw2.m("hasMainTabs", true));
        } else if (i == z) {
            eq3 eq3Var = new eq3(yw2.m("hasMainTabs", true));
            this.Q = eq3Var;
            eq3Var.N3 = new mo4(this, (byte) 15);
            return eq3Var;
        } else if (i != 3) {
            return null;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("user_id", yuc.h(this.currentAccount).e());
            bundle3.putBoolean("my_profile", true);
            bundle3.putBoolean("hasMainTabs", true);
            return new ProfileActivity(bundle3, null);
        }
    }

    public final void k0() {
        jb5 jb5Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && (jb5Var = this.a0) != null && (view = this.fragmentView) != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            m0();
            za5 f = ia5.f();
            if (!f.a) {
                jb5Var = null;
            } else if (!f.b || i < 33) {
                jb5Var = this.b0;
            }
            if (jb5Var != null) {
                jb5Var.o(measuredWidth, measuredHeight);
                jb5Var.c.a();
            }
        }
    }

    public final void l0() {
        float f;
        int themedColor = getThemedColor(d7c.U6);
        int themedColor2 = getThemedColor(d7c.X5);
        a4d a4dVar = this.c;
        if (a4dVar != null) {
            f = a4dVar.p(this.w ? 1 : 0);
        } else {
            f = 1.0f;
        }
        this.Z.a(mr2.f(f, themedColor, themedColor2));
        mw6 mw6Var = this.O;
        if (mw6Var != null) {
            mw6Var.invalidate();
        }
        ho0 ho0Var = this.N;
        if (ho0Var != null) {
            ho0Var.updateColors();
        }
        k0();
        mw6 mw6Var2 = this.O;
        if (mw6Var2 != null) {
            mw6Var2.invalidate();
        }
        rw6 rw6Var = this.M;
        if (rw6Var != null) {
            rw6Var.invalidate();
        }
        mb5[] mb5VarArr = this.R;
        if (mb5VarArr != null) {
            for (mb5 mb5Var : mb5VarArr) {
                mb5Var.g();
            }
        }
    }

    public final void m0() {
        int i;
        int height;
        if (Build.VERSION.SDK_INT >= 31 && this.a0 != null && this.b != null) {
            z65 z65Var = this.K;
            if (z65Var != null && z65Var.a()) {
                i = cn.M(44.0f);
            } else {
                i = 0;
            }
            int height2 = (((this.b.getHeight() - this.S) - i) - cn.M(8.0f)) - cn.M(56.0f);
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = ((z3d) sparseArray.valueAt(i2)).a;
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
        mb5 mb5Var;
        if (this.M != null && (mb5Var = this.R[2]) != null) {
            if (this.w) {
                mb5Var.e(null, true, false);
                return;
            }
            boolean w = h03.w();
            if (w) {
                cq7.h1().edit().putBoolean("askAboutContacts2", true).apply();
            }
            if (yuc.h(this.currentAccount).Y && !w && cq7.h1().getBoolean("askAboutContacts2", true)) {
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
        a4d a4dVar;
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
        if (objArr != null && this.fragmentView != null && (a4dVar = this.c) != null && (a4dVar.L || a4dVar.s())) {
            this.y = true;
            return;
        }
        this.w = K3;
        this.x = w;
        boolean[] zArr = this.H;
        if (objArr != null) {
            SparseArray sparseArray = this.a;
            z3d z3dVar = (z3d) sparseArray.get(0);
            z3d z3dVar2 = (z3d) sparseArray.get(1);
            sparseArray.remove(0);
            sparseArray.remove(1);
            if (z3dVar != null) {
                sparseArray.put(1, z3dVar);
            }
            if (z3dVar2 != null) {
                sparseArray.put(0, z3dVar2);
            }
            int i2 = this.d;
            if (i2 == 0) {
                this.d = 1;
            } else if (i2 == 1) {
                this.d = 0;
            }
            a4d a4dVar2 = this.c;
            if (a4dVar2 != null && this.fragmentView != null && ((currentPosition = a4dVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
                a4d a4dVar3 = this.c;
                if (currentPosition == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                a4dVar3.setPosition(i);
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
        qqa qqaVar = new qqa(v28.f(this.currentAccount), this);
        qqaVar.b(v28.a2);
        qqaVar.b(v28.Z1);
        qqaVar.b(v28.b2);
        qqaVar.b(v28.P4);
        qqaVar.b(2);
        qqaVar.b(v28.l0);
        qqaVar.b(v28.Y5);
        qqaVar.b(v28.W3);
        qqaVar.b(v28.o5);
        qqaVar.b(v28.X5);
        qqaVar.d(v28.Z4);
        qqaVar.d(v28.a5);
        qqaVar.d(v28.C4);
        this.V = qqaVar;
        o0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.W = true;
        setBulletinDelegate(null);
        u51.h(this.b);
        qqa qqaVar = this.V;
        if (qqaVar != null) {
            qqaVar.a();
            this.V = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ss5 ss5Var = this.X;
        if (ss5Var != null) {
            ss5Var.f(true);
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
        if (!this.Y && yuc.c() >= 2) {
            if (this.X == null && us5.r.c()) {
                cn.h3(new kw6(this, (byte) 9), 1500L);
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
            rk4.g(e, true);
        }
    }

    public final void p0(boolean z) {
        a4d a4dVar;
        View view = this.fragmentView;
        boolean[] zArr = this.H;
        if (view != null && (a4dVar = this.c) != null) {
            if (!a4dVar.L && !a4dVar.s() && this.c.getViewPages()[1] == null) {
                int currentPosition = this.c.getCurrentPosition();
                for (int i = 0; i < zArr.length; i++) {
                    if (zArr[i]) {
                        if (currentPosition != i) {
                            i0(i);
                            zArr[i] = false;
                        } else if (z) {
                            cn.g3(new kw6(this, (byte) 8));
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
        a4d a4dVar = this.c;
        if (a4dVar != null && this.O != null) {
            float a = 1.0f - igf.a(Math.abs(3.0f - a4dVar.getPositionAnimated()), 0.0f, 1.0f);
            float V1 = (1.0f - ((1.0f - cn.V1(0.0f, 1.0f, cn.T0(this.S))) * a)) * this.I.e;
            this.O.setAlpha(V1);
            this.O.setTranslationY(a * cn.M(48.0f));
            mw6 mw6Var = this.O;
            if (V1 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            mw6Var.setVisibility(i);
        }
    }

    public final void r0(boolean z) {
        rw6 rw6Var = this.M;
        if (rw6Var != null) {
            rw6Var.j(this.R[1], this.w, z);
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
        rw6 rw6Var = this.M;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        boolean z2 = true;
        if (i4 > 0) {
            z = true;
        } else {
            z = false;
        }
        rw6Var.setClickable(z);
        rw6 rw6Var2 = this.M;
        if (i4 <= 0) {
            z2 = false;
        }
        rw6Var2.setEnabled(z2);
        this.M.setAlpha(f);
        rw6 rw6Var3 = this.M;
        if (f <= 0.0f) {
            i2 = 8;
        }
        rw6Var3.setVisibility(i2);
    }

    public final void t0(boolean z) {
        if (this.M == null) {
            return;
        }
        int i = qs7.a0(this.currentAccount).O;
        if (i > 0) {
            this.R[0].e(uo6.E(i, ','), false, z);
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

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 0) {
            s0();
            q0();
        }
    }

    public final void w0(int i, d76 d76Var) {
        if (this.currentAccount != i) {
            d76Var.v();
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
            if (!yuc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!yuc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new bv6(num.intValue()));
        } else if (!yuc.n()) {
            showDialog(new ph6(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    public final void y0() {
        yuc userConfig = getUserConfig();
        if (userConfig.a0) {
            userConfig.a0 = false;
            userConfig.u(false);
        }
        v28.f(this.currentAccount).k(v28.X5, new Object[0]);
    }

    public final void z0(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (yuc.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList, new gm6((byte) 2));
        d76 K = d76.K(this, view);
        if (yuc.c() < 4) {
            K.b(2131232059, uo6.M0(2131754477, null), new kw6(this, (byte) 2), false);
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
                int i4 = d7c.c6;
                Drawable W = d7c.W(getThemedColor(i4), i, i);
                b8c M = f8c.M(i4);
                z6c resourceProvider = getResourceProvider();
                linearLayout.setBackground(W);
                f8c.j(linearLayout, W, null, M, resourceProvider);
                TLRPC.User f = yuc.h(intValue).f();
                le0 le0Var = new le0((z6c) null);
                le0Var.q(f);
                qp3 qp3Var = new qp3(this, getParentActivity(), z);
                linearLayout.addView(qp3Var, eff.t(34, 34, 16, 12, 0, 0, 0));
                yg0 yg0Var = new yg0(getParentActivity());
                if (z != 0) {
                    yg0Var.setScaleX(0.833f);
                    yg0Var.setScaleY(0.833f);
                }
                yg0Var.setRoundRadius(cn.M(16.0f));
                yg0Var.getImageReceiver().d = intValue;
                yg0Var.g(f, le0Var);
                qp3Var.addView(yg0Var, eff.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                f8c.X(textView, d7c.d5, getResourceProvider());
                textView.setText(lvc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, eff.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new wf(this, intValue, K, (byte) 9));
                K.r(linearLayout, eff.o(230, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -cn.M(4.0f));
        ShapeDrawable Z = d7c.Z(cn.M(28.0f), getThemedColor(d7c.X5));
        Z.getPaint().setShadowLayer(cn.M(6.0f), 0.0f, cn.M(1.0f), d7c.q1(0.15f, -16777216));
        K.Z(Z);
        K.c0();
        us5.r.a();
    }

    @Override
    public final void u0(float f, int i) {
    }
}
