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
public final class gn6 extends joc implements as7, ta4 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public kgc G;
    public lgc H;
    public FrameLayout I;
    public in6 J;
    public hm0 K;
    public dn6 L;
    public Integer M;
    public sl3 N;
    public f35[] O;
    public int P;
    public int Q;
    public int R;
    public hea S;
    public boolean T;
    public gk5 U;
    public boolean V;
    public final z25 W;
    public final c35 X;
    public final c35 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final dn0 F = new dn0(0, this, k63.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final bn6 b0 = new bn6(this, (byte) 0);

    public gn6() {
        if (Build.VERSION.SDK_INT >= 31) {
            c35 c35Var = new c35(null);
            m41 m41Var = new m41(this, false);
            if (c35Var.c == null) {
                c35Var.c = new qf9(c35Var.b, m41Var);
            }
            this.X = c35Var;
            c35 c35Var2 = new c35(null);
            m41 m41Var2 = new m41(this, true);
            if (c35Var2.c == null) {
                c35Var2.c = new qf9(c35Var2.b, m41Var2);
            }
            this.Y = c35Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new z25();
        this.w = getMessagesController().F3();
        this.x = getMessagesController().w();
        ty tyVar = new ty(this, (byte) 11);
        setBulletinDelegate(tyVar);
        u31.a(this.b, tyVar);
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
                return new ja1(bundle2);
            }
            return new gha(zt2.k("hasMainTabs", true));
        } else if (i == z) {
            sl3 sl3Var = new sl3(zt2.k("hasMainTabs", true));
            this.N = sl3Var;
            sl3Var.K3 = new ap3(this, (byte) 15);
            return sl3Var;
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
        hashSet.add(Integer.valueOf(wtb.h5));
        hashSet.add(Integer.valueOf(wtb.d6));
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
        in6 in6Var = new in6(context, this.resourceProvider);
        this.J = in6Var;
        in6Var.setClipChildren(false);
        this.J.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f));
        this.J.setMaxWidth(pl.M(344.0f));
        f35[] f35VarArr = new f35[6];
        this.O = f35VarArr;
        f35VarArr[0] = f35.c(context, this.resourceProvider, e35.r, 2131748450);
        this.O[1] = f35.c(context, this.resourceProvider, e35.h, 2131747969);
        this.O[2] = f35.c(context, this.resourceProvider, e35.f, 2131748449);
        this.O[3] = f35.c(context, this.resourceProvider, e35.s, 2131745207);
        this.O[4] = f35.c(context, this.resourceProvider, e35.n, 2131748451);
        f35[] f35VarArr2 = this.O;
        stb stbVar = this.resourceProvider;
        int i = this.currentAccount;
        f35 f35Var = new f35(context);
        f35Var.a.setText(qf6.M0(2131748448, null));
        f35Var.b.setVisibility(8);
        TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(ygc.h(i).e()));
        pc0 pc0Var = new pc0(0, X1);
        bf0 bf0Var = new bf0(context);
        bf0Var.g(X1, pc0Var);
        bf0Var.setRoundRadius(pl.M(11.0f));
        f35Var.c = bf0Var;
        f35Var.addView(bf0Var, sye.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        f35Var.x = wtb.v0(wtb.Tl, stbVar);
        f35Var.s = wtb.v0(wtb.Rl, stbVar);
        f35Var.w = wtb.v0(wtb.Sl, stbVar);
        f35Var.a();
        f35VarArr2[5] = f35Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final gn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                gn6 gn6Var = this.b;
                switch (b) {
                    case 0:
                        return gn6Var.s0(view);
                    case 1:
                        if (gn6Var.getParentActivity() == null || gn6Var.getParentActivity() == null) {
                            return false;
                        }
                        dy5 K = dy5.K(gn6Var, view);
                        K.b(2131232107, qf6.M0(2131748026, null), new bn6(gn6Var, (byte) 4), false);
                        K.b(2131232091, qf6.M0(2131743074, null), new bn6(gn6Var, (byte) 5), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -pl.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = wtb.b0(pl.M(28.0f), gn6Var.getThemedColor(wtb.d6));
                        b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 2:
                        if (gn6Var.getParentActivity() == null || gn6Var.getParentActivity() == null) {
                            return false;
                        }
                        dy5 K2 = dy5.K(gn6Var, view);
                        K2.b(2131231777, qf6.M0(2131749236, null), new bn6(gn6Var, (byte) 2), false);
                        K2.b(2131232061, qf6.M0(2131749068, null), new bn6(gn6Var, (byte) 3), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -pl.M(4.0f));
                        ShapeDrawable b02 = wtb.b0(pl.M(28.0f), gn6Var.getThemedColor(wtb.d6));
                        b02.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        gn6Var.r0(view);
                        return true;
                }
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final gn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                gn6 gn6Var = this.b;
                switch (b) {
                    case 0:
                        return gn6Var.s0(view);
                    case 1:
                        if (gn6Var.getParentActivity() == null || gn6Var.getParentActivity() == null) {
                            return false;
                        }
                        dy5 K = dy5.K(gn6Var, view);
                        K.b(2131232107, qf6.M0(2131748026, null), new bn6(gn6Var, (byte) 4), false);
                        K.b(2131232091, qf6.M0(2131743074, null), new bn6(gn6Var, (byte) 5), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -pl.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = wtb.b0(pl.M(28.0f), gn6Var.getThemedColor(wtb.d6));
                        b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 2:
                        if (gn6Var.getParentActivity() == null || gn6Var.getParentActivity() == null) {
                            return false;
                        }
                        dy5 K2 = dy5.K(gn6Var, view);
                        K2.b(2131231777, qf6.M0(2131749236, null), new bn6(gn6Var, (byte) 2), false);
                        K2.b(2131232061, qf6.M0(2131749068, null), new bn6(gn6Var, (byte) 3), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -pl.M(4.0f));
                        ShapeDrawable b02 = wtb.b0(pl.M(28.0f), gn6Var.getThemedColor(wtb.d6));
                        b02.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        gn6Var.r0(view);
                        return true;
                }
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final gn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                gn6 gn6Var = this.b;
                switch (b) {
                    case 0:
                        return gn6Var.s0(view);
                    case 1:
                        if (gn6Var.getParentActivity() == null || gn6Var.getParentActivity() == null) {
                            return false;
                        }
                        dy5 K = dy5.K(gn6Var, view);
                        K.b(2131232107, qf6.M0(2131748026, null), new bn6(gn6Var, (byte) 4), false);
                        K.b(2131232091, qf6.M0(2131743074, null), new bn6(gn6Var, (byte) 5), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -pl.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = wtb.b0(pl.M(28.0f), gn6Var.getThemedColor(wtb.d6));
                        b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 2:
                        if (gn6Var.getParentActivity() == null || gn6Var.getParentActivity() == null) {
                            return false;
                        }
                        dy5 K2 = dy5.K(gn6Var, view);
                        K2.b(2131231777, qf6.M0(2131749236, null), new bn6(gn6Var, (byte) 2), false);
                        K2.b(2131232061, qf6.M0(2131749068, null), new bn6(gn6Var, (byte) 3), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -pl.M(4.0f));
                        ShapeDrawable b02 = wtb.b0(pl.M(28.0f), gn6Var.getThemedColor(wtb.d6));
                        b02.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        gn6Var.r0(view);
                        return true;
                }
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final gn6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                gn6 gn6Var = this.b;
                switch (b) {
                    case 0:
                        return gn6Var.s0(view);
                    case 1:
                        if (gn6Var.getParentActivity() == null || gn6Var.getParentActivity() == null) {
                            return false;
                        }
                        dy5 K = dy5.K(gn6Var, view);
                        K.b(2131232107, qf6.M0(2131748026, null), new bn6(gn6Var, (byte) 4), false);
                        K.b(2131232091, qf6.M0(2131743074, null), new bn6(gn6Var, (byte) 5), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -pl.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = wtb.b0(pl.M(28.0f), gn6Var.getThemedColor(wtb.d6));
                        b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 2:
                        if (gn6Var.getParentActivity() == null || gn6Var.getParentActivity() == null) {
                            return false;
                        }
                        dy5 K2 = dy5.K(gn6Var, view);
                        K2.b(2131231777, qf6.M0(2131749236, null), new bn6(gn6Var, (byte) 2), false);
                        K2.b(2131232061, qf6.M0(2131749068, null), new bn6(gn6Var, (byte) 3), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -pl.M(4.0f));
                        ShapeDrawable b02 = wtb.b0(pl.M(28.0f), gn6Var.getThemedColor(wtb.d6));
                        b02.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        gn6Var.r0(view);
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
            f35 f35Var2 = this.O[i3];
            f35Var2.setOnClickListener(new w0(this, i3, (byte) 10));
            this.J.addView(this.O[i3]);
            this.J.j(f35Var2, true, false);
        }
        k0(false);
        u0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(wtb.d6);
        z25 z25Var = this.W;
        z25Var.a(themedColor);
        zoc zocVar = new zoc(this.b);
        x25 x25Var = this.X;
        if (x25Var == null) {
            x25Var = z25Var;
        }
        x25 x25Var2 = this.Y;
        if (x25Var2 == null) {
            x25Var2 = z25Var;
        }
        jm0 jm0Var = new jm0(x25Var, x25Var2, z25Var);
        b66 b66Var = this.b;
        jm0Var.h = zocVar;
        jm0Var.i = b66Var;
        jm0Var.k = true;
        hm0 c = jm0Var.c(this.J, h0e.g(this.resourceProvider), false);
        this.K = c;
        c.s(pl.M(28.0f));
        this.K.r(pl.M(7.666f));
        this.J.setBackground(this.K);
        jm0 jm0Var2 = new jm0(z25Var, z25Var, z25Var);
        b66 b66Var2 = this.b;
        jm0Var2.h = zocVar;
        jm0Var2.i = b66Var2;
        this.L = new View(context);
        pm0 pm0Var = new pm0(jm0Var2.c(this.L, null, false));
        pm0Var.b(pl.M(60.0f), true);
        this.L.setBackground(pm0Var);
        this.b.addView(this.L, sye.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new w10((byte) 1));
        this.I.addView(this.J, sye.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, sye.e(-1, -2, 80));
        lgc lgcVar = new lgc(context);
        this.H = lgcVar;
        this.b.addView(lgcVar, sye.e(-1, -2, 80));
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
        c35 c35Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && (c35Var = this.X) != null && (view = this.fragmentView) != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            f0();
            w25 f = f25.f();
            if (!f.a) {
                c35Var = null;
            } else if (!f.b || i < 33) {
                c35Var = this.Y;
            }
            if (c35Var != null) {
                c35Var.n(measuredWidth, measuredHeight);
                c35Var.c.a();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        f35 f35Var;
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
                f35[] f35VarArr = this.O;
                if (f35VarArr != null && (f35Var = f35VarArr[5]) != null) {
                    int i5 = this.currentAccount;
                    TLRPC.User X1 = ah7.s1(i5).X1(Long.valueOf(ygc.h(i5).e()));
                    f35Var.c.g(X1, new pc0(0, X1));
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
        int themedColor = getThemedColor(wtb.a7);
        int themedColor2 = getThemedColor(wtb.d6);
        ioc iocVar = this.c;
        if (iocVar != null) {
            f = iocVar.o(this.w ? 1 : 0);
        } else {
            f = 1.0f;
        }
        this.W.a(mo2.f(f, themedColor, themedColor2));
        dn6 dn6Var = this.L;
        if (dn6Var != null) {
            dn6Var.invalidate();
        }
        hm0 hm0Var = this.K;
        if (hm0Var != null) {
            hm0Var.updateColors();
        }
        d0();
        dn6 dn6Var2 = this.L;
        if (dn6Var2 != null) {
            dn6Var2.invalidate();
        }
        in6 in6Var = this.J;
        if (in6Var != null) {
            in6Var.invalidate();
        }
        f35[] f35VarArr = this.O;
        if (f35VarArr != null) {
            for (f35 f35Var : f35VarArr) {
                f35Var.g();
            }
        }
    }

    public final void f0() {
        int i;
        int height;
        if (Build.VERSION.SDK_INT >= 31 && this.X != null && this.b != null) {
            lgc lgcVar = this.H;
            if (lgcVar != null && lgcVar.a()) {
                i = pl.M(44.0f);
            } else {
                i = 0;
            }
            int height2 = (((this.b.getHeight() - this.P) - i) - pl.M(8.0f)) - pl.M(56.0f);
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
                        rectF.set(0.0f, height2 - pl.M(1.0f), view.getWidth(), pl.M(1.0f) + height);
                        eVar.setParentGlass(rectF, this.b0);
                    }
                }
            }
        }
    }

    public final void g0() {
        f35 f35Var;
        if (this.J != null && (f35Var = this.O[2]) != null) {
            if (this.w) {
                f35Var.e(null, true, false);
                return;
            }
            boolean w = jx2.w();
            if (w) {
                ah7.f1().edit().putBoolean("askAboutContacts2", true).apply();
            }
            if (ygc.h(this.currentAccount).V && !w && ah7.f1().getBoolean("askAboutContacts2", true)) {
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
    public final mv3 getEdgeToEdgeSupportMode() {
        return mv3.c;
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
        if (objArr != null && this.fragmentView != null && (iocVar = this.c) != null && (iocVar.I || iocVar.q())) {
            this.y = true;
            return;
        }
        this.w = F3;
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
                            pl.e3(new bn6(this, (byte) 7));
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
            float a = 1.0f - yze.a(Math.abs(3.0f - iocVar.getPositionAnimated()), 0.0f, 1.0f);
            float T1 = (1.0f - ((1.0f - pl.T1(0.0f, 1.0f, pl.R0(this.P))) * a)) * this.F.e;
            this.L.setAlpha(T1);
            this.L.setTranslationY(a * pl.M(48.0f));
            dn6 dn6Var = this.L;
            if (T1 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            dn6Var.setVisibility(i);
        }
    }

    public final void k0(boolean z) {
        in6 in6Var = this.J;
        if (in6Var != null) {
            in6Var.j(this.O[1], this.w, z);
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
            i = pl.M(44.0f);
        } else {
            i = 0;
        }
        int i3 = -i;
        float f = this.F.e;
        this.I.setTranslationY(pl.W1(f, pl.M(40.0f) + i3, i3));
        in6 in6Var = this.J;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        boolean z2 = true;
        if (i4 > 0) {
            z = true;
        } else {
            z = false;
        }
        in6Var.setClickable(z);
        in6 in6Var2 = this.J;
        if (i4 <= 0) {
            z2 = false;
        }
        in6Var2.setEnabled(z2);
        this.J.setAlpha(f);
        in6 in6Var3 = this.J;
        if (f <= 0.0f) {
            i2 = 8;
        }
        in6Var3.setVisibility(i2);
    }

    public final void m0(boolean z) {
        if (this.J == null) {
            return;
        }
        int i = pj7.a0(this.currentAccount).L;
        if (i > 0) {
            this.O[0].e(qf6.E(i, ','), false, z);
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

    public final void o0(int i, dy5 dy5Var) {
        if (this.currentAccount != i) {
            dy5Var.v();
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
        u31.h(this.b);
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
        gk5 gk5Var = this.U;
        if (gk5Var != null) {
            gk5Var.f(true);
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
        if (this.U == null && ik5.r.c()) {
            pl.f3(new bn6(this, (byte) 8), 1500L);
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
            presentFragment(new tl6(num.intValue()));
        } else if (!ygc.n()) {
            showDialog(new k86(7, this.currentAccount, null, getParentActivity(), this));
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
        Collections.sort(arrayList, new ed6((byte) 1));
        dy5 K = dy5.K(this, view);
        if (ygc.c() < 4) {
            K.b(2131232052, qf6.M0(2131754477, null), new bn6(this, (byte) 1), false);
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
                int i3 = wtb.i6;
                Drawable Y = wtb.Y(getThemedColor(i3), 0, 0);
                qub M = uub.M(i3);
                stb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                uub.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = ygc.h(intValue).f();
                pc0 pc0Var = new pc0((stb) null);
                pc0Var.q(f);
                el3 el3Var = new el3(this, getParentActivity(), z);
                linearLayout.addView(el3Var, sye.t(34, 34, 16, 12, 0, 0, 0));
                bf0 bf0Var = new bf0(getParentActivity());
                if (z) {
                    bf0Var.setScaleX(0.833f);
                    bf0Var.setScaleY(0.833f);
                }
                bf0Var.setRoundRadius(pl.M(16.0f));
                bf0Var.getImageReceiver().d = intValue;
                bf0Var.g(f, pc0Var);
                el3Var.addView(bf0Var, sye.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                uub.X(textView, wtb.j5, getResourceProvider());
                textView.setText(mhc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, sye.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new ie(this, intValue, K, (byte) 9));
                K.r(linearLayout, sye.o(230, 48));
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -pl.M(4.0f));
        ShapeDrawable b0 = wtb.b0(pl.M(28.0f), getThemedColor(wtb.d6));
        b0.getPaint().setShadowLayer(pl.M(6.0f), 0.0f, pl.M(1.0f), wtb.p1(0.15f, -16777216));
        K.Z(b0);
        K.c0();
        ik5.r.a();
    }

    public final boolean s0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gn6.s0(android.view.View):boolean");
    }

    public final sl3 t0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        sl3 sl3Var = new sl3(bundle);
        this.N = sl3Var;
        sl3Var.K3 = new ap3(this, (byte) 15);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new hoc(sl3Var));
        return this.N;
    }

    public final void u0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            f35[] f35VarArr = this.O;
            if (i2 < f35VarArr.length) {
                f35 f35Var = f35VarArr[i2];
                if (n0(i2) == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                f35Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void v0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(n0(i) - f));
            f35 f35Var = this.O[i];
            f35Var.K = max;
            f35Var.J = z;
            f35Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override
    public final void G(float f, int i) {
    }
}
