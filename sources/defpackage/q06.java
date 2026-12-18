package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class q06 implements j5b, hra {
    public static final q06 c = new q06((byte) 0, true);
    public static final q06 d = new q06((byte) 0, false);
    public final byte a;
    public boolean b;

    public q06(p58 p58Var, o58 o58Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = o58Var.a;
        ByteBuffer byteBuffer = o58Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        nif.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        eg1 eg1Var = new eg1(min, bArr);
        if (!p58Var.a) {
            if (eg1Var.e()) {
                this.b = false;
                return;
            }
            int f = eg1Var.f(2);
            boolean e = eg1Var.e();
            if (!p58Var.b) {
                if (!e) {
                    this.b = true;
                    return;
                }
                if (f != 3 && f != 0) {
                    z2 = eg1Var.e();
                } else {
                    z2 = true;
                }
                eg1Var.m();
                if (p58Var.d) {
                    if (eg1Var.e()) {
                        if (p58Var.e) {
                            eg1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!p58Var.c) {
                        if (f != 3) {
                            eg1Var.m();
                        }
                        eg1Var.n(p58Var.f);
                        if (f != 2 && f != 0 && !z2) {
                            eg1Var.n(3);
                        }
                        if (f != 3 && f != 0) {
                            i = eg1Var.f(8);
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
    public final void C(aqa aqaVar, int i) {
        rf1 rf1Var = (rf1) aqaVar;
    }

    @Override
    public final void F(aqa aqaVar, int i) {
        rf1 rf1Var = (rf1) aqaVar;
    }

    @Override
    public final void L(aqa aqaVar, String str) {
        rf1 rf1Var = (rf1) aqaVar;
    }

    @Override
    public final void P(aqa aqaVar, String str) {
        MediaController x;
        ug7 ug7Var;
        rf1 rf1Var = (rf1) aqaVar;
        if (rf1Var != null) {
            mif.e("Must be called from the main thread.");
            tp9 tp9Var = rf1Var.j;
            if (tp9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = hp.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            tp9Var.p(new Object());
            mif.e("Must be called from the main thread.");
            if (!tp9Var.w()) {
                tp9.t();
            } else {
                tp9.x(new hwd(tp9Var, (byte) 3));
            }
            boolean z = this.b;
            long j = -1;
            if (!z) {
                b0d b0dVar = PhotoViewer.q0().J2;
                if (b0dVar != null) {
                    j = b0dVar.S();
                }
            } else if (z && (ug7Var = (x = MediaController.x()).y0) != null) {
                j = x.z(ug7Var);
            }
            if (j >= 0) {
                hp.x(j);
            }
            hp.d(true);
        }
    }

    public final void a(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void c(aqa aqaVar, int i) {
        rf1 rf1Var = (rf1) aqaVar;
        hp.d(false);
        hp.E();
    }

    @Override
    public final void i(aqa aqaVar) {
        rf1 rf1Var = (rf1) aqaVar;
    }

    @Override
    public final void k(aqa aqaVar, int i) {
        rf1 rf1Var = (rf1) aqaVar;
    }

    @Override
    public final void t(aqa aqaVar) {
        rf1 rf1Var = (rf1) aqaVar;
        hp.d(false);
        hp.E();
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
    public final void z(aqa aqaVar, boolean z) {
        rf1 rf1Var = (rf1) aqaVar;
    }

    public q06(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public q06(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public q06(Context context, Looper looper, dzb dzbVar) {
        this.a = (byte) 5;
        new ymd(context.getApplicationContext());
        dzbVar.a(looper, null);
        dzbVar.a(Looper.getMainLooper(), null);
    }

    public q06() {
        this.a = (byte) 1;
    }
}
