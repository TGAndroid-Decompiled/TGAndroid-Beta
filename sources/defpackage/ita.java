package defpackage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
public final class ita implements yf3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public ita(char c) {
        this.a = c;
    }

    @Override
    public final void a(rnb rnbVar, rnb rnbVar2, int i) {
        yf3 yf3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                yf3Var = (yf3) it.next();
                if (yf3Var.c() <= i) {
                    break;
                }
            } else {
                yf3Var = (yf3) linkedList.getFirst();
                break;
            }
        }
        yf3Var.a(rnbVar, rnbVar2, i);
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
    public final int d(xf3 xf3Var, xf3 xf3Var2) {
        yf3 yf3Var;
        int i = xf3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                yf3Var = (yf3) it.next();
                if (yf3Var.c() <= i) {
                    break;
                }
            } else {
                yf3Var = (yf3) linkedList.getFirst();
                break;
            }
        }
        return yf3Var.d(xf3Var, xf3Var2);
    }

    @Override
    public final char e() {
        return this.a;
    }

    public final void f(yf3 yf3Var) {
        int c = yf3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((yf3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(yf3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(yf3Var);
        this.b = c;
    }
}
