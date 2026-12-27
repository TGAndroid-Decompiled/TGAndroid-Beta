package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
public final class rr5 extends x1 {
    public final byte a;
    public final en0 b;
    public final Serializable c;

    public rr5() {
        this.a = (byte) 1;
        this.b = new ew6();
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
                ((q16) this.b).g = sb.toString();
                return;
            default:
                return;
        }
    }

    @Override
    public final en0 e() {
        byte b = this.a;
        en0 en0Var = this.b;
        switch (b) {
            case 0:
                return (qr5) en0Var;
            default:
                return (q16) en0Var;
        }
    }

    @Override
    public final void g(z16 z16Var) {
        switch (this.a) {
            case 0:
                z16Var.a((String) this.c, (qr5) this.b);
                return;
            default:
                return;
        }
    }

    @Override
    public final zo2 h(cw3 cw3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (cw3Var.g >= 4) {
                    return new zo2(-1, cw3Var.c + 4, false);
                }
                if (!cw3Var.h) {
                    return null;
                }
                return zo2.a(cw3Var.e);
        }
    }

    public rr5(int i, String str) {
        this.a = (byte) 0;
        ?? ew6Var = new ew6();
        this.b = ew6Var;
        ew6Var.g = i;
        this.c = str;
    }
}
