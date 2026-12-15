package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class tv7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public tv7(int i, PendingIntent pendingIntent, String str) {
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
        this.b = fw7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(ti9 ti9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(ti9Var);
    }

    public final uv7 b() {
        ti9[] ti9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                ti9 ti9Var = (ti9) obj;
                ti9Var.getClass();
                arrayList2.add(ti9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            ti9[] ti9VarArr2 = (ti9[]) arrayList.toArray(new ti9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            ti9VarArr = null;
        } else {
            ti9VarArr = (ti9[]) arrayList2.toArray(new ti9[arrayList2.size()]);
        }
        return new uv7(this.a, this.b, this.c, this.e, ti9VarArr, this.d, this.g, this.h);
    }
}
