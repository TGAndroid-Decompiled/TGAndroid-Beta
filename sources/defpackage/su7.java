package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class su7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public su7(int i, PendingIntent pendingIntent, String str) {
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
        this.b = ev7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(nh9 nh9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(nh9Var);
    }

    public final tu7 b() {
        nh9[] nh9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                nh9 nh9Var = (nh9) obj;
                nh9Var.getClass();
                arrayList2.add(nh9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            nh9[] nh9VarArr2 = (nh9[]) arrayList.toArray(new nh9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            nh9VarArr = null;
        } else {
            nh9VarArr = (nh9[]) arrayList2.toArray(new nh9[arrayList2.size()]);
        }
        return new tu7(this.a, this.b, this.c, this.e, nh9VarArr, this.d, this.g, this.h);
    }
}
