package defpackage;
public final class e94 {
    public boolean a;
    public hm8 b;
    public int c;
    public boolean d;
    public byte e;

    public e94(hm8 hm8Var) {
        this.b = hm8Var;
    }

    public final void a(int i) {
        boolean z;
        boolean z2 = this.a;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        this.a = z2 | z;
        this.c += i;
    }
}
