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
import org.telegram.tlgen.TLMethod_messages_reorderQuickReplies;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rh9 extends e implements r28 {
    public static ef f;
    public ptc a;
    public final ArrayList b;
    public c4b c;
    public int d;
    public boolean e;

    public rh9() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    public static int g0(rh9 rh9Var) {
        return rh9Var.currentAccount;
    }

    public static int h0(rh9 rh9Var) {
        return rh9Var.currentAccount;
    }

    public static z6c i0(rh9 rh9Var) {
        return rh9Var.resourceProvider;
    }

    public static void o0(Activity activity, int i, String str, uh9 uh9Var, z6c z6cVar, cxc cxcVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        int i2;
        String str2;
        int i3;
        ?? r10;
        e R = LaunchActivity.R();
        Activity X = cn.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (R != null && (R.getFragmentView() instanceof j5b) && ((j5b) R.getFragmentView()).J() > cn.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        ef[] efVarArr = new ef[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        if (uh9Var == null && str == null) {
            i2 = 2131752602;
        } else {
            i2 = 2131752616;
        }
        String M0 = uo6.M0(i2, null);
        ef efVar = alertDialog$Builder2.a;
        efVar.V = M0;
        final p72 p72Var = new p72(activity, z6cVar);
        i57.e0(i).P(cn.H0(), true);
        p72Var.setTextSize(1, 18.0f);
        if (uh9Var == null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
        } else {
            str2 = uh9Var.b;
        }
        p72Var.setText(str2);
        int i4 = d7c.d5;
        f8c.X(p72Var, i4, z6cVar);
        f8c.l(p72Var, 34, d7c.Gi, z6cVar);
        p72Var.setHintText(uo6.M0(2131752604, null));
        p72Var.setSingleLine(true);
        p72Var.setFocusable(true);
        f8c.F(p72Var, d7c.e6, d7c.f6, d7c.j7, z6cVar);
        p72Var.setImeOptions(6);
        p72Var.setBackgroundDrawable(null);
        p72Var.setPadding(0, 0, cn.M(42.0f), 0);
        p72Var.setFilters(new InputFilter[]{new qp6((byte) 1)});
        LinearLayout m = pl4.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        f8c.X(textView, i4, z6cVar);
        textView.setTextSize(1, 16.0f);
        if (uh9Var == null && str == null) {
            i3 = 2131752603;
        } else {
            i3 = 2131752617;
        }
        textView.setText(uo6.M0(i3, null));
        frameLayout.addView(textView, eff.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        f8c.X(textView2, d7c.k7, z6cVar);
        yw2.q(16.0f, 1, 2131752605, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, eff.e(-1, -2, 83));
        fx0 fx0Var = new fx0(r1, new ValueAnimator[1], textView2, textView, (byte) 17);
        Runnable[] runnableArr = {new s69(fx0Var, (byte) 13)};
        p72Var.addTextChangedListener(new h10(textView2, runnableArr, false, (byte) 10));
        m.addView(frameLayout, eff.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(p72Var, eff.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(m);
        efVar.a = cn.M(292.0f);
        p72Var.setOnEditorActionListener(new oh9(p72Var, i, uh9Var, textView2, fx0Var, cxcVar, efVarArr, view));
        alertDialog$Builder2.j(uo6.M0(2131751277, null), new wc6(p72Var, fx0Var, i, uh9Var, textView2, cxcVar));
        alertDialog$Builder2.g(uo6.M0(2131752532, null), new qe8((byte) 25));
        if (z) {
            f = efVar;
            r10 = 0;
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new g71(view, (byte) 2));
            f.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    p72 p72Var2 = p72Var;
                    switch (b) {
                        case 0:
                            p72Var2.requestFocus();
                            cn.I3(p72Var2);
                            return;
                        default:
                            p72Var2.requestFocus();
                            cn.I3(p72Var2);
                            return;
                    }
                }
            });
            f.r(250L);
        } else {
            r10 = 0;
            efVar.S = new bi7(p72Var, (byte) 26);
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new fq8(p72Var, (byte) 4));
            efVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    p72 p72Var2 = p72Var;
                    switch (b) {
                        case 0:
                            p72Var2.requestFocus();
                            cn.I3(p72Var2);
                            return;
                        default:
                            p72Var2.requestFocus();
                            cn.I3(p72Var2);
                            return;
                    }
                }
            });
            efVarArr[0].show();
        }
        efVarArr[r10].n0 = r10;
        p72Var.setSelection(p72Var.getText().length());
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        this.simpleActionBar.setTitle(uo6.M0(2131752626, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 6));
        b4b C = this.simpleActionBar.C();
        c4b a = C.a(1, 2131232131);
        this.c = a;
        a.setContentDescription(uo6.M0(2131751258, null));
        C.a(2, 2131232123).setContentDescription(uo6.M0(2131751521, null));
        lf4 lf4Var = new lf4(context, null, (byte) 2);
        ptc ptcVar = new ptc(this, new vwc(this) {
            public final rh9 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                rh9 rh9Var = this.b;
                switch (b) {
                    case 0:
                        rh9Var.m0((ArrayList) obj, (jtc) obj2);
                        return;
                    default:
                        rh9Var.q0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, new mh9(this), new mh9(this));
        this.a = ptcVar;
        ptcVar.z1();
        this.a.setSectionsDrawBackground(true);
        ptc ptcVar2 = this.a;
        ptcVar2.j3.r = false;
        ptcVar2.N1(new vwc(this) {
            public final rh9 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                rh9 rh9Var = this.b;
                switch (b) {
                    case 0:
                        rh9Var.m0((ArrayList) obj, (jtc) obj2);
                        return;
                    default:
                        rh9Var.q0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, false);
        lf4Var.addView(this.a, eff.c(-1.0f, -1));
        this.fragmentView = lf4Var;
        return lf4Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ptc ptcVar;
        jtc jtcVar;
        if (i == v28.H1 && (ptcVar = this.a) != null && (jtcVar = ptcVar.j3) != null) {
            jtcVar.O(true);
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        this.b.clear();
        cn.e0(this.a, new zo0((byte) 22));
        this.simpleActionBar.M();
        this.a.I1(false);
    }

    public final void m0(ArrayList arrayList, jtc jtcVar) {
        String M0 = uo6.M0(2131752626, null);
        String M02 = uo6.M0(2131752613, null);
        yrc yrcVar = new yrc(2);
        yrcVar.m = M0;
        yrcVar.p = M02;
        yrcVar.n = "RestrictedEmoji";
        yrcVar.o = "📝";
        arrayList.add(yrcVar);
        jtcVar.V();
        vh9 f2 = vh9.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (i2 == 0 && !"hello".equalsIgnoreCase(((uh9) arrayList2.get(i4)).b)) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            if (i3 == 0 && !"away".equalsIgnoreCase(((uh9) arrayList2.get(i4)).b)) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < cq7.w1(f2.a).r4.p2.f()) {
            yrc c = yrc.c(1, 2131232437, uo6.M0(2131752625, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = jtcVar.M();
        ArrayList arrayList3 = vh9.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            uh9 uh9Var = (uh9) obj;
            yrc yrcVar2 = new yrc(16);
            yrcVar2.H = uh9Var;
            yrcVar2.N(this.b.contains(Integer.valueOf(uh9Var.a)));
            arrayList.add(yrcVar2);
        }
        jtcVar.L();
        jtcVar.U();
        arrayList.add(yrc.E(uo6.M0(2131752624, null)));
    }

    public final void n0(yrc yrcVar, View view) {
        if (yrcVar.d == 1) {
            o0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new bi7(this, (byte) 25));
        } else if (yrcVar.a == 16 && (yrcVar.H instanceof uh9)) {
            if (!this.b.isEmpty()) {
                p0(yrcVar, view);
                return;
            }
            uh9 uh9Var = (uh9) yrcVar.H;
            if (!uh9Var.g) {
                Bundle i = hd9.i(5, "chatMode");
                i.putLong("user_id", getUserConfig().e());
                i.putString("quick_reply", uh9Var.b);
                wx1 wx1Var = new wx1(i);
                wx1Var.Wb(uh9Var.a);
                presentFragment(wx1Var);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v28.H1);
        vh9.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.H1);
        super.onFragmentDestroy();
    }

    public final void p0(yrc yrcVar, View view) {
        boolean z;
        uh9 uh9Var = (uh9) yrcVar.H;
        qh9 qh9Var = (qh9) view;
        Integer valueOf = Integer.valueOf(uh9Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = uh9Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.I1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(uh9Var.a));
        yrcVar.e = contains2;
        qh9Var.d.a(contains2, true);
        if (this.simpleActionBar.N() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            v3b v3bVar = this.simpleActionBar;
            if (isEmpty) {
                v3bVar.M();
            } else {
                v3bVar.g0();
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
            uh9 c = vh9.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !vh9.g(c.b)) {
                z2 = true;
            }
            z = z2;
        }
        if (this.e != z) {
            this.e = z;
            this.c.Y(z, true);
        }
    }

    public final void q0(int i, ArrayList arrayList) {
        if (i == this.d) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((yrc) arrayList.get(i2)).H instanceof uh9) {
                    ((uh9) ((yrc) arrayList.get(i2)).H).c = i2;
                }
            }
            vh9 f2 = vh9.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = jz6.f(((uh9) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new iv7((byte) 18));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((uh9) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLMethod_messages_reorderQuickReplies tLMethod_messages_reorderQuickReplies = new TLMethod_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = jz6.f(((uh9) arrayList2.get(i5)).a, i5, 1, tLMethod_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tLMethod_messages_reorderQuickReplies, new jj2((byte) 5));
                    f2.l();
                    return;
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
