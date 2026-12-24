package defpackage;

import java.io.Closeable;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
public abstract class uj0 implements o03, Iterator, Closeable {
    public static final tj0 c = new y1("eof ");
    public n11 a;
    public ArrayList b;

    static {
        rr6.a(uj0.class);
    }

    public final void a(n11 n11Var) {
        if (n11Var != null) {
            this.b = new ArrayList(this.b);
            n11Var.setParent(this);
            this.b.add(n11Var);
        }
    }

    public final long b() {
        long j = 0;
        for (int i = 0; i < this.b.size(); i++) {
            j += ((n11) this.b.get(i)).getSize();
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
            ((n11) obj).getBox(writableByteChannel);
        }
    }

    @Override
    public final boolean hasNext() {
        n11 n11Var = this.a;
        tj0 tj0Var = c;
        if (n11Var == tj0Var) {
            return false;
        }
        if (n11Var != null) {
            return true;
        }
        try {
            if (n11Var != null && n11Var != tj0Var) {
                this.a = n11Var;
                return true;
            }
            this.a = tj0Var;
            throw new NoSuchElementException();
        } catch (NoSuchElementException unused) {
            this.a = tj0Var;
            return false;
        }
    }

    @Override
    public final Object next() {
        n11 n11Var = this.a;
        tj0 tj0Var = c;
        if (n11Var != null && n11Var != tj0Var) {
            this.a = null;
            return n11Var;
        }
        this.a = tj0Var;
        ff5.o();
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
            sb.append(((n11) this.b.get(i)).toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
