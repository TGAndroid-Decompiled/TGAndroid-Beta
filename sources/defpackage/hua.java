package defpackage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
public final class hua implements bf3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public hua(char c) {
        this.a = c;
    }

    @Override
    public final void a(nob nobVar, nob nobVar2, int i) {
        bf3 bf3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                bf3Var = (bf3) it.next();
                if (bf3Var.c() <= i) {
                    break;
                }
            } else {
                bf3Var = (bf3) linkedList.getFirst();
                break;
            }
        }
        bf3Var.a(nobVar, nobVar2, i);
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
    public final int d(af3 af3Var, af3 af3Var2) {
        bf3 bf3Var;
        int i = af3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                bf3Var = (bf3) it.next();
                if (bf3Var.c() <= i) {
                    break;
                }
            } else {
                bf3Var = (bf3) linkedList.getFirst();
                break;
            }
        }
        return bf3Var.d(af3Var, af3Var2);
    }

    @Override
    public final char e() {
        return this.a;
    }

    public final void f(bf3 bf3Var) {
        int c = bf3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((bf3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(bf3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(bf3Var);
        this.b = c;
    }
}
