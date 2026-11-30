package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class qfd extends wdd {
    public final Object i;
    public String j;
    public tie k;

    public qfd(uq9 uq9Var, String str, tie tieVar) {
        super(uq9Var, str, tieVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        tie tieVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    tie g = tie.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                tieVar = this.k;
            }
            return tieVar;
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
