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
public final class k59 extends e implements gr7 {
    public static hd f;
    public qec a;
    public final ArrayList b;
    public oqa c;
    public int d;
    public boolean e;

    public k59() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    public static int Y(k59 k59Var) {
        return k59Var.currentAccount;
    }

    public static int Z(k59 k59Var) {
        return k59Var.currentAccount;
    }

    public static vsb a0(k59 k59Var) {
        return k59Var.resourceProvider;
    }

    public static void g0(Activity activity, int i, String str, n59 n59Var, vsb vsbVar, phc phcVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        int i2;
        String str2;
        int i3;
        ?? r10;
        e Q = LaunchActivity.Q();
        Activity X = gl.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof sra) && ((sra) Q.getFragmentView()).Q() > gl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        hd[] hdVarArr = new hd[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, vsbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, vsbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        if (n59Var == null && str == null) {
            i2 = 2131752632;
        } else {
            i2 = 2131752646;
        }
        String M0 = ue6.M0(i2, null);
        hd hdVar = alertDialog$Builder2.a;
        hdVar.S = M0;
        final a52 a52Var = new a52(activity, vsbVar);
        nv6.d0(i).O(gl.G0(), true);
        a52Var.setTextSize(1, 18.0f);
        if (n59Var == null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
        } else {
            str2 = n59Var.b;
        }
        a52Var.setText(str2);
        int i4 = zsb.j5;
        xtb.X(a52Var, i4, vsbVar);
        xtb.l(a52Var, 34, zsb.Oi, vsbVar);
        a52Var.setHintText(ue6.M0(2131752634, null));
        a52Var.setSingleLine(true);
        a52Var.setFocusable(true);
        xtb.F(a52Var, zsb.k6, zsb.l6, zsb.p7, vsbVar);
        a52Var.setImeOptions(6);
        a52Var.setBackgroundDrawable(null);
        a52Var.setPadding(0, 0, gl.M(42.0f), 0);
        a52Var.setFilters(new InputFilter[]{new pf6((byte) 1)});
        LinearLayout l = nf4.l(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        xtb.X(textView, i4, vsbVar);
        textView.setTextSize(1, 16.0f);
        if (n59Var == null && str == null) {
            i3 = 2131752633;
        } else {
            i3 = 2131752647;
        }
        textView.setText(ue6.M0(i3, null));
        frameLayout.addView(textView, rxe.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        xtb.X(textView2, zsb.q7, vsbVar);
        et2.q(16.0f, 1, 2131752635, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, rxe.e(-1, -2, 83));
        wu0 wu0Var = new wu0(r1, new ValueAnimator[1], textView2, textView, (byte) 16);
        Runnable[] runnableArr = {new xi8(wu0Var, (byte) 26)};
        a52Var.addTextChangedListener(new cz(textView2, runnableArr, false, (byte) 10));
        l.addView(frameLayout, rxe.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(a52Var, rxe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(l);
        hdVar.a = gl.M(292.0f);
        a52Var.setOnEditorActionListener(new h59(a52Var, i, n59Var, textView2, wu0Var, phcVar, hdVarArr, view));
        alertDialog$Builder2.j(ue6.M0(2131751311, null), new b36(a52Var, wu0Var, i, n59Var, textView2, phcVar));
        alertDialog$Builder2.g(ue6.M0(2131752562, null), new we8((byte) 16));
        if (z) {
            f = hdVar;
            r10 = 0;
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new u41(view, (byte) 2));
            f.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    a52 a52Var2 = a52Var;
                    switch (b) {
                        case 0:
                            a52Var2.requestFocus();
                            gl.F3(a52Var2);
                            return;
                        default:
                            a52Var2.requestFocus();
                            gl.F3(a52Var2);
                            return;
                    }
                }
            });
            f.q(250L);
        } else {
            r10 = 0;
            hdVar.P = new ul7(a52Var, (byte) 25);
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new pe8(a52Var, (byte) 4));
            hdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    a52 a52Var2 = a52Var;
                    switch (b) {
                        case 0:
                            a52Var2.requestFocus();
                            gl.F3(a52Var2);
                            return;
                        default:
                            a52Var2.requestFocus();
                            gl.F3(a52Var2);
                            return;
                    }
                }
            });
            hdVarArr[0].show();
        }
        hdVarArr[r10].k0 = r10;
        a52Var.setSelection(a52Var.getText().length());
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setTitle(ue6.M0(2131752656, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new is8(this, (byte) 6));
        nqa A = this.simpleActionBar.A();
        oqa a = A.a(1, 2131232124);
        this.c = a;
        a.setContentDescription(ue6.M0(2131751292, null));
        A.a(2, 2131232116).setContentDescription(ue6.M0(2131751555, null));
        h94 h94Var = new h94(context, null, (byte) 2);
        qec qecVar = new qec(this, new ihc(this) {
            public final k59 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                k59 k59Var = this.b;
                switch (b) {
                    case 0:
                        k59Var.e0((ArrayList) obj, (lec) obj2);
                        return;
                    default:
                        k59Var.i0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, new f59(this), new f59(this));
        this.a = qecVar;
        qecVar.x1();
        this.a.setSectionsDrawBackground(true);
        qec qecVar2 = this.a;
        qecVar2.g3.r = false;
        qecVar2.K1(new ihc(this) {
            public final k59 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                k59 k59Var = this.b;
                switch (b) {
                    case 0:
                        k59Var.e0((ArrayList) obj, (lec) obj2);
                        return;
                    default:
                        k59Var.i0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, false);
        h94Var.addView(this.a, rxe.c(-1.0f, -1));
        this.fragmentView = h94Var;
        return h94Var;
    }

    public final void d0() {
        this.b.clear();
        gl.e0(this.a, new mm0((byte) 23));
        this.simpleActionBar.M();
        this.a.F1(false);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qec qecVar;
        lec lecVar;
        if (i == kr7.F1 && (qecVar = this.a) != null && (lecVar = qecVar.g3) != null) {
            lecVar.O(true);
        }
    }

    public final void e0(ArrayList arrayList, lec lecVar) {
        String M0 = ue6.M0(2131752656, null);
        String M02 = ue6.M0(2131752643, null);
        cdc cdcVar = new cdc(2);
        cdcVar.m = M0;
        cdcVar.p = M02;
        cdcVar.n = "RestrictedEmoji";
        cdcVar.o = "📝";
        arrayList.add(cdcVar);
        lecVar.V();
        o59 f2 = o59.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (i2 == 0 && !"hello".equalsIgnoreCase(((n59) arrayList2.get(i4)).b)) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            if (i3 == 0 && !"away".equalsIgnoreCase(((n59) arrayList2.get(i4)).b)) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < fg7.s1(f2.a).l4.j2.f()) {
            cdc c = cdc.c(1, 2131232430, ue6.M0(2131752655, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = lecVar.M();
        ArrayList arrayList3 = o59.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            n59 n59Var = (n59) obj;
            cdc cdcVar2 = new cdc(16);
            cdcVar2.H = n59Var;
            cdcVar2.L(this.b.contains(Integer.valueOf(n59Var.a)));
            arrayList.add(cdcVar2);
        }
        lecVar.L();
        lecVar.U();
        arrayList.add(cdc.C(ue6.M0(2131752654, null)));
    }

    public final void f0(cdc cdcVar, View view) {
        if (cdcVar.d == 1) {
            g0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new ul7(this, (byte) 24));
        } else if (cdcVar.a == 16 && (cdcVar.H instanceof n59)) {
            if (!this.b.isEmpty()) {
                h0(cdcVar, view);
                return;
            }
            n59 n59Var = (n59) cdcVar.H;
            if (!n59Var.g) {
                Bundle j = rw6.j(5, "chatMode");
                j.putLong("user_id", getUserConfig().e());
                j.putString("quick_reply", n59Var.b);
                ov1 ov1Var = new ov1(j);
                ov1Var.Lb(n59Var.a);
                presentFragment(ov1Var);
            }
        }
    }

    @Override
    public final qb9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(cdc cdcVar, View view) {
        boolean z;
        n59 n59Var = (n59) cdcVar.H;
        j59 j59Var = (j59) view;
        Integer valueOf = Integer.valueOf(n59Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = n59Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.F1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(n59Var.a));
        cdcVar.e = contains2;
        j59Var.d.a(contains2, true);
        if (this.simpleActionBar.N() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            hqa hqaVar = this.simpleActionBar;
            if (isEmpty) {
                hqaVar.M();
            } else {
                hqaVar.g0();
            }
        }
        this.simpleActionBar.Z(Math.max(1, arrayList.size()), true);
        boolean z2 = false;
        if (arrayList.size() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            n59 c = o59.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !o59.g(c.b)) {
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
                if (((cdc) arrayList.get(i2)).H instanceof n59) {
                    ((n59) ((cdc) arrayList.get(i2)).H).c = i2;
                }
            }
            o59 f2 = o59.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = nf4.g(((n59) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new wp7((byte) 13));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((n59) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = nf4.g(((n59) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new ag2((byte) 5));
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
        getNotificationCenter().b(this, kr7.F1);
        o59.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, kr7.F1);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
