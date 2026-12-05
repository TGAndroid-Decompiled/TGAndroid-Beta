package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ae2 implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ae2(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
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
                ((ee2) obj4).a();
                rj.D((Context) obj3, (hvb) obj2, new eh(this.b, (de2) obj, (byte) 4));
                return;
            case 1:
                dp3 dp3Var = (dp3) obj4;
                String str = (String) obj3;
                zn3 zn3Var = (zn3) obj2;
                rz4 rz4Var = (rz4) obj;
                dp3Var.getClass();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                    arrayList3.add(str);
                    arrayList4.add(zn3Var.a());
                }
                ArrayList o = ncc.o(null);
                int size = o.size();
                int i = 0;
                while (i < size) {
                    Object obj5 = o.get(i);
                    i++;
                    fcc fccVar = (fcc) obj5;
                    if (fccVar != null && hashSet.add(fccVar.a)) {
                        arrayList3.add(fccVar.a);
                        arrayList4.add(fccVar.b);
                    }
                }
                ArrayList n = ncc.n();
                int size2 = n.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj6 = n.get(i2);
                    i2++;
                    fcc fccVar2 = (fcc) obj6;
                    if (fccVar2 != null && hashSet.add(fccVar2.a)) {
                        arrayList3.add(fccVar2.a);
                        arrayList4.add(fccVar2.b);
                    }
                }
                zn3 zn3Var2 = dp3Var.K;
                if (zn3Var2 != null && zn3Var2.e != null && dp3Var.J != null) {
                    z = true;
                } else {
                    z = false;
                }
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    String str2 = (String) arrayList3.get(i3);
                    Context context = dp3Var.h;
                    CharSequence charSequence = (CharSequence) arrayList4.get(i3);
                    if (z && str2.equals(dp3Var.K.e)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList.add(new l7(context, charSequence, null, this.b, z2));
                    arrayList2.add(new xo3(dp3Var, str2, (byte) 1));
                }
                rz4Var.h(arrayList, arrayList2);
                return;
            default:
                di2 di2Var = (di2) obj2;
                TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = (TLRPC.TL_inputGroupCallSlug) obj;
                ((ly0) obj4).dismiss();
                Activity X = pl.X((Activity) obj3);
                if (X != null) {
                    kh7.e1().edit().putBoolean("callmiconstart", di2Var.a.q).apply();
                    psc.g(X, this.b, tL_inputGroupCallSlug, false, null, null);
                    return;
                }
                return;
        }
    }
}
