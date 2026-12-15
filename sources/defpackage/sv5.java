package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class sv5 implements kxa, hja {
    public static final sv5 c = new sv5((byte) 0, true);
    public static final sv5 d = new sv5((byte) 0, false);
    public final byte a;
    public boolean b;

    public sv5(lz7 lz7Var, kz7 kz7Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = kz7Var.a;
        ByteBuffer byteBuffer = kz7Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        k7f.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        nf1 nf1Var = new nf1(min, bArr);
        if (!lz7Var.a) {
            if (nf1Var.e()) {
                this.b = false;
                return;
            }
            int f = nf1Var.f(2);
            boolean e = nf1Var.e();
            if (!lz7Var.b) {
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
                if (lz7Var.d) {
                    if (nf1Var.e()) {
                        if (lz7Var.e) {
                            nf1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!lz7Var.c) {
                        if (f != 3) {
                            nf1Var.m();
                        }
                        nf1Var.n(lz7Var.f);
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
    public final void C(aia aiaVar, String str) {
        af1 af1Var = (af1) aiaVar;
    }

    @Override
    public final void D(aia aiaVar, String str) {
        MediaController y;
        ab7 ab7Var;
        af1 af1Var = (af1) aiaVar;
        if (af1Var != null) {
            j7f.e("Must be called from the main thread.");
            ui9 ui9Var = af1Var.j;
            if (ui9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = gp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            ui9Var.p(new Object());
            j7f.e("Must be called from the main thread.");
            if (!ui9Var.w()) {
                ui9.t();
            } else {
                ui9.x(new qld(ui9Var, (byte) 3));
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                tpc tpcVar = PhotoViewer.r0().G2;
                if (tpcVar != null) {
                    j = tpcVar.S();
                }
            } else if (z && (ab7Var = (y = MediaController.y()).v0) != null) {
                j = y.A(ab7Var);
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
    public final void f(aia aiaVar, int i) {
        af1 af1Var = (af1) aiaVar;
        gp.d(false);
        gp.E();
    }

    @Override
    public final void j(aia aiaVar) {
        af1 af1Var = (af1) aiaVar;
    }

    @Override
    public final void l(aia aiaVar, int i) {
        af1 af1Var = (af1) aiaVar;
    }

    @Override
    public final void r(aia aiaVar) {
        af1 af1Var = (af1) aiaVar;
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
    public final void u(aia aiaVar, boolean z) {
        af1 af1Var = (af1) aiaVar;
    }

    @Override
    public final void w(aia aiaVar, int i) {
        af1 af1Var = (af1) aiaVar;
    }

    @Override
    public final void y(aia aiaVar, int i) {
        af1 af1Var = (af1) aiaVar;
    }

    public sv5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public sv5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public sv5(Context context, Looper looper, wqb wqbVar) {
        this.a = (byte) 5;
        new yhf(context.getApplicationContext());
        wqbVar.a(looper, null);
        wqbVar.a(Looper.getMainLooper(), null);
    }

    public sv5() {
        this.a = (byte) 1;
    }
}
