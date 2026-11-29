package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class cgd extends ied {
    public final Object i;
    public String j;
    public gje k;

    public cgd(gq9 gq9Var, String str, gje gjeVar) {
        super(gq9Var, str, gjeVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        gje gjeVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    gje g = gje.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                gjeVar = this.k;
            }
            return gjeVar;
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
