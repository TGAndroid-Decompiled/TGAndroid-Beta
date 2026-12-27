package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.logging.Level;
public final class ky7 {
    public final ArrayList a;

    public ky7(byte b) {
        switch (b) {
            case 1:
                this.a = new ArrayList();
                return;
            default:
                File file = new File(System.getProperty("java.io.tmpdir"));
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.a = new ArrayList();
                return;
        }
    }

    public final void a() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj != null) {
                zwd.f();
                return;
            }
            try {
                throw null;
                break;
            } catch (Exception e) {
                py7.d.log(Level.WARNING, "could not delete file ", (Throwable) e);
            }
        }
        arrayList.clear();
    }

    public final void b(StringBuilder sb) {
        String str;
        if (((Boolean) kl4.n(1, this.a)).booleanValue()) {
            str = "</ol>";
        } else {
            str = "</ul>";
        }
        sb.append(str);
    }

    public final void c(StringBuilder sb) {
        while (!this.a.isEmpty()) {
            b(sb);
        }
    }
}
