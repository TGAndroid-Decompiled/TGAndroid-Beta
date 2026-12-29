package defpackage;

import android.graphics.Bitmap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class duf implements ubf {
    public final byte a;
    public final Object b;
    public final Object c;

    public duf(Object obj, Object obj2, byte b) {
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
                euf eufVar = (euf) obj3;
                c cVar = (c) obj2;
                String str = (String) obj;
                eufVar.d.setLoading(false);
                if (str != null) {
                    v41.b0(eufVar).f0(str, false);
                    return;
                }
                eufVar.finishFragment();
                cVar.Z();
                return;
            case 1:
                luf lufVar = (luf) obj3;
                e eVar = (e) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    v41.b0(lufVar).f0(str2, false);
                    return;
                }
                lufVar.finishFragment();
                if (eVar instanceof wrf) {
                    nm.i3(new h29(eVar, (byte) 10), 300L);
                    return;
                }
                return;
            case 2:
                pvf pvfVar = (pvf) obj3;
                String str3 = (String) obj;
                pvfVar.getClass();
                ((ubf) obj2).a(str3);
                if (str3 == null && !pvfVar.r) {
                    if (pvfVar.getParentLayout() != null) {
                        for (e eVar2 : pvfVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof wrf) {
                                ((wrf) eVar2).h1();
                            }
                        }
                    }
                    pvfVar.finishFragment();
                    return;
                }
                return;
            case 3:
                ((f61) obj3).m0((lvc) obj2, (ubf) obj);
                return;
            case 4:
                vyf vyfVar = (vyf) obj3;
                g21 g21Var = (g21) obj;
                ((dn5[]) obj2)[0].finishFragment();
                gu guVar = vyfVar.f;
                if (guVar != null) {
                    vyfVar.finishFragment();
                    guVar.a(g21Var);
                    return;
                }
                f21.u(vyfVar.getParentActivity(), g21Var.c);
                return;
            default:
                fzf fzfVar = (fzf) obj3;
                fzfVar.getClass();
                nm.h3(new def(fzfVar, (ezf) obj2, (Bitmap) obj, (byte) 24));
                return;
        }
    }
}
