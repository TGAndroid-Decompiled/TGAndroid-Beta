package defpackage;
public abstract class eib {
    public static void a(StringBuilder sb, Object obj, st4 st4Var) {
        boolean z;
        if (st4Var != null) {
            sb.append((CharSequence) st4Var.invoke(obj));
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
