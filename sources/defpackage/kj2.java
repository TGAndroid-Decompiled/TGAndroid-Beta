package defpackage;

import j$.util.DesugarCollections;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import org.json.JSONArray;
import org.json.JSONObject;
public final class kj2 implements r63 {
    public final byte a;
    public final ArrayList b;

    public kj2(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                File file = new File(System.getProperty("java.io.tmpdir"));
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.b = new ArrayList();
                return;
            case 3:
            default:
                this.b = new ArrayList();
                return;
            case 4:
                this.b = new ArrayList();
                return;
            case 5:
                this.b = new ArrayList();
                return;
        }
    }

    @Override
    public final long a(long j) {
        ArrayList arrayList = this.b;
        if (!arrayList.isEmpty()) {
            if (j < ((s63) arrayList.get(0)).b) {
                return ((s63) arrayList.get(0)).b;
            }
            for (int i = 1; i < arrayList.size(); i++) {
                long j2 = ((s63) arrayList.get(i)).b;
                if (j < j2) {
                    long j3 = ((s63) arrayList.get(i - 1)).d;
                    if (j3 != -9223372036854775807L && j3 > j && j3 < j2) {
                        return j3;
                    }
                    return j2;
                }
            }
            long j4 = ((s63) sye.b(arrayList)).d;
            if (j4 != -9223372036854775807L && j < j4) {
                return j4;
            }
            return Long.MIN_VALUE;
        }
        return Long.MIN_VALUE;
    }

    @Override
    public final boolean b(defpackage.s63 r10, long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kj2.b(s63, long):boolean");
    }

    @Override
    public final ys5 c(long j) {
        int f = f(j);
        if (f == 0) {
            ws5 ws5Var = ys5.b;
            return ig9.e;
        }
        s63 s63Var = (s63) this.b.get(f - 1);
        long j2 = s63Var.d;
        if (j2 != -9223372036854775807L && j >= j2) {
            ws5 ws5Var2 = ys5.b;
            return ig9.e;
        }
        return s63Var.a;
    }

    @Override
    public final void clear() {
        byte b = this.a;
        ArrayList arrayList = this.b;
        switch (b) {
            case 2:
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (obj != null) {
                        lec.d();
                        return;
                    }
                    try {
                        throw null;
                        break;
                    } catch (Exception e) {
                        hp7.d.log(Level.WARNING, "could not delete file ", (Throwable) e);
                    }
                }
                arrayList.clear();
                return;
            default:
                arrayList.clear();
                return;
        }
    }

    @Override
    public final long d(long j) {
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty() || j < ((s63) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        for (int i = 1; i < arrayList.size(); i++) {
            long j2 = ((s63) arrayList.get(i)).b;
            int i2 = (j > j2 ? 1 : (j == j2 ? 0 : -1));
            if (i2 == 0) {
                return j2;
            }
            if (i2 < 0) {
                s63 s63Var = (s63) arrayList.get(i - 1);
                long j3 = s63Var.d;
                if (j3 != -9223372036854775807L && j3 <= j) {
                    return j3;
                }
                return s63Var.b;
            }
        }
        s63 s63Var2 = (s63) sye.b(arrayList);
        long j4 = s63Var2.d;
        if (j4 != -9223372036854775807L && j >= j4) {
            return j4;
        }
        return s63Var2.b;
    }

    @Override
    public final void e(long j) {
        int f = f(j);
        if (f == 0) {
            return;
        }
        ArrayList arrayList = this.b;
        long j2 = ((s63) arrayList.get(f - 1)).d;
        if (j2 == -9223372036854775807L || j2 >= j) {
            f--;
        }
        arrayList.subList(0, f).clear();
    }

    public final int f(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                if (j < ((s63) arrayList.get(i)).b) {
                    return i;
                }
                i++;
            } else {
                return arrayList.size();
            }
        }
    }

    public final synchronized List g() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.b));
    }

    public final jj2 h(int i) {
        return (jj2) this.b.get(i);
    }

    public final ArrayList i(int i, int i2, int i3, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.b;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        int size = arrayList3.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList3.get(i4);
            i4++;
            int[] iArr = (int[]) obj;
            if (!z || iArr[2] != 0) {
                if (i3 != 0) {
                    if (iArr[2] <= i3) {
                        arrayList.add(iArr);
                        arrayList2.remove(iArr);
                    }
                } else if (iArr[0] == i) {
                    if (i2 != 0 && iArr[1] != i2) {
                    }
                    arrayList.add(iArr);
                    arrayList2.remove(iArr);
                }
            }
        }
        return arrayList;
    }

    public kj2(ArrayList arrayList) {
        this.a = (byte) 0;
        this.b = arrayList;
    }

    public kj2(jj2 jj2Var) {
        this.a = (byte) 0;
        ArrayList arrayList = new ArrayList(1);
        this.b = arrayList;
        arrayList.add(jj2Var);
    }

    public kj2(JSONArray jSONArray) {
        this.a = (byte) 3;
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new qv8(optJSONObject));
                }
            }
        }
        this.b = arrayList;
    }
}
