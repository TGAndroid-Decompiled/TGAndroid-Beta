package defpackage;
public final class q54 implements qv5 {
    public final boolean a;

    public q54(boolean z) {
        this.a = z;
    }

    @Override
    public final xu7 b() {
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
