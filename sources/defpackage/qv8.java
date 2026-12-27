package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class qv8 {
    public static kv3 a;
    public static final x25 b = new x25(25165824, (byte) 3);
    public static final t05 c = new t05(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final vh7 vh7Var, Runnable runnable) {
        TLRPC.Document I0 = vh7Var.I0();
        if (I0 != null) {
            final long j = I0.id;
            if (!kq7.w1(i).r4.M0.f && b.get(Long.valueOf(j)) == null && !c.containsKey(Long.valueOf(j))) {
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
                final TLRPC.Message message = vh7Var.k;
                final String language = qo6.D0().y.getLanguage();
                final float f = an.p;
                kv3 kv3Var = a;
                if (kv3Var == null) {
                    kv3Var = new kv3("pkpass", true);
                    a = kv3Var;
                }
                kv3Var.postRunnable(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.pv8.run():void");
                    }
                });
            }
        }
    }
}
