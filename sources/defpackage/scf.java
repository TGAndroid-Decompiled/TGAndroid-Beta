package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class scf {
    public static lcf a;

    public static String a(String str, Object... objArr) {
        int length;
        int length2;
        int indexOf;
        String j;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            if (obj == null) {
                j = "null";
            } else {
                try {
                    j = obj.toString();
                } catch (Exception e) {
                    String y = ah4.y(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(y), (Throwable) e);
                    j = j10.j("<", y, " threw ", e.getClass().getName(), ">");
                }
            }
            objArr[i2] = j;
            i2++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length << 4));
        int i3 = 0;
        while (true) {
            length2 = objArr.length;
            if (i >= length2 || (indexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, indexOf);
            sb.append(objArr[i]);
            i++;
            i3 = indexOf + 2;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i < length2) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static synchronized hbf b(u9f u9fVar) {
        hbf hbfVar;
        synchronized (scf.class) {
            lcf lcfVar = a;
            if (lcfVar == null) {
                lcfVar = new lcf((byte) 0);
                a = lcfVar;
            }
            hbfVar = (hbf) lcfVar.c(u9fVar);
        }
        return hbfVar;
    }
}
