package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class hyd extends nwd {
    public final Object i;
    public String j;
    public g1f k;

    public hyd(e29 e29Var, String str, g1f g1fVar) {
        super(e29Var, str, g1fVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        g1f g1fVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    g1f g = g1f.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                g1fVar = this.k;
            }
            return g1fVar;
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
