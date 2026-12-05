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
public final class q79 extends e implements nt7 {
    public static qd f;
    public fhc a;
    public final ArrayList b;
    public usa c;
    public int d;
    public boolean e;

    public q79() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    public static int Z(q79 q79Var) {
        return q79Var.currentAccount;
    }

    public static int a0(q79 q79Var) {
        return q79Var.currentAccount;
    }

    public static hvb b0(q79 q79Var) {
        return q79Var.resourceProvider;
    }

    public static void h0(Activity activity, int i, String str, t79 t79Var, hvb hvbVar, fkc fkcVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        int i2;
        String str2;
        int i3;
        ?? r9;
        e Q = LaunchActivity.Q();
        Activity X = pl.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof bua) && ((bua) Q.getFragmentView()).R() > pl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        qd[] qdVarArr = new qd[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        if (t79Var == null && str == null) {
            i2 = 2131752632;
        } else {
            i2 = 2131752646;
        }
        String M0 = ag6.M0(i2, null);
        qd qdVar = alertDialog$Builder2.a;
        qdVar.S = M0;
        final n52 n52Var = new n52(activity, hvbVar);
        sw6.d0(i).O(pl.G0(), true);
        n52Var.setTextSize(1, 18.0f);
        if (t79Var == null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
        } else {
            str2 = t79Var.b;
        }
        n52Var.setText(str2);
        int i4 = lvb.j5;
        jwb.X(n52Var, i4, hvbVar);
        jwb.l(n52Var, 34, lvb.Oi, hvbVar);
        n52Var.setHintText(ag6.M0(2131752634, null));
        n52Var.setSingleLine(true);
        n52Var.setFocusable(true);
        jwb.F(n52Var, lvb.k6, lvb.l6, lvb.p7, hvbVar);
        n52Var.setImeOptions(6);
        n52Var.setBackgroundDrawable(null);
        n52Var.setPadding(0, 0, pl.M(42.0f), 0);
        n52Var.setFilters(new InputFilter[]{new vg6((byte) 1)});
        LinearLayout l = tg4.l(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        jwb.X(textView, i4, hvbVar);
        textView.setTextSize(1, 16.0f);
        if (t79Var == null && str == null) {
            i3 = 2131752633;
        } else {
            i3 = 2131752647;
        }
        textView.setText(ag6.M0(i3, null));
        frameLayout.addView(textView, j0f.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        jwb.X(textView2, lvb.q7, hvbVar);
        zt2.q(16.0f, 1, 2131752635, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, j0f.e(-1, -2, 83));
        jv0 jv0Var = new jv0(r1, new ValueAnimator[1], textView2, textView, (byte) 17);
        Runnable[] runnableArr = {new l79(jv0Var, (byte) 0)};
        n52Var.addTextChangedListener(new qz(textView2, runnableArr, false, (byte) 10));
        l.addView(frameLayout, j0f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(n52Var, j0f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(l);
        qdVar.a = pl.M(292.0f);
        n52Var.setOnEditorActionListener(new n79(n52Var, i, t79Var, textView2, jv0Var, fkcVar, qdVarArr, view));
        alertDialog$Builder2.j(ag6.M0(2131751311, null), new g46(n52Var, jv0Var, i, t79Var, textView2, fkcVar));
        alertDialog$Builder2.g(ag6.M0(2131752562, null), new ab8((byte) 20));
        if (z) {
            f = qdVar;
            r9 = 0;
            qdVarArr[0] = qdVar;
            qdVar.setOnDismissListener(new h51(view, (byte) 2));
            f.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    n52 n52Var2 = n52Var;
                    switch (b) {
                        case 0:
                            n52Var2.requestFocus();
                            pl.G3(n52Var2);
                            return;
                        default:
                            n52Var2.requestFocus();
                            pl.G3(n52Var2);
                            return;
                    }
                }
            });
            f.q(250L);
        } else {
            r9 = 0;
            qdVar.P = new wm7(n52Var, (byte) 24);
            qdVarArr[0] = qdVar;
            qdVar.setOnDismissListener(new rg8(n52Var, (byte) 4));
            qdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    n52 n52Var2 = n52Var;
                    switch (b) {
                        case 0:
                            n52Var2.requestFocus();
                            pl.G3(n52Var2);
                            return;
                        default:
                            n52Var2.requestFocus();
                            pl.G3(n52Var2);
                            return;
                    }
                }
            });
            qdVarArr[0].show();
        }
        qdVarArr[r9].k0 = r9;
        n52Var.setSelection(n52Var.getText().length());
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ee0(false));
        this.simpleActionBar.setTitle(ag6.M0(2131752656, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 6));
        tsa z = this.simpleActionBar.z();
        usa a = z.a(1, 2131232124);
        this.c = a;
        a.setContentDescription(ag6.M0(2131751292, null));
        z.a(2, 2131232116).setContentDescription(ag6.M0(2131751555, null));
        ba4 ba4Var = new ba4(context, null, (byte) 2);
        fhc fhcVar = new fhc(this, new yjc(this) {
            public final q79 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                q79 q79Var = this.b;
                switch (b) {
                    case 0:
                        q79Var.f0((ArrayList) obj, (ahc) obj2);
                        return;
                    default:
                        q79Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, new k79(this), new k79(this));
        this.a = fhcVar;
        fhcVar.x1();
        this.a.setSectionsDrawBackground(true);
        fhc fhcVar2 = this.a;
        fhcVar2.g3.r = false;
        fhcVar2.K1(new yjc(this) {
            public final q79 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                q79 q79Var = this.b;
                switch (b) {
                    case 0:
                        q79Var.f0((ArrayList) obj, (ahc) obj2);
                        return;
                    default:
                        q79Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, false);
        ba4Var.addView(this.a, j0f.c(-1.0f, -1));
        this.fragmentView = ba4Var;
        return ba4Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fhc fhcVar;
        ahc ahcVar;
        if (i == rt7.H1 && (fhcVar = this.a) != null && (ahcVar = fhcVar.g3) != null) {
            ahcVar.O(true);
        }
    }

    public final void e0() {
        this.b.clear();
        pl.e0(this.a, new zm0((byte) 23));
        this.simpleActionBar.L();
        this.a.F1(false);
    }

    public final void f0(ArrayList arrayList, ahc ahcVar) {
        String M0 = ag6.M0(2131752656, null);
        String M02 = ag6.M0(2131752643, null);
        rfc rfcVar = new rfc(2);
        rfcVar.m = M0;
        rfcVar.p = M02;
        rfcVar.n = "RestrictedEmoji";
        rfcVar.o = "📝";
        arrayList.add(rfcVar);
        ahcVar.V();
        u79 f2 = u79.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (i2 == 0 && !"hello".equalsIgnoreCase(((t79) arrayList2.get(i4)).b)) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            if (i3 == 0 && !"away".equalsIgnoreCase(((t79) arrayList2.get(i4)).b)) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < kh7.s1(f2.a).n4.l2.f()) {
            rfc c = rfc.c(1, 2131232430, ag6.M0(2131752655, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = ahcVar.M();
        ArrayList arrayList3 = u79.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            t79 t79Var = (t79) obj;
            rfc rfcVar2 = new rfc(16);
            rfcVar2.H = t79Var;
            rfcVar2.M(this.b.contains(Integer.valueOf(t79Var.a)));
            arrayList.add(rfcVar2);
        }
        ahcVar.L();
        ahcVar.U();
        arrayList.add(rfc.D(ag6.M0(2131752654, null)));
    }

    public final void g0(rfc rfcVar, View view) {
        if (rfcVar.d == 1) {
            h0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new wm7(this, (byte) 23));
        } else if (rfcVar.a == 16 && (rfcVar.H instanceof t79)) {
            if (!this.b.isEmpty()) {
                i0(rfcVar, view);
                return;
            }
            t79 t79Var = (t79) rfcVar.H;
            if (!t79Var.g) {
                Bundle j = wx6.j(5, "chatMode");
                j.putLong("user_id", getUserConfig().e());
                j.putString("quick_reply", t79Var.b);
                bw1 bw1Var = new bw1(j);
                bw1Var.Nb(t79Var.a);
                presentFragment(bw1Var);
            }
        }
    }

    @Override
    public final td9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i0(rfc rfcVar, View view) {
        boolean z;
        t79 t79Var = (t79) rfcVar.H;
        p79 p79Var = (p79) view;
        Integer valueOf = Integer.valueOf(t79Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = t79Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.F1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(t79Var.a));
        rfcVar.e = contains2;
        p79Var.d.a(contains2, true);
        if (this.simpleActionBar.M() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            nsa nsaVar = this.simpleActionBar;
            if (isEmpty) {
                nsaVar.L();
            } else {
                nsaVar.f0();
            }
        }
        this.simpleActionBar.Y(Math.max(1, arrayList.size()), true);
        boolean z2 = false;
        if (arrayList.size() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            t79 c = u79.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !u79.g(c.b)) {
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
                if (((rfc) arrayList.get(i2)).H instanceof t79) {
                    ((t79) ((rfc) arrayList.get(i2)).H).c = i2;
                }
            }
            u79 f2 = u79.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = tg4.g(((t79) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new cr7((byte) 13));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((t79) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = tg4.g(((t79) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new ng2((byte) 5));
                    f2.l();
                    return;
                }
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, rt7.H1);
        u79.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, rt7.H1);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
