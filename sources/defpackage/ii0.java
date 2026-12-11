package defpackage;

import java.io.Closeable;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
public abstract class ii0 implements ux2, Iterator, Closeable {
    public static final hi0 c = new z1("eof ");
    public zz0 a;
    public ArrayList b;

    static {
        ck6.a(ii0.class);
    }

    public final void a(zz0 zz0Var) {
        if (zz0Var != null) {
            this.b = new ArrayList(this.b);
            zz0Var.setParent(this);
            this.b.add(zz0Var);
        }
    }

    public final long b() {
        long j = 0;
        for (int i = 0; i < this.b.size(); i++) {
            j += ((zz0) this.b.get(i)).getSize();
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
            ((zz0) obj).getBox(writableByteChannel);
        }
    }

    @Override
    public final void close() {
        throw null;
    }

    @Override
    public final boolean hasNext() {
        zz0 zz0Var = this.a;
        hi0 hi0Var = c;
        if (zz0Var == hi0Var) {
            return false;
        }
        if (zz0Var != null) {
            return true;
        }
        try {
            if (zz0Var != null && zz0Var != hi0Var) {
                this.a = zz0Var;
                return true;
            }
            this.a = hi0Var;
            throw new NoSuchElementException();
        } catch (NoSuchElementException unused) {
            this.a = hi0Var;
            return false;
        }
    }

    @Override
    public final Object next() {
        zz0 zz0Var = this.a;
        hi0 hi0Var = c;
        if (zz0Var != null && zz0Var != hi0Var) {
            this.a = null;
            return zz0Var;
        }
        this.a = hi0Var;
        pb5.n();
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
            sb.append(((zz0) this.b.get(i)).toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
