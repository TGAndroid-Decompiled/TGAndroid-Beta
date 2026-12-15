package defpackage;

import android.util.Log;
public final class knd extends bmd {
    public final byte i;

    public knd(cn9 cn9Var, String str, Object obj, byte b) {
        super(cn9Var, str, obj);
        this.i = b;
    }

    @Override
    public final Object d(String str) {
        switch (this.i) {
            case 0:
                if (ixf.c.matcher(str).matches()) {
                    return Boolean.TRUE;
                }
                if (ixf.d.matcher(str).matches()) {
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
