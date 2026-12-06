package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public abstract class pl8 {
    public static br3 a;
    public static final cx4 b = new cx4(25165824, (byte) 2);
    public static final wu4 c = new wu4(16, 0.75f, true, (byte) 3);
    public static final HashMap d = new HashMap();
    public static final HashSet e = new HashSet();

    public static int a(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }

    public static void b(final int i, final k97 k97Var, Runnable runnable) {
        TLRPC.Document F0 = k97Var.F0();
        if (F0 != null) {
            final long j = F0.id;
            if (!qh7.s1(i).n4.G0.f && b.get(Long.valueOf(j)) == null && !c.containsKey(Long.valueOf(j))) {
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
                final TLRPC.Message message = k97Var.k;
                final String language = fg6.D0().y.getLanguage();
                final float f = ul.p;
                br3 br3Var = a;
                if (br3Var == null) {
                    br3Var = new br3("pkpass", true);
                    a = br3Var;
                }
                br3Var.postRunnable(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.ol8.run():void");
                    }
                });
            }
        }
    }
}
