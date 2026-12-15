package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class pv7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public pv7(int i, PendingIntent pendingIntent, String str) {
        IconCompat e;
        if (i == 0) {
            e = null;
        } else {
            e = IconCompat.e(null, "", i);
        }
        Bundle bundle = new Bundle();
        this.d = true;
        this.h = true;
        this.a = e;
        this.b = bw7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(pi9 pi9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(pi9Var);
    }

    public final qv7 b() {
        pi9[] pi9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                pi9 pi9Var = (pi9) obj;
                pi9Var.getClass();
                arrayList2.add(pi9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            pi9[] pi9VarArr2 = (pi9[]) arrayList.toArray(new pi9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            pi9VarArr = null;
        } else {
            pi9VarArr = (pi9[]) arrayList2.toArray(new pi9[arrayList2.size()]);
        }
        return new qv7(this.a, this.b, this.c, this.e, pi9VarArr, this.d, this.g, this.h);
    }
}
