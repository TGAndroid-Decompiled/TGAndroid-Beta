package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class fe2 implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public fe2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((ie2) obj4).a();
                qk.D((Context) obj3, (ule) obj2, new oi(this.b, (he2) obj, (byte) 4));
                return;
            case 1:
                nq3 nq3Var = (nq3) obj4;
                String str = (String) obj3;
                hp3 hp3Var = (hp3) obj2;
                t25 t25Var = (t25) obj;
                nq3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(hp3Var.a());
                }
                ArrayList q = x3f.q(null);
                int size = q.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = q.get(i);
                    i++;
                    p3f p3fVar = (p3f) obj5;
                    if (p3fVar != null && hashSet.add(p3fVar.a)) {
                        arrayList3.add(p3fVar.a);
                        arrayList4.add(p3fVar.b);
                    }
                }
                ArrayList p = x3f.p();
                int size2 = p.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = p.get(i2);
                    i2++;
                    p3f p3fVar2 = (p3f) obj6;
                    if (p3fVar2 != null && hashSet.add(p3fVar2.a)) {
                        arrayList3.add(p3fVar2.a);
                        arrayList4.add(p3fVar2.b);
                    }
                }
                hp3 hp3Var2 = nq3Var.N;
                if (hp3Var2 != null && hp3Var2.e != null && nq3Var.M != null) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    Context context = nq3Var.h;
                    CharSequence charSequence = (CharSequence) arrayList4.get(i3);
                    if (z && str2.equals(nq3Var.N.e)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList.add(new k7(context, charSequence, null, this.b, z2));
                    arrayList2.add(new iq3(nq3Var, str2, (byte) 1));
                }
                t25Var.h(arrayList, arrayList2);
                return;
            default:
                ki2 ki2Var = (ki2) obj2;
                b7c b7cVar = (b7c) obj;
                ((dz0) obj4).dismiss();
                Activity X = nm.X((Activity) obj3);
                if (X != null) {
                    mk7.g1().edit().putBoolean("callmiconstart", ki2Var.a.q).apply();
                    ulf.g(X, this.b, b7cVar, false, null, null);
                    return;
                }
                return;
        }
    }
}
