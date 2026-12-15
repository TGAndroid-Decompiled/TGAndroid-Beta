package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class tv5 implements lxa, ija {
    public static final tv5 c = new tv5((byte) 0, true);
    public static final tv5 d = new tv5((byte) 0, false);
    public final byte a;
    public boolean b;

    public tv5(mz7 mz7Var, lz7 lz7Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = lz7Var.a;
        ByteBuffer byteBuffer = lz7Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        m7f.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        nf1 nf1Var = new nf1(min, bArr);
        if (!mz7Var.a) {
            if (nf1Var.e()) {
                this.b = false;
                return;
            }
            int f = nf1Var.f(2);
            boolean e = nf1Var.e();
            if (!mz7Var.b) {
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
                if (mz7Var.d) {
                    if (nf1Var.e()) {
                        if (mz7Var.e) {
                            nf1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!mz7Var.c) {
                        if (f != 3) {
                            nf1Var.m();
                        }
                        nf1Var.n(mz7Var.f);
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
    public final void C(bia biaVar, String str) {
        af1 af1Var = (af1) biaVar;
    }

    @Override
    public final void D(bia biaVar, String str) {
        MediaController y;
        bb7 bb7Var;
        af1 af1Var = (af1) biaVar;
        if (af1Var != null) {
            l7f.e("Must be called from the main thread.");
            vi9 vi9Var = af1Var.j;
            if (vi9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = gp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            vi9Var.p(new Object());
            l7f.e("Must be called from the main thread.");
            if (!vi9Var.w()) {
                vi9.t();
            } else {
                vi9.x(new sld(vi9Var, (byte) 3));
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                vpc vpcVar = PhotoViewer.r0().G2;
                if (vpcVar != null) {
                    j = vpcVar.S();
                }
            } else if (z && (bb7Var = (y = MediaController.y()).v0) != null) {
                j = y.A(bb7Var);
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
    public final void f(bia biaVar, int i) {
        af1 af1Var = (af1) biaVar;
        gp.d(false);
        gp.E();
    }

    @Override
    public final void j(bia biaVar) {
        af1 af1Var = (af1) biaVar;
    }

    @Override
    public final void l(bia biaVar, int i) {
        af1 af1Var = (af1) biaVar;
    }

    @Override
    public final void r(bia biaVar) {
        af1 af1Var = (af1) biaVar;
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
    public final void u(bia biaVar, boolean z) {
        af1 af1Var = (af1) biaVar;
    }

    @Override
    public final void w(bia biaVar, int i) {
        af1 af1Var = (af1) biaVar;
    }

    @Override
    public final void y(bia biaVar, int i) {
        af1 af1Var = (af1) biaVar;
    }

    public tv5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public tv5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public tv5(Context context, Looper looper, arb arbVar) {
        this.a = (byte) 5;
        new aif(context.getApplicationContext());
        arbVar.a(looper, null);
        arbVar.a(Looper.getMainLooper(), null);
    }

    public tv5() {
        this.a = (byte) 1;
    }
}
