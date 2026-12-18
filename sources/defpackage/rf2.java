package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class rf2 implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public rf2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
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
                ((uf2) obj4).a();
                ek.D((Context) obj3, (f6c) obj2, new rh(this.b, (tf2) obj, (byte) 4));
                return;
            case 1:
                ns3 ns3Var = (ns3) obj4;
                String str = (String) obj3;
                jr3 jr3Var = (jr3) obj2;
                s55 s55Var = (s55) obj;
                ns3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(jr3Var.a());
                }
                ArrayList o = boc.o(null);
                int size = o.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = o.get(i);
                    i++;
                    tnc tncVar = (tnc) obj5;
                    if (tncVar != null && hashSet.add(tncVar.a)) {
                        arrayList3.add(tncVar.a);
                        arrayList4.add(tncVar.b);
                    }
                }
                ArrayList n = boc.n();
                int size2 = n.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = n.get(i2);
                    i2++;
                    tnc tncVar2 = (tnc) obj6;
                    if (tncVar2 != null && hashSet.add(tncVar2.a)) {
                        arrayList3.add(tncVar2.a);
                        arrayList4.add(tncVar2.b);
                    }
                }
                jr3 jr3Var2 = ns3Var.N;
                if (jr3Var2 != null && jr3Var2.e != null && ns3Var.M != null) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    Context context = ns3Var.h;
                    CharSequence charSequence = (CharSequence) arrayList4.get(i3);
                    if (z && str2.equals(ns3Var.N.e)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList.add(new m7(context, charSequence, null, this.b, z2));
                    arrayList2.add(new is3(ns3Var, str2, (byte) 1));
                }
                s55Var.h(arrayList, arrayList2);
                return;
            default:
                ck2 ck2Var = (ck2) obj2;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = (TLRPC.TL_inputGroupCallSlug) obj;
                ((jz0) obj4).dismiss();
                Activity X = cm.X((Activity) obj3);
                if (X != null) {
                    ep7.e1().edit().putBoolean("callmiconstart", ck2Var.a.q).apply();
                    u5d.g(X, this.b, tL_inputGroupCallSlug, false, null, null);
                    return;
                }
                return;
        }
    }
}
