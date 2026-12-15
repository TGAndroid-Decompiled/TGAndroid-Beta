package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class qv5 implements hxa, eja {
    public static final qv5 c = new qv5((byte) 0, true);
    public static final qv5 d = new qv5((byte) 0, false);
    public final byte a;
    public boolean b;

    public qv5(iz7 iz7Var, hz7 hz7Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = hz7Var.a;
        ByteBuffer byteBuffer = hz7Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        a7f.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        nf1 nf1Var = new nf1(min, bArr);
        if (!iz7Var.a) {
            if (nf1Var.e()) {
                this.b = false;
                return;
            }
            int f = nf1Var.f(2);
            boolean e = nf1Var.e();
            if (!iz7Var.b) {
                if (!e) {
                    this.b = true;
                    return;
                }
                if (f != 3 && f != 0) {
                    z2 = nf1Var.e();
                } else {
                    z2 = true;
                }
                nf1Var.m();
                if (iz7Var.d) {
                    if (nf1Var.e()) {
                        if (iz7Var.e) {
                            nf1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!iz7Var.c) {
                        if (f != 3) {
                            nf1Var.m();
                        }
                        nf1Var.n(iz7Var.f);
                        if (f != 2 && f != 0 && !z2) {
                            nf1Var.n(3);
                        }
                        if (f != 3 && f != 0) {
                            i = nf1Var.f(8);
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
    public final void C(xha xhaVar, String str) {
        af1 af1Var = (af1) xhaVar;
    }

    @Override
    public final void D(xha xhaVar, String str) {
        MediaController y;
        xa7 xa7Var;
        af1 af1Var = (af1) xhaVar;
        if (af1Var != null) {
            z6f.e("Must be called from the main thread.");
            ri9 ri9Var = af1Var.j;
            if (ri9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = gp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            ri9Var.p(new Object());
            z6f.e("Must be called from the main thread.");
            if (!ri9Var.w()) {
                ri9.t();
            } else {
                ri9.x(new hld(ri9Var, (byte) 3));
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                mpc mpcVar = PhotoViewer.r0().G2;
                if (mpcVar != null) {
                    j = mpcVar.S();
                }
            } else if (z && (xa7Var = (y = MediaController.y()).v0) != null) {
                j = y.A(xa7Var);
            }
            if (j >= 0) {
                gp.x(j);
            }
            gp.d(true);
        }
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void f(xha xhaVar, int i) {
        af1 af1Var = (af1) xhaVar;
        gp.d(false);
        gp.E();
    }

    @Override
    public final void j(xha xhaVar) {
        af1 af1Var = (af1) xhaVar;
    }

    @Override
    public final void l(xha xhaVar, int i) {
        af1 af1Var = (af1) xhaVar;
    }

    @Override
    public final void r(xha xhaVar) {
        af1 af1Var = (af1) xhaVar;
        gp.d(false);
        gp.E();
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
    public final void u(xha xhaVar, boolean z) {
        af1 af1Var = (af1) xhaVar;
    }

    @Override
    public final void w(xha xhaVar, int i) {
        af1 af1Var = (af1) xhaVar;
    }

    @Override
    public final void y(xha xhaVar, int i) {
        af1 af1Var = (af1) xhaVar;
    }

    public qv5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public qv5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public qv5(Context context, Looper looper, pqb pqbVar) {
        this.a = (byte) 5;
        new ohf(context.getApplicationContext());
        pqbVar.a(looper, null);
        pqbVar.a(Looper.getMainLooper(), null);
    }

    public qv5() {
        this.a = (byte) 1;
    }
}
