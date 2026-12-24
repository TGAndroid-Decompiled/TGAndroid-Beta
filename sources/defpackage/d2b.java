package defpackage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
public final class d2b implements hh3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public d2b(char c) {
        this.a = c;
    }

    @Override
    public final void a(exb exbVar, exb exbVar2, int i) {
        hh3 hh3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                hh3Var = (hh3) it.next();
                if (hh3Var.c() <= i) {
                    break;
                }
            } else {
                hh3Var = (hh3) linkedList.getFirst();
                break;
            }
        }
        hh3Var.a(exbVar, exbVar2, i);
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
    public final int d(gh3 gh3Var, gh3 gh3Var2) {
        hh3 hh3Var;
        int i = gh3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                hh3Var = (hh3) it.next();
                if (hh3Var.c() <= i) {
                    break;
                }
            } else {
                hh3Var = (hh3) linkedList.getFirst();
                break;
            }
        }
        return hh3Var.d(gh3Var, gh3Var2);
    }

    @Override
    public final char e() {
        return this.a;
    }

    public final void f(hh3 hh3Var) {
        int c = hh3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((hh3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(hh3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(hh3Var);
        this.b = c;
    }
}
