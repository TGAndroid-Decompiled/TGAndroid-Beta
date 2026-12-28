package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
public final class cm5 extends x1 {
    public final byte a;
    public final im0 b;
    public final Serializable c;

    public cm5() {
        this.a = (byte) 1;
        this.b = new wp6();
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
                ((aw5) this.b).g = sb.toString();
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
                return (bm5) im0Var;
            default:
                return (aw5) im0Var;
        }
    }

    @Override
    public final void g(jw5 jw5Var) {
        switch (this.a) {
            case 0:
                jw5Var.a((String) this.c, (bm5) this.b);
                return;
            default:
                return;
        }
    }

    @Override
    public final km2 h(bt3 bt3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (bt3Var.g >= 4) {
                    return new km2(-1, bt3Var.c + 4, false);
                }
                if (!bt3Var.h) {
                    return null;
                }
                return km2.a(bt3Var.e);
        }
    }

    public cm5(int i, String str) {
        this.a = (byte) 0;
        ?? wp6Var = new wp6();
        this.b = wp6Var;
        wp6Var.g = i;
        this.c = str;
    }
}
