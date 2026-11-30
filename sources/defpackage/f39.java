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
public final class f39 extends e implements ap7 {
    public static hd f;
    public hcc a;
    public final ArrayList b;
    public doa c;
    public int d;
    public boolean e;

    public f39() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    public static int X(f39 f39Var) {
        return f39Var.currentAccount;
    }

    public static int Y(f39 f39Var) {
        return f39Var.currentAccount;
    }

    public static kqb Z(f39 f39Var) {
        return f39Var.resourceProvider;
    }

    public static void f0(Activity activity, int i, String str, i39 i39Var, kqb kqbVar, gfc gfcVar) {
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
        if (Q != null && (Q.getFragmentView() instanceof jpa) && ((jpa) Q.getFragmentView()).Q() > gl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        hd[] hdVarArr = new hd[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        if (i39Var == null && str == null) {
            i2 = 2131752632;
        } else {
            i2 = 2131752646;
        }
        String M0 = sc6.M0(i2, null);
        hd hdVar = alertDialog$Builder2.a;
        hdVar.S = M0;
        final k42 k42Var = new k42(activity, kqbVar);
        ot6.d0(i).O(gl.G0(), true);
        k42Var.setTextSize(1, 18.0f);
        if (i39Var == null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
        } else {
            str2 = i39Var.b;
        }
        k42Var.setText(str2);
        int i4 = pqb.j5;
        nrb.X(k42Var, i4, kqbVar);
        nrb.l(k42Var, 34, pqb.Oi, kqbVar);
        k42Var.setHintText(sc6.M0(2131752634, null));
        k42Var.setSingleLine(true);
        k42Var.setFocusable(true);
        nrb.F(k42Var, pqb.k6, pqb.l6, pqb.p7, kqbVar);
        k42Var.setImeOptions(6);
        k42Var.setBackgroundDrawable(null);
        k42Var.setPadding(0, 0, gl.M(42.0f), 0);
        k42Var.setFilters(new InputFilter[]{new nd6((byte) 1)});
        LinearLayout m = ks2.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        nrb.X(textView, i4, kqbVar);
        textView.setTextSize(1, 16.0f);
        if (i39Var == null && str == null) {
            i3 = 2131752633;
        } else {
            i3 = 2131752647;
        }
        textView.setText(sc6.M0(i3, null));
        frameLayout.addView(textView, que.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        nrb.X(textView2, pqb.q7, kqbVar);
        ks2.r(16.0f, 1, 2131752635, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, que.e(-1, -2, 83));
        ku0 ku0Var = new ku0(r1, new ValueAnimator[1], textView2, textView, (byte) 16);
        Runnable[] runnableArr = {new om8(ku0Var, (byte) 22)};
        k42Var.addTextChangedListener(new qy(textView2, runnableArr, false, (byte) 10));
        m.addView(frameLayout, que.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(k42Var, que.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(m);
        hdVar.a = gl.M(292.0f);
        k42Var.setOnEditorActionListener(new c39(k42Var, i, i39Var, textView2, ku0Var, gfcVar, hdVarArr, view));
        alertDialog$Builder2.j(sc6.M0(2131751311, null), new b16(k42Var, ku0Var, i, i39Var, textView2, gfcVar));
        alertDialog$Builder2.g(sc6.M0(2131752562, null), new q09((byte) 5));
        if (z) {
            f = hdVar;
            r10 = 0;
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new j41(view, (byte) 2));
            f.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    k42 k42Var2 = k42Var;
                    switch (b) {
                        case 0:
                            k42Var2.requestFocus();
                            gl.F3(k42Var2);
                            return;
                        default:
                            k42Var2.requestFocus();
                            gl.F3(k42Var2);
                            return;
                    }
                }
            });
            f.q(250L);
        } else {
            r10 = 0;
            hdVar.P = new sj7(k42Var, (byte) 25);
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new gn8(k42Var, (byte) 3));
            hdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    k42 k42Var2 = k42Var;
                    switch (b) {
                        case 0:
                            k42Var2.requestFocus();
                            gl.F3(k42Var2);
                            return;
                        default:
                            k42Var2.requestFocus();
                            gl.F3(k42Var2);
                            return;
                    }
                }
            });
            hdVarArr[0].show();
        }
        hdVarArr[r10].k0 = r10;
        k42Var.setSelection(k42Var.getText().length());
    }

    public final void c0() {
        this.b.clear();
        gl.e0(this.a, new bm0((byte) 23));
        this.simpleActionBar.y();
        this.a.C1(false);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new gd0(false));
        this.simpleActionBar.setTitle(sc6.M0(2131752656, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 7));
        coa r = this.simpleActionBar.r();
        doa a = r.a(1, 2131232124);
        this.c = a;
        a.setContentDescription(sc6.M0(2131751292, null));
        r.a(2, 2131232116).setContentDescription(sc6.M0(2131751555, null));
        k84 k84Var = new k84(context, null, (byte) 2);
        hcc hccVar = new hcc(this, new zec(this) {
            public final f39 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                f39 f39Var = this.b;
                switch (b) {
                    case 0:
                        f39Var.d0((ArrayList) obj, (ccc) obj2);
                        return;
                    default:
                        f39Var.h0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, new a39(this), new a39(this));
        this.a = hccVar;
        hccVar.u1();
        this.a.setSectionsDrawBackground(true);
        hcc hccVar2 = this.a;
        hccVar2.g3.r = false;
        hccVar2.H1(new zec(this) {
            public final f39 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                f39 f39Var = this.b;
                switch (b) {
                    case 0:
                        f39Var.d0((ArrayList) obj, (ccc) obj2);
                        return;
                    default:
                        f39Var.h0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, false);
        k84Var.addView(this.a, que.c(-1.0f, -1));
        this.fragmentView = k84Var;
        return k84Var;
    }

    public final void d0(ArrayList arrayList, ccc cccVar) {
        String M0 = sc6.M0(2131752656, null);
        String M02 = sc6.M0(2131752643, null);
        tac tacVar = new tac(2);
        tacVar.m = M0;
        tacVar.p = M02;
        tacVar.n = "RestrictedEmoji";
        tacVar.o = "📝";
        arrayList.add(tacVar);
        cccVar.V();
        j39 f2 = j39.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (i2 == 0 && !"hello".equalsIgnoreCase(((i39) arrayList2.get(i4)).b)) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            if (i3 == 0 && !"away".equalsIgnoreCase(((i39) arrayList2.get(i4)).b)) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < ce7.s1(f2.a).l4.i2.f()) {
            tac c = tac.c(1, 2131232430, sc6.M0(2131752655, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = cccVar.M();
        ArrayList arrayList3 = j39.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            i39 i39Var = (i39) obj;
            tac tacVar2 = new tac(16);
            tacVar2.H = i39Var;
            tacVar2.L(this.b.contains(Integer.valueOf(i39Var.a)));
            arrayList.add(tacVar2);
        }
        cccVar.L();
        cccVar.U();
        arrayList.add(tac.C(sc6.M0(2131752654, null)));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hcc hccVar;
        ccc cccVar;
        if (i == ep7.F1 && (hccVar = this.a) != null && (cccVar = hccVar.g3) != null) {
            cccVar.O(true);
        }
    }

    public final void e0(tac tacVar, View view) {
        if (tacVar.d == 1) {
            f0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new sj7(this, (byte) 24));
        } else if (tacVar.a == 16 && (tacVar.H instanceof i39)) {
            if (!this.b.isEmpty()) {
                g0(tacVar, view);
                return;
            }
            i39 i39Var = (i39) tacVar.H;
            if (!i39Var.g) {
                Bundle j = uv6.j(5, "chatMode");
                j.putLong("user_id", getUserConfig().e());
                j.putString("quick_reply", i39Var.b);
                cv1 cv1Var = new cv1(j);
                cv1Var.Lb(i39Var.a);
                presentFragment(cv1Var);
            }
        }
    }

    public final void g0(tac tacVar, View view) {
        boolean z;
        i39 i39Var = (i39) tacVar.H;
        e39 e39Var = (e39) view;
        Integer valueOf = Integer.valueOf(i39Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = i39Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.C1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(i39Var.a));
        tacVar.e = contains2;
        e39Var.d.a(contains2, true);
        if (this.simpleActionBar.z() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            vna vnaVar = this.simpleActionBar;
            if (isEmpty) {
                vnaVar.y();
            } else {
                vnaVar.L();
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
            i39 c = j39.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !j39.g(c.b)) {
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
    public final l99 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(int i, ArrayList arrayList) {
        if (i == this.d) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((tac) arrayList.get(i2)).H instanceof i39) {
                    ((i39) ((tac) arrayList.get(i2)).H).c = i2;
                }
            }
            j39 f2 = j39.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = me4.g(((i39) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new sn7((byte) 13));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((i39) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = me4.g(((i39) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new gf2((byte) 5));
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
        getNotificationCenter().b(this, ep7.F1);
        j39.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ep7.F1);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
