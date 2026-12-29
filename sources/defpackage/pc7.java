package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class pc7 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final FrameLayout c;
    public final Object d;
    public final Object e;
    public final Object f;

    public pc7(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = frameLayout;
        this.b = z;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        boolean z = this.b;
        FrameLayout frameLayout = this.c;
        switch (b) {
            case 0:
                wc7 wc7Var = (wc7) frameLayout;
                Context context = (Context) obj3;
                bd7 bd7Var = (bd7) obj2;
                bd7 bd7Var2 = (bd7) obj;
                cd7 cd7Var = wc7Var.g0;
                hc7 hc7Var = cd7Var.d;
                if (!z) {
                    new v41(cd7Var, cd7Var.J).Q(2131624228, 36, nm.S2(fj6.M0(2131750501, null), -1, 0, new nc7(wc7Var, context, (byte) 0), null)).j();
                    return;
                }
                boolean z2 = hc7Var.k;
                hc7Var.k = !z2;
                cd7Var.y = false;
                if (z2) {
                    hc7Var.l = false;
                    if (bd7Var != null) {
                        bd7Var.a(false, true);
                    }
                }
                bd7Var2.a(hc7Var.k, true);
                wc7Var.i();
                wc7Var.l(true);
                return;
            default:
                atc atcVar = (atc) obj3;
                voc vocVar = (voc) obj2;
                h16 h16Var = (h16) obj;
                eqa eqaVar = ((i49) frameLayout).a;
                if (!z) {
                    x6b x6bVar = eqaVar.e;
                    int i = atcVar.collection_id;
                    x6bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(vocVar);
                    x6bVar.a(i, arrayList);
                    v41.b0(eqaVar.a).R(vocVar.gift.getDocument(), nm.X2(fj6.a0(null, null, 2131750273, v4b.s1(vocVar.gift), atcVar.title))).j();
                } else {
                    eqaVar.e.k(atcVar.collection_id, vocVar);
                    v41.b0(eqaVar.a).R(vocVar.gift.getDocument(), nm.X2(fj6.a0(null, null, 2131749914, v4b.s1(vocVar.gift), atcVar.title))).j();
                }
                h16Var.v();
                eqaVar.r();
                return;
        }
    }
}
