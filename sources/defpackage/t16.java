package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class t16 implements g6b, yra {
    public static final t16 c = new t16((byte) 0, true);
    public static final t16 d = new t16((byte) 0, false);
    public final byte a;
    public boolean b;

    public t16(q68 q68Var, p68 p68Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = p68Var.a;
        ByteBuffer byteBuffer = p68Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        tjf.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        bh1 bh1Var = new bh1(min, bArr);
        if (!q68Var.a) {
            if (bh1Var.e()) {
                this.b = false;
                return;
            }
            int f = bh1Var.f(2);
            boolean e = bh1Var.e();
            if (!q68Var.b) {
                if (!e) {
                    this.b = true;
                    return;
                }
                if (f != 3 && f != 0) {
                    z2 = bh1Var.e();
                } else {
                    z2 = true;
                }
                bh1Var.m();
                if (q68Var.d) {
                    if (bh1Var.e()) {
                        if (q68Var.e) {
                            bh1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!q68Var.c) {
                        if (f != 3) {
                            bh1Var.m();
                        }
                        bh1Var.n(q68Var.f);
                        if (f != 2 && f != 0 && !z2) {
                            bh1Var.n(3);
                        }
                        if (f != 3 && f != 0) {
                            i = bh1Var.f(8);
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
    public final void a(rqa rqaVar, int i) {
        pg1 pg1Var = (pg1) rqaVar;
        hq.d(false);
        hq.E();
    }

    @Override
    public final void b(rqa rqaVar) {
        pg1 pg1Var = (pg1) rqaVar;
    }

    public final void c(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void d(rqa rqaVar, int i) {
        pg1 pg1Var = (pg1) rqaVar;
    }

    @Override
    public final void e(rqa rqaVar) {
        pg1 pg1Var = (pg1) rqaVar;
        hq.d(false);
        hq.E();
    }

    @Override
    public final void f(rqa rqaVar, boolean z) {
        pg1 pg1Var = (pg1) rqaVar;
    }

    @Override
    public final void j(rqa rqaVar, int i) {
        pg1 pg1Var = (pg1) rqaVar;
    }

    @Override
    public final void k(rqa rqaVar, int i) {
        pg1 pg1Var = (pg1) rqaVar;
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
    public final void w(rqa rqaVar, String str) {
        pg1 pg1Var = (pg1) rqaVar;
    }

    @Override
    public final void z(rqa rqaVar, String str) {
        MediaController x;
        qh7 qh7Var;
        pg1 pg1Var = (pg1) rqaVar;
        if (pg1Var != null) {
            rjf.e("Must be called from the main thread.");
            lq9 lq9Var = pg1Var.j;
            if (lq9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = hq.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            lq9Var.p(new Object());
            rjf.e("Must be called from the main thread.");
            if (!lq9Var.w()) {
                lq9.t();
            } else {
                lq9.x(new mxd(lq9Var, (byte) 3));
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                a1d a1dVar = PhotoViewer.r0().J2;
                if (a1dVar != null) {
                    j = a1dVar.S();
                }
            } else if (z && (qh7Var = (x = MediaController.x()).y0) != null) {
                j = x.z(qh7Var);
            }
            if (j >= 0) {
                hq.x(j);
            }
            hq.d(true);
        }
    }

    public t16(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public t16(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public t16(Context context, Looper looper, yzb yzbVar) {
        this.a = (byte) 5;
        new dod(context.getApplicationContext());
        yzbVar.a(looper, null);
        yzbVar.a(Looper.getMainLooper(), null);
    }

    public t16() {
        this.a = (byte) 1;
    }
}
