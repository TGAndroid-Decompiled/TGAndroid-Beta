package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
public final class aj5 extends x1 {
    public final byte a;
    public final cm0 b;
    public final Serializable c;

    public aj5() {
        this.a = (byte) 1;
        this.b = new an6();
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
                ((ss5) this.b).g = sb.toString();
                return;
            default:
                return;
        }
    }

    @Override
    public final cm0 e() {
        byte b = this.a;
        cm0 cm0Var = this.b;
        switch (b) {
            case 0:
                return (zi5) cm0Var;
            default:
                return (ss5) cm0Var;
        }
    }

    @Override
    public final void g(bt5 bt5Var) {
        switch (this.a) {
            case 0:
                bt5Var.a((String) this.c, (zi5) this.b);
                return;
            default:
                return;
        }
    }

    @Override
    public final yk2 h(mr3 mr3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (mr3Var.g >= 4) {
                    return new yk2(-1, mr3Var.c + 4, false);
                }
                if (!mr3Var.h) {
                    return null;
                }
                return yk2.a(mr3Var.e);
        }
    }

    public aj5(int i, String str) {
        this.a = (byte) 0;
        ?? an6Var = new an6();
        this.b = an6Var;
        an6Var.g = i;
        this.c = str;
    }
}
