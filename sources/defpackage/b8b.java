package defpackage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
public final class b8b implements zj3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public b8b(char c) {
        this.a = c;
    }

    @Override
    public final void a(z2c z2cVar, z2c z2cVar2, int i) {
        zj3 zj3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                zj3Var = (zj3) it.next();
                if (zj3Var.c() <= i) {
                    break;
                }
            } else {
                zj3Var = (zj3) linkedList.getFirst();
                break;
            }
        }
        zj3Var.a(z2cVar, z2cVar2, i);
    }

    @Override
    public final char b() {
        return this.a;
    }

    @Override
    public final int c() {
        return this.b;
    }

    @Override
    public final int d(yj3 yj3Var, yj3 yj3Var2) {
        zj3 zj3Var;
        int i = yj3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                zj3Var = (zj3) it.next();
                if (zj3Var.c() <= i) {
                    break;
                }
            } else {
                zj3Var = (zj3) linkedList.getFirst();
                break;
            }
        }
        return zj3Var.d(yj3Var, yj3Var2);
    }

    @Override
    public final char e() {
        return this.a;
    }

    public final void f(zj3 zj3Var) {
        int c = zj3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((zj3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(zj3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(zj3Var);
        this.b = c;
    }
}
