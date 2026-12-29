package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class fx7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public fx7(int i, PendingIntent pendingIntent, String str) {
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
        this.b = rx7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(qj9 qj9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(qj9Var);
    }

    public final gx7 b() {
        qj9[] qj9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                qj9 qj9Var = (qj9) obj;
                qj9Var.getClass();
                arrayList2.add(qj9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            qj9[] qj9VarArr2 = (qj9[]) arrayList.toArray(new qj9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            qj9VarArr = null;
        } else {
            qj9VarArr = (qj9[]) arrayList2.toArray(new qj9[arrayList2.size()]);
        }
        return new gx7(this.a, this.b, this.c, this.e, qj9VarArr, this.d, this.g, this.h);
    }
}
