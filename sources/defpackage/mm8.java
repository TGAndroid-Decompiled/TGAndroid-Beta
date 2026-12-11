package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class mm8 {
    public static dr3 a;
    public static final fx4 b = new fx4(25165824, (byte) 2);
    public static final zu4 c = new zu4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final ca7 ca7Var, Runnable runnable) {
        TLRPC.Document F0 = ca7Var.F0();
        if (F0 != null) {
            final long j = F0.id;
            if (!li7.s1(i).n4.F0.f && b.get(Long.valueOf(j)) == null && !c.containsKey(Long.valueOf(j))) {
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
                final TLRPC.Message message = ca7Var.k;
                final String language = jh6.D0().y.getLanguage();
                final float f = am.p;
                dr3 dr3Var = a;
                if (dr3Var == null) {
                    dr3Var = new dr3("pkpass", true);
                    a = dr3Var;
                }
                dr3Var.postRunnable(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.lm8.run():void");
                    }
                });
            }
        }
    }
}
