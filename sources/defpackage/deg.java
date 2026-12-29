package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class deg extends jcg {
    public final Object i;
    public String j;
    public bhh k;

    public deg(sbg sbgVar, String str, bhh bhhVar) {
        super(sbgVar, str, bhhVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        bhh bhhVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    bhh g = bhh.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                bhhVar = this.k;
            }
            return bhhVar;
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
