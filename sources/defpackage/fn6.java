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
public final class fn6 extends joc implements as7, ta4 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public kgc G;
    public lgc H;
    public FrameLayout I;
    public hn6 J;
    public gm0 K;
    public cn6 L;
    public Integer M;
    public rl3 N;
    public e35[] O;
    public int P;
    public int Q;
    public int R;
    public hea S;
    public boolean T;
    public fk5 U;
    public boolean V;
    public final y25 W;
    public final b35 X;
    public final b35 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final cn0 F = new cn0(0, this, j63.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final an6 b0 = new an6(this, (byte) 0);

    public fn6() {
        if (Build.VERSION.SDK_INT >= 31) {
            b35 b35Var = new b35(null);
            l41 l41Var = new l41(this, false);
            if (b35Var.c == null) {
                b35Var.c = new qf9(b35Var.b, l41Var);
            }
            this.X = b35Var;
            b35 b35Var2 = new b35(null);
            l41 l41Var2 = new l41(this, true);
            if (b35Var2.c == null) {
                b35Var2.c = new qf9(b35Var2.b, l41Var2);
            }
            this.Y = b35Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new y25();
        this.w = getMessagesController().D3();
        this.x = getMessagesController().w();
        sy syVar = new sy(this, (byte) 11);
        setBulletinDelegate(syVar);
        t31.a(this.b, syVar);
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 0) {
            l0();
            j0();
        }
    }

    @Override
    public final e a0(int i) {
        boolean z = this.w;
        if (i == (!z)) {
            if (z) {
                return new xq7();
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
                return new ia1(bundle2);
            }
            return new gha(wt2.l("hasMainTabs", true));
        } else if (i == z) {
            rl3 rl3Var = new rl3(wt2.l("hasMainTabs", true));
            this.N = rl3Var;
            rl3Var.K3 = new zo3(this, (byte) 15);
            return rl3Var;
        } else if (i != 3) {
            return null;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("user_id", ygc.h(this.currentAccount).e());
            bundle3.putBoolean("my_profile", true);
            bundle3.putBoolean("hasMainTabs", true);
            return new ProfileActivity(bundle3, null);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.h5));
        hashSet.add(Integer.valueOf(xtb.d6));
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
        hn6 hn6Var = new hn6(context, this.resourceProvider);
        this.J = hn6Var;
        hn6Var.setClipChildren(false);
        this.J.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(12.0f));
        this.J.setMaxWidth(ol.M(344.0f));
        e35[] e35VarArr = new e35[6];
        this.O = e35VarArr;
        e35VarArr[0] = e35.c(context, this.resourceProvider, d35.r, 2131748450);
        this.O[1] = e35.c(context, this.resourceProvider, d35.h, 2131747969);
        this.O[2] = e35.c(context, this.resourceProvider, d35.f, 2131748449);
        this.O[3] = e35.c(context, this.resourceProvider, d35.s, 2131745210);
        this.O[4] = e35.c(context, this.resourceProvider, d35.n, 2131748451);
        e35[] e35VarArr2 = this.O;
        stb stbVar = this.resourceProvider;
        int i = this.currentAccount;
        e35 e35Var = new e35(context);
        e35Var.a.setText(pf6.M0(2131748448, null));
        e35Var.b.setVisibility(8);
        TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(ygc.h(i).e()));
        oc0 oc0Var = new oc0(0, X1);
        af0 af0Var = new af0(context);
        af0Var.g(X1, oc0Var);
        af0Var.setRoundRadius(ol.M(11.0f));
        e35Var.c = af0Var;
        e35Var.addView(af0Var, tye.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        e35Var.x = xtb.v0(xtb.Tl, stbVar);
        e35Var.s = xtb.v0(xtb.Rl, stbVar);
        e35Var.w = xtb.v0(xtb.Sl, stbVar);
        e35Var.a();
        e35VarArr2[5] = e35Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final fn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                fn6 fn6Var = this.b;
                switch (b) {
                    case 0:
                        return fn6Var.s0(view);
                    case 1:
                        if (fn6Var.getParentActivity() == null || fn6Var.getParentActivity() == null) {
                            return false;
                        }
                        cy5 K = cy5.K(fn6Var, view);
                        K.b(2131232107, pf6.M0(2131748026, null), new an6(fn6Var, (byte) 4), false);
                        K.b(2131232091, pf6.M0(2131743077, null), new an6(fn6Var, (byte) 5), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -ol.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = xtb.b0(ol.M(28.0f), fn6Var.getThemedColor(xtb.d6));
                        b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), xtb.p1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 2:
                        if (fn6Var.getParentActivity() == null || fn6Var.getParentActivity() == null) {
                            return false;
                        }
                        cy5 K2 = cy5.K(fn6Var, view);
                        K2.b(2131231777, pf6.M0(2131749236, null), new an6(fn6Var, (byte) 2), false);
                        K2.b(2131232061, pf6.M0(2131749068, null), new an6(fn6Var, (byte) 3), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -ol.M(4.0f));
                        ShapeDrawable b02 = xtb.b0(ol.M(28.0f), fn6Var.getThemedColor(xtb.d6));
                        b02.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), xtb.p1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        fn6Var.r0(view);
                        return true;
                }
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final fn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                fn6 fn6Var = this.b;
                switch (b) {
                    case 0:
                        return fn6Var.s0(view);
                    case 1:
                        if (fn6Var.getParentActivity() == null || fn6Var.getParentActivity() == null) {
                            return false;
                        }
                        cy5 K = cy5.K(fn6Var, view);
                        K.b(2131232107, pf6.M0(2131748026, null), new an6(fn6Var, (byte) 4), false);
                        K.b(2131232091, pf6.M0(2131743077, null), new an6(fn6Var, (byte) 5), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -ol.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = xtb.b0(ol.M(28.0f), fn6Var.getThemedColor(xtb.d6));
                        b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), xtb.p1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 2:
                        if (fn6Var.getParentActivity() == null || fn6Var.getParentActivity() == null) {
                            return false;
                        }
                        cy5 K2 = cy5.K(fn6Var, view);
                        K2.b(2131231777, pf6.M0(2131749236, null), new an6(fn6Var, (byte) 2), false);
                        K2.b(2131232061, pf6.M0(2131749068, null), new an6(fn6Var, (byte) 3), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -ol.M(4.0f));
                        ShapeDrawable b02 = xtb.b0(ol.M(28.0f), fn6Var.getThemedColor(xtb.d6));
                        b02.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), xtb.p1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        fn6Var.r0(view);
                        return true;
                }
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final fn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                fn6 fn6Var = this.b;
                switch (b) {
                    case 0:
                        return fn6Var.s0(view);
                    case 1:
                        if (fn6Var.getParentActivity() == null || fn6Var.getParentActivity() == null) {
                            return false;
                        }
                        cy5 K = cy5.K(fn6Var, view);
                        K.b(2131232107, pf6.M0(2131748026, null), new an6(fn6Var, (byte) 4), false);
                        K.b(2131232091, pf6.M0(2131743077, null), new an6(fn6Var, (byte) 5), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -ol.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = xtb.b0(ol.M(28.0f), fn6Var.getThemedColor(xtb.d6));
                        b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), xtb.p1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 2:
                        if (fn6Var.getParentActivity() == null || fn6Var.getParentActivity() == null) {
                            return false;
                        }
                        cy5 K2 = cy5.K(fn6Var, view);
                        K2.b(2131231777, pf6.M0(2131749236, null), new an6(fn6Var, (byte) 2), false);
                        K2.b(2131232061, pf6.M0(2131749068, null), new an6(fn6Var, (byte) 3), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -ol.M(4.0f));
                        ShapeDrawable b02 = xtb.b0(ol.M(28.0f), fn6Var.getThemedColor(xtb.d6));
                        b02.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), xtb.p1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        fn6Var.r0(view);
                        return true;
                }
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final fn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                fn6 fn6Var = this.b;
                switch (b) {
                    case 0:
                        return fn6Var.s0(view);
                    case 1:
                        if (fn6Var.getParentActivity() == null || fn6Var.getParentActivity() == null) {
                            return false;
                        }
                        cy5 K = cy5.K(fn6Var, view);
                        K.b(2131232107, pf6.M0(2131748026, null), new an6(fn6Var, (byte) 4), false);
                        K.b(2131232091, pf6.M0(2131743077, null), new an6(fn6Var, (byte) 5), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -ol.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = xtb.b0(ol.M(28.0f), fn6Var.getThemedColor(xtb.d6));
                        b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), xtb.p1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 2:
                        if (fn6Var.getParentActivity() == null || fn6Var.getParentActivity() == null) {
                            return false;
                        }
                        cy5 K2 = cy5.K(fn6Var, view);
                        K2.b(2131231777, pf6.M0(2131749236, null), new an6(fn6Var, (byte) 2), false);
                        K2.b(2131232061, pf6.M0(2131749068, null), new an6(fn6Var, (byte) 3), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -ol.M(4.0f));
                        ShapeDrawable b02 = xtb.b0(ol.M(28.0f), fn6Var.getThemedColor(xtb.d6));
                        b02.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), xtb.p1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        fn6Var.r0(view);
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
            e35 e35Var2 = this.O[i3];
            e35Var2.setOnClickListener(new w0(this, i3, (byte) 10));
            this.J.addView(this.O[i3]);
            this.J.j(e35Var2, true, false);
        }
        k0(false);
        u0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(xtb.d6);
        y25 y25Var = this.W;
        y25Var.a(themedColor);
        zoc zocVar = new zoc(this.b);
        w25 w25Var = this.X;
        if (w25Var == null) {
            w25Var = y25Var;
        }
        w25 w25Var2 = this.Y;
        if (w25Var2 == null) {
            w25Var2 = y25Var;
        }
        im0 im0Var = new im0(w25Var, w25Var2, y25Var);
        a66 a66Var = this.b;
        im0Var.h = zocVar;
        im0Var.i = a66Var;
        im0Var.k = true;
        gm0 c = im0Var.c(this.J, i0e.g(this.resourceProvider), false);
        this.K = c;
        c.s(ol.M(28.0f));
        this.K.r(ol.M(7.666f));
        this.J.setBackground(this.K);
        im0 im0Var2 = new im0(y25Var, y25Var, y25Var);
        a66 a66Var2 = this.b;
        im0Var2.h = zocVar;
        im0Var2.i = a66Var2;
        this.L = new View(context);
        om0 om0Var = new om0(im0Var2.c(this.L, null, false));
        om0Var.b(ol.M(60.0f), true);
        this.L.setBackground(om0Var);
        this.b.addView(this.L, tye.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new v10((byte) 1));
        this.I.addView(this.J, tye.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, tye.e(-1, -2, 80));
        lgc lgcVar = new lgc(context);
        this.H = lgcVar;
        this.b.addView(lgcVar, tye.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        lgc lgcVar2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        kgc kgcVar = new kgc(parentActivity, lgcVar2);
        this.G = kgcVar;
        kgcVar.updateAppUpdateViews(this.currentAccount, false);
        m0(false);
        return this.b;
    }

    public final void d0() {
        b35 b35Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && (b35Var = this.X) != null && (view = this.fragmentView) != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            f0();
            v25 f = e25.f();
            if (!f.a) {
                b35Var = null;
            } else if (!f.b || i < 33) {
                b35Var = this.Y;
            }
            if (b35Var != null) {
                b35Var.n(measuredWidth, measuredHeight);
                b35Var.c.a();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        e35 e35Var;
        LaunchActivity launchActivity;
        boolean z = true;
        if (i != es7.J4 && i != 2) {
            if (i == es7.U4) {
                kgc kgcVar = this.G;
                if (kgcVar != null) {
                    kgcVar.updateFileProgress(null);
                    this.G.updateAppUpdateViews(this.currentAccount, true);
                    return;
                }
                return;
            } else if (i == es7.Y1) {
                String str = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate = mka.e1;
                if (tL_help_appUpdate != null && tL_help_appUpdate.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == es7.Z1) {
                String str2 = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate2 = mka.e1;
                if (tL_help_appUpdate2 != null && tL_help_appUpdate2.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == es7.X1) {
                kgc kgcVar2 = this.G;
                if (kgcVar2 != null) {
                    kgcVar2.updateFileProgress(objArr);
                    return;
                }
                return;
            } else if (i == es7.T4) {
                kgc kgcVar3 = this.G;
                if (kgcVar3 != null && (launchActivity = LaunchActivity.H1) != null) {
                    int i3 = this.currentAccount;
                    if (launchActivity.e0.size() != 1) {
                        z = false;
                    }
                    kgcVar3.updateAppUpdateViews(i3, z);
                    return;
                }
                return;
            } else if (i == es7.w4) {
                int currentPosition = this.c.getCurrentPosition();
                SparseArray sparseArray = this.a;
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    hoc hocVar = (hoc) sparseArray.valueAt(i4);
                    if (sparseArray.keyAt(i4) != currentPosition && hocVar != null) {
                        hocVar.a.clearViews();
                    }
                }
                return;
            } else if (i == es7.j0) {
                e35[] e35VarArr = this.O;
                if (e35VarArr != null && (e35Var = e35VarArr[5]) != null) {
                    int i5 = this.currentAccount;
                    TLRPC.User X1 = zg7.s1(i5).X1(Long.valueOf(ygc.h(i5).e()));
                    e35Var.c.g(X1, new oc0(0, X1));
                    return;
                }
                return;
            } else if (i == es7.S5) {
                g0();
                return;
            } else if (i != es7.R3 && i != es7.i5 && i != es7.R5) {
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
        int themedColor = getThemedColor(xtb.a7);
        int themedColor2 = getThemedColor(xtb.d6);
        ioc iocVar = this.c;
        if (iocVar != null) {
            f = iocVar.o(this.w ? 1 : 0);
        } else {
            f = 1.0f;
        }
        this.W.a(lo2.f(f, themedColor, themedColor2));
        cn6 cn6Var = this.L;
        if (cn6Var != null) {
            cn6Var.invalidate();
        }
        gm0 gm0Var = this.K;
        if (gm0Var != null) {
            gm0Var.updateColors();
        }
        d0();
        cn6 cn6Var2 = this.L;
        if (cn6Var2 != null) {
            cn6Var2.invalidate();
        }
        hn6 hn6Var = this.J;
        if (hn6Var != null) {
            hn6Var.invalidate();
        }
        e35[] e35VarArr = this.O;
        if (e35VarArr != null) {
            for (e35 e35Var : e35VarArr) {
                e35Var.g();
            }
        }
    }

    public final void f0() {
        int i;
        int height;
        if (Build.VERSION.SDK_INT >= 31 && this.X != null && this.b != null) {
            lgc lgcVar = this.H;
            if (lgcVar != null && lgcVar.a()) {
                i = ol.M(44.0f);
            } else {
                i = 0;
            }
            int height2 = (((this.b.getHeight() - this.P) - i) - ol.M(8.0f)) - ol.M(56.0f);
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = ((hoc) sparseArray.valueAt(i2)).a;
                View view = eVar.fragmentView;
                if (view != null && view.getWidth() > 0) {
                    if (height2 >= view.getHeight()) {
                        eVar.setParentGlass(null, null);
                    } else {
                        RectF rectF = this.a0;
                        rectF.set(0.0f, height2 - ol.M(1.0f), view.getWidth(), ol.M(1.0f) + height);
                        eVar.setParentGlass(rectF, this.b0);
                    }
                }
            }
        }
    }

    public final void g0() {
        e35 e35Var;
        if (this.J != null && (e35Var = this.O[2]) != null) {
            if (this.w) {
                e35Var.e(null, true, false);
                return;
            }
            boolean w = ix2.w();
            if (w) {
                zg7.f1().edit().putBoolean("askAboutContacts2", true).apply();
            }
            if (ygc.h(this.currentAccount).V && !w && zg7.f1().getBoolean("askAboutContacts2", true)) {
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
    public final lv3 getEdgeToEdgeSupportMode() {
        return lv3.c;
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
        ioc iocVar;
        boolean D3 = getMessagesController().D3();
        boolean w = getMessagesController().w();
        if (D3 != this.w) {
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
        if (objArr != null && this.fragmentView != null && (iocVar = this.c) != null && (iocVar.I || iocVar.q())) {
            this.y = true;
            return;
        }
        this.w = D3;
        this.x = w;
        boolean[] zArr = this.E;
        if (objArr != null) {
            SparseArray sparseArray = this.a;
            hoc hocVar = (hoc) sparseArray.get(0);
            hoc hocVar2 = (hoc) sparseArray.get(1);
            sparseArray.remove(0);
            sparseArray.remove(1);
            if (hocVar != null) {
                sparseArray.put(1, hocVar);
            }
            if (hocVar2 != null) {
                sparseArray.put(0, hocVar2);
            }
            int i2 = this.d;
            if (i2 == 0) {
                this.d = 1;
            } else if (i2 == 1) {
                this.d = 0;
            }
            ioc iocVar2 = this.c;
            if (iocVar2 != null && this.fragmentView != null && ((currentPosition = iocVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
                ioc iocVar3 = this.c;
                if (currentPosition == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                iocVar3.setPosition(i);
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
                u0(this.c.getCurrentPosition(), false);
            }
        }
        i0(false);
    }

    public final void i0(boolean z) {
        ioc iocVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view != null && (iocVar = this.c) != null) {
            if (!iocVar.I && !iocVar.q() && this.c.getViewPages()[1] == null) {
                int currentPosition = this.c.getCurrentPosition();
                for (int i = 0; i < zArr.length; i++) {
                    if (zArr[i]) {
                        if (currentPosition != i) {
                            b0(i);
                            zArr[i] = false;
                        } else if (z) {
                            ol.d3(new an6(this, (byte) 7));
                        } else {
                            this.c.D(this.w ? 1 : 0);
                            u0(this.w ? 1 : 0, true);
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
        ioc iocVar = this.c;
        if (iocVar != null && this.L != null) {
            float a = 1.0f - zze.a(Math.abs(3.0f - iocVar.getPositionAnimated()), 0.0f, 1.0f);
            float S1 = (1.0f - ((1.0f - ol.S1(0.0f, 1.0f, ol.R0(this.P))) * a)) * this.F.e;
            this.L.setAlpha(S1);
            this.L.setTranslationY(a * ol.M(48.0f));
            cn6 cn6Var = this.L;
            if (S1 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            cn6Var.setVisibility(i);
        }
    }

    public final void k0(boolean z) {
        hn6 hn6Var = this.J;
        if (hn6Var != null) {
            hn6Var.j(this.O[1], this.w, z);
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
            i = ol.M(44.0f);
        } else {
            i = 0;
        }
        int i3 = -i;
        float f = this.F.e;
        this.I.setTranslationY(ol.V1(f, ol.M(40.0f) + i3, i3));
        hn6 hn6Var = this.J;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        boolean z2 = true;
        if (i4 > 0) {
            z = true;
        } else {
            z = false;
        }
        hn6Var.setClickable(z);
        hn6 hn6Var2 = this.J;
        if (i4 <= 0) {
            z2 = false;
        }
        hn6Var2.setEnabled(z2);
        this.J.setAlpha(f);
        hn6 hn6Var3 = this.J;
        if (f <= 0.0f) {
            i2 = 8;
        }
        hn6Var3.setVisibility(i2);
    }

    public final void m0(boolean z) {
        if (this.J == null) {
            return;
        }
        int i = pj7.a0(this.currentAccount).L;
        if (i > 0) {
            this.O[0].e(pf6.E(i, ','), false, z);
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

    public final void o0(int i, cy5 cy5Var) {
        if (this.currentAccount != i) {
            cy5Var.v();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        boolean z2;
        boolean onBackPressed = super.onBackPressed(z);
        if (onBackPressed && this.c.getCurrentPosition() != (z2 = this.w)) {
            if (z) {
                this.c.D(z2 ? 1 : 0);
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
        hea heaVar = new hea(es7.f(this.currentAccount), this);
        heaVar.b(es7.Y1);
        heaVar.b(es7.X1);
        heaVar.b(es7.Z1);
        heaVar.b(es7.J4);
        heaVar.b(2);
        heaVar.b(es7.j0);
        heaVar.b(es7.S5);
        heaVar.b(es7.R3);
        heaVar.b(es7.i5);
        heaVar.b(es7.R5);
        heaVar.d(es7.T4);
        heaVar.d(es7.U4);
        heaVar.d(es7.w4);
        this.S = heaVar;
        h0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        t31.h(this.b);
        hea heaVar = this.S;
        if (heaVar != null) {
            heaVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        fk5 fk5Var = this.U;
        if (fk5Var != null) {
            fk5Var.f(true);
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
        if (this.V) {
            return;
        }
        if (this.U == null && hk5.r.c()) {
            ol.e3(new an6(this, (byte) 8), 1500L);
        }
        this.V = true;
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
            ve4.g(e, true);
        }
    }

    public final void p0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!ygc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!ygc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new sl6(num.intValue()));
        } else if (!ygc.n()) {
            showDialog(new j86(7, this.currentAccount, null, getParentActivity(), this));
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
        ygc userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        es7.f(this.currentAccount).k(es7.R5, new Object[0]);
    }

    public final void r0(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (ygc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new dd6((byte) 1));
        cy5 K = cy5.K(this, view);
        if (ygc.c() < 4) {
            K.b(2131232052, pf6.M0(2131754477, null), new an6(this, (byte) 1), false);
        }
        if (arrayList.size() > 0) {
            if (K.A() > 0) {
                K.k();
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                int intValue = ((Integer) obj).intValue();
                if (this.currentAccount == intValue) {
                    z = true;
                } else {
                    z = false;
                }
                LinearLayout linearLayout = new LinearLayout(getParentActivity());
                linearLayout.setOrientation(0);
                int i3 = xtb.i6;
                Drawable Y = xtb.Y(getThemedColor(i3), 0, 0);
                rub M = vub.M(i3);
                stb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                vub.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = ygc.h(intValue).f();
                oc0 oc0Var = new oc0((stb) null);
                oc0Var.q(f);
                dl3 dl3Var = new dl3(this, getParentActivity(), z);
                linearLayout.addView(dl3Var, tye.t(34, 34, 16, 12, 0, 0, 0));
                af0 af0Var = new af0(getParentActivity());
                if (z) {
                    af0Var.setScaleX(0.833f);
                    af0Var.setScaleY(0.833f);
                }
                af0Var.setRoundRadius(ol.M(16.0f));
                af0Var.getImageReceiver().d = intValue;
                af0Var.g(f, oc0Var);
                dl3Var.addView(af0Var, tye.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                vub.X(textView, xtb.j5, getResourceProvider());
                textView.setText(mhc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, tye.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new he(this, intValue, K, (byte) 9));
                K.r(linearLayout, tye.o(230, 48));
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -ol.M(4.0f));
        ShapeDrawable b0 = xtb.b0(ol.M(28.0f), getThemedColor(xtb.d6));
        b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), xtb.p1(0.15f, -16777216));
        K.Z(b0);
        K.c0();
        hk5.r.a();
    }

    public final boolean s0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn6.s0(android.view.View):boolean");
    }

    public final rl3 t0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        rl3 rl3Var = new rl3(bundle);
        this.N = rl3Var;
        rl3Var.K3 = new zo3(this, (byte) 15);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new hoc(rl3Var));
        return this.N;
    }

    public final void u0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            e35[] e35VarArr = this.O;
            if (i2 < e35VarArr.length) {
                e35 e35Var = e35VarArr[i2];
                if (n0(i2) == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                e35Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void v0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(n0(i) - f));
            e35 e35Var = this.O[i];
            e35Var.K = max;
            e35Var.J = z;
            e35Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override
    public final void G(float f, int i) {
    }
}
