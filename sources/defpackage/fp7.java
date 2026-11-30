package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class fp7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public fp7(int i, PendingIntent pendingIntent, String str) {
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
        this.b = rp7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(bc9 bc9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(bc9Var);
    }

    public final gp7 b() {
        bc9[] bc9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                bc9 bc9Var = (bc9) obj;
                bc9Var.getClass();
                arrayList2.add(bc9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            bc9[] bc9VarArr2 = (bc9[]) arrayList.toArray(new bc9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            bc9VarArr = null;
        } else {
            bc9VarArr = (bc9[]) arrayList2.toArray(new bc9[arrayList2.size()]);
        }
        return new gp7(this.a, this.b, this.c, this.e, bc9VarArr, this.d, this.g, this.h);
    }
}
