package defpackage;
public abstract class hib {
    public static void a(StringBuilder sb, Object obj, tt4 tt4Var) {
        boolean z;
        if (tt4Var != null) {
            sb.append((CharSequence) tt4Var.invoke(obj));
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
