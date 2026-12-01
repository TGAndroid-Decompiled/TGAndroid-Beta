package defpackage;
public final class jn6 implements l77 {
    public l77[] a;

    @Override
    public final n79 a(Class cls) {
        l77[] l77VarArr;
        for (l77 l77Var : this.a) {
            if (l77Var.b(cls)) {
                return l77Var.a(cls);
            }
        }
        nic.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override
    public final boolean b(Class cls) {
        for (l77 l77Var : this.a) {
            if (l77Var.b(cls)) {
                return true;
            }
        }
        return false;
    }
}
