package defpackage;
public abstract class slb {
    public static void a(StringBuilder sb, Object obj, fv4 fv4Var) {
        boolean z;
        if (fv4Var != null) {
            sb.append((CharSequence) fv4Var.invoke(obj));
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
