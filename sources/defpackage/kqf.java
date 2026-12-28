package defpackage;

import android.graphics.Bitmap;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class kqf implements d8f {
    public final byte a;
    public final Object b;
    public final Object c;

    public kqf(Object obj, Object obj2, byte b) {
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
                lqf lqfVar = (lqf) obj3;
                c cVar = (c) obj2;
                String str = (String) obj;
                lqfVar.d.setLoading(false);
                if (str != null) {
                    u41.b0(lqfVar).f0(str, false);
                    return;
                }
                lqfVar.finishFragment();
                cVar.Z();
                return;
            case 1:
                sqf sqfVar = (sqf) obj3;
                e eVar = (e) obj2;
                String str2 = (String) obj;
                if (str2 != null) {
                    u41.b0(sqfVar).f0(str2, false);
                    return;
                }
                sqfVar.finishFragment();
                if (eVar instanceof cof) {
                    nm.i3(new q09(eVar, (byte) 10), 300L);
                    return;
                }
                return;
            case 2:
                wrf wrfVar = (wrf) obj3;
                String str3 = (String) obj;
                wrfVar.getClass();
                ((d8f) obj2).a(str3);
                if (str3 == null && !wrfVar.r) {
                    if (wrfVar.getParentLayout() != null) {
                        for (e eVar2 : wrfVar.getParentLayout().getFragmentStack()) {
                            if (eVar2 instanceof cof) {
                                ((cof) eVar2).h1();
                            }
                        }
                    }
                    wrfVar.finishFragment();
                    return;
                }
                return;
            case 3:
                ((e61) obj3).m0((ssc) obj2, (d8f) obj);
                return;
            case 4:
                yuf yufVar = (yuf) obj3;
                f21 f21Var = (f21) obj;
                ((bn5[]) obj2)[0].finishFragment();
                gu guVar = yufVar.f;
                if (guVar != null) {
                    yufVar.finishFragment();
                    guVar.a(f21Var);
                    return;
                }
                e21.u(yufVar.getParentActivity(), f21Var.c);
                return;
            default:
                jvf jvfVar = (jvf) obj3;
                jvfVar.getClass();
                nm.h3(new ocf(jvfVar, (ivf) obj2, (Bitmap) obj, (byte) 22));
                return;
        }
    }
}
