package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class e20 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public e20(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        e50 e50Var = (e50) this.b;
        File file = (File) this.c;
        synchronized (e50Var.m) {
            int i = 0;
            while (true) {
                int size = e50Var.m.size();
                ArrayList arrayList = e50Var.m;
                if (i < size) {
                    File file2 = (File) arrayList.get(i);
                    if ((file == null || !file.equals(file2)) && file2.exists() && !file2.delete()) {
                        m40 m40Var = e50Var.h;
                        m40Var.b("temporary file deletion failed: " + file2.getName());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e20.run():void");
    }
}
