package defpackage;
public abstract class exb {
    public static void a(StringBuilder sb, Object obj, c15 c15Var) {
        boolean z;
        if (c15Var != null) {
            sb.append((CharSequence) c15Var.invoke(obj));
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
