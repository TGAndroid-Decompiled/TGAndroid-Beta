package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
public final class tq5 extends x1 {
    public final byte a;
    public final hm0 b;
    public final Serializable c;

    public tq5() {
        this.a = (byte) 1;
        this.b = new bv6();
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
                ((r06) this.b).g = sb.toString();
                return;
            default:
                return;
        }
    }

    @Override
    public final hm0 e() {
        byte b = this.a;
        hm0 hm0Var = this.b;
        switch (b) {
            case 0:
                return (sq5) hm0Var;
            default:
                return (r06) hm0Var;
        }
    }

    @Override
    public final void g(a16 a16Var) {
        switch (this.a) {
            case 0:
                a16Var.a((String) this.c, (sq5) this.b);
                return;
            default:
                return;
        }
    }

    @Override
    public final fo2 h(bv3 bv3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (bv3Var.g >= 4) {
                    return new fo2(-1, bv3Var.c + 4, false);
                }
                if (!bv3Var.h) {
                    return null;
                }
                return fo2.a(bv3Var.e);
        }
    }

    public tq5(int i, String str) {
        this.a = (byte) 0;
        ?? bv6Var = new bv6();
        this.b = bv6Var;
        bv6Var.g = i;
        this.c = str;
    }
}
