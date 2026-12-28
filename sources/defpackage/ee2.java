package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class ee2 implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ee2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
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
                ((he2) obj4).a();
                qk.D((Context) obj3, (wie) obj2, new oi(this.b, (ge2) obj, (byte) 4));
                return;
            case 1:
                mq3 mq3Var = (mq3) obj4;
                String str = (String) obj3;
                gp3 gp3Var = (gp3) obj2;
                s25 s25Var = (s25) obj;
                mq3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(gp3Var.a());
                }
                ArrayList o = i0f.o(null);
                int size = o.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = o.get(i);
                    i++;
                    a0f a0fVar = (a0f) obj5;
                    if (a0fVar != null && hashSet.add(a0fVar.a)) {
                        arrayList3.add(a0fVar.a);
                        arrayList4.add(a0fVar.b);
                    }
                }
                ArrayList n = i0f.n();
                int size2 = n.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = n.get(i2);
                    i2++;
                    a0f a0fVar2 = (a0f) obj6;
                    if (a0fVar2 != null && hashSet.add(a0fVar2.a)) {
                        arrayList3.add(a0fVar2.a);
                        arrayList4.add(a0fVar2.b);
                    }
                }
                gp3 gp3Var2 = mq3Var.N;
                if (gp3Var2 != null && gp3Var2.e != null && mq3Var.M != null) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    Context context = mq3Var.h;
                    CharSequence charSequence = (CharSequence) arrayList4.get(i3);
                    if (z && str2.equals(mq3Var.N.e)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList.add(new k7(context, charSequence, null, this.b, z2));
                    arrayList2.add(new hq3(mq3Var, str2, (byte) 1));
                }
                s25Var.h(arrayList, arrayList2);
                return;
            default:
                ji2 ji2Var = (ji2) obj2;
                k4c k4cVar = (k4c) obj;
                ((dz0) obj4).dismiss();
                Activity X = nm.X((Activity) obj3);
                if (X != null) {
                    gj7.g1().edit().putBoolean("callmiconstart", ji2Var.a.q).apply();
                    yhf.g(X, this.b, k4cVar, false, null, null);
                    return;
                }
                return;
        }
    }
}
