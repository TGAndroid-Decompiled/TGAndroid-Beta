package defpackage;

import java.util.Arrays;
import java.util.HashMap;
public class dyd {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public dyd(String str, byte b) {
        this.a = b;
        switch (b) {
            case 7:
                dyd dydVar = new dyd((byte) 1);
                this.c = dydVar;
                this.d = dydVar;
                this.b = str;
                return;
            default:
                en9 en9Var = new en9((byte) 29);
                this.c = en9Var;
                this.d = en9Var;
                this.b = str;
                return;
        }
    }

    public final void a(int i, String str, String str2) {
        ((HashMap) this.b).put(str, str2);
        ((HashMap) this.c).put(str2, str);
        ((HashMap) this.d).put(str, Integer.valueOf(i));
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                en9 en9Var = (en9) ((en9) this.c).d;
                while (en9Var != null) {
                    Object obj = en9Var.c;
                    sb.append(str);
                    String str2 = (String) en9Var.b;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj != null && obj.getClass().isArray()) {
                        String deepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    } else {
                        sb.append(obj);
                    }
                    en9Var = (en9) en9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 7:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                dyd dydVar = (dyd) ((dyd) this.c).d;
                while (dydVar != null) {
                    Object obj2 = dydVar.c;
                    sb2.append(str);
                    String str3 = (String) dydVar.b;
                    if (str3 != null) {
                        sb2.append(str3);
                        sb2.append('=');
                    }
                    if (obj2 != null && obj2.getClass().isArray()) {
                        String deepToString2 = Arrays.deepToString(new Object[]{obj2});
                        sb2.append((CharSequence) deepToString2, 1, deepToString2.length() - 1);
                    } else {
                        sb2.append(obj2);
                    }
                    dydVar = (dyd) dydVar.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public dyd() {
        this.a = (byte) 0;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }

    public dyd(byte b) {
        this.a = b;
    }
}
