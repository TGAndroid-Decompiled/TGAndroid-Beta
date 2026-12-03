package defpackage;
public abstract class bjb {
    public static void a(StringBuilder sb, Object obj, nu4 nu4Var) {
        boolean z;
        if (nu4Var != null) {
            sb.append((CharSequence) nu4Var.invoke(obj));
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
