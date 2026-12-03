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
public final class en6 extends ioc implements zr7, sa4 {
    public static final int[] c0 = {1, 0, 2, 3, 4, 5};
    public jgc G;
    public kgc H;
    public FrameLayout I;
    public gn6 J;
    public gm0 K;
    public bn6 L;
    public Integer M;
    public rl3 N;
    public d35[] O;
    public int P;
    public int Q;
    public int R;
    public gea S;
    public boolean T;
    public ek5 U;
    public boolean V;
    public final x25 W;
    public final a35 X;
    public final a35 Y;
    public boolean w;
    public boolean x;
    public boolean y;
    public final boolean[] E = new boolean[4];
    public final cn0 F = new cn0(0, this, j63.h, 380, true);
    public final RectF Z = new RectF();
    public final RectF a0 = new RectF();
    public final zm6 b0 = new zm6(this, (byte) 0);

    public en6() {
        if (Build.VERSION.SDK_INT >= 31) {
            a35 a35Var = new a35(null);
            l41 l41Var = new l41(this, false);
            if (a35Var.c == null) {
                a35Var.c = new pf9(a35Var.b, l41Var);
            }
            this.X = a35Var;
            a35 a35Var2 = new a35(null);
            l41 l41Var2 = new l41(this, true);
            if (a35Var2.c == null) {
                a35Var2.c = new pf9(a35Var2.b, l41Var2);
            }
            this.Y = a35Var2;
        } else {
            this.X = null;
            this.Y = null;
        }
        this.W = new x25();
        this.w = getMessagesController().D3();
        this.x = getMessagesController().w();
        sy syVar = new sy(this, (byte) 11);
        setBulletinDelegate(syVar);
        t31.a(this.b, syVar);
    }

