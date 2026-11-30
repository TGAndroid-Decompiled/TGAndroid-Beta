package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class mr5 implements pra, vda {
    public static final mr5 c = new mr5((byte) 0, true);
    public static final mr5 d = new mr5((byte) 0, false);
    public final byte a;
    public boolean b;

    public mr5(iu7 iu7Var, hu7 hu7Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = hu7Var.a;
        ByteBuffer byteBuffer = hu7Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        u0f.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ae1 ae1Var = new ae1(min, bArr);
        if (!iu7Var.a) {
            if (ae1Var.e()) {
                this.b = false;
                return;
            }
            int f = ae1Var.f(2);
            boolean e = ae1Var.e();
            if (!iu7Var.b) {
                if (!e) {
                    this.b = true;
                    return;
                }
                if (f != 3 && f != 0) {
                    z2 = ae1Var.e();
                } else {
                    z2 = true;
                }
                ae1Var.m();
                if (iu7Var.d) {
                    if (ae1Var.e()) {
                        if (iu7Var.e) {
                            ae1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!iu7Var.c) {
                        if (f != 3) {
                            ae1Var.m();
                        }
                        ae1Var.n(iu7Var.f);
                        if (f != 2 && f != 0 && !z2) {
                            ae1Var.n(3);
                        }
                        if (f != 3 && f != 0) {
                            i = ae1Var.f(8);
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

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void c(oca ocaVar, int i) {
        od1 od1Var = (od1) ocaVar;
        go.d(false);
        go.E();
    }

    @Override
    public final void d(oca ocaVar) {
        od1 od1Var = (od1) ocaVar;
    }

    @Override
    public final void e(oca ocaVar, int i) {
        od1 od1Var = (od1) ocaVar;
    }

    @Override
    public final void h(oca ocaVar) {
        od1 od1Var = (od1) ocaVar;
        go.d(false);
        go.E();
    }

    @Override
    public final void j(oca ocaVar, boolean z) {
        od1 od1Var = (od1) ocaVar;
    }

    @Override
    public final void l(oca ocaVar, int i) {
        od1 od1Var = (od1) ocaVar;
    }

    @Override
    public final void m(oca ocaVar, int i) {
        od1 od1Var = (od1) ocaVar;
    }

    @Override
    public final void p(oca ocaVar, String str) {
        od1 od1Var = (od1) ocaVar;
    }

    @Override
    public final void q(oca ocaVar, String str) {
        MediaController z;
        a77 a77Var;
        od1 od1Var = (od1) ocaVar;
        if (od1Var != null) {
            r0f.e("Must be called from the main thread.");
            kd9 kd9Var = od1Var.j;
            if (kd9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = go.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            kd9Var.p(new Object());
            r0f.e("Must be called from the main thread.");
            if (!kd9Var.w()) {
                kd9.t();
            } else {
                kd9.x(new ffd(kd9Var, (byte) 3));
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                jjc jjcVar = PhotoViewer.r0().G2;
                if (jjcVar != null) {
                    j = jjcVar.S();
                }
            } else if (z2 && (a77Var = (z = MediaController.z()).v0) != null) {
                j = z.B(a77Var);
            }
            if (j >= 0) {
                go.x(j);
            }
            go.d(true);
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

    public mr5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public mr5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public mr5(Context context, Looper looper, skb skbVar) {
        this.a = (byte) 5;
        new obf(context.getApplicationContext());
        skbVar.a(looper, null);
        skbVar.a(Looper.getMainLooper(), null);
    }

    public mr5() {
        this.a = (byte) 1;
    }
}
