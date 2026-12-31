package defpackage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
public final class tta implements jg3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public tta(char c) {
        this.a = c;
    }

    @Override
    public final void a(pre preVar, pre preVar2, int i) {
        jg3 jg3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                jg3Var = (jg3) it.next();
                if (jg3Var.c() <= i) {
                    break;
                }
            } else {
                jg3Var = (jg3) linkedList.getFirst();
                break;
            }
        }
        jg3Var.a(preVar, preVar2, i);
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
    public final int d(ig3 ig3Var, ig3 ig3Var2) {
        jg3 jg3Var;
        int i = ig3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                jg3Var = (jg3) it.next();
                if (jg3Var.c() <= i) {
                    break;
                }
            } else {
                jg3Var = (jg3) linkedList.getFirst();
                break;
            }
        }
        return jg3Var.d(ig3Var, ig3Var2);
    }

    @Override
    public final char e() {
        return this.a;
    }

    public final void f(jg3 jg3Var) {
        int c = jg3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((jg3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(jg3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(jg3Var);
        this.b = c;
    }
}
