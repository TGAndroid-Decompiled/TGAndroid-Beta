package defpackage;

import android.view.KeyEvent;
import java.util.ArrayList;
public final class j09 implements x2d {
    public final byte a;
    public final Object b;
    public final KeyEvent.Callback c;

    public j09(KeyEvent.Callback callback, Object obj, byte b) {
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
                m09 m09Var = (m09) callback;
                ArrayList arrayList = m09Var.m1;
                if (((j19) arrayList.get(i)).a == 0) {
                    m09Var.G1.setTitle(on6.M0(2131751308, null));
                    m09Var.G1.requestLayout();
                } else if (((j19) arrayList.get(i)).a == 14) {
                    m09Var.G1.setTitle(on6.M0(2131743327, null));
                    m09Var.G1.requestLayout();
                } else if (((j19) arrayList.get(i)).a == 40) {
                    m09Var.G1.setTitle(on6.M0(2131750796, null));
                    m09Var.G1.requestLayout();
                } else if (((j19) arrayList.get(i)).a == 28) {
                    m09Var.G1.setTitle(on6.M0(2131743772, null));
                    m09Var.G1.requestLayout();
                }
                d();
                return;
            default:
                kub kubVar = (kub) this.b;
                aub aubVar = (aub) callback;
                xl8 currentPeerView = aubVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    tl8 tl8Var = aubVar.F0;
                    bub bubVar = (bub) tl8Var;
                    bubVar.a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    aubVar.F();
                    gub gubVar = kubVar.x0;
                    if (gubVar != null) {
                        if (i < 3) {
                            gubVar.h(false);
                            return;
                        } else if (i > aubVar.D0.b() - 4) {
                            kubVar.x0.h(true);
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
                vy0 vy0Var = (vy0) this.b;
                vy0Var.b = f;
                vy0Var.c = i;
                vy0Var.invalidate();
                m09 m09Var = (m09) callback;
                m09Var.z1 = i;
                if (i2 > 0) {
                    i3 = i + 1;
                } else {
                    i3 = i - 1;
                }
                m09Var.A1 = i3;
                m09Var.B1 = f;
                d();
                return;
            default:
                aub aubVar = (aub) callback;
                aubVar.M0 = i;
                if (i2 > 0) {
                    i4 = i + 1;
                } else {
                    i4 = i - 1;
                }
                aubVar.N0 = i4;
                aubVar.O0 = f;
                long j = ztc.h(aubVar.C0).n;
                int i5 = aubVar.M0;
                if (i5 >= 0 && (aubVar.B0 != null ? aubVar.A0 == j : !(i5 >= aubVar.E0.size() || ((Long) aubVar.E0.get(aubVar.M0)).longValue() != j))) {
                    ((bub) aubVar.F0).d(1.0f - aubVar.O0);
                    return;
                }
                int i6 = aubVar.N0;
                if (i6 >= 0 && (aubVar.B0 != null ? aubVar.A0 == j : !(i6 >= aubVar.E0.size() || ((Long) aubVar.E0.get(aubVar.N0)).longValue() != j))) {
                    ((bub) aubVar.F0).d(aubVar.O0);
                    return;
                }
                ((bub) aubVar.F0).d(0.0f);
                return;
        }
    }

    @Override
    public final void c(int i) {
        switch (this.a) {
            case 0:
                return;
            default:
                aub aubVar = (aub) this.c;
                ((bub) aubVar.F0).d.U();
                Runnable runnable = aubVar.K0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    aubVar.K0 = null;
                }
                aubVar.J0 = i;
                kub kubVar = aubVar.V0;
                if (kubVar.r0.J0 == 1) {
                    cm.r(kubVar.e1);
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
        m09 m09Var = (m09) this.c;
        i09 i09Var = m09Var.q1;
        ArrayList arrayList = m09Var.m1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= i09Var.getChildCount()) {
                break;
            }
            l09 l09Var = (l09) i09Var.getChildAt(i);
            if (!m09Var.u1 || !(l09Var.f instanceof zz8)) {
                int i2 = l09Var.a;
                y98 y98Var = l09Var.e;
                if (i2 == m09Var.z1) {
                    f = (-l09Var.getMeasuredWidth()) * m09Var.B1;
                    y98Var.setOffset(f);
                } else if (i2 == m09Var.A1) {
                    f = ((-l09Var.getMeasuredWidth()) * m09Var.B1) + l09Var.getMeasuredWidth();
                    y98Var.setOffset(f);
                } else {
                    y98Var.setOffset(l09Var.getMeasuredWidth());
                }
            }
            if (l09Var.f instanceof zz8) {
                l09Var.setTranslationX(-f);
                l09Var.b.setTranslationX(f);
                l09Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = m09Var.z1;
        if (i3 >= 0 && i3 < arrayList.size() && ((b2 = ((j19) arrayList.get(m09Var.z1)).a) == 0 || b2 == 14 || b2 == 28)) {
            z = true;
        } else {
            z = false;
        }
        int i4 = m09Var.A1;
        if (i4 >= 0 && i4 < arrayList.size() && ((b = ((j19) arrayList.get(m09Var.A1)).a) == 0 || b == 14 || b == 28)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                m09Var.o1 = 1.0f;
                float f2 = m09Var.B1;
                if (f2 == 0.0f) {
                    f = 1.0f;
                } else {
                    f = f2;
                }
                m09Var.n1 = f;
                m09Var.p1 = true;
            } else {
                f = 1.0f - m09Var.B1;
                m09Var.n1 = f;
                m09Var.o1 = f;
                m09Var.p1 = true;
            }
        } else if (z2) {
            f = m09Var.B1;
            m09Var.n1 = f;
            m09Var.o1 = f;
            m09Var.p1 = false;
        } else {
            m09Var.n1 = 0.0f;
            m09Var.o1 = 0.0f;
            m09Var.p1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != m09Var.D1) {
            m09Var.D1 = i5;
            m09Var.r1.invalidate();
            cm.f3(new pr8(this, (byte) 15));
        }
    }

    private final void e(int i) {
    }
}
