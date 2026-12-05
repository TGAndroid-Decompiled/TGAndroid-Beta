package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
public final class sj5 extends y1 {
    public final byte a;
    public final fl0 b;
    public final Serializable c;

    public sj5() {
        this.a = (byte) 1;
        this.b = new jn6();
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
                ((mt5) this.b).g = sb.toString();
                return;
            default:
                return;
        }
    }

    @Override
    public final fl0 e() {
        byte b = this.a;
        fl0 fl0Var = this.b;
        switch (b) {
            case 0:
                return (rj5) fl0Var;
            default:
                return (mt5) fl0Var;
        }
    }

    @Override
    public final void g(vt5 vt5Var) {
        switch (this.a) {
            case 0:
                vt5Var.a((String) this.c, (rj5) this.b);
                return;
            default:
                return;
        }
    }

    @Override
    public final hm2 h(pr3 pr3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (pr3Var.g >= 4) {
                    return new hm2(-1, pr3Var.c + 4, false);
                }
                if (!pr3Var.h) {
                    return null;
                }
                return hm2.a(pr3Var.e);
        }
    }

    public sj5(int i, String str) {
        this.a = (byte) 0;
        ?? jn6Var = new jn6();
        this.b = jn6Var;
        jn6Var.g = i;
        this.c = str;
    }
}
