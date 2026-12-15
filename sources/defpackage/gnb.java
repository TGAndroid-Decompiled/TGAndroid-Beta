package defpackage;
public abstract class gnb {
    public static void a(StringBuilder sb, Object obj, sv4 sv4Var) {
        boolean z;
        if (sv4Var != null) {
            sb.append((CharSequence) sv4Var.invoke(obj));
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
