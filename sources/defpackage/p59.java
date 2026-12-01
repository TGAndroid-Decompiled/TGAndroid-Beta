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
public final class p59 extends e implements kr7 {
    public static hd f;
    public vec a;
    public final ArrayList b;
    public sqa c;
    public int d;
    public boolean e;

    public p59() {
        super(null);
        this.b = new ArrayList();
        this.e = true;
    }

    public static int Z(p59 p59Var) {
        return p59Var.currentAccount;
    }

    public static int a0(p59 p59Var) {
        return p59Var.currentAccount;
    }

    public static atb b0(p59 p59Var) {
        return p59Var.resourceProvider;
    }

    public static void h0(Activity activity, int i, String str, s59 s59Var, atb atbVar, vhc vhcVar) {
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
        if (Q != null && (Q.getFragmentView() instanceof wra) && ((wra) Q.getFragmentView()).Q() > gl.M(20.0f)) {
            z = true;
        } else {
            z = false;
        }
        hd[] hdVarArr = new hd[1];
        if (z) {
            alertDialog$Builder = new AlertDialog$Builder(0, atbVar, activity);
        } else {
            alertDialog$Builder = new AlertDialog$Builder(0, atbVar, activity);
        }
        AlertDialog$Builder alertDialog$Builder2 = alertDialog$Builder;
        if (s59Var == null && str == null) {
            i2 = 2131752632;
        } else {
            i2 = 2131752646;
        }
        String M0 = ue6.M0(i2, null);
        hd hdVar = alertDialog$Builder2.a;
        hdVar.S = M0;
        final a52 a52Var = new a52(activity, atbVar);
        nv6.d0(i).O(gl.G0(), true);
        a52Var.setTextSize(1, 18.0f);
        if (s59Var == null) {
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
        } else {
            str2 = s59Var.b;
        }
        a52Var.setText(str2);
        int i4 = etb.j5;
        cub.X(a52Var, i4, atbVar);
        cub.l(a52Var, 34, etb.Oi, atbVar);
        a52Var.setHintText(ue6.M0(2131752634, null));
        a52Var.setSingleLine(true);
        a52Var.setFocusable(true);
        cub.F(a52Var, etb.k6, etb.l6, etb.p7, atbVar);
        a52Var.setImeOptions(6);
        a52Var.setBackgroundDrawable(null);
        a52Var.setPadding(0, 0, gl.M(42.0f), 0);
        a52Var.setFilters(new InputFilter[]{new pf6((byte) 1)});
        LinearLayout l = nf4.l(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        TextView textView = new TextView(activity);
        cub.X(textView, i4, atbVar);
        textView.setTextSize(1, 16.0f);
        if (s59Var == null && str == null) {
            i3 = 2131752633;
        } else {
            i3 = 2131752647;
        }
        textView.setText(ue6.M0(i3, null));
        frameLayout.addView(textView, vxe.e(-1, -2, 83));
        TextView textView2 = new TextView(activity);
        cub.X(textView2, etb.q7, atbVar);
        et2.q(16.0f, 1, 2131752635, textView2, null);
        textView2.setAlpha(0.0f);
        frameLayout.addView(textView2, vxe.e(-1, -2, 83));
        wu0 wu0Var = new wu0(r1, new ValueAnimator[1], textView2, textView, (byte) 16);
        Runnable[] runnableArr = {new bj8(wu0Var, (byte) 26)};
        a52Var.addTextChangedListener(new cz(textView2, runnableArr, false, (byte) 10));
        l.addView(frameLayout, vxe.k(24.0f, 5.0f, 24.0f, 12.0f, -1, -2));
        l.addView(a52Var, vxe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder2.n(l);
        hdVar.a = gl.M(292.0f);
        a52Var.setOnEditorActionListener(new m59(a52Var, i, s59Var, textView2, wu0Var, vhcVar, hdVarArr, view));
        alertDialog$Builder2.j(ue6.M0(2131751311, null), new b36(a52Var, wu0Var, i, s59Var, textView2, vhcVar));
        alertDialog$Builder2.g(ue6.M0(2131752562, null), new af8((byte) 16));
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
            hdVar.P = new vl7(a52Var, (byte) 25);
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new te8(a52Var, (byte) 4));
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 6));
        rqa A = this.simpleActionBar.A();
        sqa a = A.a(1, 2131232124);
        this.c = a;
        a.setContentDescription(ue6.M0(2131751292, null));
        A.a(2, 2131232116).setContentDescription(ue6.M0(2131751555, null));
        h94 h94Var = new h94(context, null, (byte) 2);
        vec vecVar = new vec(this, new ohc(this) {
            public final p59 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                p59 p59Var = this.b;
                switch (b) {
                    case 0:
                        p59Var.f0((ArrayList) obj, (qec) obj2);
                        return;
                    default:
                        p59Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, new k59(this), new k59(this));
        this.a = vecVar;
        vecVar.x1();
        this.a.setSectionsDrawBackground(true);
        vec vecVar2 = this.a;
        vecVar2.g3.r = false;
        vecVar2.K1(new ohc(this) {
            public final p59 b;

            {
                this.b = this;
            }

            @Override
            public final void a(Object obj, Object obj2) {
                byte b = r2;
                p59 p59Var = this.b;
                switch (b) {
                    case 0:
                        p59Var.f0((ArrayList) obj, (qec) obj2);
                        return;
                    default:
                        p59Var.j0(((Integer) obj).intValue(), (ArrayList) obj2);
                        return;
                }
            }
        }, false);
        h94Var.addView(this.a, vxe.c(-1.0f, -1));
        this.fragmentView = h94Var;
        return h94Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vec vecVar;
        qec qecVar;
        if (i == or7.F1 && (vecVar = this.a) != null && (qecVar = vecVar.g3) != null) {
            qecVar.O(true);
        }
    }

    public final void e0() {
        this.b.clear();
        gl.e0(this.a, new mm0((byte) 23));
        this.simpleActionBar.M();
        this.a.F1(false);
    }

    public final void f0(ArrayList arrayList, qec qecVar) {
        String M0 = ue6.M0(2131752656, null);
        String M02 = ue6.M0(2131752643, null);
        hdc hdcVar = new hdc(2);
        hdcVar.m = M0;
        hdcVar.p = M02;
        hdcVar.n = "RestrictedEmoji";
        hdcVar.o = "📝";
        arrayList.add(hdcVar);
        qecVar.V();
        t59 f2 = t59.f(this.currentAccount);
        ArrayList arrayList2 = f2.b;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if (i2 == 0 && !"hello".equalsIgnoreCase(((s59) arrayList2.get(i4)).b)) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            if (i3 == 0 && !"away".equalsIgnoreCase(((s59) arrayList2.get(i4)).b)) {
                i3 = 0;
            } else {
                i3 = 1;
            }
            if (i2 != 0 && i3 != 0) {
                break;
            }
        }
        if (arrayList2.size() + (i2 ^ 1) + (i3 ^ 1) < fg7.s1(f2.a).l4.j2.f()) {
            hdc c = hdc.c(1, 2131232430, ue6.M0(2131752655, null));
            c.r = true;
            arrayList.add(c);
        }
        this.d = qecVar.M();
        ArrayList arrayList3 = t59.f(this.currentAccount).b;
        int size = arrayList3.size();
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            s59 s59Var = (s59) obj;
            hdc hdcVar2 = new hdc(16);
            hdcVar2.H = s59Var;
            hdcVar2.M(this.b.contains(Integer.valueOf(s59Var.a)));
            arrayList.add(hdcVar2);
        }
        qecVar.L();
        qecVar.U();
        arrayList.add(hdc.D(ue6.M0(2131752654, null)));
    }

    public final void g0(hdc hdcVar, View view) {
        if (hdcVar.d == 1) {
            h0(getParentActivity(), this.currentAccount, null, null, getResourceProvider(), new vl7(this, (byte) 24));
        } else if (hdcVar.a == 16 && (hdcVar.H instanceof s59)) {
            if (!this.b.isEmpty()) {
                i0(hdcVar, view);
                return;
            }
            s59 s59Var = (s59) hdcVar.H;
            if (!s59Var.g) {
                Bundle j = rw6.j(5, "chatMode");
                j.putLong("user_id", getUserConfig().e());
                j.putString("quick_reply", s59Var.b);
                ov1 ov1Var = new ov1(j);
                ov1Var.Mb(s59Var.a);
                presentFragment(ov1Var);
            }
        }
    }

    @Override
    public final ub9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void i0(hdc hdcVar, View view) {
        boolean z;
        s59 s59Var = (s59) hdcVar.H;
        o59 o59Var = (o59) view;
        Integer valueOf = Integer.valueOf(s59Var.a);
        ArrayList arrayList = this.b;
        boolean contains = arrayList.contains(valueOf);
        int i = s59Var.a;
        if (contains) {
            arrayList.remove(Integer.valueOf(i));
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        this.a.F1(!arrayList.isEmpty());
        boolean contains2 = arrayList.contains(Integer.valueOf(s59Var.a));
        hdcVar.e = contains2;
        o59Var.d.a(contains2, true);
        if (this.simpleActionBar.N() == arrayList.isEmpty()) {
            boolean isEmpty = arrayList.isEmpty();
            lqa lqaVar = this.simpleActionBar;
            if (isEmpty) {
                lqaVar.M();
            } else {
                lqaVar.g0();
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
            s59 c = t59.f(this.currentAccount).c(((Integer) arrayList.get(0)).intValue());
            if (c != null && !t59.g(c.b)) {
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
                if (((hdc) arrayList.get(i2)).H instanceof s59) {
                    ((s59) ((hdc) arrayList.get(i2)).H).c = i2;
                }
            }
            t59 f2 = t59.f(this.currentAccount);
            ArrayList arrayList2 = f2.b;
            ArrayList arrayList3 = new ArrayList();
            for (int i3 = 0; i3 < arrayList2.size(); i3 = nf4.g(((s59) arrayList2.get(i3)).a, i3, 1, arrayList3)) {
            }
            Collections.sort(arrayList2, new zp7((byte) 13));
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if (((s59) arrayList2.get(i4)).a != ((Integer) arrayList3.get(i4)).intValue()) {
                    TLRPC.TL_messages_reorderQuickReplies tL_messages_reorderQuickReplies = new TLRPC.TL_messages_reorderQuickReplies();
                    for (int i5 = 0; i5 < arrayList2.size(); i5 = nf4.g(((s59) arrayList2.get(i5)).a, i5, 1, tL_messages_reorderQuickReplies.order)) {
                    }
                    ConnectionsManager.getInstance(f2.a).sendRequest(tL_messages_reorderQuickReplies, new ag2((byte) 5));
                    f2.l();
                    return;
                }
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, or7.F1);
        t59.f(this.currentAccount).h();
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, or7.F1);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
