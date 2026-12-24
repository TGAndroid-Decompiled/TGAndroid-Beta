package defpackage;

import android.graphics.Bitmap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class a7d implements cqc {
    public final byte a;
    public final Object b;
    public final Object c;

    public a7d(Object obj, Object obj2, byte b) {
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
                b7d b7dVar = (b7d) obj3;
                c cVar = (c) obj2;
                String str = (String) obj;
                b7dVar.d.setLoading(false);
                if (str != null) {
                    j41.b0(b7dVar).f0(str, false);
                    return;
                }
                b7dVar.finishFragment();
                cVar.Z();
                return;
            case 1:
                h7d h7dVar = (h7d) obj3;
                e eVar = (e) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    j41.b0(h7dVar).f0(str2, false);
                    return;
                }
                h7dVar.finishFragment();
                if (eVar instanceof s4d) {
                    bm.h3(new w29(eVar, (byte) 10), 300L);
                    return;
                }
                return;
            case 2:
                m8d m8dVar = (m8d) obj3;
                String str3 = (String) obj;
                m8dVar.getClass();
                ((cqc) obj2).a(str3);
                if (str3 == null && !m8dVar.r) {
                    if (m8dVar.getParentLayout() != null) {
                        for (e eVar2 : m8dVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof s4d) {
                                ((s4d) eVar2).X0();
                            }
                        }
                    }
                    m8dVar.finishFragment();
                    return;
                }
                return;
            case 3:
                ((d9d) obj3).d0((TL_wallet.tonConnectSession) obj2, (cqc) obj);
                return;
            case 4:
                ubd ubdVar = (ubd) obj3;
                t11 t11Var = (t11) obj;
                ((ln5[]) obj2)[0].finishFragment();
                ut utVar = ubdVar.f;
                if (utVar != null) {
                    ubdVar.finishFragment();
                    utVar.a(t11Var);
                    return;
                }
                s11.u(ubdVar.getParentActivity(), t11Var.c);
                return;
            default:
                dcd dcdVar = (dcd) obj3;
                dcdVar.getClass();
                bm.g3(new ptc(dcdVar, (ccd) obj2, (Bitmap) obj, (byte) 22));
                return;
        }
    }
}
