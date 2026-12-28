package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.messenger.a;
public final class ks3 {
    public static ArrayList j;
    public static ks3 k;
    public static final ArrayList l = new ArrayList();
    public static final bx m = new bx((byte) 6);
    public ArrayList a;
    public SparseIntArray b;
    public ArrayList c;
    public int d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    public o1 i;

    public static void a(Runnable runnable) {
        if (Thread.currentThread() != a.d.getLooper().getThread()) {
            boolean z = y21.a;
            tg4.g(new RuntimeException("wrong thread"), true);
            return;
        }
        if (j == null) {
            ArrayList arrayList = l;
            if (!arrayList.isEmpty()) {
                j = (ArrayList) rh4.n(1, arrayList);
            } else {
                j = new ArrayList(100);
            }
            nm.h3(m);
        }
        j.add(runnable);
    }
}
