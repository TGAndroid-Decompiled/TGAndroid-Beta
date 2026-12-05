package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class ald extends fjd {
    public final Object i;
    public String j;
    public coe k;

    public ald(du9 du9Var, String str, coe coeVar) {
        super(du9Var, str, coeVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        coe coeVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    coe g = coe.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                coeVar = this.k;
            }
            return coeVar;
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
