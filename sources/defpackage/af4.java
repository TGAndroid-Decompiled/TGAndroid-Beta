package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
public final class af4 {
    public final se4 a;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int k;
    public xe4 l;
    public final ArrayList b = new ArrayList();
    public final HashMap c = new HashMap();
    public final wy3 d = new wy3(this, (byte) 23);
    public int j = 100;

    public af4(se4 se4Var) {
        this.a = se4Var;
    }

    public final void a(int i, int i2, ArrayList arrayList) {
        int intValue;
        if (i == this.k && this.f) {
            boolean z = false;
            this.f = false;
            int size = arrayList.size();
            HashMap hashMap = this.c;
            ArrayList arrayList2 = this.b;
            if (i2 != -1 && i2 != -2) {
                long j = 2000;
                if (i2 >= 0) {
                    e(Math.max(i2 * 1000, 2000L));
                    return;
                }
                if (i2 == -3) {
                    if (size > 1) {
                        this.j = size / 2;
                        e(0L);
                        return;
                    }
                    xe4 xe4Var = (xe4) arrayList2.remove(0);
                    Integer num = (Integer) hashMap.remove(Long.valueOf(xe4Var.c));
                    if (num == null) {
                        intValue = 1;
                    } else {
                        intValue = num.intValue() + 1;
                    }
                    if (intValue < 3) {
                        arrayList2.add(xe4Var);
                        hashMap.put(Long.valueOf(xe4Var.c), Integer.valueOf(intValue));
                    }
                    d();
                    this.j = 100;
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        if (!hashMap.containsKey(Long.valueOf(((xe4) obj).c))) {
                            e(0L);
                            return;
                        }
                    }
                }
                if (i2 != -5) {
                    this.i = Math.min(this.i + 1, 8);
                }
                if (i2 == -3) {
                    z = true;
                }
                this.h = z;
                if (i2 != -5) {
                    j = 2000 << (this.i - 1);
                }
                e(j);
                return;
            }
            arrayList2.subList(0, size).clear();
            int size3 = arrayList.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj2 = arrayList.get(i4);
                i4++;
                hashMap.remove(Long.valueOf(((xe4) obj2).c));
            }
            d();
            this.j = 100;
            this.i = 0;
            if (!arrayList2.isEmpty()) {
                e(0L);
            }
        }
    }

    public final void b(xe4 xe4Var) {
        c();
        xe4 xe4Var2 = this.l;
        if (xe4Var2 != null && xe4Var2.c == xe4Var.c) {
            this.l = null;
        }
        this.b.add(xe4Var);
        d();
        if (this.h) {
            ue4.e.cancelRunnable(this.d);
            this.g = false;
            this.h = false;
        }
        e(1000L);
    }

    public final void c() {
        se4 se4Var = this.a;
        if (!this.e) {
            this.e = true;
            ArrayList arrayList = new ArrayList();
            String[] split = a.b.getSharedPreferences("feed_events", 0).getString("outbox" + se4Var.a, "").split("\n");
            int length = split.length;
            boolean z = false;
            for (int i = 0; i < length; i++) {
                String trim = split[i].trim();
                if (!trim.isEmpty()) {
                    try {
                        boolean startsWith = trim.startsWith("~");
                        if (startsWith) {
                            trim = trim.substring(1);
                        }
                        arrayList.add(xe4.a(trim));
                        z |= startsWith;
                    } catch (RuntimeException unused) {
                        z = true;
                    }
                }
            }
            this.b.addAll(0, arrayList);
            if (z) {
                d();
            }
        }
    }

    public final void d() {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append(((xe4) obj).b());
            sb.append('\n');
        }
        if (this.l != null) {
            sb.append('~');
            sb.append(this.l.b());
            sb.append('\n');
        }
        se4 se4Var = this.a;
        String sb2 = sb.toString();
        a.b.getSharedPreferences("feed_events", 0).edit().putString("outbox" + se4Var.a, sb2).apply();
    }

    public final void e(long j) {
        if (!this.g && !this.f) {
            this.g = true;
            ue4.e.postRunnable(this.d, j);
        }
    }
}
