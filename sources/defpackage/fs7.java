package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class fs7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public fs7(int i, PendingIntent pendingIntent, String str) {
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
        this.b = rs7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(df9 df9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(df9Var);
    }

    public final gs7 b() {
        df9[] df9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                df9 df9Var = (df9) obj;
                df9Var.getClass();
                arrayList2.add(df9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            df9[] df9VarArr2 = (df9[]) arrayList.toArray(new df9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            df9VarArr = null;
        } else {
            df9VarArr = (df9[]) arrayList2.toArray(new df9[arrayList2.size()]);
        }
        return new gs7(this.a, this.b, this.c, this.e, df9VarArr, this.d, this.g, this.h);
    }
}
