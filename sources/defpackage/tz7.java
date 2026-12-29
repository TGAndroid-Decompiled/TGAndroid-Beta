package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import org.telegram.tgnet.TLRPC;
public final class tz7 {
    public boolean a;
    public boolean b;
    public int c;
    public int d;
    public TLRPC.Document e;
    public String f;
    public String g;

    public final Uri a(int i) {
        if (!TextUtils.isEmpty(this.g)) {
            return Uri.fromFile(new File(this.g));
        }
        TLRPC.Document document = this.e;
        if (document != null) {
            String str = document.file_name_fixed;
            String C = pg4.C(document);
            if (C != null) {
                String lowerCase = C.toLowerCase();
                if (!str.endsWith(lowerCase)) {
                    str = zt6.o(str, ".", lowerCase);
                }
                File file = new File(nm.F0(), str);
                if (!file.exists()) {
                    try {
                        pg4.I(i);
                        nm.E(pg4.L(this.e), file);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                return Uri.fromFile(file);
            }
            return null;
        }
        return null;
    }
}
