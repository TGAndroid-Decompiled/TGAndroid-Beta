package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class gn8 {
    public static js3 a;
    public static final xy4 b = new xy4(25165824, (byte) 2);
    public static final tw4 c = new tw4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final xa7 xa7Var, Runnable runnable) {
        TLRPC.Document I0 = xa7Var.I0();
        if (I0 != null) {
            final long j = I0.id;
            if (!gj7.w1(i).r4.L0.f && b.get(Long.valueOf(j)) == null && !c.containsKey(Long.valueOf(j))) {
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
                final TLRPC.Message message = xa7Var.k;
                final String language = ki6.D0().y.getLanguage();
                final float f = nm.p;
                js3 js3Var = a;
                if (js3Var == null) {
                    js3Var = new js3("pkpass", true);
                    a = js3Var;
                }
                js3Var.postRunnable(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn8.run():void");
                    }
                });
            }
        }
    }
}
