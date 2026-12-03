package defpackage;
public abstract class ajb {
    public static void a(StringBuilder sb, Object obj, lu4 lu4Var) {
        boolean z;
        if (lu4Var != null) {
            sb.append((CharSequence) lu4Var.invoke(obj));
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
