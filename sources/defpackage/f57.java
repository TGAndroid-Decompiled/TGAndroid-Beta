package defpackage;

import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.util.Size;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.s;
public final class f57 implements Runnable {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;

    public f57(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f57.a():void");
    }

    private final void b() {
        int intValue;
        int intValue2;
        zu9 zu9Var = (zu9) this.b;
        j65 j65Var = (j65) this.d;
        zu9Var.getClass();
        ArrayList arrayList = new ArrayList();
        pu9 pu9Var = zu9Var.d;
        int i = 0;
        if (this.c) {
            ArrayList arrayList2 = pu9Var.i;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj;
                f65 f65Var = new f65();
                int i2 = stargiftattributebackdrop.backdrop_id;
                f65Var.a = i2;
                f65Var.b = stargiftattributebackdrop.name;
                f65Var.e = stargiftattributebackdrop;
                Integer num = (Integer) pu9Var.p.get(Integer.valueOf(i2));
                if (num == null) {
                    intValue2 = -1;
                } else {
                    intValue2 = num.intValue();
                }
                f65Var.c = intValue2;
                arrayList.add(f65Var);
            }
        } else {
            ArrayList arrayList3 = pu9Var.j;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj2;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null) {
                    f65 f65Var2 = new f65();
                    long j = document.id;
                    f65Var2.a = j;
                    f65Var2.b = stargiftattributepattern.name;
                    f65Var2.d = document;
                    Integer num2 = (Integer) pu9Var.q.get(Long.valueOf(j));
                    if (num2 == null) {
                        intValue = -1;
                    } else {
                        intValue = num2.intValue();
                    }
                    f65Var2.c = intValue;
                    arrayList.add(f65Var2);
                }
            }
        }
        j65Var.E0(arrayList);
    }

    private final void c() {
        b0a b0aVar = (b0a) this.b;
        j3a j3aVar = (j3a) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        l3a l3aVar = j3aVar.w;
        Iterator it = j3aVar.L.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            m3a m = l3aVar.m(pagetablecell);
            boolean z3 = true;
            if (m != null) {
                if (m.b != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m.a.getText());
                    if (spannableStringBuilder.length() <= 0 || (y3a.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                        z3 = false;
                    }
                    l3c.l(m.b, z2);
                    if (!z) {
                        if (spannableStringBuilder.length() > 0) {
                            y3a.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                    } else if (z3) {
                        y3a.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                    l3c.d(m.b, spannableStringBuilder);
                    m.b(m.b);
                }
            } else {
                boolean z4 = true;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(l3c.h(pagetablecell));
                if (spannableStringBuilder2.length() <= 0 || (y3a.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) == 0) {
                    z4 = false;
                }
                l3c.l(pagetablecell, z2);
                if (!z) {
                    if (spannableStringBuilder2.length() > 0) {
                        y3a.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                    }
                } else if (z4) {
                    y3a.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                }
                l3c.d(pagetablecell, spannableStringBuilder2);
            }
        }
        l3aVar.invalidate();
        jz9 jz9Var = j3aVar.I;
        if (jz9Var != null && j3aVar.a != null) {
            jz9Var.a();
        }
        b0aVar.Q2();
    }

    private final void d() {
        Size size;
        int i;
        boolean z;
        v5a v5aVar = (v5a) this.b;
        boolean z2 = this.c;
        t4a t4aVar = (t4a) this.d;
        if (!v5aVar.p) {
            return;
        }
        if (!v5aVar.l0 && z2 != v5aVar.P && v5aVar.Y0 && v5aVar.O0 && v5aVar.M0 > 0 && v5aVar.P0 > 0) {
            v5aVar.O0 = false;
            v5aVar.d0 = SystemClock.elapsedRealtimeNanos();
            v5aVar.i0 = v5aVar.P;
        }
        v5aVar.P = z2;
        if (z2) {
            size = v5aVar.m;
        } else {
            size = v5aVar.l;
        }
        v5aVar.k = size;
        if (z2) {
            i = v5aVar.v;
        } else {
            i = v5aVar.u;
        }
        v5aVar.t = i;
        if (z2) {
            z = v5aVar.y;
        } else {
            z = v5aVar.x;
        }
        v5aVar.w = z;
        e6a e6aVar = v5aVar.X;
        if (e6aVar != null) {
            e6aVar.D(size, i);
        }
        v5aVar.t0 = -1L;
        v5aVar.a1 = t4aVar;
        g5a g5aVar = v5aVar.s;
        g5aVar.b("GL dual input selected: input=" + (z2 ? 1 : 0));
    }

    private final void e() {
        long cameraFlipElapsedMs;
        a5a a5aVar = (a5a) this.d;
        f7a f7aVar = (f7a) ((zp8) this.b).b;
        if (!f7aVar.q()) {
            y6a y6aVar = a5aVar.a;
            a7a a7aVar = a5aVar.c;
            z6a z6aVar = a5aVar.b;
            f7aVar.v = y6aVar;
            f7aVar.w = z6aVar;
            f7aVar.x = a7aVar;
            f7aVar.y = a5aVar.e;
            f7aVar.h0 = a5aVar.f;
            f7aVar.G();
            f7aVar.t();
            g5a g5aVar = f7aVar.o;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(y6aVar);
            sb.append(", mode=");
            sb.append(z6aVar);
            sb.append(", recording=");
            sb.append(a5aVar.d);
            sb.append(", fps=");
            sb.append((int) a7aVar.a);
            sb.append(", maxZoom=");
            sb.append(f7aVar.y);
            sb.append(", flash=");
            sb.append(dg9.z(f7aVar.l0));
            sb.append(", switch=");
            boolean z = this.c;
            sb.append(z);
            g5aVar.b(sb.toString());
            if (!z && !f7aVar.D) {
                return;
            }
            f7aVar.D = false;
            if (f7aVar.A && f7aVar.k0 == 3 && f7aVar.l0 != 1) {
                f7aVar.z = true;
                f7aVar.a();
            }
            f7aVar.A = false;
            s sVar = (s) f7aVar.d.b;
            sVar.t0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(y6aVar);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            tk4.b(sb2.toString());
            sVar.A();
            f7aVar.u();
        }
    }

    private final void f() {
        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent;
        k4b k4bVar = (k4b) this.b;
        boolean z = this.c;
        fe7 fe7Var = (fe7) this.d;
        m4b m4bVar = k4bVar.R;
        if (z) {
            inputsimbinddiagnosticevent = k4bVar.j("logout");
        } else {
            inputsimbinddiagnosticevent = null;
        }
        if (!z) {
            m4bVar.b();
            fe7Var.run();
            return;
        }
        m4bVar.g = true;
        m4bVar.d(inputsimbinddiagnosticevent);
        sta staVar = new sta(m4bVar, new boolean[1], fe7Var, (byte) 9);
        if (ConnectionsManager.getInstance(m4bVar.a).getCurrentTime() >= m4bVar.f && m4bVar.k(staVar)) {
            Utilities.d.c(staVar, 5000L);
        } else {
            staVar.run();
        }
    }

    private final void g() {
        k4b k4bVar = (k4b) this.b;
        k4bVar.J = null;
        k4bVar.d((String) this.d, this.c);
    }

    private final void h() {
        ((dyc) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void i() {
        ((g55) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f57.run():void");
    }

    public f57(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
