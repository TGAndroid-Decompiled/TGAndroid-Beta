package defpackage;
public abstract class dvb {
    public static void a(StringBuilder sb, Object obj, xz4 xz4Var) {
        boolean z;
        if (xz4Var != null) {
            sb.append((CharSequence) xz4Var.invoke(obj));
            return;
        }
        if (obj == null) {
            z = true;
        } else {
            z = obj instanceof CharSequence;
        }
        if (z) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }
}
