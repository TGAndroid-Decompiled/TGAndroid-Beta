package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class qe6 implements Runnable {
    public final TLRPC.TL_textWithEntities a;
    public final ArrayList b;
    public final String c;
    public final String d;
    public final se6 e;
    public String f = "";
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public qe6(TLRPC.TL_textWithEntities tL_textWithEntities, ArrayList arrayList, String str, String str2, se6 se6Var) {
        this.a = tL_textWithEntities;
        this.b = arrayList;
        this.c = str;
        this.d = str2;
        this.e = se6Var;
    }

    public final void a(String str, boolean z) {
        if (!this.n) {
            if (str == null) {
                str = "";
            }
            this.f = str;
            this.h = z;
            if (this.s > str.length()) {
                this.s = this.f.length();
            }
            if (!this.r) {
                run();
            }
        }
    }

    @Override
    public final void run() {
        int i;
        int i2;
        this.r = false;
        if (!this.n) {
            int length = this.f.length();
            int i3 = this.s;
            boolean z = this.h;
            ArrayList arrayList = this.b;
            se6 se6Var = this.e;
            if (i3 >= length) {
                if (z) {
                    this.n = true;
                    se6Var.b(ye6.g(this.f, false, arrayList));
                    return;
                }
                return;
            }
            if (!z) {
                i2 = length;
                while (i2 > this.s && !LocalTranslate.f(i2, this.f)) {
                    i2--;
                }
                i = this.s;
                if (i2 <= i) {
                    return;
                }
            } else {
                i = i3;
                i2 = length;
            }
            int min = Math.min(i2, Math.min(96, Math.max(10, (int) Math.ceil((i2 - i) / 4.0f))) + i);
            while (min < i2 && !LocalTranslate.f(min, this.f)) {
                min++;
            }
            this.s = min;
            if (min >= length && this.h) {
                this.n = true;
                se6Var.b(ye6.g(this.f, false, arrayList));
                return;
            }
            try {
                se6Var.a(ye6.e(this.a, ye6.g(this.f.substring(0, min), true, arrayList), this.c, this.d));
            } catch (Exception e) {
                qe4.g(e, true);
            }
            this.r = true;
            pm.i3(this, 30L);
        }
    }
}
