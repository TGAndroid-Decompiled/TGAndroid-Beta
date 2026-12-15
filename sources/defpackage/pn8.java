package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class pn8 {
    public static tr3 a;
    public static final vx4 b = new vx4(25165824, (byte) 2);
    public static final pv4 c = new pv4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final ab7 ab7Var, Runnable runnable) {
        TLRPC.Document F0 = ab7Var.F0();
        if (F0 != null) {
            final long j = F0.id;
            if (!lj7.s1(i).n4.E0.f && b.get(Long.valueOf(j)) == null && !c.containsKey(Long.valueOf(j))) {
                HashMap hashMap = d;
                ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j));
                if (arrayList != null) {
                    if (runnable != null) {
                        arrayList.add(runnable);
                    }
                    e.add(Long.valueOf(j));
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                if (runnable != null) {
                    arrayList2.add(runnable);
                }
                hashMap.put(Long.valueOf(j), arrayList2);
                final TLRPC.Message message = ab7Var.k;
                final String language = hi6.D0().y.getLanguage();
                final float f = bm.p;
                tr3 tr3Var = a;
                if (tr3Var == null) {
                    tr3Var = new tr3("pkpass", true);
                    a = tr3Var;
                }
                tr3Var.postRunnable(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.on8.run():void");
                    }
                });
            }
        }
    }
}
