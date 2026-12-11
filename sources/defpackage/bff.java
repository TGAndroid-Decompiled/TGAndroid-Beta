package defpackage;
public abstract class bff {
    public void a(mdf mdfVar, mdf mdfVar2) {
        mdfVar.b = mdfVar2;
    }

    public void b(mdf mdfVar, Thread thread) {
        mdfVar.a = thread;
    }

    public boolean c(mif mifVar, tpe tpeVar, tpe tpeVar2) {
        synchronized (mifVar) {
            if (mifVar.b == tpeVar) {
                mifVar.b = tpeVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(mif mifVar, Object obj, Object obj2) {
        synchronized (mifVar) {
            if (mifVar.a == obj) {
                mifVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(mif mifVar, mdf mdfVar, mdf mdfVar2) {
        synchronized (mifVar) {
            if (mifVar.c == mdfVar) {
                mifVar.c = mdfVar2;
                return true;
            }
            return false;
        }
    }
}
