package defpackage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
public final class qya implements ai3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public qya(char c) {
        this.a = c;
    }

    @Override
    public final void a(rfe rfeVar, rfe rfeVar2, int i) {
        ai3 ai3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                ai3Var = (ai3) it.next();
                if (ai3Var.c() <= i) {
                    break;
                }
            } else {
                ai3Var = (ai3) linkedList.getFirst();
                break;
            }
        }
        ai3Var.a(rfeVar, rfeVar2, i);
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
    public final int d(zh3 zh3Var, zh3 zh3Var2) {
        ai3 ai3Var;
        int i = zh3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                ai3Var = (ai3) it.next();
                if (ai3Var.c() <= i) {
                    break;
                }
            } else {
                ai3Var = (ai3) linkedList.getFirst();
                break;
            }
        }
        return ai3Var.d(zh3Var, zh3Var2);
    }

    @Override
    public final char e() {
        return this.a;
    }

    public final void f(ai3 ai3Var) {
        int c = ai3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((ai3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(ai3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(ai3Var);
        this.b = c;
    }
}
