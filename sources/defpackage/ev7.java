package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class ev7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public ev7(int i, PendingIntent pendingIntent, String str) {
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
        this.b = qv7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(wh9 wh9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(wh9Var);
    }

    public final fv7 b() {
        wh9[] wh9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                wh9 wh9Var = (wh9) obj;
                wh9Var.getClass();
                arrayList2.add(wh9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            wh9[] wh9VarArr2 = (wh9[]) arrayList.toArray(new wh9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            wh9VarArr = null;
        } else {
            wh9VarArr = (wh9[]) arrayList2.toArray(new wh9[arrayList2.size()]);
        }
        return new fv7(this.a, this.b, this.c, this.e, wh9VarArr, this.d, this.g, this.h);
    }
}
