package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class mq7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public mq7(int i, PendingIntent pendingIntent, String str) {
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
        this.b = yq7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(id9 id9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(id9Var);
    }

    public final nq7 b() {
        id9[] id9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                id9 id9Var = (id9) obj;
                id9Var.getClass();
                arrayList2.add(id9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            id9[] id9VarArr2 = (id9[]) arrayList.toArray(new id9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            id9VarArr = null;
        } else {
            id9VarArr = (id9[]) arrayList2.toArray(new id9[arrayList2.size()]);
        }
        return new nq7(this.a, this.b, this.c, this.e, id9VarArr, this.d, this.g, this.h);
    }
}
