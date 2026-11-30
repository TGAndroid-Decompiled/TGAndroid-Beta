package defpackage;
public abstract class vfb {
    public static void a(StringBuilder sb, Object obj, rs4 rs4Var) {
        boolean z;
        if (rs4Var != null) {
            sb.append((CharSequence) rs4Var.invoke(obj));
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
