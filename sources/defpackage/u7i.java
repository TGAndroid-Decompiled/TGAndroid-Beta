package defpackage;
public abstract class u7i {
    public static s4i a;

    public static synchronized a7i a(e6i e6iVar) {
        a7i a7iVar;
        synchronized (u7i.class) {
            s4i s4iVar = a;
            if (s4iVar == null) {
                s4iVar = new s4i((byte) 1);
                a = s4iVar;
            }
            a7iVar = (a7i) s4iVar.c(e6iVar);
        }
        return a7iVar;
    }

    public static void b(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                i3g.j(mob.j(i2, "at index "));
                return;
            }
        }
    }
}
