package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class i9a implements fkc {
    public final byte a;
    public final l9a b;

    public i9a(l9a l9aVar, byte b) {
        this.a = b;
        this.b = l9aVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        l9a l9aVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = l9aVar.X1;
                k97 k97Var = l9aVar.m2;
                l9aVar.e2 = str;
                byte b2 = l9aVar.i2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            l9aVar.c1(false, true);
                            l9aVar.Z0(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        pl.r(k97Var);
                        arrayList.clear();
                        arrayList.addAll(mo0.f(l9aVar.h2.id));
                        l9aVar.c1(false, true);
                        l9aVar.Z0(true);
                        return;
                    } else {
                        pl.r(k97Var);
                        pl.f3(k97Var, 350L);
                        return;
                    }
                }
                pl.r(k97Var);
                pl.f3(k97Var, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = l9aVar.X1;
                if (!TextUtils.isEmpty(l9aVar.e2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    l9aVar.d1(true, true);
                    l9aVar.Z0(true);
                    return;
                }
                return;
        }
    }
}
