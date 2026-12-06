package defpackage;

import java.io.Closeable;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
public abstract class ci0 implements sx2, Iterator, Closeable {
    public static final bi0 c = new z1("eof ");
    public uz0 a;
    public ArrayList b;

    static {
        yi6.a(ci0.class);
    }

    public final void a(uz0 uz0Var) {
        if (uz0Var != null) {
            this.b = new ArrayList(this.b);
            uz0Var.setParent(this);
            this.b.add(uz0Var);
        }
    }

    public final long b() {
        long j = 0;
        for (int i = 0; i < this.b.size(); i++) {
            j += ((uz0) this.b.get(i)).getSize();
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
            ((uz0) obj).getBox(writableByteChannel);
        }
    }

    @Override
    public final void close() {
        throw null;
    }

    @Override
    public final boolean hasNext() {
        uz0 uz0Var = this.a;
        bi0 bi0Var = c;
        if (uz0Var == bi0Var) {
            return false;
        }
        if (uz0Var != null) {
            return true;
        }
        try {
            if (uz0Var != null && uz0Var != bi0Var) {
                this.a = uz0Var;
                return true;
            }
            this.a = bi0Var;
            throw new NoSuchElementException();
        } catch (NoSuchElementException unused) {
            this.a = bi0Var;
            return false;
        }
    }

    @Override
    public final Object next() {
        uz0 uz0Var = this.a;
        bi0 bi0Var = c;
        if (uz0Var != null && uz0Var != bi0Var) {
            this.a = null;
            return uz0Var;
        }
        this.a = bi0Var;
        ka5.n();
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
            sb.append(((uz0) this.b.get(i)).toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
