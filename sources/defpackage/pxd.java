package defpackage;

import java.util.Arrays;
import java.util.HashMap;
public class pxd {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public pxd(String str, byte b) {
        this.a = b;
        switch (b) {
            case 7:
                pxd pxdVar = new pxd((byte) 1);
                this.c = pxdVar;
                this.d = pxdVar;
                this.b = str;
                return;
            default:
                ym9 ym9Var = new ym9((byte) 29);
                this.c = ym9Var;
                this.d = ym9Var;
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
                ym9 ym9Var = (ym9) ((ym9) this.c).d;
                while (ym9Var != null) {
                    Object obj = ym9Var.c;
                    sb.append(str);
                    String str2 = (String) ym9Var.b;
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
                    ym9Var = (ym9) ym9Var.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 7:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                pxd pxdVar = (pxd) ((pxd) this.c).d;
                while (pxdVar != null) {
                    Object obj2 = pxdVar.c;
                    sb2.append(str);
                    String str3 = (String) pxdVar.b;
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
                    pxdVar = (pxd) pxdVar.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public pxd() {
        this.a = (byte) 0;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }

    public pxd(byte b) {
        this.a = b;
    }
}
