package defpackage;
public abstract class agb {
    public static void a(StringBuilder sb, Object obj, hu4 hu4Var) {
        boolean z;
        if (hu4Var != null) {
            sb.append((CharSequence) hu4Var.invoke(obj));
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
