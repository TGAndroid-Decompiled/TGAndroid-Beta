package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
public final class em5 extends x1 {
    public final byte a;
    public final im0 b;
    public final Serializable c;

    public em5() {
        this.a = (byte) 1;
        this.b = new rq6();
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
                ((cw5) this.b).g = sb.toString();
                return;
            default:
                return;
        }
    }

    @Override
    public final im0 e() {
        byte b = this.a;
        im0 im0Var = this.b;
        switch (b) {
            case 0:
                return (dm5) im0Var;
            default:
                return (cw5) im0Var;
        }
    }

    @Override
    public final void g(lw5 lw5Var) {
        switch (this.a) {
            case 0:
                lw5Var.a((String) this.c, (dm5) this.b);
                return;
            default:
                return;
        }
    }

    @Override
    public final lm2 h(ct3 ct3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (ct3Var.g >= 4) {
                    return new lm2(-1, ct3Var.c + 4, false);
                }
                if (!ct3Var.h) {
                    return null;
                }
                return lm2.a(ct3Var.e);
        }
    }

    public em5(int i, String str) {
        this.a = (byte) 0;
        ?? rq6Var = new rq6();
        this.b = rq6Var;
        rq6Var.g = i;
        this.c = str;
    }
}
