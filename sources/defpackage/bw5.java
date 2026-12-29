package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class bw5 implements rxa, cka {
    public static final bw5 c = new bw5((byte) 0, true);
    public static final bw5 d = new bw5((byte) 0, false);
    public final byte a;
    public boolean b;

    public bw5(y08 y08Var, x08 x08Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = x08Var.a;
        ByteBuffer byteBuffer = x08Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        wyh.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        pf1 pf1Var = new pf1(min, bArr);
        if (!y08Var.a) {
            if (pf1Var.e()) {
                this.b = false;
                return;
            }
            int f = pf1Var.f(2);
            boolean e = pf1Var.e();
            if (!y08Var.b) {
                if (!e) {
                    this.b = true;
                    return;
                }
                if (f != 3 && f != 0) {
                    z2 = pf1Var.e();
                } else {
                    z2 = true;
                }
                pf1Var.m();
                if (y08Var.d) {
                    if (pf1Var.e()) {
                        if (y08Var.e) {
                            pf1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!y08Var.c) {
                        if (f != 3) {
                            pf1Var.m();
                        }
                        pf1Var.n(y08Var.f);
                        if (f != 2 && f != 0 && !z2) {
                            pf1Var.n(3);
                        }
                        if (f != 3 && f != 0) {
                            i = pf1Var.f(8);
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
    public final void B(aja ajaVar) {
        df1 df1Var = (df1) ajaVar;
        sp.d(false);
        sp.E();
    }

    @Override
    public final void C(aja ajaVar, boolean z) {
        df1 df1Var = (df1) ajaVar;
    }

    @Override
    public final void D(aja ajaVar, int i) {
        df1 df1Var = (df1) ajaVar;
    }

    @Override
    public final void T(aja ajaVar, int i) {
        df1 df1Var = (df1) ajaVar;
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void g(aja ajaVar, int i) {
        df1 df1Var = (df1) ajaVar;
        sp.d(false);
        sp.E();
    }

    @Override
    public final void k(aja ajaVar) {
        df1 df1Var = (df1) ajaVar;
    }

    @Override
    public final void n0(aja ajaVar, String str) {
        df1 df1Var = (df1) ajaVar;
    }

    @Override
    public final void o0(aja ajaVar, String str) {
        MediaController x;
        dc7 dc7Var;
        df1 df1Var = (df1) ajaVar;
        if (df1Var != null) {
            ryh.e("Must be called from the main thread.");
            sj9 sj9Var = df1Var.j;
            if (sj9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = sp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            sj9Var.p(new Object());
            ryh.e("Must be called from the main thread.");
            if (!sj9Var.w()) {
                sj9.t();
            } else {
                sj9.x(new dcg(sj9Var, (byte) 3));
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                yff yffVar = PhotoViewer.s0().J2;
                if (yffVar != null) {
                    j = yffVar.S();
                }
            } else if (z && (dc7Var = (x = MediaController.x()).y0) != null) {
                j = x.z(dc7Var);
            }
            if (j >= 0) {
                sp.x(j);
            }
            sp.d(true);
        }
    }

    @Override
    public final void s(aja ajaVar, int i) {
        df1 df1Var = (df1) ajaVar;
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

    public bw5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public bw5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public bw5(Context context, Looper looper, irb irbVar) {
        this.a = (byte) 5;
        new w2g(context.getApplicationContext());
        irbVar.a(looper, null);
        irbVar.a(Looper.getMainLooper(), null);
    }

    public bw5() {
        this.a = (byte) 1;
    }
}
