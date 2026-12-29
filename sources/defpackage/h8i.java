package defpackage;
public abstract class h8i {
    public void a(s5i s5iVar, s5i s5iVar2) {
        s5iVar.b = s5iVar2;
    }

    public void b(s5i s5iVar, Thread thread) {
        s5iVar.a = thread;
    }

    public boolean c(tai taiVar, bih bihVar, bih bihVar2) {
        synchronized (taiVar) {
            if (taiVar.b == bihVar) {
                taiVar.b = bihVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(tai taiVar, Object obj, Object obj2) {
        synchronized (taiVar) {
            if (taiVar.a == obj) {
                taiVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(tai taiVar, s5i s5iVar, s5i s5iVar2) {
        synchronized (taiVar) {
            if (taiVar.c == s5iVar) {
                taiVar.c = s5iVar2;
                return true;
            }
            return false;
        }
    }
}
