package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class j20 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public j20(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        j50 j50Var = (j50) this.b;
        File file = (File) this.c;
        synchronized (j50Var.m) {
            int i = 0;
            while (true) {
                int size = j50Var.m.size();
                ArrayList arrayList = j50Var.m;
                if (i < size) {
                    File file2 = (File) arrayList.get(i);
                    if ((file == null || !file.equals(file2)) && file2.exists() && !file2.delete()) {
                        r40 r40Var = j50Var.h;
                        r40Var.b("temporary file deletion failed: " + file2.getName());
                    }
                    i++;
                } else {
                    arrayList.clear();
                }
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j20.run():void");
    }
}
