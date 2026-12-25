package defpackage;

import android.graphics.Bitmap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class gfd implements cxc {
    public final byte a;
    public final Object b;
    public final Object c;

    public gfd(Object obj, Object obj2, byte b) {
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
                hfd hfdVar = (hfd) obj3;
                c cVar = (c) obj2;
                String str = (String) obj;
                hfdVar.d.setLoading(false);
                if (str != null) {
                    b61.b0(hfdVar).f0(str, false);
                    return;
                }
                hfdVar.finishFragment();
                cVar.Z();
                return;
            case 1:
                pfd pfdVar = (pfd) obj3;
                e eVar = (e) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    b61.b0(pfdVar).f0(str2, false);
                    return;
                }
                pfdVar.finishFragment();
                if (eVar instanceof ycd) {
                    cn.h3(new p89(eVar, (byte) 10), 300L);
                    return;
                }
                return;
            case 2:
                tgd tgdVar = (tgd) obj3;
                String str3 = (String) obj;
                tgdVar.getClass();
                ((cxc) obj2).a(str3);
                if (str3 == null && !tgdVar.r) {
                    if (tgdVar.getParentLayout() != null) {
                        for (e eVar2 : tgdVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof ycd) {
                                ((ycd) eVar2).h1();
                            }
                        }
                    }
                    tgdVar.finishFragment();
                    return;
                }
                return;
            case 3:
                ((jhd) obj3).k0((TL_wallet.tonConnectSession) obj2, (cxc) obj);
                return;
            case 4:
                akd akdVar = (akd) obj3;
                l31 l31Var = (l31) obj;
                ((vs5[]) obj2)[0].finishFragment();
                wu wuVar = akdVar.f;
                if (wuVar != null) {
                    akdVar.finishFragment();
                    wuVar.a(l31Var);
                    return;
                }
                k31.u(akdVar.getParentActivity(), l31Var.c);
                return;
            default:
                jkd jkdVar = (jkd) obj3;
                jkdVar.getClass();
                cn.g3(new l1d(jkdVar, (ikd) obj2, (Bitmap) obj, (byte) 22));
                return;
        }
    }
}
