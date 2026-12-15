package defpackage;

import android.util.Base64;
import android.util.Log;
import java.io.IOException;
public final class knd extends qld {
    public final Object i;
    public String j;
    public mqe k;

    public knd(ym9 ym9Var, String str, mqe mqeVar) {
        super(ym9Var, str, mqeVar);
        this.i = new Object();
    }

    @Override
    public final Object d(String str) {
        mqe mqeVar;
        try {
            synchronized (this.i) {
                if (!str.equals(this.j)) {
                    mqe g = mqe.g(Base64.decode(str, 3));
                    this.j = str;
                    this.k = g;
                }
                mqeVar = this.k;
            }
            return mqeVar;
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
