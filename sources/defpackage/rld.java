package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class rld extends wjd {
    public final Object i;
    public String j;
    public toe k;

    public rld(op9 op9Var, String str, toe toeVar) {
        super(op9Var, str, toeVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        toe toeVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    toe g = toe.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                toeVar = this.k;
            }
            return toeVar;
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
