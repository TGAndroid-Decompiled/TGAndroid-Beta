package defpackage;

import java.io.Closeable;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
public abstract class ui0 implements mz2, Iterator, Closeable {
    public static final ti0 c = new y1("eof ");
    public n01 a;
    public ArrayList b;

    static {
        iq6.a(ui0.class);
    }

    public final void a(n01 n01Var) {
        if (n01Var != null) {
            this.b = new ArrayList(this.b);
            n01Var.setParent(this);
            this.b.add(n01Var);
        }
    }

    public final long b() {
        long j = 0;
        for (int i = 0; i < this.b.size(); i++) {
            j += ((n01) this.b.get(i)).getSize();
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
            ((n01) obj).getBox(writableByteChannel);
        }
    }

    @Override
    public final void close() {
        throw null;
    }

    @Override
    public final boolean hasNext() {
        n01 n01Var = this.a;
        ti0 ti0Var = c;
        if (n01Var == ti0Var) {
            return false;
        }
        if (n01Var != null) {
            return true;
        }
        try {
            if (n01Var != null && n01Var != ti0Var) {
                this.a = n01Var;
                return true;
            }
            this.a = ti0Var;
            throw new NoSuchElementException();
        } catch (NoSuchElementException unused) {
            this.a = ti0Var;
            return false;
        }
    }

    @Override
    public final Object next() {
        n01 n01Var = this.a;
        ti0 ti0Var = c;
        if (n01Var != null && n01Var != ti0Var) {
            this.a = null;
            return n01Var;
        }
        this.a = ti0Var;
        wd5.o();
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
            sb.append(((n01) this.b.get(i)).toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
