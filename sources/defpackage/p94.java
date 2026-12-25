package defpackage;
public final class p94 implements r16 {
    public final boolean a;

    public p94(boolean z) {
        this.a = z;
    }

    @Override
    public final b28 b() {
        return null;
    }

    @Override
    public final boolean isActive() {
        return this.a;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Empty{");
        if (this.a) {
            str = "Active";
        } else {
            str = "New";
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
