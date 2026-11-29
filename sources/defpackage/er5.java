package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class er5 implements qqa, vca {
    public static final er5 c = new er5((byte) 0, true);
    public static final er5 d = new er5((byte) 0, false);
    public final byte a;
    public boolean b;

    public er5(kt7 kt7Var, jt7 jt7Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = jt7Var.a;
        ByteBuffer byteBuffer = jt7Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        kze.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ze1 ze1Var = new ze1(min, bArr);
        if (!kt7Var.a) {
            if (ze1Var.e()) {
                this.b = false;
                return;
            }
            int f = ze1Var.f(2);
            boolean e = ze1Var.e();
            if (!kt7Var.b) {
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
                if (kt7Var.d) {
                    if (ze1Var.e()) {
                        if (kt7Var.e) {
                            ze1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!kt7Var.c) {
                        if (f != 3) {
                            ze1Var.m();
                        }
                        ze1Var.n(kt7Var.f);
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
    public final void a(oba obaVar, int i) {
        ne1 ne1Var = (ne1) obaVar;
        gp.d(false);
        gp.E();
    }

    @Override
    public final void b(oba obaVar) {
        ne1 ne1Var = (ne1) obaVar;
    }

    public final void c(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void d(oba obaVar, int i) {
        ne1 ne1Var = (ne1) obaVar;
    }

    @Override
    public final void e(oba obaVar) {
        ne1 ne1Var = (ne1) obaVar;
        gp.d(false);
        gp.E();
    }

    @Override
    public final void f(oba obaVar, boolean z) {
        ne1 ne1Var = (ne1) obaVar;
    }

    @Override
    public final void j(oba obaVar, int i) {
        ne1 ne1Var = (ne1) obaVar;
    }

    @Override
    public final void k(oba obaVar, int i) {
        ne1 ne1Var = (ne1) obaVar;
    }

    @Override
    public final void p(oba obaVar, String str) {
        ne1 ne1Var = (ne1) obaVar;
    }

    @Override
    public final void q(oba obaVar, String str) {
        MediaController z;
        s67 s67Var;
        ne1 ne1Var = (ne1) obaVar;
        if (ne1Var != null) {
            hze.e("Must be called from the main thread.");
            nc9 nc9Var = ne1Var.j;
            if (nc9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = gp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            nc9Var.p(new Object());
            hze.e("Must be called from the main thread.");
            if (!nc9Var.w()) {
                nc9.t();
            } else {
                nc9.x(new zdd(nc9Var, (byte) 3));
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                mic micVar = PhotoViewer.r0().G2;
                if (micVar != null) {
                    j = micVar.S();
                }
            } else if (z2 && (s67Var = (z = MediaController.z()).v0) != null) {
                j = z.B(s67Var);
            }
            if (j >= 0) {
                gp.x(j);
            }
            gp.d(true);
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

    public er5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public er5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public er5(Context context, Looper looper, vjb vjbVar) {
        this.a = (byte) 5;
        new iaf(context.getApplicationContext());
        vjbVar.a(looper, null);
        vjbVar.a(Looper.getMainLooper(), null);
    }

    public er5() {
        this.a = (byte) 1;
    }
}
