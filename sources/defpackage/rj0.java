package defpackage;

import java.io.Closeable;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
public abstract class rj0 implements g03, Iterator, Closeable {
    public static final qj0 c = new y1("eof ");
    public h11 a;
    public ArrayList b;

    static {
        kr6.a(rj0.class);
    }

    public final void a(h11 h11Var) {
        if (h11Var != null) {
            this.b = new ArrayList(this.b);
            h11Var.setParent(this);
            this.b.add(h11Var);
        }
    }

    public final long b() {
        long j = 0;
        for (int i = 0; i < this.b.size(); i++) {
            j += ((h11) this.b.get(i)).getSize();
        }
        return j;
    }

    @Override
    public final void close() {
        throw null;
    }

    public final void d(WritableByteChannel writableByteChannel) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((h11) obj).getBox(writableByteChannel);
        }
    }

    @Override
    public final boolean hasNext() {
        h11 h11Var = this.a;
        qj0 qj0Var = c;
        if (h11Var == qj0Var) {
            return false;
        }
        if (h11Var != null) {
            return true;
        }
        try {
            if (h11Var != null && h11Var != qj0Var) {
                this.a = h11Var;
                return true;
            }
            this.a = qj0Var;
            throw new NoSuchElementException();
        } catch (NoSuchElementException unused) {
            this.a = qj0Var;
            return false;
        }
    }

    @Override
    public final Object next() {
        h11 h11Var = this.a;
        qj0 qj0Var = c;
        if (h11Var != null && h11Var != qj0Var) {
            this.a = null;
            return h11Var;
        }
        this.a = qj0Var;
        ye5.p();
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
            sb.append(((h11) this.b.get(i)).toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
