package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class is5 implements usa, afa {
    public static final is5 c = new is5((byte) 0, true);
    public static final is5 d = new is5((byte) 0, false);
    public final byte a;
    public boolean b;

    public is5(nv7 nv7Var, mv7 mv7Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = mv7Var.a;
        ByteBuffer byteBuffer = mv7Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        y1f.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ne1 ne1Var = new ne1(min, bArr);
        if (!nv7Var.a) {
            if (ne1Var.e()) {
                this.b = false;
                return;
            }
            int f = ne1Var.f(2);
            boolean e = ne1Var.e();
            if (!nv7Var.b) {
                if (!e) {
                    this.b = true;
                    return;
                }
                if (f != 3 && f != 0) {
                    z2 = ne1Var.e();
                } else {
                    z2 = true;
                }
                ne1Var.m();
                if (nv7Var.d) {
                    if (ne1Var.e()) {
                        if (nv7Var.e) {
                            ne1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!nv7Var.c) {
                        if (f != 3) {
                            ne1Var.m();
                        }
                        ne1Var.n(nv7Var.f);
                        if (f != 2 && f != 0 && !z2) {
                            ne1Var.n(3);
                        }
                        if (f != 3 && f != 0) {
                            i = ne1Var.f(8);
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
    public final void C(tda tdaVar) {
        ae1 ae1Var = (ae1) tdaVar;
        fo.d(false);
        fo.E();
    }

    @Override
    public final void E(tda tdaVar, boolean z) {
        ae1 ae1Var = (ae1) tdaVar;
    }

    @Override
    public final void F(tda tdaVar, int i) {
        ae1 ae1Var = (ae1) tdaVar;
    }

    @Override
    public final void L(tda tdaVar, int i) {
        ae1 ae1Var = (ae1) tdaVar;
    }

    @Override
    public final void Q(tda tdaVar, String str) {
        ae1 ae1Var = (ae1) tdaVar;
    }

    @Override
    public final void S(tda tdaVar, String str) {
        MediaController z;
        z77 z77Var;
        ae1 ae1Var = (ae1) tdaVar;
        if (ae1Var != null) {
            x1f.e("Must be called from the main thread.");
            pe9 pe9Var = ae1Var.j;
            if (pe9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = fo.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            pe9Var.p(new Object());
            x1f.e("Must be called from the main thread.");
            if (!pe9Var.w()) {
                pe9.t();
            } else {
                pe9.x(new jgd(pe9Var, (byte) 3));
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                rkc rkcVar = PhotoViewer.r0().G2;
                if (rkcVar != null) {
                    j = rkcVar.S();
                }
            } else if (z2 && (z77Var = (z = MediaController.z()).v0) != null) {
                j = z.B(z77Var);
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
    public final void o(tda tdaVar, int i) {
        ae1 ae1Var = (ae1) tdaVar;
        fo.d(false);
        fo.E();
    }

    @Override
    public final void q(tda tdaVar) {
        ae1 ae1Var = (ae1) tdaVar;
    }

    @Override
    public final void r(tda tdaVar, int i) {
        ae1 ae1Var = (ae1) tdaVar;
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

    public is5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public is5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public is5(Context context, Looper looper, ylb ylbVar) {
        this.a = (byte) 5;
        new rcf(context.getApplicationContext());
        ylbVar.a(looper, null);
        ylbVar.a(Looper.getMainLooper(), null);
    }

    public is5() {
        this.a = (byte) 1;
    }
}
