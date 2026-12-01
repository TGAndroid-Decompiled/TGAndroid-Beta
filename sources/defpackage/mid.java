package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class mid extends sgd {
    public final Object i;
    public String j;
    public ple k;

    public mid(is9 is9Var, String str, ple pleVar) {
        super(is9Var, str, pleVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        ple pleVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    ple g = ple.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                pleVar = this.k;
            }
            return pleVar;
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
