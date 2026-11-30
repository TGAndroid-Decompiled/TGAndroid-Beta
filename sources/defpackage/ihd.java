package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class ihd extends ofd {
    public final Object i;
    public String j;
    public mke k;

    public ihd(er9 er9Var, String str, mke mkeVar) {
        super(er9Var, str, mkeVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        mke mkeVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    mke g = mke.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                mkeVar = this.k;
            }
            return mkeVar;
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
