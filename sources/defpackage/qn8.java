package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class qn8 {
    public static ur3 a;
    public static final wx4 b = new wx4(25165824, (byte) 2);
    public static final qv4 c = new qv4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final bb7 bb7Var, Runnable runnable) {
        TLRPC.Document F0 = bb7Var.F0();
        if (F0 != null) {
            final long j = F0.id;
            if (!mj7.s1(i).n4.E0.f && b.get(Long.valueOf(j)) == null && !c.containsKey(Long.valueOf(j))) {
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
                final TLRPC.Message message = bb7Var.k;
                final String language = ii6.D0().y.getLanguage();
                final float f = bm.p;
                ur3 ur3Var = a;
                if (ur3Var == null) {
                    ur3Var = new ur3("pkpass", true);
                    a = ur3Var;
                }
                ur3Var.postRunnable(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn8.run():void");
                    }
                });
            }
        }
    }
}
