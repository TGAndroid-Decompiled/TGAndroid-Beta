package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
public final class kj5 extends y1 {
    public final byte a;
    public final fl0 b;
    public final Serializable c;

    public kj5() {
        this.a = (byte) 1;
        this.b = new zm6();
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
                ((ft5) this.b).g = sb.toString();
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
                return (jj5) fl0Var;
            default:
                return (ft5) fl0Var;
        }
    }

    @Override
    public final void g(ot5 ot5Var) {
        switch (this.a) {
            case 0:
                ot5Var.a((String) this.c, (jj5) this.b);
                return;
            default:
                return;
        }
    }

    @Override
    public final im2 h(or3 or3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (or3Var.g >= 4) {
                    return new im2(-1, or3Var.c + 4, false);
                }
                if (!or3Var.h) {
                    return null;
                }
                return im2.a(or3Var.e);
        }
    }

    public kj5(int i, String str) {
        this.a = (byte) 0;
        ?? zm6Var = new zm6();
        this.b = zm6Var;
        zm6Var.g = i;
        this.c = str;
    }
}
