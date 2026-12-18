package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
public final class l49 implements m83 {
    public final ArrayList a;

    public l49(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new k49(optJSONObject));
                }
            }
        }
        this.a = arrayList;
    }

    @Override
    public final long a(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j < ((n83) arrayList.get(0)).b) {
                return ((n83) arrayList.get(0)).b;
            }
            for (int i = 1; i < arrayList.size(); i++) {
                long j2 = ((n83) arrayList.get(i)).b;
                if (j < j2) {
                    long j3 = ((n83) arrayList.get(i - 1)).d;
                    if (j3 != -9223372036854775807L && j3 > j && j3 < j2) {
                        return j3;
                    }
                    return j2;
                }
            }
            long j4 = ((n83) kcf.c(arrayList)).d;
            if (j4 != -9223372036854775807L && j < j4) {
                return j4;
            }
            return Long.MIN_VALUE;
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final boolean b(defpackage.n83 r10, long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l49.b(n83, long):boolean");
    }

    @Override
    public final uz5 c(long j) {
        int f = f(j);
        if (f == 0) {
            xu4 xu4Var = uz5.b;
            return hp9.e;
        }
        n83 n83Var = (n83) this.a.get(f - 1);
        long j2 = n83Var.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            xu4 xu4Var2 = uz5.b;
            return hp9.e;
        }
        return n83Var.a;
    }

    @Override
    public final void clear() {
        this.a.clear();
    }

    @Override
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty() || j < ((n83) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((n83) arrayList.get(i)).b;
            int i2 = (j > j2 ? 1 : (j == j2 ? 0 : -1));
            if (i2 == 0) {
                return j2;
            }
            if (i2 < 0) {
                n83 n83Var = (n83) arrayList.get(i - 1);
                long j3 = n83Var.d;
                if (j3 != -9223372036854775807L && j3 <= j) {
                    return j3;
                }
                return n83Var.b;
            }
        }
        n83 n83Var2 = (n83) kcf.c(arrayList);
        long j4 = n83Var2.d;
        if (j4 != -9223372036854775807L && j >= j4) {
            return j4;
        }
        return n83Var2.b;
    }

    @Override
    public final void e(long j) {
        int f = f(j);
        if (f == 0) {
            return;
        }
        ArrayList arrayList = this.a;
        long j2 = ((n83) arrayList.get(f - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            f--;
        }
        arrayList.subList(0, f).clear();
    }

    public final int f(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i < arrayList.size()) {
                if (j < ((n83) arrayList.get(i)).b) {
                    return i;
                }
                i++;
            } else {
                return arrayList.size();
            }
        }
    }

    public final synchronized List g() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.a));
    }

    public l49(byte b) {
        switch (b) {
            case 2:
                this.a = new ArrayList();
                return;
            default:
                this.a = new ArrayList();
                return;
        }
    }

    public l49(ArrayList arrayList) {
        this.a = arrayList;
    }
}
