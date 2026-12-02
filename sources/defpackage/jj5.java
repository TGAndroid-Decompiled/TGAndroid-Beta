package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
public final class jj5 extends y1 {
    public final byte a;
    public final el0 b;
    public final Serializable c;

    public jj5() {
        this.a = (byte) 1;
        this.b = new ym6();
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
                ((et5) this.b).g = sb.toString();
                return;
            default:
                return;
        }
    }

    @Override
    public final el0 e() {
        byte b = this.a;
        el0 el0Var = this.b;
        switch (b) {
            case 0:
                return (ij5) el0Var;
            default:
                return (et5) el0Var;
        }
    }

    @Override
    public final void g(nt5 nt5Var) {
        switch (this.a) {
            case 0:
                nt5Var.a((String) this.c, (ij5) this.b);
                return;
            default:
                return;
        }
    }

    @Override
    public final hm2 h(nr3 nr3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (nr3Var.g >= 4) {
                    return new hm2(-1, nr3Var.c + 4, false);
                }
                if (!nr3Var.h) {
                    return null;
                }
                return hm2.a(nr3Var.e);
        }
    }

    public jj5(int i, String str) {
        this.a = (byte) 0;
        ?? ym6Var = new ym6();
        this.b = ym6Var;
        ym6Var.g = i;
        this.c = str;
    }
}
