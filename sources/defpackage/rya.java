package defpackage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
public final class rya implements yg3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public rya(char c) {
        this.a = c;
    }

    @Override
    public final void a(zsb zsbVar, zsb zsbVar2, int i) {
        yg3 yg3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                yg3Var = (yg3) it.next();
                if (yg3Var.c() <= i) {
                    break;
                }
            } else {
                yg3Var = (yg3) linkedList.getFirst();
                break;
            }
        }
        yg3Var.a(zsbVar, zsbVar2, i);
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
    public final int d(xg3 xg3Var, xg3 xg3Var2) {
        yg3 yg3Var;
        int i = xg3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                yg3Var = (yg3) it.next();
                if (yg3Var.c() <= i) {
                    break;
                }
            } else {
                yg3Var = (yg3) linkedList.getFirst();
                break;
            }
        }
        return yg3Var.d(xg3Var, xg3Var2);
    }

    @Override
    public final char e() {
        return this.a;
    }

    public final void f(yg3 yg3Var) {
        int c = yg3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((yg3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(yg3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(yg3Var);
        this.b = c;
    }
}
