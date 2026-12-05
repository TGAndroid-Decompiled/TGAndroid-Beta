package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
public final class st7 {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public byte g;
    public boolean h;

    public st7(int i, PendingIntent pendingIntent, String str) {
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
        this.b = eu7.c(str);
        this.c = pendingIntent;
        this.e = bundle;
        this.f = null;
        this.d = true;
        this.g = (byte) 0;
        this.h = true;
    }

    public final void a(ig9 ig9Var) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(ig9Var);
    }

    public final tt7 b() {
        ig9[] ig9VarArr;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.f;
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList3.get(i);
                i++;
                ig9 ig9Var = (ig9) obj;
                ig9Var.getClass();
                arrayList2.add(ig9Var);
            }
        }
        if (!arrayList.isEmpty()) {
            ig9[] ig9VarArr2 = (ig9[]) arrayList.toArray(new ig9[arrayList.size()]);
        }
        if (arrayList2.isEmpty()) {
            ig9VarArr = null;
        } else {
            ig9VarArr = (ig9[]) arrayList2.toArray(new ig9[arrayList2.size()]);
        }
        return new tt7(this.a, this.b, this.c, this.e, ig9VarArr, this.d, this.g, this.h);
    }
}
