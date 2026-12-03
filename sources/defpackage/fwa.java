package defpackage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
public final class fwa implements pg3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public fwa(char c) {
        this.a = c;
    }

    @Override
    public final void a(oqb oqbVar, oqb oqbVar2, int i) {
        pg3 pg3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                pg3Var = (pg3) it.next();
                if (pg3Var.c() <= i) {
                    break;
                }
            } else {
                pg3Var = (pg3) linkedList.getFirst();
                break;
            }
        }
        pg3Var.a(oqbVar, oqbVar2, i);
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
    public final int d(og3 og3Var, og3 og3Var2) {
        pg3 pg3Var;
        int i = og3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                pg3Var = (pg3) it.next();
                if (pg3Var.c() <= i) {
                    break;
                }
            } else {
                pg3Var = (pg3) linkedList.getFirst();
                break;
            }
        }
        return pg3Var.d(og3Var, og3Var2);
    }

    @Override
    public final char e() {
        return this.a;
    }

    public final void f(pg3 pg3Var) {
        int c = pg3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((pg3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(pg3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(pg3Var);
        this.b = c;
    }
}
