package defpackage;
public abstract class nlb {
    public static void a(StringBuilder sb, Object obj, dv4 dv4Var) {
        boolean z;
        if (dv4Var != null) {
            sb.append((CharSequence) dv4Var.invoke(obj));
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
