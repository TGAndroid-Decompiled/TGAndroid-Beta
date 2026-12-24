package defpackage;

import java.util.Arrays;
import java.util.HashMap;
public class b0e {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public b0e(String str, byte b) {
        this.a = b;
        switch (b) {
            case 8:
                b0e b0eVar = new b0e((byte) 2);
                this.c = b0eVar;
                this.d = b0eVar;
                this.b = str;
                return;
            default:
                b0e b0eVar2 = new b0e((byte) 0);
                this.d = b0eVar2;
                this.c = b0eVar2;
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
            case 3:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                b0e b0eVar = (b0e) ((b0e) this.d).d;
                while (b0eVar != null) {
                    Object obj = b0eVar.c;
                    sb.append(str);
                    String str2 = (String) b0eVar.b;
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
                    b0eVar = (b0e) b0eVar.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 8:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                b0e b0eVar2 = (b0e) ((b0e) this.c).d;
                while (b0eVar2 != null) {
                    Object obj2 = b0eVar2.c;
                    sb2.append(str);
                    String str3 = (String) b0eVar2.b;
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
                    b0eVar2 = (b0e) b0eVar2.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public b0e() {
        this.a = (byte) 1;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }

    public b0e(byte b) {
        this.a = b;
    }
}
