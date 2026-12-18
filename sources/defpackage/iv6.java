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
public final class iv6 extends c3d implements r18, df4 {
    public static final int[] f0 = {1, 0, 2, 3, 4, 5};
    public mtc J;
    public v55 K;
    public FrameLayout L;
    public kv6 M;
    public hn0 N;
    public fv6 O;
    public Integer P;
    public bp3 Q;
    public fa5[] R;
    public int S;
    public int T;
    public int U;
    public zpa V;
    public boolean W;
    public pr5 X;
    public boolean Y;
    public final y95 Z;
    public final ca5 a0;
    public final ca5 b0;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] H = new boolean[4];
    public final fo0 I = new fo0(0, this, i83.h, 380, true);
    public final RectF c0 = new RectF();
    public final RectF d0 = new RectF();
    public final dv6 e0 = new dv6(this, (byte) 0);

    public iv6() {
        if (Build.VERSION.SDK_INT >= 31) {
            ca5 ca5Var = new ca5(null);
            n51 n51Var = new n51(this, false);
            if (ca5Var.c == null) {
                ca5Var.c = new eq9(ca5Var.b, n51Var);
            }
            this.a0 = ca5Var;
            ca5 ca5Var2 = new ca5(null);
            n51 n51Var2 = new n51(this, true);
            if (ca5Var2.c == null) {
                ca5Var2.c = new eq9(ca5Var2.b, n51Var2);
            }
            this.b0 = ca5Var2;
        } else {
            this.a0 = null;
            this.b0 = null;
        }
        this.Z = new y95();
        this.w = getMessagesController().F3();
        this.x = getMessagesController().w();
        iz izVar = new iz(this, (byte) 12);
        setBulletinDelegate(izVar);
        w41.a(this.b, izVar);
    }

    public final boolean A0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iv6.A0(android.view.View):boolean");
    }

    public final bp3 B0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        bp3 bp3Var = new bp3(bundle);
        this.Q = bp3Var;
        bp3Var.N3 = new kn4(this);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new a3d(bp3Var));
        return this.Q;
    }

    public final void C0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            fa5[] fa5VarArr = this.R;
            if (i2 < fa5VarArr.length) {
                fa5 fa5Var = fa5VarArr[i2];
                if (u0(i2) == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                fa5Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void D0(boolean z, float f) {
        for (int i = 0; i < this.R.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(u0(i) - f));
            fa5 fa5Var = this.R[i];
            fa5Var.N = max;
            fa5Var.M = z;
            fa5Var.invalidate();
        }
        this.M.invalidate();
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 0) {
            s0();
            q0();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.b5));
        hashSet.add(Integer.valueOf(j6c.X5));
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
        kv6 kv6Var = new kv6(context, this.resourceProvider);
        this.M = kv6Var;
        kv6Var.setClipChildren(false);
        this.M.setPadding(cm.M(12.0f), cm.M(12.0f), cm.M(12.0f), cm.M(12.0f));
        this.M.setMaxWidth(cm.M(344.0f));
        fa5[] fa5VarArr = new fa5[6];
        this.R = fa5VarArr;
        fa5VarArr[0] = fa5.c(context, this.resourceProvider, ea5.r, 2131748389);
        this.R[1] = fa5.c(context, this.resourceProvider, ea5.h, 2131747872);
        this.R[2] = fa5.c(context, this.resourceProvider, ea5.f, 2131748388);
        this.R[3] = fa5.c(context, this.resourceProvider, ea5.s, 2131745093);
        this.R[4] = fa5.c(context, this.resourceProvider, ea5.n, 2131748390);
        fa5[] fa5VarArr2 = this.R;
        f6c f6cVar = this.resourceProvider;
        int i = this.currentAccount;
        fa5 fa5Var = new fa5(context);
        fa5Var.a.setText(on6.M0(2131748387, null));
        fa5Var.b.setVisibility(8);
        TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(ztc.h(i).e()));
        ld0 ld0Var = new ld0(0, X1);
        xf0 xf0Var = new xf0(context);
        xf0Var.g(X1, ld0Var);
        xf0Var.setRoundRadius(cm.M(11.0f));
        fa5Var.c = xf0Var;
        fa5Var.addView(xf0Var, zdf.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        fa5Var.x = j6c.u0(j6c.Ll, f6cVar);
        fa5Var.s = j6c.u0(j6c.Jl, f6cVar);
        fa5Var.w = j6c.u0(j6c.Kl, f6cVar);
        fa5Var.a();
        fa5VarArr2[5] = fa5Var;
        this.R[0].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final iv6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                iv6 iv6Var = this.b;
                switch (b) {
                    case 0:
                        return iv6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = iv6Var.a;
                        if (iv6Var.getParentActivity() == null || iv6Var.getParentActivity() == null || !iv6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((a3d) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof pz7) {
                                    pz7 pz7Var = (pz7) eVar;
                                    pz7Var.presentFragment(new o08(new ah3(pz7Var)));
                                } else {
                                    i2++;
                                }
                            } else {
                                iv6Var.presentFragment(new o08(null));
                            }
                        }
                        return true;
                    case 2:
                        if (iv6Var.getParentActivity() == null || iv6Var.getParentActivity() == null) {
                            return false;
                        }
                        y56 K = y56.K(iv6Var, view);
                        K.b(2131232113, on6.M0(2131747958, null), new dv6(iv6Var, (byte) 5), false);
                        K.b(2131232097, on6.M0(2131742957, null), new dv6(iv6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -cm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = j6c.Y(cm.M(28.0f), iv6Var.getThemedColor(j6c.X5));
                        Y.getPaint().setShadowLayer(cm.M(6.0f), 0.0f, cm.M(1.0f), j6c.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (iv6Var.getParentActivity() == null || iv6Var.getParentActivity() == null) {
                            return false;
                        }
                        y56 K2 = y56.K(iv6Var, view);
                        K2.b(2131231782, on6.M0(2131749175, null), new dv6(iv6Var, (byte) 3), false);
                        K2.b(2131232067, on6.M0(2131749007, null), new dv6(iv6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -cm.M(4.0f));
                        ShapeDrawable Y2 = j6c.Y(cm.M(28.0f), iv6Var.getThemedColor(j6c.X5));
                        Y2.getPaint().setShadowLayer(cm.M(6.0f), 0.0f, cm.M(1.0f), j6c.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        iv6Var.y0(view);
                        return true;
                }
            }
        });
        this.R[1].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final iv6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                iv6 iv6Var = this.b;
                switch (b) {
                    case 0:
                        return iv6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = iv6Var.a;
                        if (iv6Var.getParentActivity() == null || iv6Var.getParentActivity() == null || !iv6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((a3d) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof pz7) {
                                    pz7 pz7Var = (pz7) eVar;
                                    pz7Var.presentFragment(new o08(new ah3(pz7Var)));
                                } else {
                                    i2++;
                                }
                            } else {
                                iv6Var.presentFragment(new o08(null));
                            }
                        }
                        return true;
                    case 2:
                        if (iv6Var.getParentActivity() == null || iv6Var.getParentActivity() == null) {
                            return false;
                        }
                        y56 K = y56.K(iv6Var, view);
                        K.b(2131232113, on6.M0(2131747958, null), new dv6(iv6Var, (byte) 5), false);
                        K.b(2131232097, on6.M0(2131742957, null), new dv6(iv6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -cm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = j6c.Y(cm.M(28.0f), iv6Var.getThemedColor(j6c.X5));
                        Y.getPaint().setShadowLayer(cm.M(6.0f), 0.0f, cm.M(1.0f), j6c.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (iv6Var.getParentActivity() == null || iv6Var.getParentActivity() == null) {
                            return false;
                        }
                        y56 K2 = y56.K(iv6Var, view);
                        K2.b(2131231782, on6.M0(2131749175, null), new dv6(iv6Var, (byte) 3), false);
                        K2.b(2131232067, on6.M0(2131749007, null), new dv6(iv6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -cm.M(4.0f));
                        ShapeDrawable Y2 = j6c.Y(cm.M(28.0f), iv6Var.getThemedColor(j6c.X5));
                        Y2.getPaint().setShadowLayer(cm.M(6.0f), 0.0f, cm.M(1.0f), j6c.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        iv6Var.y0(view);
                        return true;
                }
            }
        });
        this.R[2].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final iv6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                iv6 iv6Var = this.b;
                switch (b) {
                    case 0:
                        return iv6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = iv6Var.a;
                        if (iv6Var.getParentActivity() == null || iv6Var.getParentActivity() == null || !iv6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((a3d) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof pz7) {
                                    pz7 pz7Var = (pz7) eVar;
                                    pz7Var.presentFragment(new o08(new ah3(pz7Var)));
                                } else {
                                    i2++;
                                }
                            } else {
                                iv6Var.presentFragment(new o08(null));
                            }
                        }
                        return true;
                    case 2:
                        if (iv6Var.getParentActivity() == null || iv6Var.getParentActivity() == null) {
                            return false;
                        }
                        y56 K = y56.K(iv6Var, view);
                        K.b(2131232113, on6.M0(2131747958, null), new dv6(iv6Var, (byte) 5), false);
                        K.b(2131232097, on6.M0(2131742957, null), new dv6(iv6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -cm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = j6c.Y(cm.M(28.0f), iv6Var.getThemedColor(j6c.X5));
                        Y.getPaint().setShadowLayer(cm.M(6.0f), 0.0f, cm.M(1.0f), j6c.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (iv6Var.getParentActivity() == null || iv6Var.getParentActivity() == null) {
                            return false;
                        }
                        y56 K2 = y56.K(iv6Var, view);
                        K2.b(2131231782, on6.M0(2131749175, null), new dv6(iv6Var, (byte) 3), false);
                        K2.b(2131232067, on6.M0(2131749007, null), new dv6(iv6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -cm.M(4.0f));
                        ShapeDrawable Y2 = j6c.Y(cm.M(28.0f), iv6Var.getThemedColor(j6c.X5));
                        Y2.getPaint().setShadowLayer(cm.M(6.0f), 0.0f, cm.M(1.0f), j6c.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        iv6Var.y0(view);
                        return true;
                }
            }
        });
        this.R[4].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final iv6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                iv6 iv6Var = this.b;
                switch (b) {
                    case 0:
                        return iv6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = iv6Var.a;
                        if (iv6Var.getParentActivity() == null || iv6Var.getParentActivity() == null || !iv6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((a3d) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof pz7) {
                                    pz7 pz7Var = (pz7) eVar;
                                    pz7Var.presentFragment(new o08(new ah3(pz7Var)));
                                } else {
                                    i2++;
                                }
                            } else {
                                iv6Var.presentFragment(new o08(null));
                            }
                        }
                        return true;
                    case 2:
                        if (iv6Var.getParentActivity() == null || iv6Var.getParentActivity() == null) {
                            return false;
                        }
                        y56 K = y56.K(iv6Var, view);
                        K.b(2131232113, on6.M0(2131747958, null), new dv6(iv6Var, (byte) 5), false);
                        K.b(2131232097, on6.M0(2131742957, null), new dv6(iv6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -cm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = j6c.Y(cm.M(28.0f), iv6Var.getThemedColor(j6c.X5));
                        Y.getPaint().setShadowLayer(cm.M(6.0f), 0.0f, cm.M(1.0f), j6c.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (iv6Var.getParentActivity() == null || iv6Var.getParentActivity() == null) {
                            return false;
                        }
                        y56 K2 = y56.K(iv6Var, view);
                        K2.b(2131231782, on6.M0(2131749175, null), new dv6(iv6Var, (byte) 3), false);
                        K2.b(2131232067, on6.M0(2131749007, null), new dv6(iv6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -cm.M(4.0f));
                        ShapeDrawable Y2 = j6c.Y(cm.M(28.0f), iv6Var.getThemedColor(j6c.X5));
                        Y2.getPaint().setShadowLayer(cm.M(6.0f), 0.0f, cm.M(1.0f), j6c.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        iv6Var.y0(view);
                        return true;
                }
            }
        });
        this.R[5].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final iv6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                int i2 = 0;
                iv6 iv6Var = this.b;
                switch (b) {
                    case 0:
                        return iv6Var.A0(view);
                    case 1:
                        SparseArray sparseArray = iv6Var.a;
                        if (iv6Var.getParentActivity() == null || iv6Var.getParentActivity() == null || !iv6Var.w) {
                            return false;
                        }
                        view.performHapticFeedback(0, 2);
                        int size = sparseArray.size();
                        while (true) {
                            if (i2 < size) {
                                e eVar = ((a3d) sparseArray.valueAt(i2)).a;
                                if (eVar instanceof pz7) {
                                    pz7 pz7Var = (pz7) eVar;
                                    pz7Var.presentFragment(new o08(new ah3(pz7Var)));
                                } else {
                                    i2++;
                                }
                            } else {
                                iv6Var.presentFragment(new o08(null));
                            }
                        }
                        return true;
                    case 2:
                        if (iv6Var.getParentActivity() == null || iv6Var.getParentActivity() == null) {
                            return false;
                        }
                        y56 K = y56.K(iv6Var, view);
                        K.b(2131232113, on6.M0(2131747958, null), new dv6(iv6Var, (byte) 5), false);
                        K.b(2131232097, on6.M0(2131742957, null), new dv6(iv6Var, (byte) 6), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -cm.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable Y = j6c.Y(cm.M(28.0f), iv6Var.getThemedColor(j6c.X5));
                        Y.getPaint().setShadowLayer(cm.M(6.0f), 0.0f, cm.M(1.0f), j6c.p1(0.15f, -16777216));
                        K.Z(Y);
                        K.c0();
                        return true;
                    case 3:
                        if (iv6Var.getParentActivity() == null || iv6Var.getParentActivity() == null) {
                            return false;
                        }
                        y56 K2 = y56.K(iv6Var, view);
                        K2.b(2131231782, on6.M0(2131749175, null), new dv6(iv6Var, (byte) 3), false);
                        K2.b(2131232067, on6.M0(2131749007, null), new dv6(iv6Var, (byte) 4), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -cm.M(4.0f));
                        ShapeDrawable Y2 = j6c.Y(cm.M(28.0f), iv6Var.getThemedColor(j6c.X5));
                        Y2.getPaint().setShadowLayer(cm.M(6.0f), 0.0f, cm.M(1.0f), j6c.p1(0.15f, -16777216));
                        K2.Z(Y2);
                        K2.c0();
                        return true;
                    default:
                        iv6Var.y0(view);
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
            fa5 fa5Var2 = this.R[i3];
            fa5Var2.setOnClickListener(new v0(this, i3, (byte) 11));
            this.M.addView(this.R[i3]);
            this.M.j(fa5Var2, true, false);
        }
        r0(false);
        C0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(j6c.X5);
        y95 y95Var = this.Z;
        y95Var.a(themedColor);
        s3d s3dVar = new s3d(this.b);
        t95 t95Var = this.a0;
        if (t95Var == null) {
            t95Var = y95Var;
        }
        t95 t95Var2 = this.b0;
        if (t95Var2 == null) {
            t95Var2 = y95Var;
        }
        jn0 jn0Var = new jn0(t95Var, t95Var2, y95Var);
        la6 la6Var = this.b;
        jn0Var.h = s3dVar;
        jn0Var.i = la6Var;
        jn0Var.k = true;
        hn0 c = jn0Var.c(this.M, pfe.g(this.resourceProvider), false);
        this.N = c;
        c.s(cm.M(28.0f));
        this.N.r(cm.M(7.666f));
        this.M.setBackground(this.N);
        jn0 jn0Var2 = new jn0(y95Var, y95Var, y95Var);
        la6 la6Var2 = this.b;
        jn0Var2.h = s3dVar;
        jn0Var2.i = la6Var2;
        this.O = new View(context);
        rn0 rn0Var = new rn0(jn0Var2.c(this.O, null, false));
        rn0Var.b(cm.M(60.0f), true);
        this.O.setBackground(rn0Var);
        this.b.addView(this.O, zdf.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.L = frameLayout;
        frameLayout.setOnClickListener(new p20((byte) 1));
        this.L.addView(this.M, zdf.e(-1, 72, 81));
        this.L.setClipToPadding(false);
        this.b.addView(this.L, zdf.e(-1, -2, 80));
        v55 v55Var = new v55(context, (byte) 1);
        this.K = v55Var;
        this.b.addView(v55Var, zdf.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        v55 v55Var2 = this.K;
        ((ApplicationLoaderImpl) aVar).getClass();
        mtc mtcVar = new mtc(parentActivity, v55Var2);
        this.J = mtcVar;
        mtcVar.updateAppUpdateViews(this.currentAccount, false);
        t0(false);
        return this.b;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fa5 fa5Var;
        LaunchActivity launchActivity;
        boolean z = true;
        if (i != v18.L4 && i != 2) {
            if (i == v18.W4) {
                mtc mtcVar = this.J;
                if (mtcVar != null) {
                    mtcVar.updateFileProgress(null);
                    this.J.updateAppUpdateViews(this.currentAccount, true);
                    return;
                }
                return;
            } else if (i == v18.a2) {
                String str = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate = hwa.f1;
                if (tL_help_appUpdate != null && tL_help_appUpdate.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == v18.b2) {
                String str2 = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate2 = hwa.f1;
                if (tL_help_appUpdate2 != null && tL_help_appUpdate2.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == v18.Z1) {
                mtc mtcVar2 = this.J;
                if (mtcVar2 != null) {
                    mtcVar2.updateFileProgress(objArr);
                    return;
                }
                return;
            } else if (i == v18.V4) {
                mtc mtcVar3 = this.J;
                if (mtcVar3 != null && (launchActivity = LaunchActivity.L1) != null) {
                    int i3 = this.currentAccount;
                    if (launchActivity.h0.size() != 1) {
                        z = false;
                    }
                    mtcVar3.updateAppUpdateViews(i3, z);
                    return;
                }
                return;
            } else if (i == v18.y4) {
                int currentPosition = this.c.getCurrentPosition();
                SparseArray sparseArray = this.a;
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    a3d a3dVar = (a3d) sparseArray.valueAt(i4);
                    if (sparseArray.keyAt(i4) != currentPosition && a3dVar != null) {
                        a3dVar.a.clearViews();
                    }
                }
                return;
            } else if (i == v18.l0) {
                fa5[] fa5VarArr = this.R;
                if (fa5VarArr != null && (fa5Var = fa5VarArr[5]) != null) {
                    int i5 = this.currentAccount;
                    TLRPC.User X1 = ep7.s1(i5).X1(Long.valueOf(ztc.h(i5).e()));
                    fa5Var.c.g(X1, new ld0(0, X1));
                    return;
                }
                return;
            } else if (i == v18.U5) {
                n0();
                return;
            } else if (i != v18.T3 && i != v18.k5 && i != v18.T5) {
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
    public final xy3 getEdgeToEdgeSupportMode() {
        return xy3.c;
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
                return new pz7();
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
                return new nb1(bundle2);
            }
            return new ata(xv2.m("hasMainTabs", true));
        } else if (i == z) {
            bp3 bp3Var = new bp3(xv2.m("hasMainTabs", true));
            this.Q = bp3Var;
            bp3Var.N3 = new kn4(this);
            return bp3Var;
        } else if (i != 3) {
            return null;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("user_id", ztc.h(this.currentAccount).e());
            bundle3.putBoolean("my_profile", true);
            bundle3.putBoolean("hasMainTabs", true);
            return new ProfileActivity(bundle3, null);
        }
    }

    public final void k0() {
        ca5 ca5Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && (ca5Var = this.a0) != null && (view = this.fragmentView) != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            m0();
            s95 f = b95.f();
            if (!f.a) {
                ca5Var = null;
            } else if (!f.b || i < 33) {
                ca5Var = this.b0;
            }
            if (ca5Var != null) {
                ca5Var.m(measuredWidth, measuredHeight);
                ca5Var.c.a();
            }
        }
    }

    public final void l0() {
        float f;
        int themedColor = getThemedColor(j6c.U6);
        int themedColor2 = getThemedColor(j6c.X5);
        b3d b3dVar = this.c;
        if (b3dVar != null) {
            f = b3dVar.q(this.w ? 1 : 0);
        } else {
            f = 1.0f;
        }
        this.Z.a(lq2.f(f, themedColor, themedColor2));
        fv6 fv6Var = this.O;
        if (fv6Var != null) {
            fv6Var.invalidate();
        }
        hn0 hn0Var = this.N;
        if (hn0Var != null) {
            hn0Var.updateColors();
        }
        k0();
        fv6 fv6Var2 = this.O;
        if (fv6Var2 != null) {
            fv6Var2.invalidate();
        }
        kv6 kv6Var = this.M;
        if (kv6Var != null) {
            kv6Var.invalidate();
        }
        fa5[] fa5VarArr = this.R;
        if (fa5VarArr != null) {
            for (fa5 fa5Var : fa5VarArr) {
                fa5Var.g();
            }
        }
    }

    public final void m0() {
        int i;
        int height;
        if (Build.VERSION.SDK_INT >= 31 && this.a0 != null && this.b != null) {
            v55 v55Var = this.K;
            if (v55Var != null && v55Var.a()) {
                i = cm.M(44.0f);
            } else {
                i = 0;
            }
            int height2 = (((this.b.getHeight() - this.S) - i) - cm.M(8.0f)) - cm.M(56.0f);
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = ((a3d) sparseArray.valueAt(i2)).a;
                View view = eVar.fragmentView;
                if (view != null && view.getWidth() > 0) {
                    if (height2 >= view.getHeight()) {
                        eVar.setParentGlass(null, null);
                    } else {
                        RectF rectF = this.d0;
                        rectF.set(0.0f, height2 - cm.M(1.0f), view.getWidth(), cm.M(1.0f) + height);
                        eVar.setParentGlass(rectF, this.e0);
                    }
                }
            }
        }
    }

    public final void n0() {
        fa5 fa5Var;
        if (this.M != null && (fa5Var = this.R[2]) != null) {
            if (this.w) {
                fa5Var.e(null, true, false);
                return;
            }
            boolean w = gz2.w();
            if (w) {
                ep7.f1().edit().putBoolean("askAboutContacts2", true).apply();
            }
            if (ztc.h(this.currentAccount).Y && !w && ep7.f1().getBoolean("askAboutContacts2", true)) {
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
        b3d b3dVar;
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
        if ((objArr == null && objArr2 == null) || this.W) {
            return;
        }
        if (objArr != null && this.fragmentView != null && (b3dVar = this.c) != null && (b3dVar.L || b3dVar.s())) {
            this.y = true;
            return;
        }
        this.w = F3;
        this.x = w;
        boolean[] zArr = this.H;
        if (objArr != null) {
            SparseArray sparseArray = this.a;
            a3d a3dVar = (a3d) sparseArray.get(0);
            a3d a3dVar2 = (a3d) sparseArray.get(1);
            sparseArray.remove(0);
            sparseArray.remove(1);
            if (a3dVar != null) {
                sparseArray.put(1, a3dVar);
            }
            if (a3dVar2 != null) {
                sparseArray.put(0, a3dVar2);
            }
            int i2 = this.d;
            if (i2 == 0) {
                this.d = 1;
            } else if (i2 == 1) {
                this.d = 0;
            }
            b3d b3dVar2 = this.c;
            if (b3dVar2 != null && this.fragmentView != null && ((currentPosition = b3dVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
                b3d b3dVar3 = this.c;
                if (currentPosition == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                b3dVar3.setPosition(i);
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
        zpa zpaVar = new zpa(v18.f(this.currentAccount), this);
        zpaVar.c(v18.a2);
        zpaVar.c(v18.Z1);
        zpaVar.c(v18.b2);
        zpaVar.c(v18.L4);
        zpaVar.c(2);
        zpaVar.c(v18.l0);
        zpaVar.c(v18.U5);
        zpaVar.c(v18.T3);
        zpaVar.c(v18.k5);
        zpaVar.c(v18.T5);
        zpaVar.f(v18.V4);
        zpaVar.f(v18.W4);
        zpaVar.f(v18.y4);
        this.V = zpaVar;
        o0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.W = true;
        setBulletinDelegate(null);
        w41.h(this.b);
        zpa zpaVar = this.V;
        if (zpaVar != null) {
            zpaVar.a();
            this.V = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        pr5 pr5Var = this.X;
        if (pr5Var != null) {
            pr5Var.f(true);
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
        if (this.Y) {
            return;
        }
        if (this.X == null && rr5.r.c()) {
            cm.g3(new dv6(this, (byte) 9), 1500L);
        }
        this.Y = true;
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
            pj4.g(e, true);
        }
    }

    public final void p0(boolean z) {
        b3d b3dVar;
        View view = this.fragmentView;
        boolean[] zArr = this.H;
        if (view != null && (b3dVar = this.c) != null) {
            if (!b3dVar.L && !b3dVar.s() && this.c.getViewPages()[1] == null) {
                int currentPosition = this.c.getCurrentPosition();
                for (int i = 0; i < zArr.length; i++) {
                    if (zArr[i]) {
                        if (currentPosition != i) {
                            i0(i);
                            zArr[i] = false;
                        } else if (z) {
                            cm.f3(new dv6(this, (byte) 8));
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
        b3d b3dVar = this.c;
        if (b3dVar != null && this.O != null) {
            float a = 1.0f - dff.a(Math.abs(3.0f - b3dVar.getPositionAnimated()), 0.0f, 1.0f);
            float U1 = (1.0f - ((1.0f - cm.U1(0.0f, 1.0f, cm.S0(this.S))) * a)) * this.I.e;
            this.O.setAlpha(U1);
            this.O.setTranslationY(a * cm.M(48.0f));
            fv6 fv6Var = this.O;
            if (U1 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            fv6Var.setVisibility(i);
        }
    }

    public final void r0(boolean z) {
        kv6 kv6Var = this.M;
        if (kv6Var != null) {
            kv6Var.j(this.R[1], this.w, z);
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
            i = cm.M(44.0f);
        } else {
            i = 0;
        }
        int i3 = -i;
        float f = this.I.e;
        this.L.setTranslationY(cm.X1(f, cm.M(40.0f) + i3, i3));
        kv6 kv6Var = this.M;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        boolean z2 = true;
        if (i4 > 0) {
            z = true;
        } else {
            z = false;
        }
        kv6Var.setClickable(z);
        kv6 kv6Var2 = this.M;
        if (i4 <= 0) {
            z2 = false;
        }
        kv6Var2.setEnabled(z2);
        this.M.setAlpha(f);
        kv6 kv6Var3 = this.M;
        if (f <= 0.0f) {
            i2 = 8;
        }
        kv6Var3.setVisibility(i2);
    }

    public final void t0(boolean z) {
        if (this.M == null) {
            return;
        }
        int i = sr7.a0(this.currentAccount).O;
        if (i > 0) {
            this.R[0].e(on6.E(i, ','), false, z);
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

    public final void v0(int i, y56 y56Var) {
        if (this.currentAccount != i) {
            y56Var.v();
            LaunchActivity launchActivity = LaunchActivity.L1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        }
    }

    public final void w0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!ztc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!ztc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new ut6(num.intValue()));
        } else if (!ztc.n()) {
            showDialog(new ig6(7, this.currentAccount, null, getParentActivity(), this));
        }
    }

    public final void x0() {
        ztc userConfig = getUserConfig();
        if (userConfig.a0) {
            userConfig.a0 = false;
            userConfig.u(false);
        }
        v18.f(this.currentAccount).k(v18.T5, new Object[0]);
    }

    public final void y0(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            if (ztc.h(i2).o()) {
                arrayList.add(Integer.valueOf(i2));
            }
        }
        Collections.sort(arrayList, new al6((byte) 2));
        y56 K = y56.K(this, view);
        if (ztc.c() < 4) {
            K.b(2131232058, on6.M0(2131754477, null), new dv6(this, (byte) 2), false);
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
                int i4 = j6c.c6;
                Drawable V = j6c.V(getThemedColor(i4), i, i);
                i7c M = m7c.M(i4);
                f6c resourceProvider = getResourceProvider();
                linearLayout.setBackground(V);
                m7c.j(linearLayout, V, null, M, resourceProvider);
                TLRPC.User f = ztc.h(intValue).f();
                ld0 ld0Var = new ld0((f6c) null);
                ld0Var.q(f);
                no3 no3Var = new no3(this, getParentActivity(), z);
                linearLayout.addView(no3Var, zdf.t(34, 34, 16, 12, 0, 0, 0));
                xf0 xf0Var = new xf0(getParentActivity());
                if (z != 0) {
                    xf0Var.setScaleX(0.833f);
                    xf0Var.setScaleY(0.833f);
                }
                xf0Var.setRoundRadius(cm.M(16.0f));
                xf0Var.getImageReceiver().d = intValue;
                xf0Var.g(f, ld0Var);
                no3Var.addView(xf0Var, zdf.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                m7c.X(textView, j6c.d5, getResourceProvider());
                textView.setText(muc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, zdf.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ve(this, intValue, K, (byte) 9));
                K.r(linearLayout, zdf.o(230, 48));
                i = 0;
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -cm.M(4.0f));
        ShapeDrawable Y = j6c.Y(cm.M(28.0f), getThemedColor(j6c.X5));
        Y.getPaint().setShadowLayer(cm.M(6.0f), 0.0f, cm.M(1.0f), j6c.p1(0.15f, -16777216));
        K.Z(Y);
        K.c0();
        rr5.r.a();
    }

    @Override
    public final void z0(float f, int i) {
    }
}
