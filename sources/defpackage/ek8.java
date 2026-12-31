package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class ek8 {
    public static uq3 a;
    public static final iw4 b = new iw4(25165824, (byte) 3);
    public static final eu4 c = new eu4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final z77 z77Var, Runnable runnable) {
        TLRPC.Document I0 = z77Var.I0();
        if (I0 != null) {
            final long j = I0.id;
            if (!gg7.w1(i).r4.M0.f && b.get(Long.valueOf(j)) == null && !c.containsKey(Long.valueOf(j))) {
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
                final fac facVar = z77Var.k;
                final String language = rf6.D0().y.getLanguage();
                final float f = pm.p;
                uq3 uq3Var = a;
                if (uq3Var == null) {
                    uq3Var = new uq3("pkpass", true);
                    a = uq3Var;
                }
                uq3Var.postRunnable(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.dk8.run():void");
                    }
                });
            }
        }
    }
}
