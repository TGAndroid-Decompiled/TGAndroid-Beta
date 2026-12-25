package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class mzd extends sxd {
    public final Object i;
    public String j;
    public l2f k;

    public mzd(xg8 xg8Var, String str, l2f l2fVar) {
        super(xg8Var, str, l2fVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        l2f l2fVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    l2f g = l2f.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                l2fVar = this.k;
            }
            return l2fVar;
        } catch (IOException | IllegalArgumentException unused) {
            String str2 = this.b;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + str2.length() + 27);
            sb.append("Invalid byte[] value for ");
            sb.append(str2);
            sb.append(": ");
            sb.append(str);
            Log.e("PhenotypeFlag", sb.toString());
            return null;
        }
    }
}
