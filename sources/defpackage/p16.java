package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class p16 implements y6b, qsa {
    public static final p16 c = new p16((byte) 0, true);
    public static final p16 d = new p16((byte) 0, false);
    public final byte a;
    public boolean b;

    public p16(z68 z68Var, y68 y68Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = y68Var.a;
        ByteBuffer byteBuffer = y68Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        i4h.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        xg1 xg1Var = new xg1(min, bArr);
        if (!z68Var.a) {
            if (xg1Var.e()) {
                this.b = false;
                return;
            }
            int f = xg1Var.f(2);
            boolean e = xg1Var.e();
            if (!z68Var.b) {
                if (!e) {
                    this.b = true;
                    return;
                }
                if (f != 3 && f != 0) {
                    z2 = xg1Var.e();
                } else {
                    z2 = true;
                }
                xg1Var.m();
                if (z68Var.d) {
                    if (xg1Var.e()) {
                        if (z68Var.e) {
                            xg1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!z68Var.c) {
                        if (f != 3) {
                            xg1Var.m();
                        }
                        xg1Var.n(z68Var.f);
                        if (f != 2 && f != 0 && !z2) {
                            xg1Var.n(3);
                        }
                        if (f != 3 && f != 0) {
                            i = xg1Var.f(8);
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
    public final void C(jra jraVar, String str) {
        lg1 lg1Var = (lg1) jraVar;
    }

    @Override
    public final void D(jra jraVar, String str) {
        MediaController x;
        vh7 vh7Var;
        lg1 lg1Var = (lg1) jraVar;
        if (lg1Var != null) {
            g4h.e("Must be called from the main thread.");
            fr9 fr9Var = lg1Var.j;
            if (fr9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = fq.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            fr9Var.p(new Object());
            g4h.e("Must be called from the main thread.");
            if (!fr9Var.w()) {
                fr9.t();
            } else {
                fr9.x(new cif(fr9Var, (byte) 3));
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                rle rleVar = PhotoViewer.s0().J2;
                if (rleVar != null) {
                    j = rleVar.S();
                }
            } else if (z && (vh7Var = (x = MediaController.x()).y0) != null) {
                j = x.z(vh7Var);
            }
            if (j >= 0) {
                fq.x(j);
            }
            fq.d(true);
        }
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void d(jra jraVar, int i) {
        lg1 lg1Var = (lg1) jraVar;
        fq.d(false);
        fq.E();
    }

    @Override
    public final void m(jra jraVar) {
        lg1 lg1Var = (lg1) jraVar;
    }

    @Override
    public final void n(jra jraVar, int i) {
        lg1 lg1Var = (lg1) jraVar;
    }

    @Override
    public final void o(jra jraVar) {
        lg1 lg1Var = (lg1) jraVar;
        fq.d(false);
        fq.E();
    }

    @Override
    public final void r(jra jraVar, boolean z) {
        lg1 lg1Var = (lg1) jraVar;
    }

    @Override
    public final void t(jra jraVar, int i) {
        lg1 lg1Var = (lg1) jraVar;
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
    public final void y(jra jraVar, int i) {
        lg1 lg1Var = (lg1) jraVar;
    }

    public p16(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public p16(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public p16(Context context, Looper looper, y0c y0cVar) {
        this.a = (byte) 5;
        new s8f(context.getApplicationContext());
        y0cVar.a(looper, null);
        y0cVar.a(Looper.getMainLooper(), null);
    }

    public p16() {
        this.a = (byte) 1;
    }
}
