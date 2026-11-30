package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
public final class b5a implements gfc {
    public final byte a;
    public final e5a b;

    public b5a(e5a e5aVar, byte b) {
        this.a = b;
        this.b = e5aVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        e5a e5aVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj;
                ArrayList arrayList = e5aVar.b2;
                uj7 uj7Var = e5aVar.q2;
                e5aVar.i2 = str;
                byte b2 = e5aVar.m2;
                if (b2 != 1) {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            e5aVar.i1(false, true);
                            e5aVar.f1(true);
                            return;
                        }
                        return;
                    } else if (TextUtils.isEmpty(str)) {
                        gl.r(uj7Var);
                        arrayList.clear();
                        arrayList.addAll(on0.f(e5aVar.l2.id));
                        e5aVar.i1(false, true);
                        e5aVar.f1(true);
                        return;
                    } else {
                        gl.r(uj7Var);
                        gl.e3(uj7Var, 350L);
                        return;
                    }
                }
                gl.r(uj7Var);
                gl.e3(uj7Var, 350L);
                return;
            default:
                List list = (List) obj;
                ArrayList arrayList2 = e5aVar.b2;
                if (!TextUtils.isEmpty(e5aVar.i2)) {
                    arrayList2.clear();
                    arrayList2.addAll(list);
                    e5aVar.j1(true, true);
                    e5aVar.f1(true);
                    return;
                }
                return;
        }
    }
}
