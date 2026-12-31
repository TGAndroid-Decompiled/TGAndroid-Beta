package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class l87 implements View.OnClickListener {
    public final byte a;
    public final boolean b;
    public final FrameLayout c;
    public final Object d;
    public final Object e;
    public final Object f;

    public l87(FrameLayout frameLayout, boolean z, Object obj, Object obj2, Object obj3, byte b) {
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
                s87 s87Var = (s87) frameLayout;
                Context context = (Context) obj3;
                x87 x87Var = (x87) obj2;
                x87 x87Var2 = (x87) obj;
                y87 y87Var = s87Var.g0;
                d87 d87Var = y87Var.d;
                if (!z) {
                    new j41(y87Var, y87Var.J).Q(2131624228, 36, pm.S2(rf6.M0(2131750501, null), -1, 0, new j87(s87Var, context, (byte) 0), null)).j();
                    return;
                }
                boolean z2 = d87Var.k;
                d87Var.k = !z2;
                y87Var.y = false;
                if (z2) {
                    d87Var.l = false;
                    if (x87Var != null) {
                        x87Var.a(false, true);
                    }
                }
                x87Var2.a(d87Var.k, true);
                s87Var.i();
                s87Var.l(true);
                return;
            default:
                kxc kxcVar = (kxc) obj3;
                etc etcVar = (etc) obj2;
                wx5 wx5Var = (wx5) obj;
                sja sjaVar = ((cz8) frameLayout).a;
                if (!z) {
                    b0b b0bVar = sjaVar.e;
                    int i = kxcVar.collection_id;
                    b0bVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(etcVar);
                    b0bVar.a(i, arrayList);
                    j41.b0(sjaVar.a).R(roe.b(etcVar.gift), pm.X2(rf6.a0(null, null, 2131750273, zxa.t1(etcVar.gift), kxcVar.title))).j();
                } else {
                    sjaVar.e.k(kxcVar.collection_id, etcVar);
                    j41.b0(sjaVar.a).R(roe.b(etcVar.gift), pm.X2(rf6.a0(null, null, 2131749914, zxa.t1(etcVar.gift), kxcVar.title))).j();
                }
                wx5Var.v();
                sjaVar.r();
                return;
        }
    }
}
