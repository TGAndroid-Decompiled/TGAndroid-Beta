package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class fw5 implements lza, gla {
    public static final fw5 c = new fw5((byte) 0, true);
    public static final fw5 d = new fw5((byte) 0, false);
    public final byte a;
    public boolean b;

    public fw5(s08 s08Var, r08 r08Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = r08Var.a;
        ByteBuffer byteBuffer = r08Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        vaf.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        jf1 jf1Var = new jf1(min, bArr);
        if (!s08Var.a) {
            if (jf1Var.e()) {
                this.b = false;
                return;
            }
            int f = jf1Var.f(2);
            boolean e = jf1Var.e();
            if (!s08Var.b) {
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
                if (s08Var.d) {
                    if (jf1Var.e()) {
                        if (s08Var.e) {
                            jf1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!s08Var.c) {
                        if (f != 3) {
                            jf1Var.m();
                        }
                        jf1Var.n(s08Var.f);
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
    public final void C(zja zjaVar, String str) {
        we1 we1Var = (we1) zjaVar;
    }

    @Override
    public final void D(zja zjaVar, String str) {
        MediaController y;
        fc7 fc7Var;
        we1 we1Var = (we1) zjaVar;
        if (we1Var != null) {
            saf.e("Must be called from the main thread.");
            sk9 sk9Var = we1Var.j;
            if (sk9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = gp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            sk9Var.p(new Object());
            saf.e("Must be called from the main thread.");
            if (!sk9Var.w()) {
                sk9.t();
            } else {
                sk9.x(new cpd(sk9Var, (byte) 3));
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                ctc ctcVar = PhotoViewer.s0().G2;
                if (ctcVar != null) {
                    j = ctcVar.S();
                }
            } else if (z && (fc7Var = (y = MediaController.y()).v0) != null) {
                j = y.A(fc7Var);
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
    public final void f(zja zjaVar, int i) {
        we1 we1Var = (we1) zjaVar;
        gp.d(false);
        gp.E();
    }

    @Override
    public final void h(zja zjaVar) {
        we1 we1Var = (we1) zjaVar;
    }

    @Override
    public final void j(zja zjaVar, int i) {
        we1 we1Var = (we1) zjaVar;
    }

    @Override
    public final void k(zja zjaVar) {
        we1 we1Var = (we1) zjaVar;
        gp.d(false);
        gp.E();
    }

    @Override
    public final void m(zja zjaVar, boolean z) {
        we1 we1Var = (we1) zjaVar;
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
    public final void v(zja zjaVar, int i) {
        we1 we1Var = (we1) zjaVar;
    }

    @Override
    public final void y(zja zjaVar, int i) {
        we1 we1Var = (we1) zjaVar;
    }

    public fw5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public fw5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public fw5(Context context, Looper looper, itb itbVar) {
        this.a = (byte) 5;
        new llf(context.getApplicationContext());
        itbVar.a(looper, null);
        itbVar.a(Looper.getMainLooper(), null);
    }

    public fw5() {
        this.a = (byte) 1;
    }
}
