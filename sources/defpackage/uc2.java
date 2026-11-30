package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class uc2 implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public uc2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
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
                ((xc2) obj4).a();
                jj.D((Context) obj3, (trb) obj2, new wg(this.b, (wc2) obj, (byte) 4));
                return;
            case 1:
                on3 on3Var = (on3) obj4;
                String str = (String) obj3;
                om3 om3Var = (om3) obj2;
                rx4 rx4Var = (rx4) obj;
                on3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(om3Var.a());
                }
                ArrayList n = y8c.n(null);
                int size = n.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = n.get(i);
                    i++;
                    r8c r8cVar = (r8c) obj5;
                    if (r8cVar != null && hashSet.add(r8cVar.a)) {
                        arrayList3.add(r8cVar.a);
                        arrayList4.add(r8cVar.b);
                    }
                }
                ArrayList m = y8c.m();
                int size2 = m.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = m.get(i2);
                    i2++;
                    r8c r8cVar2 = (r8c) obj6;
                    if (r8cVar2 != null && hashSet.add(r8cVar2.a)) {
                        arrayList3.add(r8cVar2.a);
                        arrayList4.add(r8cVar2.b);
                    }
                }
                om3 om3Var2 = on3Var.K;
                if (om3Var2 != null && om3Var2.e != null && on3Var.J != null) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    Context context = on3Var.h;
                    CharSequence charSequence = (CharSequence) arrayList4.get(i3);
                    if (z && str2.equals(on3Var.K.e)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList.add(new k7(context, charSequence, null, this.b, z2));
                    arrayList2.add(new jn3(on3Var, str2, (byte) 1));
                }
                rx4Var.h(arrayList, arrayList2);
                return;
            default:
                yg2 yg2Var = (yg2) obj2;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = (TLRPC.TL_inputGroupCallSlug) obj;
                ((nx0) obj4).dismiss();
                Activity X = hl.X((Activity) obj3);
                if (X != null) {
                    ef7.e1().edit().putBoolean("callmiconstart", yg2Var.a.q).apply();
                    yoc.g(X, this.b, tL_inputGroupCallSlug, false, null, null);
                    return;
                }
                return;
        }
    }
}
