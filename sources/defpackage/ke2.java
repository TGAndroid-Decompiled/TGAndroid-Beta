package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ke2 implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ke2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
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
                ((ne2) obj4).a();
                dk.D((Context) obj3, (iwb) obj2, new qh(this.b, (me2) obj, (byte) 4));
                return;
            case 1:
                lp3 lp3Var = (lp3) obj4;
                String str = (String) obj3;
                io3 io3Var = (io3) obj2;
                w05 w05Var = (w05) obj;
                lp3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(io3Var.a());
                }
                ArrayList o = ndc.o(null);
                int size = o.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = o.get(i);
                    i++;
                    fdc fdcVar = (fdc) obj5;
                    if (fdcVar != null && hashSet.add(fdcVar.a)) {
                        arrayList3.add(fdcVar.a);
                        arrayList4.add(fdcVar.b);
                    }
                }
                ArrayList n = ndc.n();
                int size2 = n.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = n.get(i2);
                    i2++;
                    fdc fdcVar2 = (fdc) obj6;
                    if (fdcVar2 != null && hashSet.add(fdcVar2.a)) {
                        arrayList3.add(fdcVar2.a);
                        arrayList4.add(fdcVar2.b);
                    }
                }
                io3 io3Var2 = lp3Var.K;
                if (io3Var2 != null && io3Var2.e != null && lp3Var.J != null) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    Context context = lp3Var.h;
                    CharSequence charSequence = (CharSequence) arrayList4.get(i3);
                    if (z && str2.equals(lp3Var.K.e)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList.add(new m7(context, charSequence, null, this.b, z2));
                    arrayList2.add(new gp3(lp3Var, str2, (byte) 1));
                }
                w05Var.h(arrayList, arrayList2);
                return;
            default:
                mi2 mi2Var = (mi2) obj2;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = (TLRPC.TL_inputGroupCallSlug) obj;
                ((vy0) obj4).dismiss();
                Activity X = bm.X((Activity) obj3);
                if (X != null) {
                    xi7.e1().edit().putBoolean("callmiconstart", mi2Var.a.q).apply();
                    ptc.g(X, this.b, tL_inputGroupCallSlug, false, null, null);
                    return;
                }
                return;
        }
    }
}
