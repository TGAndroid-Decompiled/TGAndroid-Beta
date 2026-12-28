package defpackage;
public abstract class jlb {
    public static void a(StringBuilder sb, Object obj, ww4 ww4Var) {
        boolean z;
        if (ww4Var != null) {
            sb.append((CharSequence) ww4Var.invoke(obj));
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
