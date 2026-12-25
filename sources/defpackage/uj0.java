package defpackage;

import java.io.Closeable;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
public abstract class uj0 implements m03, Iterator, Closeable {
    public static final tj0 c = new y1("eof ");
    public m11 a;
    public ArrayList b;

    static {
        or6.a(uj0.class);
    }

    public final void a(m11 m11Var) {
        if (m11Var != null) {
            this.b = new ArrayList(this.b);
            m11Var.setParent(this);
            this.b.add(m11Var);
        }
    }

    public final long b() {
        long j = 0;
        for (int i = 0; i < this.b.size(); i++) {
            j += ((m11) this.b.get(i)).getSize();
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
            ((m11) obj).getBox(writableByteChannel);
        }
    }

    @Override
    public final boolean hasNext() {
        m11 m11Var = this.a;
        tj0 tj0Var = c;
        if (m11Var == tj0Var) {
            return false;
        }
        if (m11Var != null) {
            return true;
        }
        try {
            if (m11Var != null && m11Var != tj0Var) {
                this.a = m11Var;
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
        m11 m11Var = this.a;
        tj0 tj0Var = c;
        if (m11Var != null && m11Var != tj0Var) {
            this.a = null;
            return m11Var;
        }
        this.a = tj0Var;
        bf5.n();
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
            sb.append(((m11) this.b.get(i)).toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
