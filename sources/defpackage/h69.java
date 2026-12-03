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
public final class h69 extends e implements as7 {
    public static qd f;
    public qfc a;
    public final ArrayList b;
    public ira c;
    public int d;
    public boolean e;

    public h69() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    public static int Z(h69 h69Var) {
        return h69Var.currentAccount;
    }

    public static int a0(h69 h69Var) {
        return h69Var.currentAccount;
    }

    public static stb b0(h69 h69Var) {
        return h69Var.resourceProvider;
    }

    public static void h0(Activity activity, int i, String str, k69 k69Var, stb stbVar, qic qicVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        int i2;
        String str2;
        int i3;
        ?? r10;
        e Q = LaunchActivity.Q();
        Activity X = pl.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof psa) && ((psa) Q.getFragmentView()).R() > pl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        qd[] qdVarArr = new qd[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, stbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        if (k69Var == null && str == null) {
            i2 = 2131752632;
        } else {
            i2 = 2131752646;
        }
        String M0 = qf6.M0(i2, null);
        qd qdVar = alertDialog$Builder2.a;
        qdVar.S = M0;
        final o52 o52Var = new o52(activity, stbVar);
        iw6.d0(i).O(pl.G0(), true);
        o52Var.setTextSize(1, 18.0f);
        if (k69Var == null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
        } else {
            str2 = k69Var.b;
        }
        o52Var.setText(str2);
        int i4 = wtb.j5;
        uub.X(o52Var, i4, stbVar);
        uub.l(o52Var, 34, wtb.Oi, stbVar);
        o52Var.setHintText(qf6.M0(2131752634, null));
        o52Var.setSingleLine(true);
        o52Var.setFocusable(true);
        uub.F(o52Var, wtb.k6, wtb.l6, wtb.p7, stbVar);
        o52Var.setImeOptions(6);
        o52Var.setBackgroundDrawable(null);
        o52Var.setPadding(0, 0, pl.M(42.0f), 0);
        o52Var.setFilters(new InputFilter[]{new lg6((byte) 1)});
        LinearLayout l = zt2.l(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        uub.X(textView, i4, stbVar);
        textView.setTextSize(1, 16.0f);
        if (k69Var == null && str == null) {
            i3 = 2131752633;
        } else {
            i3 = 2131752647;
        }
        textView.setText(qf6.M0(i3, null));
        frameLayout.addView(textView, sye.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        uub.X(textView2, wtb.q7, stbVar);
        zt2.q(16.0f, 1, 2131752635, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, sye.e(-1, -2, 83));
        jv0 jv0Var = new jv0(r1, new ValueAnimator[1], textView2, textView, (byte) 16);
        Runnable[] runnableArr = {new rj8(jv0Var, (byte) 26)};
        o52Var.addTextChangedListener(new qz(textView2, runnableArr, false, (byte) 10));
        l.addView(frameLayout, sye.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(o52Var, sye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(l);
        qdVar.a = pl.M(292.0f);
        o52Var.setOnEditorActionListener(new e69(o52Var, i, k69Var, textView2, jv0Var, qicVar, qdVarArr, view));
        alertDialog$Builder2.j(qf6.M0(2131751311, null), new x36(o52Var, jv0Var, i, k69Var, textView2, qicVar));
        alertDialog$Builder2.g(qf6.M0(2131752562, null), new zf8((byte) 15));
        if (z) {
            f = qdVar;
            r10 = 0;
            qdVarArr[0] = qdVar;
            qdVar.setOnDismissListener(new h51(view, (byte) 2));
            f.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    o52 o52Var2 = o52Var;
                    switch (b) {
                        case 0:
                            o52Var2.requestFocus();
                            pl.G3(o52Var2);
                            return;
                        default:
                            o52Var2.requestFocus();
                            pl.G3(o52Var2);
                            return;
                    }
                }
            });
            f.q(250L);
        } else {
            r10 = 0;
            qdVar.P = new lm7(o52Var, (byte) 25);
            qdVarArr[0] = qdVar;
            qdVar.setOnDismissListener(new jf8(o52Var, (byte) 4));
            qdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    o52 o52Var2 = o52Var;
                    switch (b) {
                        case 0:
                            o52Var2.requestFocus();
                            pl.G3(o52Var2);
                            return;
                        default:
                            o52Var2.requestFocus();
                            pl.G3(o52Var2);
                            return;
                    }
                }
            });
            qdVarArr[0].show();
        }
        qdVarArr[r10].k0 = r10;
        o52Var.setSelection(o52Var.getText().length());
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ee0(false));
        this.simpleActionBar.setTitle(qf6.M0(2131752656, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 6));
        hra z = this.simpleActionBar.z();
        ira a = z.a(1, 2131232124);
        this.c = a;
        a.setContentDescription(qf6.M0(2131751292, null));
        z.a(2, 2131232116).setContentDescription(qf6.M0(2131751555, null));
        ca4 ca4Var = new ca4(context, null, (byte) 2);
        qfc qfcVar = new qfc(this, new jic(this) {
            public final h69 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                h69 h69Var = this.b;
                switch (b) {
                    case 0:
                        h69Var.f0((ArrayList) obj, (lfc) obj2);
                        return;
                    default:
                        h69Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, new c69(this), new c69(this));
        this.a = qfcVar;
        qfcVar.y1();
        this.a.setSectionsDrawBackground(true);
        qfc qfcVar2 = this.a;
        qfcVar2.g3.r = false;
        qfcVar2.L1(new jic(this) {
            public final h69 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                h69 h69Var = this.b;
                switch (b) {
                    case 0:
                        h69Var.f0((ArrayList) obj, (lfc) obj2);
                        return;
                    default:
                        h69Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, false);
        ca4Var.addView(this.a, sye.c(-1.0f, -1));
        this.fragmentView = ca4Var;
        return ca4Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qfc qfcVar;
        lfc lfcVar;
        if (i == es7.F1 && (qfcVar = this.a) != null && (lfcVar = qfcVar.g3) != null) {
            lfcVar.O(true);
        }
    }

    public final void e0() {
        this.b.clear();
        pl.e0(this.a, new zm0((byte) 23));
        this.simpleActionBar.L();
        this.a.G1(false);
    }

    public final void f0(ArrayList arrayList, lfc lfcVar) {
        String M0 = qf6.M0(2131752656, null);
        String M02 = qf6.M0(2131752643, null);
        cec cecVar = new cec(2);
        cecVar.m = M0;
        cecVar.p = M02;
        cecVar.n = "RestrictedEmoji";
        cecVar.o = "📝";
        arrayList.add(cecVar);
        lfcVar.V();
        l69 f2 = l69.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (i2 == 0 && !"hello".equalsIgnoreCase(((k69) arrayList2.get(i4)).b)) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            if (i3 == 0 && !"away".equalsIgnoreCase(((k69) arrayList2.get(i4)).b)) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < ah7.s1(f2.a).n4.k2.f()) {
            cec c = cec.c(1, 2131232430, qf6.M0(2131752655, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = lfcVar.M();
        ArrayList arrayList3 = l69.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            k69 k69Var = (k69) obj;
            cec cecVar2 = new cec(16);
            cecVar2.H = k69Var;
            cecVar2.M(this.b.contains(Integer.valueOf(k69Var.a)));
            arrayList.add(cecVar2);
        }
        lfcVar.L();
        lfcVar.U();
        arrayList.add(cec.D(qf6.M0(2131752654, null)));
    }

    public final void g0(cec cecVar, View view) {
        if (cecVar.d == 1) {
            h0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new lm7(this, (byte) 24));
        } else if (cecVar.a == 16 && (cecVar.H instanceof k69)) {
            if (!this.b.isEmpty()) {
                i0(cecVar, view);
                return;
            }
            k69 k69Var = (k69) cecVar.H;
            if (!k69Var.g) {
                Bundle j = x07.j(5, "chatMode");
                j.putLong("user_id", getUserConfig().e());
                j.putString("quick_reply", k69Var.b);
                cw1 cw1Var = new cw1(j);
                cw1Var.Mb(k69Var.a);
                presentFragment(cw1Var);
            }
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i0(cec cecVar, View view) {
        boolean z;
        k69 k69Var = (k69) cecVar.H;
        g69 g69Var = (g69) view;
        Integer valueOf = Integer.valueOf(k69Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = k69Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.G1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(k69Var.a));
        cecVar.e = contains2;
        g69Var.d.a(contains2, true);
        if (this.simpleActionBar.M() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            bra braVar = this.simpleActionBar;
            if (isEmpty) {
                braVar.L();
            } else {
                braVar.f0();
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
            k69 c = l69.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !l69.g(c.b)) {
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
                if (((cec) arrayList.get(i2)).H instanceof k69) {
                    ((k69) ((cec) arrayList.get(i2)).H).c = i2;
                }
            }
            l69 f2 = l69.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = en4.g(((k69) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new pq7((byte) 13));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((k69) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = en4.g(((k69) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new og2((byte) 5));
                    f2.l();
                    return;
                }
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, es7.F1);
        l69.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, es7.F1);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
