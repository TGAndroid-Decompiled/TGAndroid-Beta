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
public final class ri9 extends e implements f38 {
    public static ef f;
    public yuc a;
    public final ArrayList b;
    public c5b c;
    public int d;
    public boolean e;

    public ri9() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    public static int g0(ri9 ri9Var) {
        return ri9Var.currentAccount;
    }

    public static int h0(ri9 ri9Var) {
        return ri9Var.currentAccount;
    }

    public static h8c i0(ri9 ri9Var) {
        return ri9Var.resourceProvider;
    }

    public static void o0(Activity activity, int i, String str, ui9 ui9Var, h8c h8cVar, kyc kycVar) {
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
        if (R != null && (R.getFragmentView() instanceof i6b) && ((i6b) R.getFragmentView()).J() > cn.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        ef[] efVarArr = new ef[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        if (ui9Var == null && str == null) {
            i2 = 2131752602;
        } else {
            i2 = 2131752616;
        }
        String M0 = xo6.M0(i2, null);
        ef efVar = alertDialog$Builder2.a;
        efVar.V = M0;
        final r72 r72Var = new r72(activity, h8cVar);
        x57.e0(i).P(cn.H0(), true);
        r72Var.setTextSize(1, 18.0f);
        if (ui9Var == null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
        } else {
            str2 = ui9Var.b;
        }
        r72Var.setText(str2);
        int i4 = l8c.d5;
        n9c.X(r72Var, i4, h8cVar);
        n9c.l(r72Var, 34, l8c.Gi, h8cVar);
        r72Var.setHintText(xo6.M0(2131752604, null));
        r72Var.setSingleLine(true);
        r72Var.setFocusable(true);
        n9c.F(r72Var, l8c.e6, l8c.f6, l8c.j7, h8cVar);
        r72Var.setImeOptions(6);
        r72Var.setBackgroundDrawable(null);
        r72Var.setPadding(0, 0, cn.M(42.0f), 0);
        r72Var.setFilters(new InputFilter[]{new tp6((byte) 1)});
        LinearLayout m = rl4.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        n9c.X(textView, i4, h8cVar);
        textView.setTextSize(1, 16.0f);
        if (ui9Var == null && str == null) {
            i3 = 2131752603;
        } else {
            i3 = 2131752617;
        }
        textView.setText(xo6.M0(i3, null));
        frameLayout.addView(textView, mgf.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        n9c.X(textView2, l8c.k7, h8cVar);
        ax2.q(16.0f, 1, 2131752605, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, mgf.e(-1, -2, 83));
        gx0 gx0Var = new gx0(r1, new ValueAnimator[1], textView2, textView, (byte) 17);
        Runnable[] runnableArr = {new h99(gx0Var, (byte) 11)};
        r72Var.addTextChangedListener(new h10(textView2, runnableArr, false, (byte) 10));
        m.addView(frameLayout, mgf.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(r72Var, mgf.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(m);
        efVar.a = cn.M(292.0f);
        r72Var.setOnEditorActionListener(new oi9(r72Var, i, ui9Var, textView2, gx0Var, kycVar, efVarArr, view));
        alertDialog$Builder2.j(xo6.M0(2131751277, null), new ue6(r72Var, gx0Var, i, ui9Var, textView2, kycVar));
        alertDialog$Builder2.g(xo6.M0(2131752532, null), new qf8((byte) 25));
        if (z) {
            f = efVar;
            r10 = 0;
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new i71(view, (byte) 2));
            f.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    r72 r72Var2 = r72Var;
                    switch (b) {
                        case 0:
                            r72Var2.requestFocus();
                            cn.I3(r72Var2);
                            return;
                        default:
                            r72Var2.requestFocus();
                            cn.I3(r72Var2);
                            return;
                    }
                }
            });
            f.r(250L);
        } else {
            r10 = 0;
            efVar.S = new sj7(r72Var, (byte) 25);
            efVarArr[0] = efVar;
            efVar.setOnDismissListener(new fr8(r72Var, (byte) 4));
            efVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    r72 r72Var2 = r72Var;
                    switch (b) {
                        case 0:
                            r72Var2.requestFocus();
                            cn.I3(r72Var2);
                            return;
                        default:
                            r72Var2.requestFocus();
                            cn.I3(r72Var2);
                            return;
                    }
                }
            });
            efVarArr[0].show();
        }
        efVarArr[r10].n0 = r10;
        r72Var.setSelection(r72Var.getText().length());
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        this.simpleActionBar.setTitle(xo6.M0(2131752626, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 7));
        b5b B = this.simpleActionBar.B();
        c5b a = B.a(1, 2131232131);
        this.c = a;
        a.setContentDescription(xo6.M0(2131751258, null));
        B.a(2, 2131232123).setContentDescription(xo6.M0(2131751521, null));
        nf4 nf4Var = new nf4(context, null, (byte) 2);
        yuc yucVar = new yuc(this, new dyc(this) {
            public final ri9 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                ri9 ri9Var = this.b;
                switch (b) {
                    case 0:
                        ri9Var.m0((ArrayList) obj, (suc) obj2);
                        return;
                    default:
                        ri9Var.q0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, new mi9(this), new mi9(this));
        this.a = yucVar;
        yucVar.z1();
        this.a.setSectionsDrawBackground(true);
        yuc yucVar2 = this.a;
        yucVar2.j3.r = false;
        yucVar2.M1(new dyc(this) {
            public final ri9 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                ri9 ri9Var = this.b;
                switch (b) {
                    case 0:
                        ri9Var.m0((ArrayList) obj, (suc) obj2);
                        return;
                    default:
                        ri9Var.q0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, false);
        nf4Var.addView(this.a, mgf.c(-1.0f, -1));
        this.fragmentView = nf4Var;
        return nf4Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yuc yucVar;
        suc sucVar;
        if (i == j38.H1 && (yucVar = this.a) != null && (sucVar = yucVar.j3) != null) {
            sucVar.O(true);
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void l0() {
        this.b.clear();
        cn.e0(this.a, new ap0((byte) 22));
        this.simpleActionBar.L();
        this.a.H1(false);
    }

    public final void m0(ArrayList arrayList, suc sucVar) {
        String M0 = xo6.M0(2131752626, null);
        String M02 = xo6.M0(2131752613, null);
        htc htcVar = new htc(2);
        htcVar.m = M0;
        htcVar.p = M02;
        htcVar.n = "RestrictedEmoji";
        htcVar.o = "📝";
        arrayList.add(htcVar);
        sucVar.V();
        vi9 f2 = vi9.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (i2 == 0 && !"hello".equalsIgnoreCase(((ui9) arrayList2.get(i4)).b)) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            if (i3 == 0 && !"away".equalsIgnoreCase(((ui9) arrayList2.get(i4)).b)) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < pq7.v1(f2.a).r4.p2.f()) {
            htc c = htc.c(1, 2131232437, xo6.M0(2131752625, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = sucVar.M();
        ArrayList arrayList3 = vi9.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            ui9 ui9Var = (ui9) obj;
            htc htcVar2 = new htc(16);
            htcVar2.H = ui9Var;
            htcVar2.N(this.b.contains(Integer.valueOf(ui9Var.a)));
            arrayList.add(htcVar2);
        }
        sucVar.L();
        sucVar.U();
        arrayList.add(htc.E(xo6.M0(2131752624, null)));
    }

    public final void n0(htc htcVar, View view) {
        if (htcVar.d == 1) {
            o0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new sj7(this, (byte) 24));
        } else if (htcVar.a == 16 && (htcVar.H instanceof ui9)) {
            if (!this.b.isEmpty()) {
                p0(htcVar, view);
                return;
            }
            ui9 ui9Var = (ui9) htcVar.H;
            if (!ui9Var.g) {
                Bundle i = dg9.i(5, "chatMode");
                i.putLong("user_id", getUserConfig().e());
                i.putString("quick_reply", ui9Var.b);
                yx1 yx1Var = new yx1(i);
                yx1Var.Vb(ui9Var.a);
                presentFragment(yx1Var);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, j38.H1);
        vi9.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.H1);
        super.onFragmentDestroy();
    }

    public final void p0(htc htcVar, View view) {
        boolean z;
        ui9 ui9Var = (ui9) htcVar.H;
        qi9 qi9Var = (qi9) view;
        Integer valueOf = Integer.valueOf(ui9Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = ui9Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.H1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(ui9Var.a));
        htcVar.e = contains2;
        qi9Var.d.a(contains2, true);
        if (this.simpleActionBar.M() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            v4b v4bVar = this.simpleActionBar;
            if (isEmpty) {
                v4bVar.L();
            } else {
                v4bVar.f0();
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
            ui9 c = vi9.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !vi9.g(c.b)) {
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
                if (((htc) arrayList.get(i2)).H instanceof ui9) {
                    ((ui9) ((htc) arrayList.get(i2)).H).c = i2;
                }
            }
            vi9 f2 = vi9.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = yz6.e(((ui9) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new wv7((byte) 18));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((ui9) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLMethod_messages_reorderQuickReplies tLMethod_messages_reorderQuickReplies = new TLMethod_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = yz6.e(((ui9) arrayList2.get(i5)).a, i5, 1, tLMethod_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tLMethod_messages_reorderQuickReplies, new lj2((byte) 5));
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
