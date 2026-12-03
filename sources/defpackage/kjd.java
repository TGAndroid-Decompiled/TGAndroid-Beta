package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class kjd extends qhd {
    public final Object i;
    public String j;
    public nme k;

    public kjd(xs9 xs9Var, String str, nme nmeVar) {
        super(xs9Var, str, nmeVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        nme nmeVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    nme g = nme.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                nmeVar = this.k;
            }
            return nmeVar;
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
