package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class l49 extends e implements hq7 {
    public static id f;
    public odc a;
    public final ArrayList b;
    public kpa c;
    public int d;
    public boolean e;

    public l49() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    public static int Y(l49 l49Var) {
        return l49Var.currentAccount;
    }

    public static int Z(l49 l49Var) {
        return l49Var.currentAccount;
    }

    public static trb a0(l49 l49Var) {
        return l49Var.resourceProvider;
    }

    public static void g0(Activity activity, int i, String str, o49 o49Var, trb trbVar, ngc ngcVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        int i2;
        String str2;
        int i3;
        ?? r10;
        e Q = LaunchActivity.Q();
        Activity X = hl.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof rqa) && ((rqa) Q.getFragmentView()).Q() > hl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        id[] idVarArr = new id[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, trbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, trbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        if (o49Var == null && str == null) {
            i2 = 2131752632;
        } else {
            i2 = 2131752646;
        }
        String M0 = xd6.M0(i2, null);
        id idVar = alertDialog$Builder2.a;
        idVar.S = M0;
        final k42 k42Var = new k42(activity, trbVar);
        qu6.d0(i).O(hl.G0(), true);
        k42Var.setTextSize(1, 18.0f);
        if (o49Var == null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
        } else {
            str2 = o49Var.b;
        }
        k42Var.setText(str2);
        int i4 = xrb.j5;
        vsb.X(k42Var, i4, trbVar);
        vsb.l(k42Var, 34, xrb.Oi, trbVar);
        k42Var.setHintText(xd6.M0(2131752634, null));
        k42Var.setSingleLine(true);
        k42Var.setFocusable(true);
        vsb.F(k42Var, xrb.k6, xrb.l6, xrb.p7, trbVar);
        k42Var.setImeOptions(6);
        k42Var.setBackgroundDrawable(null);
        k42Var.setPadding(0, 0, hl.M(42.0f), 0);
        k42Var.setFilters(new InputFilter[]{new se6((byte) 1)});
        LinearLayout l = se4.l(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        vsb.X(textView, i4, trbVar);
        textView.setTextSize(1, 16.0f);
        if (o49Var == null && str == null) {
            i3 = 2131752633;
        } else {
            i3 = 2131752647;
        }
        textView.setText(xd6.M0(i3, null));
        frameLayout.addView(textView, rwe.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        vsb.X(textView2, xrb.q7, trbVar);
        ls2.q(16.0f, 1, 2131752635, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, rwe.e(-1, -2, 83));
        ku0 ku0Var = new ku0(r1, new ValueAnimator[1], textView2, textView, (byte) 16);
        Runnable[] runnableArr = {new hk8(ku0Var, (byte) 22)};
        k42Var.addTextChangedListener(new qy(textView2, runnableArr, false, (byte) 10));
        l.addView(frameLayout, rwe.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(k42Var, rwe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(l);
        idVar.a = hl.M(292.0f);
        k42Var.setOnEditorActionListener(new i49(k42Var, i, o49Var, textView2, ku0Var, ngcVar, idVarArr, view));
        alertDialog$Builder2.j(xd6.M0(2131751311, null), new e26(k42Var, ku0Var, i, o49Var, textView2, ngcVar));
        alertDialog$Builder2.g(xd6.M0(2131752562, null), new vd8((byte) 16));
        if (z) {
            f = idVar;
            r10 = 0;
            idVarArr[0] = idVar;
            idVar.setOnDismissListener(new j41(view, (byte) 2));
            f.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    k42 k42Var2 = k42Var;
                    switch (b) {
                        case 0:
                            k42Var2.requestFocus();
                            hl.F3(k42Var2);
                            return;
                        default:
                            k42Var2.requestFocus();
                            hl.F3(k42Var2);
                            return;
                    }
                }
            });
            f.q(250L);
        } else {
            r10 = 0;
            idVar.P = new uk7(k42Var, (byte) 25);
            idVarArr[0] = idVar;
            idVar.setOnDismissListener(new oo8(k42Var, (byte) 3));
            idVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    k42 k42Var2 = k42Var;
                    switch (b) {
                        case 0:
                            k42Var2.requestFocus();
                            hl.F3(k42Var2);
                            return;
                        default:
                            k42Var2.requestFocus();
                            hl.F3(k42Var2);
                            return;
                    }
                }
            });
            idVarArr[0].show();
        }
        idVarArr[r10].k0 = r10;
        k42Var.setSelection(k42Var.getText().length());
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        this.simpleActionBar.setTitle(xd6.M0(2131752656, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 7));
        jpa r = this.simpleActionBar.r();
        kpa a = r.a(1, 2131232124);
        this.c = a;
        a.setContentDescription(xd6.M0(2131751292, null));
        r.a(2, 2131232116).setContentDescription(xd6.M0(2131751555, null));
        m84 m84Var = new m84(context, null, (byte) 2);
        odc odcVar = new odc(this, new ggc(this) {
            public final l49 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                l49 l49Var = this.b;
                switch (b) {
                    case 0:
                        l49Var.e0((ArrayList) obj, (jdc) obj2);
                        return;
                    default:
                        l49Var.i0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, new g49(this), new g49(this));
        this.a = odcVar;
        odcVar.u1();
        this.a.setSectionsDrawBackground(true);
        odc odcVar2 = this.a;
        odcVar2.g3.r = false;
        odcVar2.H1(new ggc(this) {
            public final l49 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                l49 l49Var = this.b;
                switch (b) {
                    case 0:
                        l49Var.e0((ArrayList) obj, (jdc) obj2);
                        return;
                    default:
                        l49Var.i0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, false);
        m84Var.addView(this.a, rwe.c(-1.0f, -1));
        this.fragmentView = m84Var;
        return m84Var;
    }

    public final void d0() {
        this.b.clear();
        hl.e0(this.a, new bm0((byte) 23));
        this.simpleActionBar.x();
        this.a.C1(false);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        odc odcVar;
        jdc jdcVar;
        if (i == lq7.F1 && (odcVar = this.a) != null && (jdcVar = odcVar.g3) != null) {
            jdcVar.O(true);
        }
    }

    public final void e0(ArrayList arrayList, jdc jdcVar) {
        String M0 = xd6.M0(2131752656, null);
        String M02 = xd6.M0(2131752643, null);
        acc accVar = new acc(2);
        accVar.m = M0;
        accVar.p = M02;
        accVar.n = "RestrictedEmoji";
        accVar.o = "📝";
        arrayList.add(accVar);
        jdcVar.V();
        p49 f2 = p49.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (i2 == 0 && !"hello".equalsIgnoreCase(((o49) arrayList2.get(i4)).b)) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            if (i3 == 0 && !"away".equalsIgnoreCase(((o49) arrayList2.get(i4)).b)) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < ef7.s1(f2.a).l4.j2.f()) {
            acc c = acc.c(1, 2131232430, xd6.M0(2131752655, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = jdcVar.M();
        ArrayList arrayList3 = p49.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            o49 o49Var = (o49) obj;
            acc accVar2 = new acc(16);
            accVar2.H = o49Var;
            accVar2.L(this.b.contains(Integer.valueOf(o49Var.a)));
            arrayList.add(accVar2);
        }
        jdcVar.L();
        jdcVar.U();
        arrayList.add(acc.C(xd6.M0(2131752654, null)));
    }

    public final void f0(acc accVar, View view) {
        if (accVar.d == 1) {
            g0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new uk7(this, (byte) 24));
        } else if (accVar.a == 16 && (accVar.H instanceof o49)) {
            if (!this.b.isEmpty()) {
                h0(accVar, view);
                return;
            }
            o49 o49Var = (o49) accVar.H;
            if (!o49Var.g) {
                Bundle j = uv6.j(5, "chatMode");
                j.putLong("user_id", getUserConfig().e());
                j.putString("quick_reply", o49Var.b);
                cv1 cv1Var = new cv1(j);
                cv1Var.Lb(o49Var.a);
                presentFragment(cv1Var);
            }
        }
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(acc accVar, View view) {
        boolean z;
        o49 o49Var = (o49) accVar.H;
        k49 k49Var = (k49) view;
        Integer valueOf = Integer.valueOf(o49Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = o49Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.C1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(o49Var.a));
        accVar.e = contains2;
        k49Var.d.a(contains2, true);
        if (this.simpleActionBar.y() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            cpa cpaVar = this.simpleActionBar;
            if (isEmpty) {
                cpaVar.x();
            } else {
                cpaVar.L();
            }
        }
        this.simpleActionBar.H(Math.max(1, arrayList.size()), true);
        boolean z2 = false;
        if (arrayList.size() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            o49 c = p49.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !p49.g(c.b)) {
                z2 = true;
            }
            z = z2;
        }
        if (this.e != z) {
            this.e = z;
            this.c.Y(z, true);
        }
    }

    public final void i0(int i, ArrayList arrayList) {
        if (i == this.d) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((acc) arrayList.get(i2)).H instanceof o49) {
                    ((o49) ((acc) arrayList.get(i2)).H).c = i2;
                }
            }
            p49 f2 = p49.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = se4.g(((o49) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new xo7((byte) 13));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((o49) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = se4.g(((o49) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new hf2((byte) 5));
                    f2.l();
                    return;
                }
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, lq7.F1);
        p49.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, lq7.F1);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
