package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class lr7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public lr7(int i, PendingIntent pendingIntent, String str) {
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
        this.b = xr7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(je9 je9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(je9Var);
    }

    public final mr7 b() {
        je9[] je9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                je9 je9Var = (je9) obj;
                je9Var.getClass();
                arrayList2.add(je9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            je9[] je9VarArr2 = (je9[]) arrayList.toArray(new je9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            je9VarArr = null;
        } else {
            je9VarArr = (je9[]) arrayList2.toArray(new je9[arrayList2.size()]);
        }
        return new mr7(this.a, this.b, this.c, this.e, je9VarArr, this.d, this.g, this.h);
    }
}
