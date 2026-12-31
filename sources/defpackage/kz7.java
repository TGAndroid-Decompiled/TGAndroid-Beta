package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
public final class kz7 implements ss7 {
    public final String a;
    public final int b;
    public final long c;
    public final iz7 d;

    public kz7(String str, int i, long j, iz7 iz7Var) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = iz7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        fac facVar;
        if (i == 1 && objArr.length >= 2) {
            Object obj = objArr[1];
            if (obj instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    if ((obj2 instanceof z77) && (facVar = ((z77) obj2).k) != null) {
                        gac gacVar = facVar.action;
                        if (gacVar instanceof ldc) {
                            fwc fwcVar = ((ldc) gacVar).gift;
                            if (fwcVar instanceof nxc) {
                                String str = ((nxc) fwcVar).slug;
                                String str2 = this.a;
                                if (TextUtils.equals(str2, str)) {
                                    l0b v = l0b.v(this.b, false);
                                    v.O(str2);
                                    v.M(this.c);
                                    this.d.run();
                                    return;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
    }
}
