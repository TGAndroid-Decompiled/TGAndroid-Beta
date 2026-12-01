package defpackage;

import java.io.Closeable;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
public abstract class jh0 implements uw2, Iterator, Closeable {
    public static final ih0 c = new z1("eof ");
    public cz0 a;
    public ArrayList b;

    static {
        oh6.a(jh0.class);
    }

    public final void a(cz0 cz0Var) {
        if (cz0Var != null) {
            this.b = new ArrayList(this.b);
            cz0Var.setParent(this);
            this.b.add(cz0Var);
        }
    }

    public final long b() {
        long j = 0;
        for (int i = 0; i < this.b.size(); i++) {
            j += ((cz0) this.b.get(i)).getSize();
        }
        return j;
    }

    public final void c(WritableByteChannel writableByteChannel) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cz0) obj).getBox(writableByteChannel);
        }
    }

    @Override
    public final void close() {
        throw null;
    }

    @Override
    public final boolean hasNext() {
        cz0 cz0Var = this.a;
        ih0 ih0Var = c;
        if (cz0Var == ih0Var) {
            return false;
        }
        if (cz0Var != null) {
            return true;
        }
        try {
            if (cz0Var != null && cz0Var != ih0Var) {
                this.a = cz0Var;
                return true;
            }
            this.a = ih0Var;
            throw new NoSuchElementException();
        } catch (NoSuchElementException unused) {
            this.a = ih0Var;
            return false;
        }
    }

    @Override
    public final Object next() {
        cz0 cz0Var = this.a;
        ih0 ih0Var = c;
        if (cz0Var != null && cz0Var != ih0Var) {
            this.a = null;
            return cz0Var;
        }
        this.a = ih0Var;
        b95.m();
        return null;
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[");
        for (int i = 0; i < this.b.size(); i++) {
            if (i > 0) {
                sb.append(";");
            }
            sb.append(((cz0) this.b.get(i)).toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
