package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class k38 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public k38(int i, PendingIntent pendingIntent, String str) {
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
        this.b = w38.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(jr9 jr9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(jr9Var);
    }

    public final l38 b() {
        jr9[] jr9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                jr9 jr9Var = (jr9) obj;
                jr9Var.getClass();
                arrayList2.add(jr9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            jr9[] jr9VarArr2 = (jr9[]) arrayList.toArray(new jr9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            jr9VarArr = null;
        } else {
            jr9VarArr = (jr9[]) arrayList2.toArray(new jr9[arrayList2.size()]);
        }
        return new l38(this.a, this.b, this.c, this.e, jr9VarArr, this.d, this.g, this.h);
    }
}
