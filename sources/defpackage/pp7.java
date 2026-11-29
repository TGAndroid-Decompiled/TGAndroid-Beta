package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class pp7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public pp7(int i, PendingIntent pendingIntent, String str) {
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
        this.b = bq7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(lc9 lc9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(lc9Var);
    }

    public final qp7 b() {
        lc9[] lc9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                lc9 lc9Var = (lc9) obj;
                lc9Var.getClass();
                arrayList2.add(lc9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            lc9[] lc9VarArr2 = (lc9[]) arrayList.toArray(new lc9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            lc9VarArr = null;
        } else {
            lc9VarArr = (lc9[]) arrayList2.toArray(new lc9[arrayList2.size()]);
        }
        return new qp7(this.a, this.b, this.c, this.e, lc9VarArr, this.d, this.g, this.h);
    }
}
