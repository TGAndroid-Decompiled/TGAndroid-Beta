package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class vnd extends bmd {
    public final Object i;
    public String j;
    public yqe k;

    public vnd(cn9 cn9Var, String str, yqe yqeVar) {
        super(cn9Var, str, yqeVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        yqe yqeVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    yqe g = yqe.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                yqeVar = this.k;
            }
            return yqeVar;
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
