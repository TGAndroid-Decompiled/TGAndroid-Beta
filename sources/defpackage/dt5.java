package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class dt5 implements nta, pfa {
    public static final dt5 c = new dt5((byte) 0, true);
    public static final dt5 d = new dt5((byte) 0, false);
    public final byte a;
    public boolean b;

    public dt5(dw7 dw7Var, cw7 cw7Var) {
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
        w2f.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ze1 ze1Var = new ze1(min, bArr);
        if (!dw7Var.a) {
            if (ze1Var.e()) {
                this.b = false;
                return;
            }
            int f = ze1Var.f(2);
            boolean e = ze1Var.e();
            if (!dw7Var.b) {
                if (!e) {
                    this.b = true;
                    return;
                }
                if (f != 3 && f != 0) {
                    z2 = ze1Var.e();
                } else {
                    z2 = true;
                }
                ze1Var.m();
                if (dw7Var.d) {
                    if (ze1Var.e()) {
                        if (dw7Var.e) {
                            ze1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!dw7Var.c) {
                        if (f != 3) {
                            ze1Var.m();
                        }
                        ze1Var.n(dw7Var.f);
                        if (f != 2 && f != 0 && !z2) {
                            ze1Var.n(3);
                        }
                        if (f != 3 && f != 0) {
                            i = ze1Var.f(8);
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
        me1 me1Var = (me1) ieaVar;
        so.d(false);
        so.E();
    }

    @Override
    public final void b(iea ieaVar) {
        me1 me1Var = (me1) ieaVar;
    }

    @Override
    public final void c(iea ieaVar, int i) {
        me1 me1Var = (me1) ieaVar;
    }

    @Override
    public final void d(iea ieaVar) {
        me1 me1Var = (me1) ieaVar;
        so.d(false);
        so.E();
    }

    public final void e(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void f(iea ieaVar, boolean z) {
        me1 me1Var = (me1) ieaVar;
    }

    @Override
    public final void j(iea ieaVar, int i) {
        me1 me1Var = (me1) ieaVar;
    }

    @Override
    public final void k(iea ieaVar, int i) {
        me1 me1Var = (me1) ieaVar;
    }

    @Override
    public final void m(iea ieaVar, String str) {
        me1 me1Var = (me1) ieaVar;
    }

    @Override
    public final void o(iea ieaVar, String str) {
        MediaController y;
        t87 t87Var;
        me1 me1Var = (me1) ieaVar;
        if (me1Var != null) {
            v2f.e("Must be called from the main thread.");
            ff9 ff9Var = me1Var.j;
            if (ff9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = so.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            ff9Var.p(new Object());
            v2f.e("Must be called from the main thread.");
            if (!ff9Var.w()) {
                ff9.t();
            } else {
                ff9.x(new ihd(ff9Var, (byte) 3));
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                mlc mlcVar = PhotoViewer.r0().G2;
                if (mlcVar != null) {
                    j = mlcVar.S();
                }
            } else if (z && (t87Var = (y = MediaController.y()).v0) != null) {
                j = y.A(t87Var);
            }
            if (j >= 0) {
                so.x(j);
            }
            so.d(true);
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

    public dt5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public dt5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public dt5(Context context, Looper looper, rmb rmbVar) {
        this.a = (byte) 5;
        new rdf(context.getApplicationContext());
        rmbVar.a(looper, null);
        rmbVar.a(Looper.getMainLooper(), null);
    }

    public dt5() {
        this.a = (byte) 1;
    }
}
