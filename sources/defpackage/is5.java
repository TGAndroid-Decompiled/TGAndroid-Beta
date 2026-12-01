package defpackage;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class is5 implements qsa, wea {
    public static final is5 c = new is5((byte) 0, true);
    public static final is5 d = new is5((byte) 0, false);
    public final byte a;
    public boolean b;

    public is5(jv7 jv7Var, iv7 iv7Var) {
        boolean z;
        boolean z2;
        int i;
        this.a = (byte) 3;
        byte b = iv7Var.a;
        ByteBuffer byteBuffer = iv7Var.b;
        if (b != 6 && b != 3) {
            z = false;
        } else {
            z = true;
        }
        u1f.f(z);
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        ne1 ne1Var = new ne1(min, bArr);
        if (!jv7Var.a) {
            if (ne1Var.e()) {
                this.b = false;
                return;
            }
            int f = ne1Var.f(2);
            boolean e = ne1Var.e();
            if (!jv7Var.b) {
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
                if (jv7Var.d) {
                    if (ne1Var.e()) {
                        if (jv7Var.e) {
                            ne1Var.m();
                        } else {
                            throw new Exception();
                        }
                    }
                    if (!jv7Var.c) {
                        if (f != 3) {
                            ne1Var.m();
                        }
                        ne1Var.n(jv7Var.f);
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
    public final void C(pda pdaVar) {
        ae1 ae1Var = (ae1) pdaVar;
        fo.d(false);
        fo.E();
    }

    @Override
    public final void E(pda pdaVar, boolean z) {
        ae1 ae1Var = (ae1) pdaVar;
    }

    @Override
    public final void F(pda pdaVar, int i) {
        ae1 ae1Var = (ae1) pdaVar;
    }

    @Override
    public final void L(pda pdaVar, int i) {
        ae1 ae1Var = (ae1) pdaVar;
    }

    @Override
    public final void Q(pda pdaVar, String str) {
        ae1 ae1Var = (ae1) pdaVar;
    }

    @Override
    public final void S(pda pdaVar, String str) {
        MediaController z;
        z77 z77Var;
        ae1 ae1Var = (ae1) pdaVar;
        if (ae1Var != null) {
            t1f.e("Must be called from the main thread.");
            le9 le9Var = ae1Var.j;
            if (le9Var == 0) {
                return;
            }
            AtomicInteger atomicInteger = fo.b;
            if (atomicInteger != null) {
                atomicInteger.set(0);
            }
            le9Var.p(new Object());
            t1f.e("Must be called from the main thread.");
            if (!le9Var.w()) {
                le9.t();
            } else {
                le9.x(new fgd(le9Var, (byte) 3));
            }
            boolean z2 = this.b;
            long j = -1;
            if (!z2) {
                lkc lkcVar = PhotoViewer.r0().G2;
                if (lkcVar != null) {
                    j = lkcVar.S();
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
    public final void o(pda pdaVar, int i) {
        ae1 ae1Var = (ae1) pdaVar;
        fo.d(false);
        fo.E();
    }

    @Override
    public final void q(pda pdaVar) {
        ae1 ae1Var = (ae1) pdaVar;
    }

    @Override
    public final void r(pda pdaVar, int i) {
        ae1 ae1Var = (ae1) pdaVar;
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

    public is5(Context context, Looper looper, ulb ulbVar) {
        this.a = (byte) 5;
        new ncf(context.getApplicationContext());
        ulbVar.a(looper, null);
        ulbVar.a(Looper.getMainLooper(), null);
    }

    public is5() {
        this.a = (byte) 1;
    }
}
