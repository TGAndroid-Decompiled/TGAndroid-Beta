package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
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
                ((je2) obj4).a();
                xj.D((Context) obj3, (nvb) obj2, new kh(this.b, (ie2) obj, (byte) 4));
                return;
            case 1:
                ip3 ip3Var = (ip3) obj4;
                String str = (String) obj3;
                fo3 fo3Var = (fo3) obj2;
                xz4 xz4Var = (xz4) obj;
                ip3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(fo3Var.a());
                }
                ArrayList o = tcc.o(null);
                int size = o.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = o.get(i);
                    i++;
                    lcc lccVar = (lcc) obj5;
                    if (lccVar != null && hashSet.add(lccVar.a)) {
                        arrayList3.add(lccVar.a);
                        arrayList4.add(lccVar.b);
                    }
                }
                ArrayList n = tcc.n();
                int size2 = n.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = n.get(i2);
                    i2++;
                    lcc lccVar2 = (lcc) obj6;
                    if (lccVar2 != null && hashSet.add(lccVar2.a)) {
                        arrayList3.add(lccVar2.a);
                        arrayList4.add(lccVar2.b);
                    }
                }
                fo3 fo3Var2 = ip3Var.K;
                if (fo3Var2 != null && fo3Var2.e != null && ip3Var.J != null) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    Context context = ip3Var.h;
                    CharSequence charSequence = (CharSequence) arrayList4.get(i3);
                    if (z && str2.equals(ip3Var.K.e)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList.add(new m7(context, charSequence, null, this.b, z2));
                    arrayList2.add(new dp3(ip3Var, str2, (byte) 1));
                }
                xz4Var.h(arrayList, arrayList2);
                return;
            default:
                ii2 ii2Var = (ii2) obj2;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = (TLRPC.TL_inputGroupCallSlug) obj;
                ((qy0) obj4).dismiss();
                Activity X = ul.X((Activity) obj3);
                if (X != null) {
                    qh7.e1().edit().putBoolean("callmiconstart", ii2Var.a.q).apply();
                    xsc.g(X, this.b, tL_inputGroupCallSlug, false, null, null);
                    return;
                }
                return;
        }
    }
}
