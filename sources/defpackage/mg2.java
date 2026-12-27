package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class mg2 implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public mg2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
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
                ((pg2) obj4).a();
                dl.D((Context) obj3, (krd) obj2, new qi(this.b, (og2) obj, (byte) 4));
                return;
            case 1:
                nt3 nt3Var = (nt3) obj4;
                String str = (String) obj3;
                hs3 hs3Var = (hs3) obj2;
                t65 t65Var = (t65) obj;
                nt3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(hs3Var.a());
                }
                ArrayList o = l9e.o(null);
                int size = o.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = o.get(i);
                    i++;
                    d9e d9eVar = (d9e) obj5;
                    if (d9eVar != null && hashSet.add(d9eVar.a)) {
                        arrayList3.add(d9eVar.a);
                        arrayList4.add(d9eVar.b);
                    }
                }
                ArrayList n = l9e.n();
                int size2 = n.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = n.get(i2);
                    i2++;
                    d9e d9eVar2 = (d9e) obj6;
                    if (d9eVar2 != null && hashSet.add(d9eVar2.a)) {
                        arrayList3.add(d9eVar2.a);
                        arrayList4.add(d9eVar2.b);
                    }
                }
                hs3 hs3Var2 = nt3Var.N;
                if (hs3Var2 != null && hs3Var2.e != null && nt3Var.M != null) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    Context context = nt3Var.h;
                    CharSequence charSequence = (CharSequence) arrayList4.get(i3);
                    if (z && str2.equals(nt3Var.N.e)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList.add(new m7(context, charSequence, null, this.b, z2));
                    arrayList2.add(new it3(nt3Var, str2, (byte) 1));
                }
                t65Var.h(arrayList, arrayList2);
                return;
            default:
                wk2 wk2Var = (wk2) obj2;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = (TLRPC.TL_inputGroupCallSlug) obj;
                ((d01) obj4).dismiss();
                Activity X = an.X((Activity) obj3);
                if (X != null) {
                    kq7.g1().edit().putBoolean("callmiconstart", wk2Var.a.q).apply();
                    lre.g(X, this.b, tL_inputGroupCallSlug, false, null, null);
                    return;
                }
                return;
        }
    }
}
