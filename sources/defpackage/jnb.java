package defpackage;
public abstract class jnb {
    public static void a(StringBuilder sb, Object obj, xw4 xw4Var) {
        boolean z;
        if (xw4Var != null) {
            sb.append((CharSequence) xw4Var.invoke(obj));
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
