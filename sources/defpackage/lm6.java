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
public final class lm6 extends hnc implements gr7, y94 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public kfc G;
    public lfc H;
    public FrameLayout I;
    public nm6 J;
    public ul0 K;
    public im6 L;
    public Integer M;
    public yk3 N;
    public j25[] O;
    public int P;
    public int Q;
    public int R;
    public oda S;
    public boolean T;
    public kj5 U;
    public boolean V;
    public final d25 W;
    public final g25 X;
    public final g25 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final qm0 F = new qm0(0, this, q53.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final gm6 b0 = new gm6(this, (byte) 0);

    public lm6() {
        if (Build.VERSION.SDK_INT >= 31) {
            g25 g25Var = new g25(null);
            z31 z31Var = new z31(this, false);
            if (g25Var.c == null) {
                g25Var.c = new we9(g25Var.b, z31Var);
            }
            this.X = g25Var;
            g25 g25Var2 = new g25(null);
            z31 z31Var2 = new z31(this, true);
            if (g25Var2.c == null) {
                g25Var2.c = new we9(g25Var2.b, z31Var2);
            }
            this.Y = g25Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new d25();
        this.w = getMessagesController().E3();
        this.x = getMessagesController().w();
        fy fyVar = new fy(this, (byte) 11);
        setBulletinDelegate(fyVar);
        h31.a(this.b, fyVar);
    }

    @Override
    public final e Z(int i) {
        boolean z = this.w;
        if (i == (!z)) {
            if (z) {
                return new dq7();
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
                return new w91(bundle2);
            }
            return new nga(et2.l("hasMainTabs", true));
        } else if (i == z) {
            yk3 yk3Var = new yk3(et2.l("hasMainTabs", true));
            this.N = yk3Var;
            yk3Var.K3 = new eo3(this, (byte) 17);
            return yk3Var;
        } else if (i != 3) {
            return null;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("user_id", yfc.h(this.currentAccount).e());
            bundle3.putBoolean("my_profile", true);
            bundle3.putBoolean("hasMainTabs", true);
            return new ProfileActivity(bundle3, null);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(zsb.h5));
        hashSet.add(Integer.valueOf(zsb.d6));
    }

    public final void c0() {
        g25 g25Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && (g25Var = this.X) != null && (view = this.fragmentView) != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            e0();
            a25 f = j15.f();
            if (!f.a) {
                g25Var = null;
            } else if (!f.b || i < 33) {
                g25Var = this.Y;
            }
            if (g25Var != null) {
                g25Var.n(measuredWidth, measuredHeight);
                g25Var.c.a();
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        e b0 = b0();
        if (b0 != null && b0.canBeginSlide()) {
            return true;
        }
        return false;
    }

    @Override
    public final View createView(Context context) {
        super.createView(context);
        nm6 nm6Var = new nm6(context, this.resourceProvider);
        this.J = nm6Var;
        nm6Var.setClipChildren(false);
        this.J.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
        this.J.setMaxWidth(gl.M(344.0f));
        j25[] j25VarArr = new j25[6];
        this.O = j25VarArr;
        j25VarArr[0] = j25.c(context, this.resourceProvider, i25.r, 2131748453);
        this.O[1] = j25.c(context, this.resourceProvider, i25.h, 2131747974);
        this.O[2] = j25.c(context, this.resourceProvider, i25.f, 2131748452);
        this.O[3] = j25.c(context, this.resourceProvider, i25.s, 2131745215);
        this.O[4] = j25.c(context, this.resourceProvider, i25.n, 2131748454);
        j25[] j25VarArr2 = this.O;
        vsb vsbVar = this.resourceProvider;
        int i = this.currentAccount;
        j25 j25Var = new j25(context);
        j25Var.a.setText(ue6.M0(2131748451, null));
        j25Var.b.setVisibility(8);
        TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(yfc.h(i).e()));
        bc0 bc0Var = new bc0(0, X1);
        ne0 ne0Var = new ne0(context);
        ne0Var.g(X1, bc0Var);
        ne0Var.setRoundRadius(gl.M(11.0f));
        j25Var.c = ne0Var;
        j25Var.addView(ne0Var, rxe.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        j25Var.x = zsb.v0(zsb.Tl, vsbVar);
        j25Var.s = zsb.v0(zsb.Rl, vsbVar);
        j25Var.w = zsb.v0(zsb.Sl, vsbVar);
        j25Var.a();
        j25VarArr2[5] = j25Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final lm6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                lm6 lm6Var = this.b;
                switch (b) {
                    case 0:
                        return lm6Var.r0(view);
                    case 1:
                        if (lm6Var.getParentActivity() == null || lm6Var.getParentActivity() == null) {
                            return false;
                        }
                        hx5 K = hx5.K(lm6Var, view);
                        K.b(2131232107, ue6.M0(2131748029, null), new gm6(lm6Var, (byte) 4), false);
                        K.b(2131232091, ue6.M0(2131743083, null), new gm6(lm6Var, (byte) 5), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -gl.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = zsb.b0(gl.M(28.0f), lm6Var.getThemedColor(zsb.d6));
                        b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), zsb.p1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 2:
                        if (lm6Var.getParentActivity() == null || lm6Var.getParentActivity() == null) {
                            return false;
                        }
                        hx5 K2 = hx5.K(lm6Var, view);
                        K2.b(2131231777, ue6.M0(2131749236, null), new gm6(lm6Var, (byte) 2), false);
                        K2.b(2131232061, ue6.M0(2131749068, null), new gm6(lm6Var, (byte) 3), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -gl.M(4.0f));
                        ShapeDrawable b02 = zsb.b0(gl.M(28.0f), lm6Var.getThemedColor(zsb.d6));
                        b02.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), zsb.p1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        lm6Var.q0(view);
                        return true;
                }
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final lm6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                lm6 lm6Var = this.b;
                switch (b) {
                    case 0:
                        return lm6Var.r0(view);
                    case 1:
                        if (lm6Var.getParentActivity() == null || lm6Var.getParentActivity() == null) {
                            return false;
                        }
                        hx5 K = hx5.K(lm6Var, view);
                        K.b(2131232107, ue6.M0(2131748029, null), new gm6(lm6Var, (byte) 4), false);
                        K.b(2131232091, ue6.M0(2131743083, null), new gm6(lm6Var, (byte) 5), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -gl.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = zsb.b0(gl.M(28.0f), lm6Var.getThemedColor(zsb.d6));
                        b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), zsb.p1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 2:
                        if (lm6Var.getParentActivity() == null || lm6Var.getParentActivity() == null) {
                            return false;
                        }
                        hx5 K2 = hx5.K(lm6Var, view);
                        K2.b(2131231777, ue6.M0(2131749236, null), new gm6(lm6Var, (byte) 2), false);
                        K2.b(2131232061, ue6.M0(2131749068, null), new gm6(lm6Var, (byte) 3), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -gl.M(4.0f));
                        ShapeDrawable b02 = zsb.b0(gl.M(28.0f), lm6Var.getThemedColor(zsb.d6));
                        b02.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), zsb.p1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        lm6Var.q0(view);
                        return true;
                }
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final lm6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                lm6 lm6Var = this.b;
                switch (b) {
                    case 0:
                        return lm6Var.r0(view);
                    case 1:
                        if (lm6Var.getParentActivity() == null || lm6Var.getParentActivity() == null) {
                            return false;
                        }
                        hx5 K = hx5.K(lm6Var, view);
                        K.b(2131232107, ue6.M0(2131748029, null), new gm6(lm6Var, (byte) 4), false);
                        K.b(2131232091, ue6.M0(2131743083, null), new gm6(lm6Var, (byte) 5), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -gl.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = zsb.b0(gl.M(28.0f), lm6Var.getThemedColor(zsb.d6));
                        b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), zsb.p1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 2:
                        if (lm6Var.getParentActivity() == null || lm6Var.getParentActivity() == null) {
                            return false;
                        }
                        hx5 K2 = hx5.K(lm6Var, view);
                        K2.b(2131231777, ue6.M0(2131749236, null), new gm6(lm6Var, (byte) 2), false);
                        K2.b(2131232061, ue6.M0(2131749068, null), new gm6(lm6Var, (byte) 3), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -gl.M(4.0f));
                        ShapeDrawable b02 = zsb.b0(gl.M(28.0f), lm6Var.getThemedColor(zsb.d6));
                        b02.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), zsb.p1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        lm6Var.q0(view);
                        return true;
                }
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final lm6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                lm6 lm6Var = this.b;
                switch (b) {
                    case 0:
                        return lm6Var.r0(view);
                    case 1:
                        if (lm6Var.getParentActivity() == null || lm6Var.getParentActivity() == null) {
                            return false;
                        }
                        hx5 K = hx5.K(lm6Var, view);
                        K.b(2131232107, ue6.M0(2131748029, null), new gm6(lm6Var, (byte) 4), false);
                        K.b(2131232091, ue6.M0(2131743083, null), new gm6(lm6Var, (byte) 5), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -gl.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = zsb.b0(gl.M(28.0f), lm6Var.getThemedColor(zsb.d6));
                        b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), zsb.p1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 2:
                        if (lm6Var.getParentActivity() == null || lm6Var.getParentActivity() == null) {
                            return false;
                        }
                        hx5 K2 = hx5.K(lm6Var, view);
                        K2.b(2131231777, ue6.M0(2131749236, null), new gm6(lm6Var, (byte) 2), false);
                        K2.b(2131232061, ue6.M0(2131749068, null), new gm6(lm6Var, (byte) 3), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -gl.M(4.0f));
                        ShapeDrawable b02 = zsb.b0(gl.M(28.0f), lm6Var.getThemedColor(zsb.d6));
                        b02.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), zsb.p1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        lm6Var.q0(view);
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
            j25 j25Var2 = this.O[i3];
            j25Var2.setOnClickListener(new w0(this, i3, (byte) 10));
            this.J.addView(this.O[i3]);
            this.J.j(j25Var2, true, false);
        }
        j0(false);
        t0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(zsb.d6);
        d25 d25Var = this.W;
        d25Var.a(themedColor);
        xnc xncVar = new xnc(this.b);
        b25 b25Var = this.X;
        if (b25Var == null) {
            b25Var = d25Var;
        }
        b25 b25Var2 = this.Y;
        if (b25Var2 == null) {
            b25Var2 = d25Var;
        }
        wl0 wl0Var = new wl0(b25Var, b25Var2, d25Var);
        f56 f56Var = this.b;
        wl0Var.h = xncVar;
        wl0Var.i = f56Var;
        wl0Var.k = true;
        ul0 c = wl0Var.c(this.J, ezd.g(this.resourceProvider), false);
        this.K = c;
        c.s(gl.M(28.0f));
        this.K.r(gl.M(7.666f));
        this.J.setBackground(this.K);
        wl0 wl0Var2 = new wl0(d25Var, d25Var, d25Var);
        f56 f56Var2 = this.b;
        wl0Var2.h = xncVar;
        wl0Var2.i = f56Var2;
        this.L = new View(context);
        cm0 cm0Var = new cm0(wl0Var2.c(this.L, null, false));
        cm0Var.b(gl.M(60.0f), true);
        this.L.setBackground(cm0Var);
        this.b.addView(this.L, rxe.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new i10((byte) 1));
        this.I.addView(this.J, rxe.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, rxe.e(-1, -2, 80));
        lfc lfcVar = new lfc(context);
        this.H = lfcVar;
        this.b.addView(lfcVar, rxe.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        lfc lfcVar2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        kfc kfcVar = new kfc(parentActivity, lfcVar2);
        this.G = kfcVar;
        kfcVar.updateAppUpdateViews(this.currentAccount, false);
        l0(false);
        return this.b;
    }

    public final void d0() {
        float f;
        int themedColor = getThemedColor(zsb.a7);
        int themedColor2 = getThemedColor(zsb.d6);
        gnc gncVar = this.c;
        if (gncVar != null) {
            f = gncVar.o(this.w ? 1 : 0);
        } else {
            f = 1.0f;
        }
        this.W.a(yn2.f(f, themedColor, themedColor2));
        im6 im6Var = this.L;
        if (im6Var != null) {
            im6Var.invalidate();
        }
        ul0 ul0Var = this.K;
        if (ul0Var != null) {
            ul0Var.updateColors();
        }
        c0();
        im6 im6Var2 = this.L;
        if (im6Var2 != null) {
            im6Var2.invalidate();
        }
        nm6 nm6Var = this.J;
        if (nm6Var != null) {
            nm6Var.invalidate();
        }
        j25[] j25VarArr = this.O;
        if (j25VarArr != null) {
            for (j25 j25Var : j25VarArr) {
                j25Var.g();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        j25 j25Var;
        LaunchActivity launchActivity;
        boolean z = true;
        if (i != kr7.J4 && i != 2) {
            if (i == kr7.U4) {
                kfc kfcVar = this.G;
                if (kfcVar != null) {
                    kfcVar.updateFileProgress(null);
                    this.G.updateAppUpdateViews(this.currentAccount, true);
                    return;
                }
                return;
            } else if (i == kr7.Y1) {
                String str = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate = sja.f1;
                if (tL_help_appUpdate != null && tL_help_appUpdate.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == kr7.Z1) {
                String str2 = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate2 = sja.f1;
                if (tL_help_appUpdate2 != null && tL_help_appUpdate2.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == kr7.X1) {
                kfc kfcVar2 = this.G;
                if (kfcVar2 != null) {
                    kfcVar2.updateFileProgress(objArr);
                    return;
                }
                return;
            } else if (i == kr7.T4) {
                kfc kfcVar3 = this.G;
                if (kfcVar3 != null && (launchActivity = LaunchActivity.H1) != null) {
                    int i3 = this.currentAccount;
                    if (launchActivity.e0.size() != 1) {
                        z = false;
                    }
                    kfcVar3.updateAppUpdateViews(i3, z);
                    return;
                }
                return;
            } else if (i == kr7.w4) {
                int currentPosition = this.c.getCurrentPosition();
                SparseArray sparseArray = this.a;
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    fnc fncVar = (fnc) sparseArray.valueAt(i4);
                    if (sparseArray.keyAt(i4) != currentPosition && fncVar != null) {
                        fncVar.a.clearViews();
                    }
                }
                return;
            } else if (i == kr7.j0) {
                j25[] j25VarArr = this.O;
                if (j25VarArr != null && (j25Var = j25VarArr[5]) != null) {
                    int i5 = this.currentAccount;
                    TLRPC.User X1 = fg7.s1(i5).X1(Long.valueOf(yfc.h(i5).e()));
                    j25Var.c.g(X1, new bc0(0, X1));
                    return;
                }
                return;
            } else if (i == kr7.S5) {
                f0();
                return;
            } else if (i != kr7.R3 && i != kr7.i5 && i != kr7.R5) {
                return;
            } else {
                g0();
                return;
            }
        }
        View view = this.fragmentView;
        l0((view == null || !view.isAttachedToWindow()) ? false : false);
    }

    public final void e0() {
        int i;
        int height;
        if (Build.VERSION.SDK_INT >= 31 && this.X != null && this.b != null) {
            lfc lfcVar = this.H;
            if (lfcVar != null && lfcVar.a()) {
                i = gl.M(44.0f);
            } else {
                i = 0;
            }
            int height2 = (((this.b.getHeight() - this.P) - i) - gl.M(8.0f)) - gl.M(56.0f);
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = ((fnc) sparseArray.valueAt(i2)).a;
                View view = eVar.fragmentView;
                if (view != null && view.getWidth() > 0) {
                    if (height2 >= view.getHeight()) {
                        eVar.setParentGlass(null, null);
                    } else {
                        RectF rectF = this.a0;
                        rectF.set(0.0f, height2 - gl.M(1.0f), view.getWidth(), gl.M(1.0f) + height);
                        eVar.setParentGlass(rectF, this.b0);
                    }
                }
            }
        }
    }

    public final void f0() {
        j25 j25Var;
        if (this.J != null && (j25Var = this.O[2]) != null) {
            if (this.w) {
                j25Var.e(null, true, false);
                return;
            }
            boolean w = pw2.w();
            if (w) {
                fg7.f1().edit().putBoolean("askAboutContacts2", true).apply();
            }
            if (yfc.h(this.currentAccount).V && !w && fg7.f1().getBoolean("askAboutContacts2", true)) {
                this.O[2].e("!", true, true);
            } else {
                this.O[2].e(null, true, true);
            }
        }
    }

    public final void g0() {
        Object[] objArr;
        Object[] objArr2;
        int currentPosition;
        int i;
        gnc gncVar;
        boolean E3 = getMessagesController().E3();
        boolean w = getMessagesController().w();
        if (E3 != this.w) {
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
        if (objArr != null && this.fragmentView != null && (gncVar = this.c) != null && (gncVar.I || gncVar.q())) {
            this.y = true;
            return;
        }
        this.w = E3;
        this.x = w;
        boolean[] zArr = this.E;
        if (objArr != null) {
            SparseArray sparseArray = this.a;
            fnc fncVar = (fnc) sparseArray.get(0);
            fnc fncVar2 = (fnc) sparseArray.get(1);
            sparseArray.remove(0);
            sparseArray.remove(1);
            if (fncVar != null) {
                sparseArray.put(1, fncVar);
            }
            if (fncVar2 != null) {
                sparseArray.put(0, fncVar2);
            }
            int i2 = this.d;
            if (i2 == 0) {
                this.d = 1;
            } else if (i2 == 1) {
                this.d = 0;
            }
            gnc gncVar2 = this.c;
            if (gncVar2 != null && this.fragmentView != null && ((currentPosition = gncVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
                gnc gncVar3 = this.c;
                if (currentPosition == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                gncVar3.setPosition(i);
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
            j0(view.isAttachedToWindow());
            f0();
            if (objArr != null) {
                t0(this.c.getCurrentPosition(), false);
            }
        }
        h0(false);
    }

    @Override
    public final Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        e b0 = b0();
        if (b0 != null) {
            return b0.getCustomSlideTransition(z, z2, f);
        }
        return null;
    }

    @Override
    public final ru3 getEdgeToEdgeSupportMode() {
        return ru3.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return super.getThemeDescriptions();
    }

    public final void h0(boolean z) {
        gnc gncVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view != null && (gncVar = this.c) != null) {
            if (!gncVar.I && !gncVar.q() && this.c.getViewPages()[1] == null) {
                int currentPosition = this.c.getCurrentPosition();
                for (int i = 0; i < zArr.length; i++) {
                    if (zArr[i]) {
                        if (currentPosition != i) {
                            a0(i);
                            zArr[i] = false;
                        } else if (z) {
                            gl.d3(new gm6(this, (byte) 7));
                        } else {
                            this.c.E(this.w ? 1 : 0);
                            t0(this.w ? 1 : 0, true);
                        }
                    }
                }
                return;
            }
            return;
        }
        for (int i2 = 0; i2 < zArr.length; i2++) {
            if (zArr[i2]) {
                a0(i2);
                zArr[i2] = false;
            }
        }
    }

    public final void i0() {
        int i;
        gnc gncVar = this.c;
        if (gncVar != null && this.L != null) {
            float a = 1.0f - xye.a(Math.abs(3.0f - gncVar.getPositionAnimated()), 0.0f, 1.0f);
            float S1 = (1.0f - ((1.0f - gl.S1(0.0f, 1.0f, gl.R0(this.P))) * a)) * this.F.e;
            this.L.setAlpha(S1);
            this.L.setTranslationY(a * gl.M(48.0f));
            im6 im6Var = this.L;
            if (S1 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            im6Var.setVisibility(i);
        }
    }

    public final void j0(boolean z) {
        nm6 nm6Var = this.J;
        if (nm6Var != null) {
            nm6Var.j(this.O[1], this.w, z);
            this.J.j(this.O[2], !this.w, z);
            this.J.j(this.O[3], !this.x, z);
            this.J.j(this.O[4], this.x, z);
        }
    }

    public final void k0() {
        int i;
        boolean z;
        int i2 = 0;
        if (this.H.a()) {
            i = gl.M(44.0f);
        } else {
            i = 0;
        }
        int i3 = -i;
        float f = this.F.e;
        this.I.setTranslationY(gl.V1(f, gl.M(40.0f) + i3, i3));
        nm6 nm6Var = this.J;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        boolean z2 = true;
        if (i4 > 0) {
            z = true;
        } else {
            z = false;
        }
        nm6Var.setClickable(z);
        nm6 nm6Var2 = this.J;
        if (i4 <= 0) {
            z2 = false;
        }
        nm6Var2.setEnabled(z2);
        this.J.setAlpha(f);
        nm6 nm6Var3 = this.J;
        if (f <= 0.0f) {
            i2 = 8;
        }
        nm6Var3.setVisibility(i2);
    }

    public final void l0(boolean z) {
        if (this.J == null) {
            return;
        }
        int i = ui7.a0(this.currentAccount).L;
        if (i > 0) {
            this.O[0].e(ue6.E(i, ','), false, z);
            return;
        }
        this.O[0].e(null, false, z);
    }

    public final int m0(int i) {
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

    public final void n0(int i, hx5 hx5Var) {
        if (this.currentAccount != i) {
            hx5Var.v();
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        }
    }

    public final void o0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!yfc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!yfc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new xk6(num.intValue()));
        } else if (!yfc.n()) {
            showDialog(new o76(7, this.currentAccount, null, getParentActivity(), this));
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
        e b0 = b0();
        if (b0 != null) {
            b0.onBeginSlide();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        oda odaVar = new oda(kr7.f(this.currentAccount), this);
        odaVar.b(kr7.Y1);
        odaVar.b(kr7.X1);
        odaVar.b(kr7.Z1);
        odaVar.b(kr7.J4);
        odaVar.b(2);
        odaVar.b(kr7.j0);
        odaVar.b(kr7.S5);
        odaVar.b(kr7.R3);
        odaVar.b(kr7.i5);
        odaVar.b(kr7.R5);
        odaVar.d(kr7.T4);
        odaVar.d(kr7.U4);
        odaVar.d(kr7.w4);
        this.S = odaVar;
        g0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        h31.h(this.b);
        oda odaVar = this.S;
        if (odaVar != null) {
            odaVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        kj5 kj5Var = this.U;
        if (kj5Var != null) {
            kj5Var.f(true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        d0();
        f0();
        l0(true);
        g0();
        h0(false);
        if (this.V) {
            return;
        }
        if (this.U == null && mj5.r.c()) {
            gl.e3(new gm6(this, (byte) 8), 1500L);
        }
        this.V = true;
    }

    @Override
    public final void onSlideProgress(boolean z, float f) {
        e b0 = b0();
        if (b0 != null) {
            b0.onSlideProgress(z, f);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            d0();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void p0() {
        yfc userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        kr7.f(this.currentAccount).k(kr7.R5, new Object[0]);
    }

    @Override
    public final void prepareFragmentToSlide(boolean z, boolean z2) {
        e b0 = b0();
        if (b0 != null) {
            b0.prepareFragmentToSlide(z, z2);
        }
    }

    public final void q0(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (yfc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new ic6((byte) 1));
        hx5 K = hx5.K(this, view);
        if (yfc.c() < 4) {
            K.b(2131232052, ue6.M0(2131754477, null), new gm6(this, (byte) 1), false);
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
                int i3 = zsb.i6;
                Drawable Y = zsb.Y(getThemedColor(i3), 0, 0);
                ttb M = xtb.M(i3);
                vsb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                xtb.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = yfc.h(intValue).f();
                bc0 bc0Var = new bc0((vsb) null);
                bc0Var.q(f);
                kk3 kk3Var = new kk3(this, getParentActivity(), z);
                linearLayout.addView(kk3Var, rxe.t(34, 34, 16, 12, 0, 0, 0));
                ne0 ne0Var = new ne0(getParentActivity());
                if (z) {
                    ne0Var.setScaleX(0.833f);
                    ne0Var.setScaleY(0.833f);
                }
                ne0Var.setRoundRadius(gl.M(16.0f));
                ne0Var.getImageReceiver().d = intValue;
                ne0Var.g(f, bc0Var);
                kk3Var.addView(ne0Var, rxe.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                xtb.X(textView, zsb.j5, getResourceProvider());
                textView.setText(lgc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, rxe.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new zd(this, intValue, K, (byte) 9));
                K.r(linearLayout, rxe.o(230, 48));
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -gl.M(4.0f));
        ShapeDrawable b0 = zsb.b0(gl.M(28.0f), getThemedColor(zsb.d6));
        b0.getPaint().setShadowLayer(gl.M(6.0f), 0.0f, gl.M(1.0f), zsb.p1(0.15f, -16777216));
        K.Z(b0);
        K.c0();
        mj5.r.a();
    }

    public final boolean r0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lm6.r0(android.view.View):boolean");
    }

    public final yk3 s0(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("hasMainTabs", true);
        yk3 yk3Var = new yk3(bundle);
        this.N = yk3Var;
        yk3Var.K3 = new eo3(this, (byte) 17);
        boolean z = this.w;
        this.a.put(z ? 1 : 0, new fnc(yk3Var));
        return this.N;
    }

    public final void t0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            j25[] j25VarArr = this.O;
            if (i2 < j25VarArr.length) {
                j25 j25Var = j25VarArr[i2];
                if (m0(i2) == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                j25Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void u0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(m0(i) - f));
            j25 j25Var = this.O[i];
            j25Var.K = max;
            j25Var.J = z;
            j25Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 0) {
            k0();
            i0();
        }
    }

    @Override
    public final void D(float f, int i) {
    }
}
