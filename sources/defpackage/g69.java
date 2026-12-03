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
public final class g69 extends e implements zr7 {
    public static pd f;
    public pfc a;
    public final ArrayList b;
    public hra c;
    public int d;
    public boolean e;

    public g69() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    public static int Z(g69 g69Var) {
        return g69Var.currentAccount;
    }

    public static int a0(g69 g69Var) {
        return g69Var.currentAccount;
    }

    public static rtb b0(g69 g69Var) {
        return g69Var.resourceProvider;
    }

    public static void h0(Activity activity, int i, String str, j69 j69Var, rtb rtbVar, pic picVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        int i2;
        String str2;
        int i3;
        ?? r11;
        e Q = LaunchActivity.Q();
        Activity X = ol.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof osa) && ((osa) Q.getFragmentView()).R() > ol.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        pd[] pdVarArr = new pd[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        if (j69Var == null && str == null) {
            i2 = 2131752632;
        } else {
            i2 = 2131752646;
        }
        String M0 = of6.M0(i2, null);
        pd pdVar = alertDialog$Builder2.a;
        pdVar.S = M0;
        final n52 n52Var = new n52(activity, rtbVar);
        gw6.d0(i).O(ol.G0(), true);
        n52Var.setTextSize(1, 18.0f);
        if (j69Var == null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
        } else {
            str2 = j69Var.b;
        }
        n52Var.setText(str2);
        int i4 = wtb.j5;
        uub.X(n52Var, i4, rtbVar);
        uub.l(n52Var, 34, wtb.Oi, rtbVar);
        n52Var.setHintText(of6.M0(2131752634, null));
        n52Var.setSingleLine(true);
        n52Var.setFocusable(true);
        uub.F(n52Var, wtb.k6, wtb.l6, wtb.p7, rtbVar);
        n52Var.setImeOptions(6);
        n52Var.setBackgroundDrawable(null);
        n52Var.setPadding(0, 0, ol.M(42.0f), 0);
        n52Var.setFilters(new InputFilter[]{new jg6((byte) 1)});
        LinearLayout m = wt2.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        uub.X(textView, i4, rtbVar);
        textView.setTextSize(1, 16.0f);
        if (j69Var == null && str == null) {
            i3 = 2131752633;
        } else {
            i3 = 2131752647;
        }
        textView.setText(of6.M0(i3, null));
        frameLayout.addView(textView, sye.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        uub.X(textView2, wtb.q7, rtbVar);
        wt2.r(16.0f, 1, 2131752635, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, sye.e(-1, -2, 83));
        iv0 iv0Var = new iv0(r1, new ValueAnimator[1], textView2, textView, (byte) 16);
        Runnable[] runnableArr = {new qj8(iv0Var, (byte) 25)};
        n52Var.addTextChangedListener(new pz(textView2, runnableArr, false, (byte) 10));
        m.addView(frameLayout, sye.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(n52Var, sye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(m);
        pdVar.a = ol.M(292.0f);
        n52Var.setOnEditorActionListener(new d69(n52Var, i, j69Var, textView2, iv0Var, picVar, pdVarArr, view));
        alertDialog$Builder2.j(of6.M0(2131751311, null), new v36(n52Var, iv0Var, i, j69Var, textView2, picVar));
        alertDialog$Builder2.g(of6.M0(2131752562, null), new yf8((byte) 15));
        if (z) {
            f = pdVar;
            r11 = 0;
            pdVarArr[0] = pdVar;
            pdVar.setOnDismissListener(new g51(view, (byte) 2));
            f.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    n52 n52Var2 = n52Var;
                    switch (b) {
                        case 0:
                            n52Var2.requestFocus();
                            ol.F3(n52Var2);
                            return;
                        default:
                            n52Var2.requestFocus();
                            ol.F3(n52Var2);
                            return;
                    }
                }
            });
            f.q(250L);
        } else {
            r11 = 0;
            pdVar.P = new km7(n52Var, (byte) 25);
            pdVarArr[0] = pdVar;
            pdVar.setOnDismissListener(new if8(n52Var, (byte) 4));
            pdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    n52 n52Var2 = n52Var;
                    switch (b) {
                        case 0:
                            n52Var2.requestFocus();
                            ol.F3(n52Var2);
                            return;
                        default:
                            n52Var2.requestFocus();
                            ol.F3(n52Var2);
                            return;
                    }
                }
            });
            pdVarArr[0].show();
        }
        pdVarArr[r11].k0 = r11;
        n52Var.setSelection(n52Var.getText().length());
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new de0(false));
        this.simpleActionBar.setTitle(of6.M0(2131752656, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new at8(this, (byte) 6));
        gra z = this.simpleActionBar.z();
        hra a = z.a(1, 2131232124);
        this.c = a;
        a.setContentDescription(of6.M0(2131751292, null));
        z.a(2, 2131232116).setContentDescription(of6.M0(2131751555, null));
        ba4 ba4Var = new ba4(context, null, (byte) 2);
        pfc pfcVar = new pfc(this, new iic(this) {
            public final g69 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                g69 g69Var = this.b;
                switch (b) {
                    case 0:
                        g69Var.f0((ArrayList) obj, (kfc) obj2);
                        return;
                    default:
                        g69Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, new b69(this), new b69(this));
        this.a = pfcVar;
        pfcVar.y1();
        this.a.setSectionsDrawBackground(true);
        pfc pfcVar2 = this.a;
        pfcVar2.g3.r = false;
        pfcVar2.L1(new iic(this) {
            public final g69 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                g69 g69Var = this.b;
                switch (b) {
                    case 0:
                        g69Var.f0((ArrayList) obj, (kfc) obj2);
                        return;
                    default:
                        g69Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, false);
        ba4Var.addView(this.a, sye.c(-1.0f, -1));
        this.fragmentView = ba4Var;
        return ba4Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pfc pfcVar;
        kfc kfcVar;
        if (i == ds7.F1 && (pfcVar = this.a) != null && (kfcVar = pfcVar.g3) != null) {
            kfcVar.O(true);
        }
    }

    public final void e0() {
        this.b.clear();
        ol.e0(this.a, new ym0((byte) 23));
        this.simpleActionBar.M();
        this.a.G1(false);
    }

    public final void f0(ArrayList arrayList, kfc kfcVar) {
        String M0 = of6.M0(2131752656, null);
        String M02 = of6.M0(2131752643, null);
        bec becVar = new bec(2);
        becVar.m = M0;
        becVar.p = M02;
        becVar.n = "RestrictedEmoji";
        becVar.o = "📝";
        arrayList.add(becVar);
        kfcVar.V();
        k69 f2 = k69.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (i2 == 0 && !"hello".equalsIgnoreCase(((j69) arrayList2.get(i4)).b)) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            if (i3 == 0 && !"away".equalsIgnoreCase(((j69) arrayList2.get(i4)).b)) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < yg7.s1(f2.a).l4.k2.f()) {
            bec c = bec.c(1, 2131232430, of6.M0(2131752655, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = kfcVar.M();
        ArrayList arrayList3 = k69.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            j69 j69Var = (j69) obj;
            bec becVar2 = new bec(16);
            becVar2.H = j69Var;
            becVar2.M(this.b.contains(Integer.valueOf(j69Var.a)));
            arrayList.add(becVar2);
        }
        kfcVar.L();
        kfcVar.U();
        arrayList.add(bec.D(of6.M0(2131752654, null)));
    }

    public final void g0(bec becVar, View view) {
        if (becVar.d == 1) {
            h0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new km7(this, (byte) 24));
        } else if (becVar.a == 16 && (becVar.H instanceof j69)) {
            if (!this.b.isEmpty()) {
                i0(becVar, view);
                return;
            }
            j69 j69Var = (j69) becVar.H;
            if (!j69Var.g) {
                Bundle j = my6.j(5, "chatMode");
                j.putLong("user_id", getUserConfig().e());
                j.putString("quick_reply", j69Var.b);
                bw1 bw1Var = new bw1(j);
                bw1Var.Mb(j69Var.a);
                presentFragment(bw1Var);
            }
        }
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i0(bec becVar, View view) {
        boolean z;
        j69 j69Var = (j69) becVar.H;
        f69 f69Var = (f69) view;
        Integer valueOf = Integer.valueOf(j69Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = j69Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.G1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(j69Var.a));
        becVar.e = contains2;
        f69Var.d.a(contains2, true);
        if (this.simpleActionBar.N() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            ara araVar = this.simpleActionBar;
            if (isEmpty) {
                araVar.M();
            } else {
                araVar.g0();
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
            j69 c = k69.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !k69.g(c.b)) {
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
                if (((bec) arrayList.get(i2)).H instanceof j69) {
                    ((j69) ((bec) arrayList.get(i2)).H).c = i2;
                }
            }
            k69 f2 = k69.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = ig4.g(((j69) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new oq7((byte) 13));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((j69) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = ig4.g(((j69) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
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
        getNotificationCenter().b(this, ds7.F1);
        k69.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ds7.F1);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