    @Override
    public final void D(int i, float f, float f2, ta4 ta4Var) {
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
                return new wq7();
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
            return new fha(wt2.l("hasMainTabs", true));
        } else if (i == z) {
            rl3 rl3Var = new rl3(wt2.l("hasMainTabs", true));
            this.N = rl3Var;
            rl3Var.K3 = new zo3(this, (byte) 15);
            return rl3Var;
        } else if (i != 3) {
            return null;
        } else {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("user_id", xgc.h(this.currentAccount).e());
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
        gn6 gn6Var = new gn6(context, this.resourceProvider);
        this.J = gn6Var;
        gn6Var.setClipChildren(false);
        this.J.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(12.0f));
        this.J.setMaxWidth(ol.M(344.0f));
        d35[] d35VarArr = new d35[6];
        this.O = d35VarArr;
        d35VarArr[0] = d35.c(context, this.resourceProvider, c35.r, 2131748450);
        this.O[1] = d35.c(context, this.resourceProvider, c35.h, 2131747969);
        this.O[2] = d35.c(context, this.resourceProvider, c35.f, 2131748449);
        this.O[3] = d35.c(context, this.resourceProvider, c35.s, 2131745210);
        this.O[4] = d35.c(context, this.resourceProvider, c35.n, 2131748451);
        d35[] d35VarArr2 = this.O;
        rtb rtbVar = this.resourceProvider;
        int i = this.currentAccount;
        d35 d35Var = new d35(context);
        d35Var.a.setText(of6.M0(2131748448, null));
        d35Var.b.setVisibility(8);
        TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(xgc.h(i).e()));
        oc0 oc0Var = new oc0(0, X1);
        af0 af0Var = new af0(context);
        af0Var.g(X1, oc0Var);
        af0Var.setRoundRadius(ol.M(11.0f));
        d35Var.c = af0Var;
        d35Var.addView(af0Var, sye.d(22, 22.0f, 49, 0.0f, 5.0f, 0.0f, 0.0f));
        d35Var.x = wtb.v0(wtb.Tl, rtbVar);
        d35Var.s = wtb.v0(wtb.Rl, rtbVar);
        d35Var.w = wtb.v0(wtb.Sl, rtbVar);
        d35Var.a();
        d35VarArr2[5] = d35Var;
        this.O[0].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final en6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                en6 en6Var = this.b;
                switch (b) {
                    case 0:
                        return en6Var.s0(view);
                    case 1:
                        if (en6Var.getParentActivity() == null || en6Var.getParentActivity() == null) {
                            return false;
                        }
                        by5 K = by5.K(en6Var, view);
                        K.b(2131232107, of6.M0(2131748026, null), new zm6(en6Var, (byte) 4), false);
                        K.b(2131232091, of6.M0(2131743077, null), new zm6(en6Var, (byte) 5), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -ol.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = wtb.b0(ol.M(28.0f), en6Var.getThemedColor(wtb.d6));
                        b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 2:
                        if (en6Var.getParentActivity() == null || en6Var.getParentActivity() == null) {
                            return false;
                        }
                        by5 K2 = by5.K(en6Var, view);
                        K2.b(2131231777, of6.M0(2131749236, null), new zm6(en6Var, (byte) 2), false);
                        K2.b(2131232061, of6.M0(2131749068, null), new zm6(en6Var, (byte) 3), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -ol.M(4.0f));
                        ShapeDrawable b02 = wtb.b0(ol.M(28.0f), en6Var.getThemedColor(wtb.d6));
                        b02.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        en6Var.r0(view);
                        return true;
                }
            }
        });
        this.O[2].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final en6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                en6 en6Var = this.b;
                switch (b) {
                    case 0:
                        return en6Var.s0(view);
                    case 1:
                        if (en6Var.getParentActivity() == null || en6Var.getParentActivity() == null) {
                            return false;
                        }
                        by5 K = by5.K(en6Var, view);
                        K.b(2131232107, of6.M0(2131748026, null), new zm6(en6Var, (byte) 4), false);
                        K.b(2131232091, of6.M0(2131743077, null), new zm6(en6Var, (byte) 5), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -ol.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = wtb.b0(ol.M(28.0f), en6Var.getThemedColor(wtb.d6));
                        b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 2:
                        if (en6Var.getParentActivity() == null || en6Var.getParentActivity() == null) {
                            return false;
                        }
                        by5 K2 = by5.K(en6Var, view);
                        K2.b(2131231777, of6.M0(2131749236, null), new zm6(en6Var, (byte) 2), false);
                        K2.b(2131232061, of6.M0(2131749068, null), new zm6(en6Var, (byte) 3), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -ol.M(4.0f));
                        ShapeDrawable b02 = wtb.b0(ol.M(28.0f), en6Var.getThemedColor(wtb.d6));
                        b02.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        en6Var.r0(view);
                        return true;
                }
            }
        });
        this.O[4].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final en6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                en6 en6Var = this.b;
                switch (b) {
                    case 0:
                        return en6Var.s0(view);
                    case 1:
                        if (en6Var.getParentActivity() == null || en6Var.getParentActivity() == null) {
                            return false;
                        }
                        by5 K = by5.K(en6Var, view);
                        K.b(2131232107, of6.M0(2131748026, null), new zm6(en6Var, (byte) 4), false);
                        K.b(2131232091, of6.M0(2131743077, null), new zm6(en6Var, (byte) 5), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -ol.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = wtb.b0(ol.M(28.0f), en6Var.getThemedColor(wtb.d6));
                        b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 2:
                        if (en6Var.getParentActivity() == null || en6Var.getParentActivity() == null) {
                            return false;
                        }
                        by5 K2 = by5.K(en6Var, view);
                        K2.b(2131231777, of6.M0(2131749236, null), new zm6(en6Var, (byte) 2), false);
                        K2.b(2131232061, of6.M0(2131749068, null), new zm6(en6Var, (byte) 3), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -ol.M(4.0f));
                        ShapeDrawable b02 = wtb.b0(ol.M(28.0f), en6Var.getThemedColor(wtb.d6));
                        b02.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        en6Var.r0(view);
                        return true;
                }
            }
        });
        this.O[5].setOnLongClickListener(new View.OnLongClickListener(this) {
            public final en6 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onLongClick(View view) {
                byte b = r2;
                en6 en6Var = this.b;
                switch (b) {
                    case 0:
                        return en6Var.s0(view);
                    case 1:
                        if (en6Var.getParentActivity() == null || en6Var.getParentActivity() == null) {
                            return false;
                        }
                        by5 K = by5.K(en6Var, view);
                        K.b(2131232107, of6.M0(2131748026, null), new zm6(en6Var, (byte) 4), false);
                        K.b(2131232091, of6.M0(2131743077, null), new zm6(en6Var, (byte) 5), false);
                        K.u = true;
                        K.v = true;
                        K.d0(0.0f, -ol.M(4.0f));
                        K.i = (byte) 3;
                        ShapeDrawable b0 = wtb.b0(ol.M(28.0f), en6Var.getThemedColor(wtb.d6));
                        b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
                        K.Z(b0);
                        K.c0();
                        return true;
                    case 2:
                        if (en6Var.getParentActivity() == null || en6Var.getParentActivity() == null) {
                            return false;
                        }
                        by5 K2 = by5.K(en6Var, view);
                        K2.b(2131231777, of6.M0(2131749236, null), new zm6(en6Var, (byte) 2), false);
                        K2.b(2131232061, of6.M0(2131749068, null), new zm6(en6Var, (byte) 3), false);
                        K2.u = true;
                        K2.v = true;
                        K2.d0(0.0f, -ol.M(4.0f));
                        ShapeDrawable b02 = wtb.b0(ol.M(28.0f), en6Var.getThemedColor(wtb.d6));
                        b02.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
                        K2.Z(b02);
                        K2.c0();
                        return true;
                    default:
                        en6Var.r0(view);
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
            d35 d35Var2 = this.O[i3];
            d35Var2.setOnClickListener(new w0(this, i3, (byte) 10));
            this.J.addView(this.O[i3]);
            this.J.j(d35Var2, true, false);
        }
        k0(false);
        u0(this.c.getCurrentPosition(), false);
        int themedColor = getThemedColor(wtb.d6);
        x25 x25Var = this.W;
        x25Var.a(themedColor);
        yoc yocVar = new yoc(this.b);
        v25 v25Var = this.X;
        if (v25Var == null) {
            v25Var = x25Var;
        }
        v25 v25Var2 = this.Y;
        if (v25Var2 == null) {
            v25Var2 = x25Var;
        }
        im0 im0Var = new im0(v25Var, v25Var2, x25Var);
        z56 z56Var = this.b;
        im0Var.h = yocVar;
        im0Var.i = z56Var;
        im0Var.k = true;
        gm0 c = im0Var.c(this.J, h0e.g(this.resourceProvider), false);
        this.K = c;
        c.s(ol.M(28.0f));
        this.K.r(ol.M(7.666f));
        this.J.setBackground(this.K);
        im0 im0Var2 = new im0(x25Var, x25Var, x25Var);
        z56 z56Var2 = this.b;
        im0Var2.h = yocVar;
        im0Var2.i = z56Var2;
        this.L = new View(context);
        om0 om0Var = new om0(im0Var2.c(this.L, null, false));
        om0Var.b(ol.M(60.0f), true);
        this.L.setBackground(om0Var);
        this.b.addView(this.L, sye.e(-1, 0, 80));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        frameLayout.setOnClickListener(new v10((byte) 1));
        this.I.addView(this.J, sye.e(-1, 72, 81));
        this.I.setClipToPadding(false);
        this.b.addView(this.I, sye.e(-1, -2, 80));
        kgc kgcVar = new kgc(context);
        this.H = kgcVar;
        this.b.addView(kgcVar, sye.e(-1, -2, 80));
        a aVar = a.a;
        Activity parentActivity = getParentActivity();
        kgc kgcVar2 = this.H;
        ((ApplicationLoaderImpl) aVar).getClass();
        jgc jgcVar = new jgc(parentActivity, kgcVar2);
        this.G = jgcVar;
        jgcVar.updateAppUpdateViews(this.currentAccount, false);
        m0(false);
        return this.b;
    }

    public final void d0() {
        a35 a35Var;
        View view;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && (a35Var = this.X) != null && (view = this.fragmentView) != null) {
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = this.fragmentView.getMeasuredHeight();
            f0();
            u25 f = d25.f();
            if (!f.a) {
                a35Var = null;
            } else if (!f.b || i < 33) {
                a35Var = this.Y;
            }
            if (a35Var != null) {
                a35Var.n(measuredWidth, measuredHeight);
                a35Var.c.a();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        d35 d35Var;
        LaunchActivity launchActivity;
        boolean z = true;
        if (i != ds7.J4 && i != 2) {
            if (i == ds7.U4) {
                jgc jgcVar = this.G;
                if (jgcVar != null) {
                    jgcVar.updateFileProgress(null);
                    this.G.updateAppUpdateViews(this.currentAccount, true);
                    return;
                }
                return;
            } else if (i == ds7.Y1) {
                String str = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate = lka.e1;
                if (tL_help_appUpdate != null && tL_help_appUpdate.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == ds7.Z1) {
                String str2 = (String) objArr[0];
                TLRPC.TL_help_appUpdate tL_help_appUpdate2 = lka.e1;
                if (tL_help_appUpdate2 != null && tL_help_appUpdate2.document != null) {
                    a.t();
                    return;
                }
                return;
            } else if (i == ds7.X1) {
                jgc jgcVar2 = this.G;
                if (jgcVar2 != null) {
                    jgcVar2.updateFileProgress(objArr);
                    return;
                }
                return;
            } else if (i == ds7.T4) {
                jgc jgcVar3 = this.G;
                if (jgcVar3 != null && (launchActivity = LaunchActivity.H1) != null) {
                    int i3 = this.currentAccount;
                    if (launchActivity.e0.size() != 1) {
                        z = false;
                    }
                    jgcVar3.updateAppUpdateViews(i3, z);
                    return;
                }
                return;
            } else if (i == ds7.w4) {
                int currentPosition = this.c.getCurrentPosition();
                SparseArray sparseArray = this.a;
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    goc gocVar = (goc) sparseArray.valueAt(i4);
                    if (sparseArray.keyAt(i4) != currentPosition && gocVar != null) {
                        gocVar.a.clearViews();
                    }
                }
                return;
            } else if (i == ds7.j0) {
                d35[] d35VarArr = this.O;
                if (d35VarArr != null && (d35Var = d35VarArr[5]) != null) {
                    int i5 = this.currentAccount;
                    TLRPC.User X1 = yg7.s1(i5).X1(Long.valueOf(xgc.h(i5).e()));
                    d35Var.c.g(X1, new oc0(0, X1));
                    return;
                }
                return;
            } else if (i == ds7.S5) {
                g0();
                return;
            } else if (i != ds7.R3 && i != ds7.i5 && i != ds7.R5) {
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
        hoc hocVar = this.c;
        if (hocVar != null) {
            f = hocVar.o(this.w ? 1 : 0);
        } else {
            f = 1.0f;
        }
        this.W.a(lo2.f(f, themedColor, themedColor2));
        bn6 bn6Var = this.L;
        if (bn6Var != null) {
            bn6Var.invalidate();
        }
        gm0 gm0Var = this.K;
        if (gm0Var != null) {
            gm0Var.updateColors();
        }
        d0();
        bn6 bn6Var2 = this.L;
        if (bn6Var2 != null) {
            bn6Var2.invalidate();
        }
        gn6 gn6Var = this.J;
        if (gn6Var != null) {
            gn6Var.invalidate();
        }
        d35[] d35VarArr = this.O;
        if (d35VarArr != null) {
            for (d35 d35Var : d35VarArr) {
                d35Var.g();
            }
        }
    }

    public final void f0() {
        int i;
        int height;
        if (Build.VERSION.SDK_INT >= 31 && this.X != null && this.b != null) {
            kgc kgcVar = this.H;
            if (kgcVar != null && kgcVar.a()) {
                i = ol.M(44.0f);
            } else {
                i = 0;
            }
            int height2 = (((this.b.getHeight() - this.P) - i) - ol.M(8.0f)) - ol.M(56.0f);
            SparseArray sparseArray = this.a;
            int size = sparseArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                e eVar = ((goc) sparseArray.valueAt(i2)).a;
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
        d35 d35Var;
        if (this.J != null && (d35Var = this.O[2]) != null) {
            if (this.w) {
                d35Var.e(null, true, false);
                return;
            }
            boolean w = ix2.w();
            if (w) {
                yg7.f1().edit().putBoolean("askAboutContacts2", true).apply();
            }
            if (xgc.h(this.currentAccount).V && !w && yg7.f1().getBoolean("askAboutContacts2", true)) {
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
        hoc hocVar;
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
        if (objArr != null && this.fragmentView != null && (hocVar = this.c) != null && (hocVar.I || hocVar.q())) {
            this.y = true;
            return;
        }
        this.w = D3;
        this.x = w;
        boolean[] zArr = this.E;
        if (objArr != null) {
            SparseArray sparseArray = this.a;
            goc gocVar = (goc) sparseArray.get(0);
            goc gocVar2 = (goc) sparseArray.get(1);
            sparseArray.remove(0);
            sparseArray.remove(1);
            if (gocVar != null) {
                sparseArray.put(1, gocVar);
            }
            if (gocVar2 != null) {
                sparseArray.put(0, gocVar2);
            }
            int i2 = this.d;
            if (i2 == 0) {
                this.d = 1;
            } else if (i2 == 1) {
                this.d = 0;
            }
            hoc hocVar2 = this.c;
            if (hocVar2 != null && this.fragmentView != null && ((currentPosition = hocVar2.getCurrentPosition()) == 0 || currentPosition == 1)) {
                hoc hocVar3 = this.c;
                if (currentPosition == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                hocVar3.setPosition(i);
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
        hoc hocVar;
        View view = this.fragmentView;
        boolean[] zArr = this.E;
        if (view != null && (hocVar = this.c) != null) {
            if (!hocVar.I && !hocVar.q() && this.c.getViewPages()[1] == null) {
                int currentPosition = this.c.getCurrentPosition();
                for (int i = 0; i < zArr.length; i++) {
                    if (zArr[i]) {
                        if (currentPosition != i) {
                            b0(i);
                            zArr[i] = false;
                        } else if (z) {
                            ol.d3(new zm6(this, (byte) 7));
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
        hoc hocVar = this.c;
        if (hocVar != null && this.L != null) {
            float a = 1.0f - yze.a(Math.abs(3.0f - hocVar.getPositionAnimated()), 0.0f, 1.0f);
            float S1 = (1.0f - ((1.0f - ol.S1(0.0f, 1.0f, ol.R0(this.P))) * a)) * this.F.e;
            this.L.setAlpha(S1);
            this.L.setTranslationY(a * ol.M(48.0f));
            bn6 bn6Var = this.L;
            if (S1 > 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            bn6Var.setVisibility(i);
        }
    }

    public final void k0(boolean z) {
        gn6 gn6Var = this.J;
        if (gn6Var != null) {
            gn6Var.j(this.O[1], this.w, z);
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
        gn6 gn6Var = this.J;
        int i4 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        boolean z2 = true;
        if (i4 > 0) {
            z = true;
        } else {
            z = false;
        }
        gn6Var.setClickable(z);
        gn6 gn6Var2 = this.J;
        if (i4 <= 0) {
            z2 = false;
        }
        gn6Var2.setEnabled(z2);
        this.J.setAlpha(f);
        gn6 gn6Var3 = this.J;
        if (f <= 0.0f) {
            i2 = 8;
        }
        gn6Var3.setVisibility(i2);
    }

    public final void m0(boolean z) {
        if (this.J == null) {
            return;
        }
        int i = oj7.a0(this.currentAccount).L;
        if (i > 0) {
            this.O[0].e(of6.E(i, ','), false, z);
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

    public final void o0(int i, by5 by5Var) {
        if (this.currentAccount != i) {
            by5Var.v();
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
        gea geaVar = new gea(ds7.f(this.currentAccount), this);
        geaVar.b(ds7.Y1);
        geaVar.b(ds7.X1);
        geaVar.b(ds7.Z1);
        geaVar.b(ds7.J4);
        geaVar.b(2);
        geaVar.b(ds7.j0);
        geaVar.b(ds7.S5);
        geaVar.b(ds7.R3);
        geaVar.b(ds7.i5);
        geaVar.b(ds7.R5);
        geaVar.d(ds7.T4);
        geaVar.d(ds7.U4);
        geaVar.d(ds7.w4);
        this.S = geaVar;
        h0();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        this.T = true;
        setBulletinDelegate(null);
        t31.h(this.b);
        gea geaVar = this.S;
        if (geaVar != null) {
            geaVar.a();
            this.S = null;
        }
        super.onFragmentDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        ek5 ek5Var = this.U;
        if (ek5Var != null) {
            ek5Var.f(true);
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
        if (this.U == null && gk5.r.c()) {
            ol.e3(new zm6(this, (byte) 8), 1500L);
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
            ue4.g(e, true);
        }
    }

    public final void p0() {
        int i = 0;
        Integer num = null;
        for (int i2 = 3; i2 >= 0; i2--) {
            if (!xgc.h(i2).o()) {
                i++;
                if (num == null) {
                    num = Integer.valueOf(i2);
                }
            }
        }
        if (!xgc.n()) {
            i--;
        }
        if (i > 0 && num != null) {
            presentFragment(new rl6(num.intValue()));
        } else if (!xgc.n()) {
            showDialog(new i86(7, this.currentAccount, null, getParentActivity(), this));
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
        xgc userConfig = getUserConfig();
        if (userConfig.X) {
            userConfig.X = false;
            userConfig.u(false);
        }
        ds7.f(this.currentAccount).k(ds7.R5, new Object[0]);
    }

    public final void r0(View view) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        for (int i = 0; i < 4; i++) {
            if (xgc.h(i).o()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        Collections.sort(arrayList, new cd6((byte) 1));
        by5 K = by5.K(this, view);
        if (xgc.c() < 4) {
            K.b(2131232052, of6.M0(2131754477, null), new zm6(this, (byte) 1), false);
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
                rtb resourceProvider = getResourceProvider();
                linearLayout.setBackground(Y);
                uub.j(linearLayout, Y, null, M, resourceProvider);
                TLRPC.User f = xgc.h(intValue).f();
                oc0 oc0Var = new oc0((rtb) null);
                oc0Var.q(f);
                dl3 dl3Var = new dl3(this, getParentActivity(), z);
                linearLayout.addView(dl3Var, sye.t(34, 34, 16, 12, 0, 0, 0));
                af0 af0Var = new af0(getParentActivity());
                if (z) {
                    af0Var.setScaleX(0.833f);
                    af0Var.setScaleY(0.833f);
                }
                af0Var.setRoundRadius(ol.M(16.0f));
                af0Var.getImageReceiver().d = intValue;
                af0Var.g(f, oc0Var);
                dl3Var.addView(af0Var, sye.t(32, 32, 17, 1, 1, 1, 1));
                TextView textView = new TextView(getParentActivity());
                textView.setTextSize(1, 16.0f);
                uub.X(textView, wtb.j5, getResourceProvider());
                textView.setText(lhc.r(f));
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                linearLayout.addView(textView, sye.q(0, -2, 1.0f, 16, 13, 0, 14, 0));
                linearLayout.setOnClickListener(new he(this, intValue, K, (byte) 9));
                K.r(linearLayout, sye.o(230, 48));
            }
        }
        K.u = true;
        K.v = true;
        K.d0(0.0f, -ol.M(4.0f));
        ShapeDrawable b0 = wtb.b0(ol.M(28.0f), getThemedColor(wtb.d6));
        b0.getPaint().setShadowLayer(ol.M(6.0f), 0.0f, ol.M(1.0f), wtb.p1(0.15f, -16777216));
        K.Z(b0);
        K.c0();
        gk5.r.a();
    }

    public final boolean s0(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.en6.s0(android.view.View):boolean");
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
        this.a.put(z ? 1 : 0, new goc(rl3Var));
        return this.N;
    }

    public final void u0(int i, boolean z) {
        boolean z2;
        int i2 = 0;
        while (true) {
            d35[] d35VarArr = this.O;
            if (i2 < d35VarArr.length) {
                d35 d35Var = d35VarArr[i2];
                if (n0(i2) == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                d35Var.f(z2, z);
                i2++;
            } else {
                return;
            }
        }
    }

    public final void v0(boolean z, float f) {
        for (int i = 0; i < this.O.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(n0(i) - f));
            d35 d35Var = this.O[i];
            d35Var.K = max;
            d35Var.J = z;
            d35Var.invalidate();
        }
        this.J.invalidate();
    }

    @Override
    public final void G(float f, int i) {
    }
}
