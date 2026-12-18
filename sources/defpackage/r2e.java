package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;
public class r2e {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public r2e(String str, byte b) {
        this.a = b;
        switch (b) {
            case 6:
                r2e r2eVar = new r2e((byte) 3);
                this.c = r2eVar;
                this.d = r2eVar;
                this.b = str;
                return;
            case 11:
                r2e r2eVar2 = new r2e((byte) 5);
                this.c = r2eVar2;
                this.d = r2eVar2;
                this.b = str;
                return;
            default:
                r2e r2eVar3 = new r2e((byte) 1);
                this.c = r2eVar3;
                this.d = r2eVar3;
                this.b = str;
                return;
        }
    }

    public final void a(int i, String str, String str2) {
        ((HashMap) this.b).put(str, str2);
        ((HashMap) this.c).put(str2, str);
        ((HashMap) this.d).put(str, Integer.valueOf(i));
    }

    public final void b(Object obj, String str) {
        r2e r2eVar = new r2e((byte) 1);
        ((r2e) this.d).d = r2eVar;
        this.d = r2eVar;
        r2eVar.c = obj;
        r2eVar.b = str;
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                r2e r2eVar = (r2e) ((r2e) this.c).d;
                while (r2eVar != null) {
                    Object obj = r2eVar.c;
                    sb.append(str);
                    String str2 = (String) r2eVar.b;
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
                    r2eVar = (r2e) r2eVar.d;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            case 6:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                r2e r2eVar2 = (r2e) ((r2e) this.c).d;
                while (r2eVar2 != null) {
                    Object obj2 = r2eVar2.c;
                    sb2.append(str);
                    String str3 = (String) r2eVar2.b;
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
                    r2eVar2 = (r2e) r2eVar2.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            case 11:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.b);
                sb3.append('{');
                r2e r2eVar3 = (r2e) ((r2e) this.c).d;
                while (r2eVar3 != null) {
                    Object obj3 = r2eVar3.c;
                    sb3.append(str);
                    String str4 = (String) r2eVar3.b;
                    if (str4 != null) {
                        sb3.append(str4);
                        sb3.append('=');
                    }
                    if (obj3 != null && obj3.getClass().isArray()) {
                        String deepToString3 = Arrays.deepToString(new Object[]{obj3});
                        sb3.append((CharSequence) deepToString3, 1, deepToString3.length() - 1);
                    } else {
                        sb3.append(obj3);
                    }
                    r2eVar3 = (r2e) r2eVar3.d;
                    str = ", ";
                }
                sb3.append('}');
                return sb3.toString();
            default:
                return super.toString();
        }
    }

    public r2e() {
        this.a = (byte) 4;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }

    public r2e(tp9 tp9Var) {
        this.a = (byte) 0;
        this.d = tp9Var;
        this.c = new AtomicLong((vf1.b.nextLong() & 65535) * 10000);
    }

    public r2e(byte b) {
        this.a = b;
    }
}
