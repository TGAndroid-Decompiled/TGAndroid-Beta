package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
public final class ng5 extends y1 {
    public final byte a;
    public final hk0 b;
    public final Serializable c;

    public ng5() {
        this.a = (byte) 1;
        this.b = new dk6();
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
                ((jq5) this.b).g = sb.toString();
                return;
            default:
                return;
        }
    }

    @Override
    public final hk0 e() {
        byte b = this.a;
        hk0 hk0Var = this.b;
        switch (b) {
            case 0:
                return (mg5) hk0Var;
            default:
                return (jq5) hk0Var;
        }
    }

    @Override
    public final void g(sq5 sq5Var) {
        switch (this.a) {
            case 0:
                sq5Var.a((String) this.c, (mg5) this.b);
                return;
            default:
                return;
        }
    }

    @Override
    public final zk2 h(wp3 wp3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (wp3Var.g >= 4) {
                    return new zk2(-1, wp3Var.c + 4, false);
                }
                if (!wp3Var.h) {
                    return null;
                }
                return zk2.a(wp3Var.e);
        }
    }

    public ng5(int i, String str) {
        this.a = (byte) 0;
        ?? dk6Var = new dk6();
        this.b = dk6Var;
        dk6Var.g = i;
        this.c = str;
    }
}
