package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
public final class mm5 extends y1 {
    public final byte a;
    public final ql0 b;
    public final Serializable c;

    public mm5() {
        this.a = (byte) 1;
        this.b = new jq6();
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
                ((gw5) this.b).g = sb.toString();
                return;
            default:
                return;
        }
    }

    @Override
    public final ql0 e() {
        byte b = this.a;
        ql0 ql0Var = this.b;
        switch (b) {
            case 0:
                return (lm5) ql0Var;
            default:
                return (gw5) ql0Var;
        }
    }

    @Override
    public final void g(pw5 pw5Var) {
        switch (this.a) {
            case 0:
                pw5Var.a((String) this.c, (lm5) this.b);
                return;
            default:
                return;
        }
    }

    @Override
    public final an2 h(ps3 ps3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (ps3Var.g >= 4) {
                    return new an2(-1, ps3Var.c + 4, false);
                }
                if (!ps3Var.h) {
                    return null;
                }
                return an2.a(ps3Var.e);
        }
    }

    public mm5(int i, String str) {
        this.a = (byte) 0;
        ?? jq6Var = new jq6();
        this.b = jq6Var;
        jq6Var.g = i;
        this.c = str;
    }
}
