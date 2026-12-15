package defpackage;

import android.util.Log;
public final class ind extends zld {
    public final byte i;

    public ind(bn9 bn9Var, String str, Object obj, byte b) {
        super(bn9Var, str, obj);
        this.i = b;
    }

    @Override
    public final Object d(String str) {
        switch (this.i) {
            case 0:
                if (gxf.c.matcher(str).matches()) {
                    return Boolean.TRUE;
                }
                if (gxf.d.matcher(str).matches()) {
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
