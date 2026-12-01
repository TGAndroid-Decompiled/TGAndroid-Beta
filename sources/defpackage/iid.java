package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class iid extends ogd {
    public final Object i;
    public String j;
    public lle k;

    public iid(ds9 ds9Var, String str, lle lleVar) {
        super(ds9Var, str, lleVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        lle lleVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    lle g = lle.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                lleVar = this.k;
            }
            return lleVar;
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
