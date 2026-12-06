package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class st5 implements iva, hha {
    public static final st5 c = new st5((byte) 0, true);
    public static final st5 d = new st5((byte) 0, false);
    public final byte a;
    public boolean b;

    public st5(tx7 tx7Var, sx7 sx7Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = sx7Var.a;
        ByteBuffer byteBuffer = sx7Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        u4f.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ef1 ef1Var = new ef1(min, bArr);
        if (!tx7Var.a) {
            if (ef1Var.e()) {
                this.b = false;
                return;
            }
            int f = ef1Var.f(2);
            boolean e = ef1Var.e();
            if (!tx7Var.b) {
                if (!e) {
                    this.b = true;
                    return;
                }
                if (f != 3 && f != 0) {
                    z2 = ef1Var.e();
                } else {
                    z2 = true;
                }
                ef1Var.m();
                if (tx7Var.d) {
                    if (ef1Var.e()) {
                        if (tx7Var.e) {
                            ef1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!tx7Var.c) {
                        if (f != 3) {
                            ef1Var.m();
                        }
                        ef1Var.n(tx7Var.f);
                        if (f != 2 && f != 0 && !z2) {
                            ef1Var.n(3);
                        }
                        if (f != 3 && f != 0) {
                            i = ef1Var.f(8);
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
    public final void a(aga agaVar, int i) {
        se1 se1Var = (se1) agaVar;
        yo.d(false);
        yo.E();
    }

    @Override
    public final void b(aga agaVar) {
        se1 se1Var = (se1) agaVar;
    }

    public final void c(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void d(aga agaVar, int i) {
        se1 se1Var = (se1) agaVar;
    }

    @Override
    public final void e(aga agaVar) {
        se1 se1Var = (se1) agaVar;
        yo.d(false);
        yo.E();
    }

    @Override
    public final void f(aga agaVar, boolean z) {
        se1 se1Var = (se1) agaVar;
    }

    @Override
    public final void g(aga agaVar, int i) {
        se1 se1Var = (se1) agaVar;
    }

    @Override
    public final void k(aga agaVar, int i) {
        se1 se1Var = (se1) agaVar;
    }

    @Override
    public final void l(aga agaVar, String str) {
        se1 se1Var = (se1) agaVar;
    }

    @Override
    public final void m(aga agaVar, String str) {
        MediaController z;
        k97 k97Var;
        se1 se1Var = (se1) agaVar;
        if (se1Var != null) {
            r4f.e("Must be called from the main thread.");
            vg9 vg9Var = se1Var.j;
            if (vg9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = yo.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            vg9Var.p(new Object());
            r4f.e("Must be called from the main thread.");
            if (!vg9Var.w()) {
                vg9.t();
            } else {
                vg9.x(new cjd(vg9Var, (byte) 3));
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                inc incVar = PhotoViewer.r0().G2;
                if (incVar != null) {
                    j = incVar.S();
                }
            } else if (z2 && (k97Var = (z = MediaController.z()).v0) != null) {
                j = z.B(k97Var);
            }
            if (j >= 0) {
                yo.x(j);
            }
            yo.d(true);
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

    public st5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public st5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public st5(Context context, Looper looper, mob mobVar) {
        this.a = (byte) 5;
        new lff(context.getApplicationContext());
        mobVar.a(looper, null);
        mobVar.a(Looper.getMainLooper(), null);
    }

    public st5() {
        this.a = (byte) 1;
    }
}
