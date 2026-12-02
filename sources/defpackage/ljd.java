package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class ljd extends rhd {
    public final Object i;
    public String j;
    public ome k;

    public ljd(ys9 ys9Var, String str, ome omeVar) {
        super(ys9Var, str, omeVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        ome omeVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    ome g = ome.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                omeVar = this.k;
            }
            return omeVar;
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
