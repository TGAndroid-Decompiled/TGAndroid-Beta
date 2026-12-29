package defpackage;

import java.util.Iterator;
public final class dza implements Iterator {
    public String b;
    public final CharSequence c;
    public final pl1 d;
    public final h39 h;
    public int a = 2;
    public int e = 0;
    public int f = Integer.MAX_VALUE;

    public dza(h39 h39Var, ul9 ul9Var, CharSequence charSequence) {
        this.h = h39Var;
        this.d = (pl1) ul9Var.b;
        this.c = charSequence;
    }

    @Override
    public final boolean hasNext() {
        boolean z;
        String str;
        int i;
        if (this.a != 4) {
            z = true;
        } else {
            z = false;
        }
        wyh.q(z);
        int F = nu8.F(this.a);
        if (F == 0) {
            return true;
        }
        if (F != 2) {
            this.a = 4;
            int i2 = this.e;
            while (true) {
                int i3 = this.e;
                if (i3 != -1) {
                    sl1 sl1Var = (sl1) this.h.b;
                    CharSequence charSequence = this.c;
                    int length = charSequence.length();
                    wyh.m(i3, length);
                    while (true) {
                        if (i3 < length) {
                            if (sl1Var.b(charSequence.charAt(i3))) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i3 == -1) {
                        i3 = charSequence.length();
                        this.e = -1;
                        i = -1;
                    } else {
                        i = i3 + 1;
                        this.e = i;
                    }
                    if (i == i2) {
                        int i4 = i + 1;
                        this.e = i4;
                        if (i4 > charSequence.length()) {
                            this.e = -1;
                        }
                    } else {
                        pl1 pl1Var = this.d;
                        if (i2 < i3) {
                            charSequence.charAt(i2);
                            pl1Var.getClass();
                            charSequence.charAt(i3 - 1);
                            pl1Var.getClass();
                        }
                        int i5 = this.f;
                        if (i5 == 1) {
                            i3 = charSequence.length();
                            this.e = -1;
                            if (i3 > i2) {
                                charSequence.charAt(i3 - 1);
                                pl1Var.getClass();
                            }
                        } else {
                            this.f = i5 - 1;
                        }
                        str = charSequence.subSequence(i2, i3).toString();
                    }
                } else {
                    this.a = 3;
                    str = null;
                    break;
                }
            }
            this.b = str;
            if (this.a != 3) {
                this.a = 1;
                return true;
            }
        }
        return false;
    }

    @Override
    public final Object next() {
        if (hasNext()) {
            this.a = 2;
            String str = this.b;
            this.b = null;
            return str;
        }
        wa5.o();
        return null;
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
