package defpackage;

import android.util.Log;
public final class sdg extends jcg {
    public final byte i;

    public sdg(sbg sbgVar, String str, Object obj, byte b) {
        super(sbgVar, str, obj);
        this.i = b;
    }

    @Override
    public final Object d(String str) {
        switch (this.i) {
            case 0:
                if (kni.c.matcher(str).matches()) {
                    return Boolean.TRUE;
                }
                if (kni.d.matcher(str).matches()) {
                    return Boolean.FALSE;
                }
                String str2 = this.b;
                StringBuilder sb = new StringBuilder(str.length() + str2.length() + 28);
                sb.append("Invalid boolean value for ");
                sb.append(str2);
                sb.append(": ");
                sb.append(str);
                Log.e("PhenotypeFlag", sb.toString());
                return null;
            default:
                return str;
        }
    }
}
