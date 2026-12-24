package defpackage;
public final class r94 implements v16 {
    public final boolean a;

    public r94(boolean z) {
        this.a = z;
    }

    @Override
    public final o28 b() {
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
