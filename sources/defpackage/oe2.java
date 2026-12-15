package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class oe2 implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public oe2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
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
                ((se2) obj4).a();
                dk.D((Context) obj3, (yxb) obj2, new qh(this.b, (re2) obj, (byte) 4));
                return;
            case 1:
                zp3 zp3Var = (zp3) obj4;
                String str = (String) obj3;
                uo3 uo3Var = (uo3) obj2;
                o15 o15Var = (o15) obj;
                zp3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(uo3Var.a());
                }
                ArrayList o = hfc.o(null);
                int size = o.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = o.get(i);
                    i++;
                    zec zecVar = (zec) obj5;
                    if (zecVar != null && hashSet.add(zecVar.a)) {
                        arrayList3.add(zecVar.a);
                        arrayList4.add(zecVar.b);
                    }
                }
                ArrayList n = hfc.n();
                int size2 = n.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = n.get(i2);
                    i2++;
                    zec zecVar2 = (zec) obj6;
                    if (zecVar2 != null && hashSet.add(zecVar2.a)) {
                        arrayList3.add(zecVar2.a);
                        arrayList4.add(zecVar2.b);
                    }
                }
                uo3 uo3Var2 = zp3Var.K;
                if (uo3Var2 != null && uo3Var2.e != null && zp3Var.J != null) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    Context context = zp3Var.h;
                    CharSequence charSequence = (CharSequence) arrayList4.get(i3);
                    if (z && str2.equals(zp3Var.K.e)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList.add(new m7(context, charSequence, null, this.b, z2));
                    arrayList2.add(new up3(zp3Var, str2, (byte) 1));
                }
                o15Var.h(arrayList, arrayList2);
                return;
            default:
                yi2 yi2Var = (yi2) obj2;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = (TLRPC.TL_inputGroupCallSlug) obj;
                ((vy0) obj4).dismiss();
                Activity X = bm.X((Activity) obj3);
                if (X != null) {
                    lj7.e1().edit().putBoolean("callmiconstart", yi2Var.a.q).apply();
                    hvc.g(X, this.b, tL_inputGroupCallSlug, false, null, null);
                    return;
                }
                return;
        }
    }
}
