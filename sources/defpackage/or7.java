package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class or7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public or7(int i, PendingIntent pendingIntent, String str) {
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
        this.b = as7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(me9 me9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(me9Var);
    }

    public final pr7 b() {
        me9[] me9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                me9 me9Var = (me9) obj;
                me9Var.getClass();
                arrayList2.add(me9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            me9[] me9VarArr2 = (me9[]) arrayList.toArray(new me9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            me9VarArr = null;
        } else {
            me9VarArr = (me9[]) arrayList2.toArray(new me9[arrayList2.size()]);
        }
        return new pr7(this.a, this.b, this.c, this.e, me9VarArr, this.d, this.g, this.h);
    }
}
