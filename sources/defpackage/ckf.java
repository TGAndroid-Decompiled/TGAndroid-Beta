package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class ckf extends iif {
    public final Object i;
    public String j;
    public ang k;

    public ckf(sh8 sh8Var, String str, ang angVar) {
        super(sh8Var, str, angVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        ang angVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    ang g = ang.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                angVar = this.k;
            }
            return angVar;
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
