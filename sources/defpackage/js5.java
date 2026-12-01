package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class js5 implements tsa, zea {
    public static final js5 c = new js5((byte) 0, true);
    public static final js5 d = new js5((byte) 0, false);
    public final byte a;
    public boolean b;

    public js5(mv7 mv7Var, lv7 lv7Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = lv7Var.a;
        ByteBuffer byteBuffer = lv7Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        x1f.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ne1 ne1Var = new ne1(min, bArr);
        if (!mv7Var.a) {
            if (ne1Var.e()) {
                this.b = false;
                return;
            }
            int f = ne1Var.f(2);
            boolean e = ne1Var.e();
            if (!mv7Var.b) {
                if (!e) {
                    this.b = true;
                    return;
                }
                if (f != 3 && f != 0) {
                    z2 = ne1Var.e();
                } else {
                    z2 = true;
                }
                ne1Var.m();
                if (mv7Var.d) {
                    if (ne1Var.e()) {
                        if (mv7Var.e) {
                            ne1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!mv7Var.c) {
                        if (f != 3) {
                            ne1Var.m();
                        }
                        ne1Var.n(mv7Var.f);
                        if (f != 2 && f != 0 && !z2) {
                            ne1Var.n(3);
                        }
                        if (f != 3 && f != 0) {
                            i = ne1Var.f(8);
                        } else {
                            i = 255;
                        }
                        this.b = i != 0;
                        return;
                    }
                    throw new Exception();
                }
                throw new Exception();
            }
            throw new Exception();
        }
        throw new Exception();
    }

    @Override
    public final void C(sda sdaVar) {
        ae1 ae1Var = (ae1) sdaVar;
        fo.d(false);
        fo.E();
    }

    @Override
    public final void E(sda sdaVar, boolean z) {
        ae1 ae1Var = (ae1) sdaVar;
    }

    @Override
    public final void F(sda sdaVar, int i) {
        ae1 ae1Var = (ae1) sdaVar;
    }

    @Override
    public final void L(sda sdaVar, int i) {
        ae1 ae1Var = (ae1) sdaVar;
    }

    @Override
    public final void Q(sda sdaVar, String str) {
        ae1 ae1Var = (ae1) sdaVar;
    }

    @Override
    public final void S(sda sdaVar, String str) {
        MediaController z;
        a87 a87Var;
        ae1 ae1Var = (ae1) sdaVar;
        if (ae1Var != null) {
            w1f.e("Must be called from the main thread.");
            oe9 oe9Var = ae1Var.j;
            if (oe9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = fo.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            oe9Var.p(new Object());
            w1f.e("Must be called from the main thread.");
            if (!oe9Var.w()) {
                oe9.t();
            } else {
                oe9.x(new igd(oe9Var, (byte) 3));
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                okc okcVar = PhotoViewer.r0().G2;
                if (okcVar != null) {
                    j = okcVar.S();
                }
            } else if (z2 && (a87Var = (z = MediaController.z()).v0) != null) {
                j = z.B(a87Var);
            }
            if (j >= 0) {
                fo.x(j);
            }
            fo.d(true);
        }
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void o(sda sdaVar, int i) {
        ae1 ae1Var = (ae1) sdaVar;
        fo.d(false);
        fo.E();
    }

    @Override
    public final void q(sda sdaVar) {
        ae1 ae1Var = (ae1) sdaVar;
    }

    @Override
    public final void r(sda sdaVar, int i) {
        ae1 ae1Var = (ae1) sdaVar;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("IncorrectFragmentation{expected=");
                sb.append(!this.b);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public js5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public js5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public js5(Context context, Looper looper, xlb xlbVar) {
        this.a = (byte) 5;
        new qcf(context.getApplicationContext());
        xlbVar.a(looper, null);
        xlbVar.a(Looper.getMainLooper(), null);
    }

    public js5() {
        this.a = (byte) 1;
    }
}
