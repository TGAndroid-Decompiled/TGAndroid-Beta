package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
public abstract class m6a {
    public static final HashMap a = new HashMap();
    public static final HashSet b = new HashSet();
    public static final HashMap c = new HashMap();

    public static int a(long j) {
        long[] jArr = (long[]) a.get(Long.valueOf(j));
        if (jArr == null) {
            return 0;
        }
        return (int) jArr[0];
    }

    public static void b(long j, File file, Runnable runnable) {
        if (!a.containsKey(Long.valueOf(j))) {
            HashMap hashMap = c;
            ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j));
            if (arrayList == null) {
                Long valueOf = Long.valueOf(j);
                ArrayList arrayList2 = new ArrayList();
                hashMap.put(valueOf, arrayList2);
                arrayList = arrayList2;
            }
            if (!arrayList.contains(runnable)) {
                arrayList.add(runnable);
            }
            if (file != null && b.add(Long.valueOf(j))) {
                Utilities.e.b(new t5a(file, j, (byte) 1));
            }
        }
    }
}
