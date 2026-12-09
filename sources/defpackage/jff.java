package defpackage;
public abstract class jff {
    public void a(udf udfVar, udf udfVar2) {
        udfVar.b = udfVar2;
    }

    public void b(udf udfVar, Thread thread) {
        udfVar.a = thread;
    }

    public boolean c(uif uifVar, bqe bqeVar, bqe bqeVar2) {
        synchronized (uifVar) {
            if (uifVar.b == bqeVar) {
                uifVar.b = bqeVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(uif uifVar, Object obj, Object obj2) {
        synchronized (uifVar) {
            if (uifVar.a == obj) {
                uifVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(uif uifVar, udf udfVar, udf udfVar2) {
        synchronized (uifVar) {
            if (uifVar.c == udfVar) {
                uifVar.c = udfVar2;
                return true;
            }
            return false;
        }
    }
}
