package defpackage;
public abstract class kpb {
    public static void a(StringBuilder sb, Object obj, aw4 aw4Var) {
        boolean z;
        if (aw4Var != null) {
            sb.append((CharSequence) aw4Var.invoke(obj));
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
