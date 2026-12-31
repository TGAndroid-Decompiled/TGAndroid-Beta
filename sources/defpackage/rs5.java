package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class rs5 implements zqa, uda {
    public static final rs5 c = new rs5((byte) 0, true);
    public static final rs5 d = new rs5((byte) 0, false);
    public final byte a;
    public boolean b;

    public rs5(rw7 rw7Var, qw7 qw7Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = qw7Var.a;
        ByteBuffer byteBuffer = qw7Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        a7i.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        af1 af1Var = new af1(min, bArr);
        if (!rw7Var.a) {
            if (af1Var.e()) {
                this.b = false;
                return;
            }
            int f = af1Var.f(2);
            boolean e = af1Var.e();
            if (!rw7Var.b) {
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
                if (rw7Var.d) {
                    if (af1Var.e()) {
                        if (rw7Var.e) {
                            af1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!rw7Var.c) {
                        if (f != 3) {
                            af1Var.m();
                        }
                        af1Var.n(rw7Var.f);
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
    public final void E(tca tcaVar, boolean z) {
        oe1 oe1Var = (oe1) tcaVar;
    }

    @Override
    public final void V(tca tcaVar, int i) {
        oe1 oe1Var = (oe1) tcaVar;
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void g0(tca tcaVar, int i) {
        oe1 oe1Var = (oe1) tcaVar;
    }

    @Override
    public final void h(tca tcaVar, int i) {
        oe1 oe1Var = (oe1) tcaVar;
        up.e(false);
        up.G();
    }

    @Override
    public final void r(tca tcaVar) {
        oe1 oe1Var = (oe1) tcaVar;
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

    @Override
    public final void x(tca tcaVar, int i) {
        oe1 oe1Var = (oe1) tcaVar;
    }

    @Override
    public final void y(tca tcaVar) {
        oe1 oe1Var = (oe1) tcaVar;
        up.e(false);
        up.G();
    }

    @Override
    public final void y0(tca tcaVar, String str) {
        oe1 oe1Var = (oe1) tcaVar;
    }

    @Override
    public final void z0(tca tcaVar, String str) {
        MediaController x;
        z77 z77Var;
        oe1 oe1Var = (oe1) tcaVar;
        if (oe1Var != null) {
            z6i.e("Must be called from the main thread.");
            ie9 ie9Var = oe1Var.j;
            if (ie9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = up.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            ie9Var.p(new Object());
            z6i.e("Must be called from the main thread.");
            if (!ie9Var.w()) {
                ie9.t();
            } else {
                ie9.x(new sjg(ie9Var, (byte) 3));
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                bof bofVar = PhotoViewer.q0().J2;
                if (bofVar != null) {
                    j = bofVar.S();
                }
            } else if (z && (z77Var = (x = MediaController.x()).y0) != null) {
                j = x.z(z77Var);
            }
            if (j >= 0) {
                up.z(j);
            }
            up.e(true);
        }
    }

    public rs5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public rs5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public rs5(Context context, Looper looper, xjb xjbVar) {
        this.a = (byte) 5;
        new shf(context.getApplicationContext());
        xjbVar.a(looper, null);
        xjbVar.a(Looper.getMainLooper(), null);
    }

    public rs5() {
        this.a = (byte) 1;
    }
}
