package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
public final class pi5 extends y1 {
    public final byte a;
    public final sk0 b;
    public final Serializable c;

    public pi5() {
        this.a = (byte) 1;
        this.b = new fm6();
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
                ((ks5) this.b).g = sb.toString();
                return;
            default:
                return;
        }
    }

    @Override
    public final sk0 e() {
        byte b = this.a;
        sk0 sk0Var = this.b;
        switch (b) {
            case 0:
                return (oi5) sk0Var;
            default:
                return (ks5) sk0Var;
        }
    }

    @Override
    public final void g(ts5 ts5Var) {
        switch (this.a) {
            case 0:
                ts5Var.a((String) this.c, (oi5) this.b);
                return;
            default:
                return;
        }
    }

    @Override
    public final tl2 h(uq3 uq3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (uq3Var.g >= 4) {
                    return new tl2(-1, uq3Var.c + 4, false);
                }
                if (!uq3Var.h) {
                    return null;
                }
                return tl2.a(uq3Var.e);
        }
    }

    public pi5(int i, String str) {
        this.a = (byte) 0;
        ?? fm6Var = new fm6();
        this.b = fm6Var;
        fm6Var.g = i;
        this.c = str;
    }
}
