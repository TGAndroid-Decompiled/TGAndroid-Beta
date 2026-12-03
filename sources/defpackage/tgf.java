package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class tgf {
    public static faf a;

    public static String a(String str, Object... objArr) {
        int length;
        int length2;
        int indexOf;
        String sb;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            if (obj == null) {
                sb = "null";
            } else {
                try {
                    sb = obj.toString();
                } catch (Exception e) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(str2), (Throwable) e);
                    StringBuilder p = op8.p("<", str2, " threw ");
                    p.append(e.getClass().getName());
                    p.append(">");
                    sb = p.toString();
                }
            }
            objArr[i2] = sb;
            i2++;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + (length << 4));
        int i3 = 0;
        while (true) {
            length2 = objArr.length;
            if (i >= length2 || (indexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb2.append((CharSequence) str, i3, indexOf);
            sb2.append(objArr[i]);
            i++;
            i3 = indexOf + 2;
        }
        sb2.append((CharSequence) str, i3, str.length());
        if (i < length2) {
            sb2.append(" [");
            sb2.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb2.append(", ");
                sb2.append(objArr[i4]);
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    public static synchronized hff b(pef pefVar) {
        hff hffVar;
        synchronized (tgf.class) {
            faf fafVar = a;
            if (fafVar == null) {
                fafVar = new faf((byte) 2);
                a = fafVar;
            }
            hffVar = (hff) fafVar.c(pefVar);
        }
        return hffVar;
    }

    public static synchronized hff c() {
        hff b;
        synchronized (tgf.class) {
            b = b(new Object());
        }
        return b;
    }
}
