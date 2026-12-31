package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qf1 implements fb9 {
    public final byte a;
    public final Object b;

    public qf1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void f(int i, View view) {
        String M0;
        int i2;
        String M02;
        sad sadVar;
        String M03;
        int i3;
        String M04;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yf1 yf1Var = (yf1) obj;
                if (view instanceof uf1) {
                    uf1 uf1Var = (uf1) view;
                    sad sadVar2 = uf1Var.w;
                    if (sadVar2 != null && !uf1Var.r) {
                        if (sadVar2.editable && yf1Var.y == 0) {
                            yf1Var.b.E0(0);
                            yf1Var.k0(true);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yf1Var.getResourceProvider(), yf1Var.getParentActivity());
                        if (sadVar2.active) {
                            M0 = rf6.M0(2131743077, null);
                        } else {
                            M0 = rf6.M0(2131743084, null);
                        }
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.V = M0;
                        if (sadVar2.active) {
                            i2 = 2131743075;
                        } else {
                            i2 = 2131743082;
                        }
                        bfVar.X = rf6.M0(i2, null);
                        if (sadVar2.active) {
                            M02 = rf6.M0(2131748967, null);
                        } else {
                            M02 = rf6.M0(2131744876, null);
                        }
                        alertDialog$Builder.j(M02, new po(this, sadVar2, i, view, (byte) 2));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), new jn0((byte) 22));
                        alertDialog$Builder.o();
                        return;
                    }
                    return;
                } else if (view instanceof sf1) {
                    yf1Var.k0(true);
                    return;
                } else {
                    return;
                }
            case 1:
                fa2 fa2Var = (fa2) obj;
                ga2 ga2Var = fa2Var.l3;
                if ((view instanceof uf1) && (sadVar = ((uf1) view).w) != null) {
                    if (sadVar.editable) {
                        if (ga2Var.fragmentView instanceof ScrollView) {
                            ga2Var.a.smoothScrollTo(0, ga2Var.H.getTop() - pm.M(128.0f));
                        }
                        ga2Var.b.requestFocus();
                        pm.J3(ga2Var.b);
                        return;
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ga2Var.getResourceProvider(), fa2Var.getContext());
                    if (sadVar.active) {
                        M03 = rf6.M0(2131743077, null);
                    } else {
                        M03 = rf6.M0(2131743084, null);
                    }
                    bf bfVar2 = alertDialog$Builder2.a;
                    bfVar2.V = M03;
                    if (sadVar.active) {
                        i3 = 2131743076;
                    } else {
                        i3 = 2131743083;
                    }
                    bfVar2.X = rf6.M0(i3, null);
                    if (sadVar.active) {
                        M04 = rf6.M0(2131748967, null);
                    } else {
                        M04 = rf6.M0(2131744876, null);
                    }
                    alertDialog$Builder2.j(M04, new cg(this, sadVar, view, (byte) 27));
                    alertDialog$Builder2.g(rf6.M0(2131752532, null), new zw1((byte) 12));
                    alertDialog$Builder2.o();
                    return;
                }
                return;
            case 2:
                s87 s87Var = (s87) obj;
                if (s87Var.a == 1 && s87Var.r.f.size() > 1) {
                    int j1 = ((z77) s87Var.r.f.get(i)).j1();
                    boolean z = s87Var.r.g.get(j1, false);
                    boolean z2 = !z;
                    if (s87Var.r.g.size() != 1 || !z) {
                        b87 b87Var = s87Var.r;
                        if (z) {
                            b87Var.g.delete(j1);
                        } else {
                            b87Var.g.put(j1, z2);
                        }
                        if (view instanceof hc2) {
                            ((hc2) view).D3(z2, z2, true);
                        }
                        s87Var.l(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                o6f o6fVar = (o6f) obj;
                ArrayList arrayList = o6fVar.d;
                if (((n6f) arrayList.get(i)).a == 1) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", -o6fVar.c);
                    bundle.putBoolean("for_select", true);
                    l6f l6fVar = new l6f(bundle);
                    l6fVar.E0 = o6fVar.e;
                    l6fVar.w = new m6f(this);
                    o6fVar.presentFragment(l6fVar);
                }
                if (((n6f) arrayList.get(i)).a == 2) {
                    fyb fybVar = ((n6f) arrayList.get(i)).c;
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("dialog_id", o6fVar.c);
                    bundle2.putLong("topic_id", fybVar.id);
                    bundle2.putBoolean("exception", false);
                    d09 d09Var = new d09(bundle2, null);
                    d09Var.s = new k49(this, fybVar, false, (byte) 15);
                    o6fVar.presentFragment(d09Var);
                }
                if (((n6f) arrayList.get(i)).a == 4) {
                    AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(o6fVar.getParentActivity());
                    String M05 = rf6.M0(2131747445, null);
                    bf bfVar3 = alertDialog$Builder3.a;
                    bfVar3.V = M05;
                    bfVar3.X = rf6.M0(2131747446, null);
                    alertDialog$Builder3.j(rf6.M0(2131751521, null), new m6f(this));
                    alertDialog$Builder3.g(rf6.M0(2131752532, null), null);
                    o6fVar.showDialog(bfVar3);
                    TextView textView = (TextView) bfVar3.d(-1);
                    if (textView != null) {
                        bwe.X(textView, ave.k7, null);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
