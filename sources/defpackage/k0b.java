package defpackage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
public final class k0b implements bi3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public k0b(char c) {
        this.a = c;
    }

    @Override
    public final void a(nie nieVar, nie nieVar2, int i) {
        bi3 bi3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                bi3Var = (bi3) it.next();
                if (bi3Var.c() <= i) {
                    break;
                }
            } else {
                bi3Var = (bi3) linkedList.getFirst();
                break;
            }
        }
        bi3Var.a(nieVar, nieVar2, i);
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
    public final int d(ai3 ai3Var, ai3 ai3Var2) {
        bi3 bi3Var;
        int i = ai3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                bi3Var = (bi3) it.next();
                if (bi3Var.c() <= i) {
                    break;
                }
            } else {
                bi3Var = (bi3) linkedList.getFirst();
                break;
            }
        }
        return bi3Var.d(ai3Var, ai3Var2);
    }

    @Override
    public final char e() {
        return this.a;
    }

    public final void f(bi3 bi3Var) {
        int c = bi3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((bi3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(bi3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(bi3Var);
        this.b = c;
    }
}
