package defpackage;
public final class k46 implements fw2 {
    public final byte a;
    public final vk8 b;

    public k46(vk8 vk8Var, byte b) {
        this.a = b;
        this.b = vk8Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        vk8 vk8Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                vk8Var.g0(num);
                return;
            default:
                vk8Var.f0(num);
                return;
        }
    }
}
