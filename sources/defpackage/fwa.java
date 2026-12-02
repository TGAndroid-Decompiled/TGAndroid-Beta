package defpackage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
public final class fwa implements og3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public fwa(char c) {
        this.a = c;
    }

    @Override
    public final void a(oqb oqbVar, oqb oqbVar2, int i) {
        og3 og3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                og3Var = (og3) it.next();
                if (og3Var.c() <= i) {
                    break;
                }
            } else {
                og3Var = (og3) linkedList.getFirst();
                break;
            }
        }
        og3Var.a(oqbVar, oqbVar2, i);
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
    public final int d(ng3 ng3Var, ng3 ng3Var2) {
        og3 og3Var;
        int i = ng3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                og3Var = (og3) it.next();
                if (og3Var.c() <= i) {
                    break;
                }
            } else {
                og3Var = (og3) linkedList.getFirst();
                break;
            }
        }
        return og3Var.d(ng3Var, ng3Var2);
    }

    @Override
    public final char e() {
        return this.a;
    }

    public final void f(og3 og3Var) {
        int c = og3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((og3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(og3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(og3Var);
        this.b = c;
    }
}
