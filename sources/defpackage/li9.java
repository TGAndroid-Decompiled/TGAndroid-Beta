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
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class li9 extends e implements a38 {
    public static df f;
    public cee a;
    public final ArrayList b;
    public u4b c;
    public int d;
    public boolean e;

    public li9() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    public static int h0(li9 li9Var) {
        return li9Var.currentAccount;
    }

    public static int i0(li9 li9Var) {
        return li9Var.currentAccount;
    }

    public static krd j0(li9 li9Var) {
        return li9Var.resourceProvider;
    }

    public static void p0(Activity activity, int i, String str, oi9 oi9Var, krd krdVar, qhe qheVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        int i2;
        String str2;
        int i3;
        ?? r10;
        e R = LaunchActivity.R();
        Activity X = an.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (R != null && (R.getFragmentView() instanceof b6b) && ((b6b) R.getFragmentView()).J() > an.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        df[] dfVarArr = new df[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, krdVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        if (oi9Var == null && str == null) {
            i2 = 2131752602;
        } else {
            i2 = 2131752616;
        }
        String M0 = qo6.M0(i2, null);
        df dfVar = alertDialog$Builder2.a;
        dfVar.V = M0;
        final k72 k72Var = new k72(activity, krdVar);
        q57.e0(i).P(an.H0(), true);
        k72Var.setTextSize(1, 18.0f);
        if (oi9Var == null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
        } else {
            str2 = oi9Var.b;
        }
        k72Var.setText(str2);
        int i4 = ord.d5;
        qsd.X(k72Var, i4, krdVar);
        qsd.l(k72Var, 34, ord.Gi, krdVar);
        k72Var.setHintText(qo6.M0(2131752604, null));
        k72Var.setSingleLine(true);
        k72Var.setFocusable(true);
        qsd.F(k72Var, ord.e6, ord.f6, ord.j7, krdVar);
        k72Var.setImeOptions(6);
        k72Var.setBackgroundDrawable(null);
        k72Var.setPadding(0, 0, an.M(42.0f), 0);
        k72Var.setFilters(new InputFilter[]{new mp6((byte) 1)});
        LinearLayout m = kl4.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        qsd.X(textView, i4, krdVar);
        textView.setTextSize(1, 16.0f);
        if (oi9Var == null && str == null) {
            i3 = 2131752603;
        } else {
            i3 = 2131752617;
        }
        textView.setText(qo6.M0(i3, null));
        frameLayout.addView(textView, tzg.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        qsd.X(textView2, ord.k7, krdVar);
        sw2.q(16.0f, 1, 2131752605, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, tzg.e(-1, -2, 83));
        bx0 bx0Var = new bx0(r1, new ValueAnimator[1], textView2, textView, (byte) 17);
        Runnable[] runnableArr = {new d99(bx0Var, (byte) 11)};
        k72Var.addTextChangedListener(new f10(textView2, runnableArr, false, (byte) 10));
        m.addView(frameLayout, tzg.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(k72Var, tzg.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(m);
        dfVar.a = an.M(292.0f);
        k72Var.setOnEditorActionListener(new ii9(k72Var, i, oi9Var, textView2, bx0Var, qheVar, dfVarArr, view));
        alertDialog$Builder2.j(qo6.M0(2131751277, null), new rc6(k72Var, bx0Var, i, oi9Var, textView2, qheVar));
        alertDialog$Builder2.g(qo6.M0(2131752532, null), new lf8((byte) 25));
        if (z) {
            f = dfVar;
            r10 = 0;
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new c71(view, (byte) 2));
            f.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    k72 k72Var2 = k72Var;
                    switch (b) {
                        case 0:
                            k72Var2.requestFocus();
                            an.J3(k72Var2);
                            return;
                        default:
                            k72Var2.requestFocus();
                            an.J3(k72Var2);
                            return;
                    }
                }
            });
            f.r(250L);
        } else {
            r10 = 0;
            dfVar.S = new gi7(k72Var, (byte) 26);
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new ar8(k72Var, (byte) 4));
            dfVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    k72 k72Var2 = k72Var;
                    switch (b) {
                        case 0:
                            k72Var2.requestFocus();
                            an.J3(k72Var2);
                            return;
                        default:
                            k72Var2.requestFocus();
                            an.J3(k72Var2);
                            return;
                    }
                }
            });
            dfVarArr[0].show();
        }
        dfVarArr[r10].n0 = r10;
        k72Var.setSelection(k72Var.getText().length());
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setTitle(qo6.M0(2131752626, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 7));
        t4b B = this.simpleActionBar.B();
        u4b a = B.a(1, 2131232131);
        this.c = a;
        a.setContentDescription(qo6.M0(2131751258, null));
        B.a(2, 2131232123).setContentDescription(qo6.M0(2131751521, null));
        gf4 gf4Var = new gf4(context, null, (byte) 2);
        cee ceeVar = new cee(this, new jhe(this) {
            public final li9 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                li9 li9Var = this.b;
                switch (b) {
                    case 0:
                        li9Var.n0((ArrayList) obj, (wde) obj2);
                        return;
                    default:
                        li9Var.r0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, new gi9(this), new gi9(this));
        this.a = ceeVar;
        ceeVar.z1();
        this.a.setSectionsDrawBackground(true);
        cee ceeVar2 = this.a;
        ceeVar2.j3.r = false;
        ceeVar2.N1(new jhe(this) {
            public final li9 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                li9 li9Var = this.b;
                switch (b) {
                    case 0:
                        li9Var.n0((ArrayList) obj, (wde) obj2);
                        return;
                    default:
                        li9Var.r0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, false);
        gf4Var.addView(this.a, tzg.c(-1.0f, -1));
        this.fragmentView = gf4Var;
        return gf4Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cee ceeVar;
        wde wdeVar;
        if (i == e38.H1 && (ceeVar = this.a) != null && (wdeVar = ceeVar.j3) != null) {
            wdeVar.O(true);
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0() {
        this.b.clear();
        an.e0(this.a, new wo0((byte) 22));
        this.simpleActionBar.L();
        this.a.I1(false);
    }

    public final void n0(ArrayList arrayList, wde wdeVar) {
        String M0 = qo6.M0(2131752626, null);
        String M02 = qo6.M0(2131752613, null);
        lce lceVar = new lce(2);
        lceVar.m = M0;
        lceVar.p = M02;
        lceVar.n = "RestrictedEmoji";
        lceVar.o = "📝";
        arrayList.add(lceVar);
        wdeVar.V();
        pi9 f2 = pi9.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (i2 == 0 && !"hello".equalsIgnoreCase(((oi9) arrayList2.get(i4)).b)) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            if (i3 == 0 && !"away".equalsIgnoreCase(((oi9) arrayList2.get(i4)).b)) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < kq7.w1(f2.a).r4.r2.f()) {
            lce c = lce.c(1, 2131232437, qo6.M0(2131752625, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = wdeVar.M();
        ArrayList arrayList3 = pi9.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            oi9 oi9Var = (oi9) obj;
            lce lceVar2 = new lce(16);
            lceVar2.H = oi9Var;
            lceVar2.N(this.b.contains(Integer.valueOf(oi9Var.a)));
            arrayList.add(lceVar2);
        }
        wdeVar.L();
        wdeVar.U();
        arrayList.add(lce.E(qo6.M0(2131752624, null)));
    }

    public final void o0(lce lceVar, View view) {
        if (lceVar.d == 1) {
            p0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new gi7(this, (byte) 25));
        } else if (lceVar.a == 16 && (lceVar.H instanceof oi9)) {
            if (!this.b.isEmpty()) {
                q0(lceVar, view);
                return;
            }
            oi9 oi9Var = (oi9) lceVar.H;
            if (!oi9Var.g) {
                Bundle i = de9.i(5, "chatMode");
                i.putLong("user_id", getUserConfig().e());
                i.putString("quick_reply", oi9Var.b);
                rx1 rx1Var = new rx1(i);
                rx1Var.Zb(oi9Var.a);
                presentFragment(rx1Var);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, e38.H1);
        pi9.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.H1);
        super.onFragmentDestroy();
    }

    public final void q0(lce lceVar, View view) {
        boolean z;
        oi9 oi9Var = (oi9) lceVar.H;
        ki9 ki9Var = (ki9) view;
        Integer valueOf = Integer.valueOf(oi9Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = oi9Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.I1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(oi9Var.a));
        lceVar.e = contains2;
        ki9Var.d.a(contains2, true);
        if (this.simpleActionBar.M() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            n4b n4bVar = this.simpleActionBar;
            if (isEmpty) {
                n4bVar.L();
            } else {
                n4bVar.h0();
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
            oi9 c = pi9.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !pi9.g(c.b)) {
                z2 = true;
            }
            z = z2;
        }
        if (this.e != z) {
            this.e = z;
            this.c.Y(z, true);
        }
    }

    public final void r0(int i, ArrayList arrayList) {
        if (i == this.d) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((lce) arrayList.get(i2)).H instanceof oi9) {
                    ((oi9) ((lce) arrayList.get(i2)).H).c = i2;
                }
            }
            pi9 f2 = pi9.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = qz6.f(((oi9) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new sv7((byte) 18));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((oi9) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.order = new ArrayList<>();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = qz6.f(((oi9) arrayList2.get(i5)).a, i5, 1, tLMethod.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tLMethod, new cj2((byte) 5));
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
