package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
public final class as5 extends x1 {
    public final byte a;
    public final in0 b;
    public final Serializable c;

    public as5() {
        this.a = (byte) 1;
        this.b = new lw6();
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
                ((y16) this.b).g = sb.toString();
                return;
            default:
                return;
        }
    }

    @Override
    public final in0 e() {
        byte b = this.a;
        in0 in0Var = this.b;
        switch (b) {
            case 0:
                return (zr5) in0Var;
            default:
                return (y16) in0Var;
        }
    }

    @Override
    public final void g(h26 h26Var) {
        switch (this.a) {
            case 0:
                h26Var.a((String) this.c, (zr5) this.b);
                return;
            default:
                return;
        }
    }

    @Override
    public final hp2 h(iw3 iw3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (iw3Var.g >= 4) {
                    return new hp2(-1, iw3Var.c + 4, false);
                }
                if (!iw3Var.h) {
                    return null;
                }
                return hp2.a(iw3Var.e);
        }
    }

    public as5(int i, String str) {
        this.a = (byte) 0;
        ?? lw6Var = new lw6();
        this.b = lw6Var;
        lw6Var.g = i;
        this.c = str;
    }
}
