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
public final class ca9 extends e implements qv7 {
    public static de f;
    public akc a;
    public final ArrayList b;
    public lva c;
    public int d;
    public boolean e;

    public ca9() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    public static int a0(ca9 ca9Var) {
        return ca9Var.currentAccount;
    }

    public static int b0(ca9 ca9Var) {
        return ca9Var.currentAccount;
    }

    public static cyb c0(ca9 ca9Var) {
        return ca9Var.resourceProvider;
    }

    public static void i0(Activity activity, int i, String str, fa9 fa9Var, cyb cybVar, cnc cncVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        int i2;
        String str2;
        int i3;
        ?? r10;
        e Q = LaunchActivity.Q();
        Activity X = bm.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (Q != null && (Q.getFragmentView() instanceof pwa) && ((pwa) Q.getFragmentView()).J() > bm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        de[] deVarArr = new de[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, cybVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, cybVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        if (fa9Var == null && str == null) {
            i2 = 2131752634;
        } else {
            i2 = 2131752648;
        }
        String M0 = ki6.M0(i2, null);
        de deVar = alertDialog$Builder2.a;
        deVar.S = M0;
        final s52 s52Var = new s52(activity, cybVar);
        sy6.d0(i).O(bm.G0(), true);
        s52Var.setTextSize(1, 18.0f);
        if (fa9Var == null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
        } else {
            str2 = fa9Var.b;
        }
        s52Var.setText(str2);
        int i4 = gyb.d5;
        izb.X(s52Var, i4, cybVar);
        izb.l(s52Var, 34, gyb.Gi, cybVar);
        s52Var.setHintText(ki6.M0(2131752636, null));
        s52Var.setSingleLine(true);
        s52Var.setFocusable(true);
        izb.F(s52Var, gyb.e6, gyb.f6, gyb.j7, cybVar);
        s52Var.setImeOptions(6);
        s52Var.setBackgroundDrawable(null);
        s52Var.setPadding(0, 0, bm.M(42.0f), 0);
        s52Var.setFilters(new InputFilter[]{new fj6((byte) 1)});
        LinearLayout k = zu2.k(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        izb.X(textView, i4, cybVar);
        textView.setTextSize(1, 16.0f);
        if (fa9Var == null && str == null) {
            i3 = 2131752635;
        } else {
            i3 = 2131752649;
        }
        textView.setText(ki6.M0(i3, null));
        frameLayout.addView(textView, l3f.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        izb.X(textView2, gyb.k7, cybVar);
        zu2.p(16.0f, 1, 2131752637, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, l3f.e(-1, -2, 83));
        tv0 tv0Var = new tv0(r1, new ValueAnimator[1], textView2, textView, (byte) 17);
        Runnable[] runnableArr = {new j49(tv0Var, (byte) 6)};
        s52Var.addTextChangedListener(new b00(textView2, runnableArr, false, (byte) 10));
        k.addView(frameLayout, l3f.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        k.addView(s52Var, l3f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(k);
        deVar.a = bm.M(292.0f);
        s52Var.setOnEditorActionListener(new z99(s52Var, i, fa9Var, textView2, tv0Var, cncVar, deVarArr, view));
        alertDialog$Builder2.j(ki6.M0(2131751313, null), new k66(s52Var, tv0Var, i, fa9Var, textView2, cncVar));
        alertDialog$Builder2.g(ki6.M0(2131752564, null), new ld8((byte) 20));
        if (z) {
            f = deVar;
            r10 = 0;
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new r51(view, (byte) 2));
            f.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    s52 s52Var2 = s52Var;
                    switch (b) {
                        case 0:
                            s52Var2.requestFocus();
                            bm.H3(s52Var2);
                            return;
                        default:
                            s52Var2.requestFocus();
                            bm.H3(s52Var2);
                            return;
                    }
                }
            });
            f.r(250L);
        } else {
            r10 = 0;
            deVar.P = new ob7(s52Var, (byte) 26);
            deVarArr[0] = deVar;
            deVar.setOnDismissListener(new bj8(s52Var, (byte) 4));
            deVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    s52 s52Var2 = s52Var;
                    switch (b) {
                        case 0:
                            s52Var2.requestFocus();
                            bm.H3(s52Var2);
                            return;
                        default:
                            s52Var2.requestFocus();
                            bm.H3(s52Var2);
                            return;
                    }
                }
            });
            deVarArr[0].show();
        }
        deVarArr[r10].k0 = r10;
        s52Var.setSelection(s52Var.getText().length());
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setTitle(ki6.M0(2131752658, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 6));
        kva A = this.simpleActionBar.A();
        lva a = A.a(1, 2131232126);
        this.c = a;
        a.setContentDescription(ki6.M0(2131751294, null));
        A.a(2, 2131232118).setContentDescription(ki6.M0(2131751557, null));
        za4 za4Var = new za4(context, null, (byte) 2);
        akc akcVar = new akc(this, new vmc(this) {
            public final ca9 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                ca9 ca9Var = this.b;
                switch (b) {
                    case 0:
                        ca9Var.g0((ArrayList) obj, (vjc) obj2);
                        return;
                    default:
                        ca9Var.k0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, new x99(this), new x99(this));
        this.a = akcVar;
        akcVar.y1();
        this.a.setSectionsDrawBackground(true);
        akc akcVar2 = this.a;
        akcVar2.h3.r = false;
        akcVar2.L1(new vmc(this) {
            public final ca9 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                ca9 ca9Var = this.b;
                switch (b) {
                    case 0:
                        ca9Var.g0((ArrayList) obj, (vjc) obj2);
                        return;
                    default:
                        ca9Var.k0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, false);
        za4Var.addView(this.a, l3f.c(-1.0f, -1));
        this.fragmentView = za4Var;
        return za4Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        akc akcVar;
        vjc vjcVar;
        if (i == uv7.H1 && (akcVar = this.a) != null && (vjcVar = akcVar.h3) != null) {
            vjcVar.O(true);
        }
    }

    public final void f0() {
        this.b.clear();
        bm.e0(this.a, new jn0((byte) 22));
        this.simpleActionBar.L();
        this.a.G1(false);
    }

    public final void g0(ArrayList arrayList, vjc vjcVar) {
        String M0 = ki6.M0(2131752658, null);
        String M02 = ki6.M0(2131752645, null);
        kic kicVar = new kic(2);
        kicVar.m = M0;
        kicVar.p = M02;
        kicVar.n = "RestrictedEmoji";
        kicVar.o = "📝";
        arrayList.add(kicVar);
        vjcVar.V();
        ga9 f2 = ga9.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (i2 == 0 && !"hello".equalsIgnoreCase(((fa9) arrayList2.get(i4)).b)) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            if (i3 == 0 && !"away".equalsIgnoreCase(((fa9) arrayList2.get(i4)).b)) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < oj7.s1(f2.a).n4.j2.f()) {
            kic c = kic.c(1, 2131232432, ki6.M0(2131752657, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = vjcVar.M();
        ArrayList arrayList3 = ga9.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            fa9 fa9Var = (fa9) obj;
            kic kicVar2 = new kic(16);
            kicVar2.H = fa9Var;
            kicVar2.N(this.b.contains(Integer.valueOf(fa9Var.a)));
            arrayList.add(kicVar2);
        }
        vjcVar.L();
        vjcVar.U();
        arrayList.add(kic.E(ki6.M0(2131752656, null)));
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(kic kicVar, View view) {
        if (kicVar.d == 1) {
            i0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new ob7(this, (byte) 25));
        } else if (kicVar.a == 16 && (kicVar.H instanceof fa9)) {
            if (!this.b.isEmpty()) {
                j0(kicVar, view);
                return;
            }
            fa9 fa9Var = (fa9) kicVar.H;
            if (!fa9Var.g) {
                Bundle j = g37.j(5, "chatMode");
                j.putLong("user_id", getUserConfig().e());
                j.putString("quick_reply", fa9Var.b);
                gw1 gw1Var = new gw1(j);
                gw1Var.Kb(fa9Var.a);
                presentFragment(gw1Var);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(kic kicVar, View view) {
        boolean z;
        fa9 fa9Var = (fa9) kicVar.H;
        ba9 ba9Var = (ba9) view;
        Integer valueOf = Integer.valueOf(fa9Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = fa9Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.G1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(fa9Var.a));
        kicVar.e = contains2;
        ba9Var.d.a(contains2, true);
        if (this.simpleActionBar.M() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            eva evaVar = this.simpleActionBar;
            if (isEmpty) {
                evaVar.L();
            } else {
                evaVar.f0();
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
            fa9 c = ga9.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !ga9.g(c.b)) {
                z2 = true;
            }
            z = z2;
        }
        if (this.e != z) {
            this.e = z;
            this.c.Y(z, true);
        }
    }

    public final void k0(int i, ArrayList arrayList) {
        if (i == this.d) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((kic) arrayList.get(i2)).H instanceof fa9) {
                    ((fa9) ((kic) arrayList.get(i2)).H).c = i2;
                }
            }
            ga9 f2 = ga9.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = jo4.g(((fa9) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new qs7((byte) 15));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((fa9) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = jo4.g(((fa9) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new eh2((byte) 5));
                    f2.l();
                    return;
                }
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, uv7.H1);
        ga9.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, uv7.H1);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
