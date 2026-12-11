package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ie2 implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ie2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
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
                ((me2) obj4).a();
                ck.D((Context) obj3, (ewb) obj2, new ph(this.b, (le2) obj, (byte) 4));
                return;
            case 1:
                kp3 kp3Var = (kp3) obj4;
                String str = (String) obj3;
                ho3 ho3Var = (ho3) obj2;
                w05 w05Var = (w05) obj;
                kp3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(ho3Var.a());
                }
                ArrayList o = hdc.o(null);
                int size = o.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = o.get(i);
                    i++;
                    zcc zccVar = (zcc) obj5;
                    if (zccVar != null && hashSet.add(zccVar.a)) {
                        arrayList3.add(zccVar.a);
                        arrayList4.add(zccVar.b);
                    }
                }
                ArrayList n = hdc.n();
                int size2 = n.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = n.get(i2);
                    i2++;
                    zcc zccVar2 = (zcc) obj6;
                    if (zccVar2 != null && hashSet.add(zccVar2.a)) {
                        arrayList3.add(zccVar2.a);
                        arrayList4.add(zccVar2.b);
                    }
                }
                ho3 ho3Var2 = kp3Var.K;
                if (ho3Var2 != null && ho3Var2.e != null && kp3Var.J != null) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    Context context = kp3Var.h;
                    CharSequence charSequence = (CharSequence) arrayList4.get(i3);
                    if (z && str2.equals(kp3Var.K.e)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList.add(new m7(context, charSequence, null, this.b, z2));
                    arrayList2.add(new fp3(kp3Var, str2, (byte) 1));
                }
                w05Var.h(arrayList, arrayList2);
                return;
            default:
                mi2 mi2Var = (mi2) obj2;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = (TLRPC.TL_inputGroupCallSlug) obj;
                ((vy0) obj4).dismiss();
                Activity X = am.X((Activity) obj3);
                if (X != null) {
                    li7.e1().edit().putBoolean("callmiconstart", mi2Var.a.q).apply();
                    gtc.g(X, this.b, tL_inputGroupCallSlug, false, null, null);
                    return;
                }
                return;
        }
    }
}
