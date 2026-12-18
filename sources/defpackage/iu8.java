package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class iu8 {
    public static ju3 a;
    public static final z15 b = new z15(25165824, (byte) 3);
    public static final uz4 c = new uz4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final ug7 ug7Var, Runnable runnable) {
        TLRPC.Document F0 = ug7Var.F0();
        if (F0 != null) {
            final long j = F0.id;
            if (!ep7.s1(i).q4.F0.f && b.get(Long.valueOf(j)) == null && !c.containsKey(Long.valueOf(j))) {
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
                final TLRPC.Message message = ug7Var.k;
                final String language = on6.D0().y.getLanguage();
                final float f = cm.p;
                ju3 ju3Var = a;
                if (ju3Var == null) {
                    ju3Var = new ju3("pkpass", true);
                    a = ju3Var;
                }
                ju3Var.postRunnable(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu8.run():void");
                    }
                });
            }
        }
    }
}
