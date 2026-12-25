package defpackage;
public abstract class gwb {
    public static void a(StringBuilder sb, Object obj, a15 a15Var) {
        boolean z;
        if (a15Var != null) {
            sb.append((CharSequence) a15Var.invoke(obj));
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
