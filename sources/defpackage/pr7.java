package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class pr7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public pr7(int i, PendingIntent pendingIntent, String str) {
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
        this.b = bs7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(ne9 ne9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(ne9Var);
    }

    public final qr7 b() {
        ne9[] ne9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                ne9 ne9Var = (ne9) obj;
                ne9Var.getClass();
                arrayList2.add(ne9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            ne9[] ne9VarArr2 = (ne9[]) arrayList.toArray(new ne9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            ne9VarArr = null;
        } else {
            ne9VarArr = (ne9[]) arrayList2.toArray(new ne9[arrayList2.size()]);
        }
        return new qr7(this.a, this.b, this.c, this.e, ne9VarArr, this.d, this.g, this.h);
    }
}
