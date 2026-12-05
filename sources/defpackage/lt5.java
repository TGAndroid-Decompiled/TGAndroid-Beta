package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class lt5 implements ava, wga {
    public static final lt5 c = new lt5((byte) 0, true);
    public static final lt5 d = new lt5((byte) 0, false);
    public final byte a;
    public boolean b;

    public lt5(mx7 mx7Var, lx7 lx7Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = lx7Var.a;
        ByteBuffer byteBuffer = lx7Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        q4f.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        af1 af1Var = new af1(min, bArr);
        if (!mx7Var.a) {
            if (af1Var.e()) {
                this.b = false;
                return;
            }
            int f = af1Var.f(2);
            boolean e = af1Var.e();
            if (!mx7Var.b) {
                if (!e) {
                    this.b = true;
                    return;
                }
                if (f != 3 && f != 0) {
                    z2 = af1Var.e();
                } else {
                    z2 = true;
                }
                af1Var.m();
                if (mx7Var.d) {
                    if (af1Var.e()) {
                        if (mx7Var.e) {
                            af1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!mx7Var.c) {
                        if (f != 3) {
                            af1Var.m();
                        }
                        af1Var.n(mx7Var.f);
                        if (f != 2 && f != 0 && !z2) {
                            af1Var.n(3);
                        }
                        if (f != 3 && f != 0) {
                            i = af1Var.f(8);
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
    public final void a(pfa pfaVar, int i) {
        ne1 ne1Var = (ne1) pfaVar;
        to.d(false);
        to.E();
    }

    @Override
    public final void b(pfa pfaVar) {
        ne1 ne1Var = (ne1) pfaVar;
    }

    @Override
    public final void c(pfa pfaVar, int i) {
        ne1 ne1Var = (ne1) pfaVar;
    }

    public final void d(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
    }

    @Override
    public final void e(pfa pfaVar) {
        ne1 ne1Var = (ne1) pfaVar;
        to.d(false);
        to.E();
    }

    @Override
    public final void h(pfa pfaVar, boolean z) {
        ne1 ne1Var = (ne1) pfaVar;
    }

    @Override
    public final void j(pfa pfaVar, int i) {
        ne1 ne1Var = (ne1) pfaVar;
    }

    @Override
    public final void m(pfa pfaVar, int i) {
        ne1 ne1Var = (ne1) pfaVar;
    }

    @Override
    public final void o(pfa pfaVar, String str) {
        ne1 ne1Var = (ne1) pfaVar;
    }

    @Override
    public final void p(pfa pfaVar, String str) {
        MediaController z;
        e97 e97Var;
        ne1 ne1Var = (ne1) pfaVar;
        if (ne1Var != null) {
            n4f.e("Must be called from the main thread.");
            kg9 kg9Var = ne1Var.j;
            if (kg9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = to.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            kg9Var.p(new Object());
            n4f.e("Must be called from the main thread.");
            if (!kg9Var.w()) {
                kg9.t();
            } else {
                kg9.x(new wid(kg9Var, (byte) 3));
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                bnc bncVar = PhotoViewer.r0().G2;
                if (bncVar != null) {
                    j = bncVar.S();
                }
            } else if (z2 && (e97Var = (z = MediaController.z()).v0) != null) {
                j = z.B(e97Var);
            }
            if (j >= 0) {
                to.x(j);
            }
            to.d(true);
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

    public lt5(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    public lt5(int i) {
        this.a = (byte) 2;
        this.b = i;
    }

    public lt5(Context context, Looper looper, eob eobVar) {
        this.a = (byte) 5;
        new fff(context.getApplicationContext());
        eobVar.a(looper, null);
        eobVar.a(Looper.getMainLooper(), null);
    }

    public lt5() {
        this.a = (byte) 1;
    }
}
