package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class slg extends yjg {
    public final Object i;
    public String j;
    public poh k;

    public slg(qqf qqfVar, String str, poh pohVar) {
        super(qqfVar, str, pohVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        poh pohVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    poh g = poh.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                pohVar = this.k;
            }
            return pohVar;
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
