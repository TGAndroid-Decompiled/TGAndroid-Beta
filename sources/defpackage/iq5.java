package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class iq5 implements hqa, pca {
    public static final iq5 c = new iq5((byte) 0, true);
    public static final iq5 d = new iq5((byte) 0, false);
    public final byte a;
    public boolean b;

    public iq5(at7 at7Var, zs7 zs7Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = zs7Var.a;
        ByteBuffer byteBuffer = zs7Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        yye.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        be1 be1Var = new be1(min, bArr);
        if (!at7Var.a) {
            if (be1Var.e()) {
                this.b = false;
                return;
            }
            int f = be1Var.f(2);
            boolean e = be1Var.e();
            if (!at7Var.b) {
                if (!e) {
                    this.b = true;
                    return;
                }
                if (f != 3 && f != 0) {
                    z2 = be1Var.e();
                } else {
                    z2 = true;
                }
                be1Var.m();
                if (at7Var.d) {
                    if (be1Var.e()) {
                        if (at7Var.e) {
                            be1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!at7Var.c) {
                        if (f != 3) {
                            be1Var.m();
                        }
                        be1Var.n(at7Var.f);
                        if (f != 2 && f != 0 && !z2) {
                            be1Var.n(3);
                        }
                        if (f != 3 && f != 0) {
                            i = be1Var.f(8);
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
    public final void B(iba ibaVar) {
        od1 od1Var = (od1) ibaVar;
        fo.d(false);
        fo.E();
    }

    @Override
    public final void C(iba ibaVar, boolean z) {
        od1 od1Var = (od1) ibaVar;
    }

    @Override
    public final void D(iba ibaVar, int i) {
        od1 od1Var = (od1) ibaVar;
    }

    @Override
    public final void J(iba ibaVar, int i) {
        od1 od1Var = (od1) ibaVar;
    }

    @Override
    public final void N(iba ibaVar, String str) {
        od1 od1Var = (od1) ibaVar;
    }

    @Override
    public final void P(iba ibaVar, String str) {
        MediaController z;
        y57 y57Var;
        od1 od1Var = (od1) ibaVar;
        if (od1Var != null) {
            vye.e("Must be called from the main thread.");
            dc9 dc9Var = od1Var.j;
            if (dc9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = fo.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            dc9Var.p(new Object());
            vye.e("Must be called from the main thread.");
            if (!dc9Var.w()) {
                dc9.t();
            } else {
                dc9.x(new ndd(dc9Var, (byte) 3));
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                bic bicVar = PhotoViewer.q0().G2;
                if (bicVar != null) {
                    j = bicVar.S();
                }
            } else if (z2 && (y57Var = (z = MediaController.z()).v0) != null) {
                j = z.B(y57Var);
            }
            if (j >= 0) {
                fo.x(j);
            }
            fo.d(true);
        }
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void m(iba ibaVar, int i) {
        od1 od1Var = (od1) ibaVar;
        fo.d(false);
        fo.E();
    }

    @Override
    public final void n(iba ibaVar) {
        od1 od1Var = (od1) ibaVar;
    }

    @Override
    public final void p(iba ibaVar, int i) {
        od1 od1Var = (od1) ibaVar;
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

    public iq5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public iq5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public iq5(Context context, Looper looper, ljb ljbVar) {
        this.a = (byte) 5;
        new w9f(context.getApplicationContext());
        ljbVar.a(looper, null);
        ljbVar.a(Looper.getMainLooper(), null);
    }

    public iq5() {
        this.a = (byte) 1;
    }
}
