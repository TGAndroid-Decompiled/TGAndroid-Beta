package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class ip8 {
    public static xr3 a;
    public static final cy4 b = new cy4(25165824, (byte) 3);
    public static final xv4 c = new xv4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final fc7 fc7Var, Runnable runnable) {
        TLRPC.Document I0 = fc7Var.I0();
        if (I0 != null) {
            final long j = I0.id;
            if (!pk7.u1(i).n4.K0.f && b.get(Long.valueOf(j)) == null && !c.containsKey(Long.valueOf(j))) {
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
                final TLRPC.Message message = fc7Var.k;
                final String language = wi6.D0().y.getLanguage();
                final float f = bm.p;
                xr3 xr3Var = a;
                if (xr3Var == null) {
                    xr3Var = new xr3("pkpass", true);
                    a = xr3Var;
                }
                xr3Var.postRunnable(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.hp8.run():void");
                    }
                });
            }
        }
    }
}
