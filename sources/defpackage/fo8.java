package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
public final class fo8 implements cmc {
    public final byte a;
    public final Object b;
    public final KeyEvent.Callback c;

    public fo8(KeyEvent.Callback callback, Object obj, byte b) {
        this.a = b;
        this.c = callback;
        this.b = obj;
    }

    @Override
    public final void a(int i) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                io8 io8Var = (io8) callback;
                ArrayList arrayList = io8Var.n1;
                if (((fp8) arrayList.get(i)).a == 0) {
                    io8Var.H1.setTitle(xd6.M0(2131751306, null));
                    io8Var.H1.requestLayout();
                } else if (((fp8) arrayList.get(i)).a == 14) {
                    io8Var.H1.setTitle(xd6.M0(2131743452, null));
                    io8Var.H1.requestLayout();
                } else if (((fp8) arrayList.get(i)).a == 40) {
                    io8Var.H1.setTitle(xd6.M0(2131750794, null));
                    io8Var.H1.requestLayout();
                } else if (((fp8) arrayList.get(i)).a == 28) {
                    io8Var.H1.setTitle(xd6.M0(2131743897, null));
                    io8Var.H1.requestLayout();
                }
                d();
                return;
            default:
                jgb jgbVar = (jgb) this.b;
                zfb zfbVar = (zfb) callback;
                t98 currentPeerView = zfbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    p98 p98Var = zfbVar.C0;
                    agb agbVar = (agb) p98Var;
                    agbVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    zfbVar.F();
                    fgb fgbVar = jgbVar.u0;
                    if (fgbVar != null) {
                        if (i < 3) {
                            fgbVar.j(false);
                            return;
                        } else if (i > zfbVar.A0.b() - 4) {
                            jgbVar.u0.j(true);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        int i3;
        int i4;
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                zw0 zw0Var = (zw0) this.b;
                zw0Var.b = f;
                zw0Var.c = i;
                zw0Var.invalidate();
                io8 io8Var = (io8) callback;
                io8Var.A1 = i;
                if (i2 > 0) {
                    i3 = i + 1;
                } else {
                    i3 = i - 1;
                }
                io8Var.B1 = i3;
                io8Var.C1 = f;
                d();
                return;
            default:
                zfb zfbVar = (zfb) callback;
                zfbVar.J0 = i;
                if (i2 > 0) {
                    i4 = i + 1;
                } else {
                    i4 = i - 1;
                }
                zfbVar.K0 = i4;
                zfbVar.L0 = f;
                long j = wec.h(zfbVar.z0).n;
                int i5 = zfbVar.J0;
                if (i5 >= 0 && (zfbVar.y0 != null ? zfbVar.x0 == j : !(i5 >= zfbVar.B0.size() || ((Long) zfbVar.B0.get(zfbVar.J0)).longValue() != j))) {
                    ((agb) zfbVar.C0).d(1.0f - zfbVar.L0);
                    return;
                }
                int i6 = zfbVar.K0;
                if (i6 >= 0 && (zfbVar.y0 != null ? zfbVar.x0 == j : !(i6 >= zfbVar.B0.size() || ((Long) zfbVar.B0.get(zfbVar.K0)).longValue() != j))) {
                    ((agb) zfbVar.C0).d(zfbVar.L0);
                    return;
                }
                ((agb) zfbVar.C0).d(0.0f);
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                zfb zfbVar = (zfb) this.c;
                ((agb) zfbVar.C0).d.U();
                Runnable runnable = zfbVar.H0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    zfbVar.H0 = null;
                }
                zfbVar.G0 = i;
                jgb jgbVar = zfbVar.S0;
                if (jgbVar.o0.G0 == 1) {
                    hl.r(jgbVar.b1);
                    return;
                }
                return;
        }
    }

    public final void d() {
        float f;
        boolean z;
        boolean z2;
        byte b;
        byte b2;
        io8 io8Var = (io8) this.c;
        eo8 eo8Var = io8Var.r1;
        ArrayList arrayList = io8Var.n1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= eo8Var.getChildCount()) {
                break;
            }
            ho8 ho8Var = (ho8) eo8Var.getChildAt(i);
            if (!io8Var.v1 || !(ho8Var.f instanceof wn8)) {
                int i2 = ho8Var.a;
                zx7 zx7Var = ho8Var.e;
                if (i2 == io8Var.A1) {
                    f = (-ho8Var.getMeasuredWidth()) * io8Var.C1;
                    zx7Var.setOffset(f);
                } else if (i2 == io8Var.B1) {
                    f = ((-ho8Var.getMeasuredWidth()) * io8Var.C1) + ho8Var.getMeasuredWidth();
                    zx7Var.setOffset(f);
                } else {
                    zx7Var.setOffset(ho8Var.getMeasuredWidth());
                }
            }
            if (ho8Var.f instanceof wn8) {
                ho8Var.setTranslationX(-f);
                ho8Var.b.setTranslationX(f);
                ho8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = io8Var.A1;
        if (i3 >= 0 && i3 < arrayList.size() && ((b2 = ((fp8) arrayList.get(io8Var.A1)).a) == 0 || b2 == 14 || b2 == 28)) {
            z = true;
        } else {
            z = false;
        }
        int i4 = io8Var.B1;
        if (i4 >= 0 && i4 < arrayList.size() && ((b = ((fp8) arrayList.get(io8Var.B1)).a) == 0 || b == 14 || b == 28)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                io8Var.p1 = 1.0f;
                float f2 = io8Var.C1;
                if (f2 == 0.0f) {
                    f = 1.0f;
                } else {
                    f = f2;
                }
                io8Var.o1 = f;
                io8Var.q1 = true;
            } else {
                f = 1.0f - io8Var.C1;
                io8Var.o1 = f;
                io8Var.p1 = f;
                io8Var.q1 = true;
            }
        } else if (z2) {
            f = io8Var.C1;
            io8Var.o1 = f;
            io8Var.p1 = f;
            io8Var.q1 = false;
        } else {
            io8Var.o1 = 0.0f;
            io8Var.p1 = 0.0f;
            io8Var.q1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != io8Var.E1) {
            io8Var.E1 = i5;
            io8Var.s1.invalidate();
            hl.d3(new hk8(this, (byte) 2));
        }
    }

    private final void e(int i) {
    }
}
