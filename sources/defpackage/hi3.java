package defpackage;

import org.telegram.messenger.Utilities;
public final class hi3 {
    public long a;
    public long b;
    public boolean c;
    public boolean d;
    public long e;
    public int f;
    public Integer g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public float l;
    public boolean m;
    public int n;
    public boolean o = false;
    public long p;
    public final ki3 q;

    public hi3(ki3 ki3Var) {
        this.q = ki3Var;
    }

    public final boolean a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi3.a():boolean");
    }

    public final void b() {
        boolean z = this.o;
        ki3 ki3Var = this.q;
        if (!z) {
            Integer num = this.g;
            if (num != null && ki3Var.f3 != null) {
                float f = this.l;
                if (f != 1.0f) {
                    this.l = f + 0.08f;
                    ki3Var.invalidate();
                    this.l = Utilities.i(this.l, 1.0f, 0.0f);
                    return;
                }
            }
            if (num == null) {
                float f2 = this.l;
                if (f2 != 0.0f) {
                    this.l = f2 - 0.08f;
                    ki3Var.invalidate();
                }
            }
            this.l = Utilities.i(this.l, 1.0f, 0.0f);
            return;
        }
        if (System.currentTimeMillis() - this.p > 100) {
            this.o = false;
        }
        ki3Var.invalidate();
    }
}
