package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class ky3 implements Runnable {
    public final ArrayList a;
    public final byte b;

    public ky3(List list, int i, Throwable th) {
        oze.a(list, "initCallbacks cannot be null");
        this.a = new ArrayList(list);
        this.b = i;
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        if (this.b != 1) {
            while (i < size) {
                ((jy3) arrayList.get(i)).getClass();
                i++;
            }
            return;
        }
        while (i < size) {
            ((jy3) arrayList.get(i)).a();
            i++;
        }
    }
}
