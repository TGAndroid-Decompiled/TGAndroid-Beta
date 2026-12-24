package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class frd extends lpd {
    public final Object i;
    public String j;
    public iue k;

    public frd(on9 on9Var, String str, iue iueVar) {
        super(on9Var, str, iueVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        iue iueVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    iue g = iue.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                iueVar = this.k;
            }
            return iueVar;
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
