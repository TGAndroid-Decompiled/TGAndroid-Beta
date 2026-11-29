package defpackage;
public final class kb3 implements z96 {
    public final byte a = 1;
    public final ijc b;

    @Override
    public final void invoke(Object obj) {
        switch (this.a) {
            case 0:
                ijc ijcVar = this.b;
                ((vk) obj).n(ijcVar);
                int i = ijcVar.a;
                return;
            default:
                ((mi8) obj).a(this.b);
                return;
        }
    }

    public kb3(ijc ijcVar) {
        this.b = ijcVar;
    }
}
