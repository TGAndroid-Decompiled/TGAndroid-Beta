package defpackage;

import java.io.File;
import java.util.ArrayList;
public final class a30 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public a30(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        a60 a60Var = (a60) this.b;
        File file = (File) this.c;
        synchronized (a60Var.m) {
            int i = 0;
            while (true) {
                int size = a60Var.m.size();
                ArrayList arrayList = a60Var.m;
                if (i < size) {
                    File file2 = (File) arrayList.get(i);
                    if ((file == null || !file.equals(file2)) && file2.exists() && !file2.delete()) {
                        i50 i50Var = a60Var.h;
                        i50Var.b("temporary file deletion failed: " + file2.getName());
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a30.run():void");
    }
}
