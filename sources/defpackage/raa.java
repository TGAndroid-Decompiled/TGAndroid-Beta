package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class raa implements d8f {
    public final byte a;
    public final waa b;

    public raa(waa waaVar, byte b) {
        this.a = b;
        this.b = waaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        waa waaVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = waaVar.a2;
                uaa uaaVar = waaVar.p2;
                waaVar.h2 = str;
                byte b2 = waaVar.l2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            waaVar.d1(false, true);
                            waaVar.a1(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        nm.r(uaaVar);
                        arrayList.clear();
                        arrayList.addAll(mp0.f(waaVar.k2.id));
                        waaVar.d1(false, true);
                        waaVar.a1(true);
                        return;
                    } else {
                        nm.r(uaaVar);
                        nm.i3(uaaVar, 350L);
                        return;
                    }
                }
                nm.r(uaaVar);
                nm.i3(uaaVar, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = waaVar.a2;
                if (!TextUtils.isEmpty(waaVar.h2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    waaVar.e1(true, true);
                    waaVar.a1(true);
                    return;
                }
                return;
        }
    }
}
