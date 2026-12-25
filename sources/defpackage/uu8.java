package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class uu8 {
    public static ov3 a;
    public static final b35 b = new b35(25165824, (byte) 2);
    public static final x05 c = new x05(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final qh7 qh7Var, Runnable runnable) {
        TLRPC.Document I0 = qh7Var.I0();
        if (I0 != null) {
            final long j = I0.id;
            if (!cq7.w1(i).r4.K0.f && b.get(Long.valueOf(j)) == null && !c.containsKey(Long.valueOf(j))) {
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
                final TLRPC.Message message = qh7Var.k;
                final String language = uo6.D0().y.getLanguage();
                final float f = cn.p;
                ov3 ov3Var = a;
                if (ov3Var == null) {
                    ov3Var = new ov3("pkpass", true);
                    a = ov3Var;
                }
                ov3Var.postRunnable(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.tu8.run():void");
                    }
                });
            }
        }
    }
}
