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
public final class m99 extends e implements uv7 {
    public static ze f;
    public t4f a;
    public final ArrayList b;
    public tta c;
    public int d;
    public boolean e;

    public m99() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    public static int h0(m99 m99Var) {
        return m99Var.currentAccount;
    }

    public static int i0(m99 m99Var) {
        return m99Var.currentAccount;
    }

    public static wie j0(m99 m99Var) {
        return m99Var.resourceProvider;
    }

    public static void p0(Activity activity, int i, String str, p99 p99Var, wie wieVar, d8f d8fVar) {
        View view;
        boolean z;
        AlertDialog$Builder alertDialog$Builder;
        int i2;
        String str2;
        int i3;
        ?? r10;
        e R = LaunchActivity.R();
        Activity X = nm.X(activity);
        if (X != null) {
            view = X.getCurrentFocus();
        } else {
            view = null;
        }
        if (R != null && (R.getFragmentView() instanceof zua) && ((zua) R.getFragmentView()).J() > nm.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        ze[] zeVarArr = new ze[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, wieVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, wieVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        if (p99Var == null && str == null) {
            i2 = 2131752602;
        } else {
            i2 = 2131752616;
        }
        String M0 = ki6.M0(i2, null);
        ze zeVar = alertDialog$Builder2.a;
        zeVar.V = M0;
        final b61 b61Var = new b61(activity, wieVar, (byte) 1);
        sy6.e0(i).P(nm.H0(), true);
        b61Var.setTextSize(1, 18.0f);
        if (p99Var == null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
        } else {
            str2 = p99Var.b;
        }
        b61Var.setText(str2);
        int i4 = aje.d5;
        cke.X(b61Var, i4, wieVar);
        cke.l(b61Var, 34, aje.Gi, wieVar);
        b61Var.setHintText(ki6.M0(2131752604, null));
        b61Var.setSingleLine(true);
        b61Var.setFocusable(true);
        cke.F(b61Var, aje.e6, aje.f6, aje.j7, wieVar);
        b61Var.setImeOptions(6);
        b61Var.setBackgroundDrawable(null);
        b61Var.setPadding(0, 0, nm.M(42.0f), 0);
        b61Var.setFilters(new InputFilter[]{new gj6((byte) 1)});
        LinearLayout m = rh4.m(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        cke.X(textView, i4, wieVar);
        textView.setTextSize(1, 16.0f);
        if (p99Var == null && str == null) {
            i3 = 2131752603;
        } else {
            i3 = 2131752617;
        }
        textView.setText(ki6.M0(i3, null));
        frameLayout.addView(textView, nqh.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        cke.X(textView2, aje.k7, wieVar);
        du2.q(16.0f, 1, 2131752605, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, nqh.e(-1, -2, 83));
        bw0 bw0Var = new bw0(r1, new ValueAnimator[1], textView2, textView, (byte) 17);
        Runnable[] runnableArr = {new qy8(bw0Var, (byte) 14)};
        b61Var.addTextChangedListener(new q00(textView2, runnableArr, false, (byte) 10));
        m.addView(frameLayout, nqh.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        m.addView(b61Var, nqh.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(m);
        zeVar.a = nm.M(292.0f);
        b61Var.setOnEditorActionListener(new j99(b61Var, i, p99Var, textView2, bw0Var, d8fVar, zeVarArr, view));
        alertDialog$Builder2.j(ki6.M0(2131751277, null), new u66(b61Var, bw0Var, i, p99Var, textView2, d8fVar));
        alertDialog$Builder2.g(ki6.M0(2131752532, null), new q78((byte) 25));
        if (z) {
            f = zeVar;
            r10 = 0;
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new z51(view, (byte) 2));
            f.setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    b61 b61Var2 = b61Var;
                    switch (b) {
                        case 0:
                            b61Var2.requestFocus();
                            nm.J3(b61Var2);
                            return;
                        default:
                            b61Var2.requestFocus();
                            nm.J3(b61Var2);
                            return;
                    }
                }
            });
            f.r(250L);
        } else {
            r10 = 0;
            zeVar.S = new gb7(b61Var, (byte) 26);
            zeVarArr[0] = zeVar;
            zeVar.setOnDismissListener(new ri8(b61Var, (byte) 4));
            zeVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() {
                @Override
                public final void onShow(DialogInterface dialogInterface) {
                    byte b = r2;
                    b61 b61Var2 = b61Var;
                    switch (b) {
                        case 0:
                            b61Var2.requestFocus();
                            nm.J3(b61Var2);
                            return;
                        default:
                            b61Var2.requestFocus();
                            nm.J3(b61Var2);
                            return;
                    }
                }
            });
            zeVarArr[0].show();
        }
        zeVarArr[r10].n0 = r10;
        b61Var.setSelection(b61Var.getText().length());
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonDrawable(new ff0(false));
        this.simpleActionBar.setTitle(ki6.M0(2131752626, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 8));
        sta B = this.simpleActionBar.B();
        tta a = B.a(1, 2131232131);
        this.c = a;
        a.setContentDescription(ki6.M0(2131751258, null));
        B.a(2, 2131232123).setContentDescription(ki6.M0(2131751521, null));
        au0 au0Var = new au0(context, null, (byte) 3);
        t4f t4fVar = new t4f(this, new w7f(this) {
            public final m99 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                m99 m99Var = this.b;
                switch (b) {
                    case 0:
                        m99Var.n0((ArrayList) obj, (o4f) obj2);
                        return;
                    default:
                        m99Var.r0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, new h99(this), new h99(this));
        this.a = t4fVar;
        t4fVar.z1();
        this.a.setSectionsDrawBackground(true);
        t4f t4fVar2 = this.a;
        t4fVar2.j3.r = false;
        t4fVar2.N1(new w7f(this) {
            public final m99 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                m99 m99Var = this.b;
                switch (b) {
                    case 0:
                        m99Var.n0((ArrayList) obj, (o4f) obj2);
                        return;
                    default:
                        m99Var.r0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, false);
        au0Var.addView(this.a, nqh.c(-1.0f, -1));
        this.fragmentView = au0Var;
        return au0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        t4f t4fVar;
        o4f o4fVar;
        if (i == yv7.H1 && (t4fVar = this.a) != null && (o4fVar = t4fVar.j3) != null) {
            o4fVar.O(true);
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0() {
        this.b.clear();
        nm.e0(this.a, new ao0((byte) 22));
        this.simpleActionBar.M();
        this.a.I1(false);
    }

    public final void n0(ArrayList arrayList, o4f o4fVar) {
        String M0 = ki6.M0(2131752626, null);
        String M02 = ki6.M0(2131752613, null);
        d3f d3fVar = new d3f(2);
        d3fVar.m = M0;
        d3fVar.p = M02;
        d3fVar.n = "RestrictedEmoji";
        d3fVar.o = "📝";
        arrayList.add(d3fVar);
        o4fVar.V();
        q99 f2 = q99.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (i2 == 0 && !"hello".equalsIgnoreCase(((p99) arrayList2.get(i4)).b)) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            if (i3 == 0 && !"away".equalsIgnoreCase(((p99) arrayList2.get(i4)).b)) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < gj7.w1(f2.a).r4.q2.f()) {
            d3f c = d3f.c(1, 2131232437, ki6.M0(2131752625, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = o4fVar.M();
        ArrayList arrayList3 = q99.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            p99 p99Var = (p99) obj;
            d3f d3fVar2 = new d3f(16);
            d3fVar2.H = p99Var;
            d3fVar2.N(this.b.contains(Integer.valueOf(p99Var.a)));
            arrayList.add(d3fVar2);
        }
        o4fVar.L();
        o4fVar.U();
        arrayList.add(d3f.E(ki6.M0(2131752624, null)));
    }

    public final void o0(d3f d3fVar, View view) {
        if (d3fVar.d == 1) {
            p0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new gb7(this, (byte) 25));
        } else if (d3fVar.a == 16 && (d3fVar.H instanceof p99)) {
            if (!this.b.isEmpty()) {
                q0(d3fVar, view);
                return;
            }
            p99 p99Var = (p99) d3fVar.H;
            if (!p99Var.g) {
                Bundle i = g59.i(5, "chatMode");
                i.putLong("user_id", getUserConfig().e());
                i.putString("quick_reply", p99Var.b);
                yv1 yv1Var = new yv1(i);
                yv1Var.Zb(p99Var.a);
                presentFragment(yv1Var);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yv7.H1);
        q99.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.H1);
        super.onFragmentDestroy();
    }

    public final void q0(d3f d3fVar, View view) {
        boolean z;
        p99 p99Var = (p99) d3fVar.H;
        l99 l99Var = (l99) view;
        Integer valueOf = Integer.valueOf(p99Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = p99Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.I1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(p99Var.a));
        d3fVar.e = contains2;
        l99Var.d.a(contains2, true);
        if (this.simpleActionBar.N() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            mta mtaVar = this.simpleActionBar;
            if (isEmpty) {
                mtaVar.M();
            } else {
                mtaVar.h0();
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
            p99 c = q99.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !q99.g(c.b)) {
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
                if (((d3f) arrayList.get(i2)).H instanceof p99) {
                    ((p99) ((d3f) arrayList.get(i2)).H).c = i2;
                }
            }
            q99 f2 = q99.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = ss6.g(((p99) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new yk7((byte) 19));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((p99) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.order = new ArrayList<>();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = ss6.g(((p99) arrayList2.get(i5)).a, i5, 1, tLMethod.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tLMethod, new ag1((byte) 7));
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
