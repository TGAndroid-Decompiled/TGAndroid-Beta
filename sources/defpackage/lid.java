package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class lid extends rgd {
    public final Object i;
    public String j;
    public ole k;

    public lid(gs9 gs9Var, String str, ole oleVar) {
        super(gs9Var, str, oleVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        ole oleVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    ole g = ole.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                oleVar = this.k;
            }
            return oleVar;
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
