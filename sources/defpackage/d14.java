package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
public final class d14 {
    public zue a;
    public c1d b;
    public ftb c;
    public int d;
    public int e = -1;
    public SparseIntArray f;
    public String g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;

    public final long a() {
        c1d c1dVar = this.b;
        if (c1dVar != null) {
            return c1dVar.id;
        }
        ftb ftbVar = this.c;
        if (ftbVar != null) {
            return ftbVar.gift.gift_id;
        }
        return 0L;
    }

    public final d1d b(int i) {
        ArrayList<d1d> arrayList;
        c1d c1dVar = this.b;
        if (c1dVar != null) {
            arrayList = c1dVar.settings;
        } else {
            ftb ftbVar = this.c;
            if (ftbVar != null) {
                arrayList = ftbVar.theme_settings;
            }
            return null;
        }
        if (arrayList != null && i >= 0 && arrayList.size() > i) {
            return arrayList.get(i);
        }
        return null;
    }
}
