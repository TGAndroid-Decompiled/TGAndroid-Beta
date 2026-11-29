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
public final class m39 extends e implements kp7 {
    public static ie f;
    public scc a;
    public final ArrayList b;
    public moa c;
    public int d;
    public boolean e;

    public m39() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    public static int Z(m39 m39Var) {
        return m39Var.currentAccount;
    }

    public static int a0(m39 m39Var) {
        return m39Var.currentAccount;
    }

    public static wqb b0(m39 m39Var) {
        return m39Var.resourceProvider;
    }

    public static void h0(Activity activity, int i, String str, p39 p39Var, wqb wqbVar, rfc rfcVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        int i2;
        String str2;
        int i3;
        ?? r10;
        e Q = LaunchActivity.Q();
        Activity W = hm.W(activity);
        if (W != null) {
            view = W.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof rpa) && ((rpa) Q.getFragmentView()).Q() > hm.L(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        ie[] ieVarArr = new ie[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        if (p39Var == null && str == null) {
            i2 = 2131752608;
        } else {
            i2 = 2131752622;
        }
        String M0 = nd6.M0(i2, null);
        ie ieVar = alertDialog$Builder2.a;
        ieVar.S = M0;
        final g52 g52Var = new g52(activity, wqbVar);
        iu6.d0(i).O(hm.F0(), true);
        g52Var.setTextSize(1, 18.0f);
        if (p39Var == null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
        } else {
            str2 = p39Var.b;
        }
        g52Var.setText(str2);
        int i4 = brb.j5;
        asb.X(g52Var, i4, wqbVar);
        asb.l(g52Var, 34, brb.Oi, wqbVar);
        g52Var.setHintText(nd6.M0(2131752610, null));
        g52Var.setSingleLine(true);
        g52Var.setFocusable(true);
        asb.F(g52Var, brb.k6, brb.l6, brb.p7, wqbVar);
        g52Var.setImeOptions(6);
        g52Var.setBackgroundDrawable(null);
        g52Var.setPadding(0, 0, hm.L(42.0f), 0);
        g52Var.setFilters(new InputFilter[]{new ie6((byte) 1)});
        LinearLayout m = ht2.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        asb.X(textView, i4, wqbVar);
        textView.setTextSize(1, 16.0f);
        if (p39Var == null && str == null) {
            i3 = 2131752609;
        } else {
            i3 = 2131752623;
        }
        textView.setText(nd6.M0(i3, null));
        frameLayout.addView(textView, dve.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        asb.X(textView2, brb.q7, wqbVar);
        ht2.r(16.0f, 1, 2131752611, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, dve.e(-1, -2, 83));
        kv0 kv0Var = new kv0(r1, new ValueAnimator[1], textView2, textView, (byte) 16);
        Runnable[] runnableArr = {new aj8(kv0Var, (byte) 23)};
        g52Var.addTextChangedListener(new qz(textView2, runnableArr, false, (byte) 10));
        m.addView(frameLayout, dve.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(g52Var, dve.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(m);
        ieVar.a = hm.L(292.0f);
        g52Var.setOnEditorActionListener(new j39(g52Var, i, p39Var, textView2, kv0Var, rfcVar, ieVarArr, view));
        alertDialog$Builder2.j(nd6.M0(2131751287, null), new w16(g52Var, kv0Var, i, p39Var, textView2, rfcVar));
        alertDialog$Builder2.g(nd6.M0(2131752538, null), new vr8((byte) 11));
        if (z) {
            f = ieVar;
            r10 = 0;
            ieVarArr[0] = ieVar;
            ieVar.setOnDismissListener(new i51(view, (byte) 2));
            f.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    g52 g52Var2 = g52Var;
                    switch (b) {
                        case 0:
                            g52Var2.requestFocus();
                            hm.E3(g52Var2);
                            return;
                        default:
                            g52Var2.requestFocus();
                            hm.E3(g52Var2);
                            return;
                    }
                }
            });
            f.q(250L);
        } else {
            r10 = 0;
            ieVar.P = new nk7(g52Var, (byte) 25);
            ieVarArr[0] = ieVar;
            ieVar.setOnDismissListener(new pn8(g52Var, (byte) 3));
            ieVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    g52 g52Var2 = g52Var;
                    switch (b) {
                        case 0:
                            g52Var2.requestFocus();
                            hm.E3(g52Var2);
                            return;
                        default:
                            g52Var2.requestFocus();
                            hm.E3(g52Var2);
                            return;
                    }
                }
            });
            ieVarArr[0].show();
        }
        ieVarArr[r10].k0 = r10;
        g52Var.setSelection(g52Var.getText().length());
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ge0(false));
        this.simpleActionBar.setTitle(nd6.M0(2131752632, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 7));
        loa s = this.simpleActionBar.s();
        moa a = s.a(1, 2131232122);
        this.c = a;
        a.setContentDescription(nd6.M0(2131751268, null));
        s.a(2, 2131232114).setContentDescription(nd6.M0(2131751531, null));
        e94 e94Var = new e94(context, null, (byte) 2);
        scc sccVar = new scc(this, new kfc(this) {
            public final m39 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                m39 m39Var = this.b;
                switch (b) {
                    case 0:
                        m39Var.f0((ArrayList) obj, (ncc) obj2);
                        return;
                    default:
                        m39Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, new h39(this), new h39(this));
        this.a = sccVar;
        sccVar.t1();
        this.a.setSectionsDrawBackground(true);
        scc sccVar2 = this.a;
        sccVar2.g3.r = false;
        sccVar2.G1(new kfc(this) {
            public final m39 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                m39 m39Var = this.b;
                switch (b) {
                    case 0:
                        m39Var.f0((ArrayList) obj, (ncc) obj2);
                        return;
                    default:
                        m39Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, false);
        e94Var.addView(this.a, dve.c(-1.0f, -1));
        this.fragmentView = e94Var;
        return e94Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        scc sccVar;
        ncc nccVar;
        if (i == op7.F1 && (sccVar = this.a) != null && (nccVar = sccVar.g3) != null) {
            nccVar.O(true);
        }
    }

    public final void e0() {
        this.b.clear();
        hm.d0(this.a, new bn0((byte) 23));
        this.simpleActionBar.y();
        this.a.B1(false);
    }

    public final void f0(ArrayList arrayList, ncc nccVar) {
        String M0 = nd6.M0(2131752632, null);
        String M02 = nd6.M0(2131752619, null);
        ebc ebcVar = new ebc(2);
        ebcVar.m = M0;
        ebcVar.p = M02;
        ebcVar.n = "RestrictedEmoji";
        ebcVar.o = "📝";
        arrayList.add(ebcVar);
        nccVar.V();
        q39 f2 = q39.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (i2 == 0 && !"hello".equalsIgnoreCase(((p39) arrayList2.get(i4)).b)) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            if (i3 == 0 && !"away".equalsIgnoreCase(((p39) arrayList2.get(i4)).b)) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < ye7.t1(f2.a).m4.i2.f()) {
            ebc c = ebc.c(1, 2131232428, nd6.M0(2131752631, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = nccVar.M();
        ArrayList arrayList3 = q39.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            p39 p39Var = (p39) obj;
            ebc ebcVar2 = new ebc(16);
            ebcVar2.H = p39Var;
            ebcVar2.L(this.b.contains(Integer.valueOf(p39Var.a)));
            arrayList.add(ebcVar2);
        }
        nccVar.L();
        nccVar.U();
        arrayList.add(ebc.C(nd6.M0(2131752630, null)));
    }

    public final void g0(ebc ebcVar, View view) {
        if (ebcVar.d == 1) {
            h0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new nk7(this, (byte) 24));
        } else if (ebcVar.a == 16 && (ebcVar.H instanceof p39)) {
            if (!this.b.isEmpty()) {
                i0(ebcVar, view);
                return;
            }
            p39 p39Var = (p39) ebcVar.H;
            if (!p39Var.g) {
                Bundle j = ow6.j(5, "chatMode");
                j.putLong("user_id", getUserConfig().e());
                j.putString("quick_reply", p39Var.b);
                zv1 zv1Var = new zv1(j);
                zv1Var.Mb(p39Var.a);
                presentFragment(zv1Var);
            }
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i0(ebc ebcVar, View view) {
        boolean z;
        p39 p39Var = (p39) ebcVar.H;
        l39 l39Var = (l39) view;
        Integer valueOf = Integer.valueOf(p39Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = p39Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.B1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(p39Var.a));
        ebcVar.e = contains2;
        l39Var.d.a(contains2, true);
        if (this.simpleActionBar.z() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            eoa eoaVar = this.simpleActionBar;
            if (isEmpty) {
                eoaVar.y();
            } else {
                eoaVar.M();
            }
        }
        this.simpleActionBar.I(Math.max(1, arrayList.size()), true);
        boolean z2 = false;
        if (arrayList.size() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            p39 c = q39.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !q39.g(c.b)) {
                z2 = true;
            }
            z = z2;
        }
        if (this.e != z) {
            this.e = z;
            this.c.Y(z, true);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(int i, ArrayList arrayList) {
        if (i == this.d) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((ebc) arrayList.get(i2)).H instanceof p39) {
                    ((p39) ((ebc) arrayList.get(i2)).H).c = i2;
                }
            }
            q39 f2 = q39.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = te4.g(((p39) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new jo7((byte) 13));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((p39) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = te4.g(((p39) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new dg2((byte) 5));
                    f2.l();
                    return;
                }
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, op7.F1);
        q39.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, op7.F1);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
