package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class uv8 {
    public static qv3 a;
    public static final d35 b = new d35(25165824, (byte) 3);
    public static final z05 c = new z05(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final fi7 fi7Var, Runnable runnable) {
        TLRPC.Document I0 = fi7Var.I0();
        if (I0 != null) {
            final long j = I0.id;
            if (!pq7.v1(i).r4.K0.f && b.get(Long.valueOf(j)) == null && !c.containsKey(Long.valueOf(j))) {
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
                final TLRPC.Message message = fi7Var.k;
                final String language = xo6.D0().y.getLanguage();
                final float f = cn.p;
                qv3 qv3Var = a;
                if (qv3Var == null) {
                    qv3Var = new qv3("pkpass", true);
                    a = qv3Var;
                }
                qv3Var.postRunnable(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.tv8.run():void");
                    }
                });
            }
        }
    }
}
