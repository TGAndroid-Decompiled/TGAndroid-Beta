package defpackage;
public abstract class fgb {
    public static void a(StringBuilder sb, Object obj, ws4 ws4Var) {
        boolean z;
        if (ws4Var != null) {
            sb.append((CharSequence) ws4Var.invoke(obj));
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
