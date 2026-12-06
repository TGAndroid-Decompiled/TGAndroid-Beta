package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class fld extends ljd {
    public final Object i;
    public String j;
    public ioe k;

    public fld(ou9 ou9Var, String str, ioe ioeVar) {
        super(ou9Var, str, ioeVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        ioe ioeVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    ioe g = ioe.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                ioeVar = this.k;
            }
            return ioeVar;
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
