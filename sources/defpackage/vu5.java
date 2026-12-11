package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class vu5 implements yva, uha {
    public static final vu5 c = new vu5((byte) 0, true);
    public static final vu5 d = new vu5((byte) 0, false);
    public final byte a;
    public boolean b;

    public vu5(ly7 ly7Var, ky7 ky7Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = ky7Var.a;
        ByteBuffer byteBuffer = ky7Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        g5f.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        jf1 jf1Var = new jf1(min, bArr);
        if (!ly7Var.a) {
            if (jf1Var.e()) {
                this.b = false;
                return;
            }
            int f = jf1Var.f(2);
            boolean e = jf1Var.e();
            if (!ly7Var.b) {
                if (!e) {
                    this.b = true;
                    return;
                }
                if (f != 3 && f != 0) {
                    z2 = jf1Var.e();
                } else {
                    z2 = true;
                }
                jf1Var.m();
                if (ly7Var.d) {
                    if (jf1Var.e()) {
                        if (ly7Var.e) {
                            jf1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!ly7Var.c) {
                        if (f != 3) {
                            jf1Var.m();
                        }
                        jf1Var.n(ly7Var.f);
                        if (f != 2 && f != 0 && !z2) {
                            jf1Var.n(3);
                        }
                        if (f != 3 && f != 0) {
                            i = jf1Var.f(8);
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
    public final void a(nga ngaVar, int i) {
        we1 we1Var = (we1) ngaVar;
        fp.d(false);
        fp.E();
    }

    @Override
    public final void b(nga ngaVar) {
        we1 we1Var = (we1) ngaVar;
    }

    public final void c(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void d(nga ngaVar, int i) {
        we1 we1Var = (we1) ngaVar;
    }

    @Override
    public final void e(nga ngaVar) {
        we1 we1Var = (we1) ngaVar;
        fp.d(false);
        fp.E();
    }

    @Override
    public final void i(nga ngaVar, boolean z) {
        we1 we1Var = (we1) ngaVar;
    }

    @Override
    public final void j(nga ngaVar, int i) {
        we1 we1Var = (we1) ngaVar;
    }

    @Override
    public final void k(nga ngaVar, int i) {
        we1 we1Var = (we1) ngaVar;
    }

    @Override
    public final void m(nga ngaVar, String str) {
        we1 we1Var = (we1) ngaVar;
    }

    @Override
    public final void o(nga ngaVar, String str) {
        MediaController y;
        ca7 ca7Var;
        we1 we1Var = (we1) ngaVar;
        if (we1Var != null) {
            f5f.e("Must be called from the main thread.");
            ph9 ph9Var = we1Var.j;
            if (ph9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = fp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            ph9Var.p(new Object());
            f5f.e("Must be called from the main thread.");
            if (!ph9Var.w()) {
                ph9.t();
            } else {
                ph9.x(new njd(ph9Var, (byte) 3));
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                tnc tncVar = PhotoViewer.r0().G2;
                if (tncVar != null) {
                    j = tncVar.S();
                }
            } else if (z && (ca7Var = (y = MediaController.y()).v0) != null) {
                j = y.A(ca7Var);
            }
            if (j >= 0) {
                fp.x(j);
            }
            fp.d(true);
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

    public vu5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public vu5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public vu5(Context context, Looper looper, epb epbVar) {
        this.a = (byte) 5;
        new wff(context.getApplicationContext());
        epbVar.a(looper, null);
        epbVar.a(Looper.getMainLooper(), null);
    }

    public vu5() {
        this.a = (byte) 1;
    }
}
