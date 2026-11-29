package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
public final class ih5 extends y1 {
    public final byte a;
    public final hl0 b;
    public final Serializable c;

    public ih5() {
        this.a = (byte) 1;
        this.b = new yk6();
        this.c = new ArrayList();
    }

    @Override
    public final void a(CharSequence charSequence) {
        switch (this.a) {
            case 1:
                ((ArrayList) this.c).add(charSequence);
                return;
            default:
                return;
        }
    }

    @Override
    public final void d() {
        int i;
        switch (this.a) {
            case 1:
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (size >= 0) {
                        CharSequence charSequence = (CharSequence) arrayList.get(size);
                        int length = charSequence.length();
                        int i2 = 0;
                        while (true) {
                            if (i2 < length) {
                                char charAt = charSequence.charAt(i2);
                                if (charAt != ' ') {
                                    switch (charAt) {
                                    }
                                }
                                i2++;
                            } else {
                                i2 = -1;
                            }
                        }
                        if (i2 == -1) {
                        }
                    }
                }
                StringBuilder sb = new StringBuilder();
                for (i = 0; i < size + 1; i++) {
                    sb.append((CharSequence) arrayList.get(i));
                    sb.append('\n');
                }
                ((fr5) this.b).g = sb.toString();
                return;
            default:
                return;
        }
    }

    @Override
    public final hl0 e() {
        byte b = this.a;
        hl0 hl0Var = this.b;
        switch (b) {
            case 0:
                return (hh5) hl0Var;
            default:
                return (fr5) hl0Var;
        }
    }

    @Override
    public final void g(or5 or5Var) {
        switch (this.a) {
            case 0:
                or5Var.a((String) this.c, (hh5) this.b);
                return;
            default:
                return;
        }
    }

    @Override
    public final xl2 h(tq3 tq3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (tq3Var.g >= 4) {
                    return new xl2(-1, tq3Var.c + 4, false);
                }
                if (!tq3Var.h) {
                    return null;
                }
                return xl2.a(tq3Var.e);
        }
    }

    public ih5(int i, String str) {
        this.a = (byte) 0;
        ?? yk6Var = new yk6();
        this.b = yk6Var;
        yk6Var.g = i;
        this.c = str;
    }
}
