package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class f38 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public f38(int i, PendingIntent pendingIntent, String str) {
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
        this.b = r38.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(dr9 dr9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(dr9Var);
    }

    public final g38 b() {
        dr9[] dr9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                dr9 dr9Var = (dr9) obj;
                dr9Var.getClass();
                arrayList2.add(dr9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            dr9[] dr9VarArr2 = (dr9[]) arrayList.toArray(new dr9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            dr9VarArr = null;
        } else {
            dr9VarArr = (dr9[]) arrayList2.toArray(new dr9[arrayList2.size()]);
        }
        return new g38(this.a, this.b, this.c, this.e, dr9VarArr, this.d, this.g, this.h);
    }
}
