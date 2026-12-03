package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class ct5 implements mta, ofa {
    public static final ct5 c = new ct5((byte) 0, true);
    public static final ct5 d = new ct5((byte) 0, false);
    public final byte a;
    public boolean b;

    public ct5(cw7 cw7Var, bw7 bw7Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = bw7Var.a;
        ByteBuffer byteBuffer = bw7Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        v2f.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ze1 ze1Var = new ze1(min, bArr);
        if (!cw7Var.a) {
            if (ze1Var.e()) {
                this.b = false;
                return;
            }
            int f = ze1Var.f(2);
            boolean e = ze1Var.e();
            if (!cw7Var.b) {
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
                if (cw7Var.d) {
                    if (ze1Var.e()) {
                        if (cw7Var.e) {
                            ze1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!cw7Var.c) {
                        if (f != 3) {
                            ze1Var.m();
                        }
                        ze1Var.n(cw7Var.f);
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
    public final void a(hea heaVar, int i) {
        me1 me1Var = (me1) heaVar;
        so.d(false);
        so.E();
    }

    @Override
    public final void b(hea heaVar) {
        me1 me1Var = (me1) heaVar;
    }

    @Override
    public final void c(hea heaVar, int i) {
        me1 me1Var = (me1) heaVar;
    }

    @Override
    public final void d(hea heaVar) {
        me1 me1Var = (me1) heaVar;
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
    public final void f(hea heaVar, boolean z) {
        me1 me1Var = (me1) heaVar;
    }

    @Override
    public final void j(hea heaVar, int i) {
        me1 me1Var = (me1) heaVar;
    }

    @Override
    public final void k(hea heaVar, int i) {
        me1 me1Var = (me1) heaVar;
    }

    @Override
    public final void m(hea heaVar, String str) {
        me1 me1Var = (me1) heaVar;
    }

    @Override
    public final void o(hea heaVar, String str) {
        MediaController y;
        s87 s87Var;
        me1 me1Var = (me1) heaVar;
        if (me1Var != null) {
            u2f.e("Must be called from the main thread.");
            ef9 ef9Var = me1Var.j;
            if (ef9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = so.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            ef9Var.p(new Object());
            u2f.e("Must be called from the main thread.");
            if (!ef9Var.w()) {
                ef9.t();
            } else {
                ef9.x(new hhd(ef9Var, (byte) 3));
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                llc llcVar = PhotoViewer.r0().G2;
                if (llcVar != null) {
                    j = llcVar.S();
                }
            } else if (z && (s87Var = (y = MediaController.y()).v0) != null) {
                j = y.A(s87Var);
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

    public ct5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public ct5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public ct5(Context context, Looper looper, qmb qmbVar) {
        this.a = (byte) 5;
        new qdf(context.getApplicationContext());
        qmbVar.a(looper, null);
        qmbVar.a(Looper.getMainLooper(), null);
    }

    public ct5() {
        this.a = (byte) 1;
    }
}
