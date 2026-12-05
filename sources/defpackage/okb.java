package defpackage;
public abstract class okb {
    public static void a(StringBuilder sb, Object obj, vu4 vu4Var) {
        boolean z;
        if (vu4Var != null) {
            sb.append((CharSequence) vu4Var.invoke(obj));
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
