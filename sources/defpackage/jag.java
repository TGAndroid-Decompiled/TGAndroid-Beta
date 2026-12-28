package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class jag extends p8g {
    public final Object i;
    public String j;
    public hdh k;

    public jag(y7g y7gVar, String str, hdh hdhVar) {
        super(y7gVar, str, hdhVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        hdh hdhVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    hdh g = hdh.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                hdhVar = this.k;
            }
            return hdhVar;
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
