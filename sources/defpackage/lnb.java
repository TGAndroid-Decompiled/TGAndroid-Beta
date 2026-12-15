package defpackage;
public abstract class lnb {
    public static void a(StringBuilder sb, Object obj, vv4 vv4Var) {
        boolean z;
        if (vv4Var != null) {
            sb.append((CharSequence) vv4Var.invoke(obj));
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
