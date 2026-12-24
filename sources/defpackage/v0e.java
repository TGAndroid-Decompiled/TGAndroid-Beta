package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class v0e extends bzd {
    public final Object i;
    public String j;
    public u3f k;

    public v0e(xh8 xh8Var, String str, u3f u3fVar) {
        super(xh8Var, str, u3fVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        u3f u3fVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    u3f g = u3f.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                u3fVar = this.k;
            }
            return u3fVar;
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
