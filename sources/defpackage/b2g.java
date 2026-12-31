package defpackage;

import android.graphics.Bitmap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class b2g implements yjf {
    public final byte a;
    public final Object b;
    public final Object c;

    public b2g(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                c2g c2gVar = (c2g) obj3;
                c cVar = (c) obj2;
                String str = (String) obj;
                c2gVar.d.setLoading(false);
                if (str != null) {
                    j41.b0(c2gVar).g0(str, false);
                    return;
                }
                c2gVar.finishFragment();
                cVar.Z();
                return;
            case 1:
                j2g j2gVar = (j2g) obj3;
                e eVar = (e) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    j41.b0(j2gVar).g0(str2, false);
                    return;
                }
                j2gVar.finishFragment();
                if (eVar instanceof wzf) {
                    pm.i3(new ex8(eVar, (byte) 10), 300L);
                    return;
                }
                return;
            case 2:
                m3g m3gVar = (m3g) obj3;
                String str3 = (String) obj;
                m3gVar.getClass();
                ((yjf) obj2).a(str3);
                if (str3 == null && !m3gVar.r) {
                    if (m3gVar.getParentLayout() != null) {
                        for (e eVar2 : m3gVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof wzf) {
                                ((wzf) eVar2).h1();
                            }
                        }
                    }
                    m3gVar.finishFragment();
                    return;
                }
                return;
            case 3:
                ((t51) obj3).l0((u1d) obj2, (yjf) obj);
                return;
            case 4:
                n6g n6gVar = (n6g) obj3;
                u11 u11Var = (u11) obj;
                ((zj5[]) obj2)[0].finishFragment();
                hu huVar = n6gVar.f;
                if (huVar != null) {
                    n6gVar.finishFragment();
                    huVar.a(u11Var);
                    return;
                }
                j4h.u(n6gVar.getParentActivity(), u11Var.c);
                return;
            default:
                x6g x6gVar = (x6g) obj3;
                x6gVar.getClass();
                pm.h3(new gmf(x6gVar, (w6g) obj2, (Bitmap) obj, (byte) 24));
                return;
        }
    }
}
