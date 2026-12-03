package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class et5 implements nta, pfa {
    public static final et5 c = new et5((byte) 0, true);
    public static final et5 d = new et5((byte) 0, false);
    public final byte a;
    public boolean b;

    public et5(dw7 dw7Var, cw7 cw7Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = cw7Var.a;
        ByteBuffer byteBuffer = cw7Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        v2f.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        af1 af1Var = new af1(min, bArr);
        if (!dw7Var.a) {
            if (af1Var.e()) {
                this.b = false;
                return;
            }
            int f = af1Var.f(2);
            boolean e = af1Var.e();
            if (!dw7Var.b) {
                if (!e) {
                    this.b = true;
                    return;
                }
                if (f != 3 && f != 0) {
                    z2 = af1Var.e();
                } else {
                    z2 = true;
                }
                af1Var.m();
                if (dw7Var.d) {
                    if (af1Var.e()) {
                        if (dw7Var.e) {
                            af1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!dw7Var.c) {
                        if (f != 3) {
                            af1Var.m();
                        }
                        af1Var.n(dw7Var.f);
                        if (f != 2 && f != 0 && !z2) {
                            af1Var.n(3);
                        }
                        if (f != 3 && f != 0) {
                            i = af1Var.f(8);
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
    public final void a(iea ieaVar, int i) {
        ne1 ne1Var = (ne1) ieaVar;
        to.d(false);
        to.E();
    }

    @Override
    public final void b(iea ieaVar) {
        ne1 ne1Var = (ne1) ieaVar;
    }

    @Override
    public final void c(iea ieaVar, int i) {
        ne1 ne1Var = (ne1) ieaVar;
    }

    @Override
    public final void d(iea ieaVar) {
        ne1 ne1Var = (ne1) ieaVar;
        to.d(false);
        to.E();
    }

    public final void e(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void f(iea ieaVar, boolean z) {
        ne1 ne1Var = (ne1) ieaVar;
    }

    @Override
    public final void j(iea ieaVar, int i) {
        ne1 ne1Var = (ne1) ieaVar;
    }

    @Override
    public final void k(iea ieaVar, int i) {
        ne1 ne1Var = (ne1) ieaVar;
    }

    @Override
    public final void m(iea ieaVar, String str) {
        ne1 ne1Var = (ne1) ieaVar;
    }

    @Override
    public final void o(iea ieaVar, String str) {
        MediaController z;
        u87 u87Var;
        ne1 ne1Var = (ne1) ieaVar;
        if (ne1Var != null) {
            u2f.e("Must be called from the main thread.");
            ff9 ff9Var = ne1Var.j;
            if (ff9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = to.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            ff9Var.p(new Object());
            u2f.e("Must be called from the main thread.");
            if (!ff9Var.w()) {
                ff9.t();
            } else {
                ff9.x(new hhd(ff9Var, (byte) 3));
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                mlc mlcVar = PhotoViewer.r0().G2;
                if (mlcVar != null) {
                    j = mlcVar.S();
                }
            } else if (z2 && (u87Var = (z = MediaController.z()).v0) != null) {
                j = z.B(u87Var);
            }
            if (j >= 0) {
                to.x(j);
            }
            to.d(true);
        }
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

    public et5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public et5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public et5(Context context, Looper looper, rmb rmbVar) {
        this.a = (byte) 5;
        new qdf(context.getApplicationContext());
        rmbVar.a(looper, null);
        rmbVar.a(Looper.getMainLooper(), null);
    }

    public et5() {
        this.a = (byte) 1;
    }
}
