package defpackage;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
public final class r9b implements wk3 {
    public final char a;
    public int b = 0;
    public final LinkedList c = new LinkedList();

    public r9b(char c) {
        this.a = c;
    }

    @Override
    public final void a(fod fodVar, fod fodVar2, int i) {
        wk3 wk3Var;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                wk3Var = (wk3) it.next();
                if (wk3Var.c() <= i) {
                    break;
                }
            } else {
                wk3Var = (wk3) linkedList.getFirst();
                break;
            }
        }
        wk3Var.a(fodVar, fodVar2, i);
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
    public final int d(vk3 vk3Var, vk3 vk3Var2) {
        wk3 wk3Var;
        int i = vk3Var.g;
        LinkedList linkedList = this.c;
        Iterator it = linkedList.iterator();
        while (true) {
            if (it.hasNext()) {
                wk3Var = (wk3) it.next();
                if (wk3Var.c() <= i) {
                    break;
                }
            } else {
                wk3Var = (wk3) linkedList.getFirst();
                break;
            }
        }
        return wk3Var.d(vk3Var, vk3Var2);
    }

    @Override
    public final char e() {
        return this.a;
    }

    public final void f(wk3 wk3Var) {
        int c = wk3Var.c();
        LinkedList linkedList = this.c;
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            int c2 = ((wk3) listIterator.next()).c();
            if (c > c2) {
                listIterator.previous();
                listIterator.add(wk3Var);
                return;
            } else if (c == c2) {
                throw new IllegalArgumentException("Cannot add two delimiter processors for char '" + this.a + "' and minimum length " + c);
            }
        }
        linkedList.add(wk3Var);
        this.b = c;
    }
}
