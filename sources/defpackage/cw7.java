package defpackage;

import java.nio.ByteBuffer;
public final class cw7 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final boolean h;

    public cw7(bw7 bw7Var) {
        boolean z;
        boolean z2;
        boolean e;
        boolean z3;
        boolean z4;
        byte b;
        byte b2;
        byte b3;
        byte b4 = bw7Var.a;
        ByteBuffer byteBuffer = bw7Var.b;
        boolean z5 = true;
        if (b4 == 1) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        int remaining = byteBuffer.remaining();
        byte[] bArr = new byte[remaining];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ze1 ze1Var = new ze1(remaining, bArr);
        this.g = ze1Var.f(3);
        ze1Var.m();
        boolean e2 = ze1Var.e();
        this.a = e2;
        if (e2) {
            ze1Var.f(5);
            this.b = false;
            this.h = false;
        } else {
            if (ze1Var.e()) {
                ze1Var.n(64);
                if (ze1Var.e()) {
                    int i = 0;
                    while (!ze1Var.e()) {
                        i++;
                    }
                    if (i < 32) {
                        ze1Var.n(i);
                    }
                }
                boolean e3 = ze1Var.e();
                this.b = e3;
                if (e3) {
                    ze1Var.n(47);
                }
            } else {
                this.b = false;
            }
            this.h = ze1Var.e();
            int f = ze1Var.f(5);
            for (int i2 = 0; i2 <= f; i2++) {
                ze1Var.n(12);
                if (i2 == 0) {
                    if (ze1Var.f(5) > 7) {
                        ze1Var.e();
                    }
                } else if (ze1Var.f(5) > 7) {
                    ze1Var.m();
                }
                if (this.b) {
                    ze1Var.m();
                }
                if (this.h && ze1Var.e()) {
                    if (i2 == 0) {
                        ze1Var.f(4);
                    } else {
                        ze1Var.n(4);
                    }
                }
            }
        }
        int f2 = ze1Var.f(4);
        int f3 = ze1Var.f(4);
        ze1Var.n(f2 + 1);
        ze1Var.n(f3 + 1);
        if (!this.a) {
            z2 = ze1Var.e();
            this.c = z2;
        } else {
            this.c = false;
            z2 = false;
        }
        if (z2) {
            ze1Var.n(4);
            ze1Var.n(3);
        }
        ze1Var.n(3);
        if (this.a) {
            this.e = true;
            this.d = true;
            this.f = 0;
        } else {
            ze1Var.n(4);
            boolean e4 = ze1Var.e();
            if (e4) {
                ze1Var.n(2);
            }
            if (ze1Var.e()) {
                this.d = true;
                e = true;
            } else {
                e = ze1Var.e();
                this.d = e;
            }
            if (e) {
                if (ze1Var.e()) {
                    this.e = true;
                } else {
                    this.e = ze1Var.e();
                }
            } else {
                this.e = true;
            }
            if (e4) {
                this.f = ze1Var.f(3) + 1;
            } else {
                this.f = 0;
            }
        }
        ze1Var.n(3);
        boolean e5 = ze1Var.e();
        if (this.g == 2 && e5) {
            z3 = ze1Var.e();
        } else {
            z3 = false;
        }
        if (this.g != 1) {
            z4 = ze1Var.e();
        } else {
            z4 = false;
        }
        if (ze1Var.e()) {
            b2 = (byte) ze1Var.f(8);
            b3 = (byte) ze1Var.f(8);
            b = (byte) ze1Var.f(8);
        } else {
            b = 0;
            b2 = 0;
            b3 = 0;
        }
        if (z4) {
            ze1Var.m();
        } else if (b2 != 1 || b3 != 13 || b != 0) {
            ze1Var.m();
            int i3 = this.g;
            if (i3 == 0) {
                r1 = true;
            } else if (i3 == 1) {
                z5 = false;
            } else if (z3) {
                boolean e6 = ze1Var.e();
                z5 = e6 ? ze1Var.e() : false;
                r1 = e6;
            } else {
                z5 = false;
                r1 = true;
            }
            if (r1 && z5) {
                ze1Var.f(2);
            }
        }
        ze1Var.m();
    }
}
