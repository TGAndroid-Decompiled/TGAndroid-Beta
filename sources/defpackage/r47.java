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
public final class r47 implements Runnable {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;

    public r47(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r47.a():void");
    }

    private final void b() {
        int intValue;
        int intValue2;
        zt9 zt9Var = (zt9) this.b;
        g65 g65Var = (g65) this.d;
        zt9Var.getClass();
        ArrayList arrayList = new ArrayList();
        ot9 ot9Var = zt9Var.d;
        int i = 0;
        if (this.c) {
            ArrayList arrayList2 = ot9Var.i;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj;
                c65 c65Var = new c65();
                int i2 = stargiftattributebackdrop.backdrop_id;
                c65Var.a = i2;
                c65Var.b = stargiftattributebackdrop.name;
                c65Var.f = stargiftattributebackdrop;
                Integer num = (Integer) ot9Var.p.get(Integer.valueOf(i2));
                if (num == null) {
                    intValue2 = -1;
                } else {
                    intValue2 = num.intValue();
                }
                c65Var.c = intValue2;
                arrayList.add(c65Var);
            }
        } else {
            ArrayList arrayList3 = ot9Var.j;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj2;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null) {
                    c65 c65Var2 = new c65();
                    long j = document.id;
                    c65Var2.a = j;
                    c65Var2.b = stargiftattributepattern.name;
                    c65Var2.e = document;
                    Integer num2 = (Integer) ot9Var.q.get(Long.valueOf(j));
                    if (num2 == null) {
                        intValue = -1;
                    } else {
                        intValue = num2.intValue();
                    }
                    c65Var2.c = intValue;
                    arrayList.add(c65Var2);
                }
            }
        }
        g65Var.F0(arrayList);
    }

    private final void c() {
        az9 az9Var = (az9) this.b;
        i2a i2aVar = (i2a) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        k2a k2aVar = i2aVar.w;
        Iterator it = i2aVar.L.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            l2a m = k2aVar.m(pagetablecell);
            boolean z3 = true;
            if (m != null) {
                if (m.b != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m.a.getText());
                    if (spannableStringBuilder.length() <= 0 || (x2a.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                        z3 = false;
                    }
                    f2c.l(m.b, z2);
                    if (!z) {
                        if (spannableStringBuilder.length() > 0) {
                            x2a.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                    } else if (z3) {
                        x2a.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                    f2c.d(m.b, spannableStringBuilder);
                    m.b(m.b);
                }
            } else {
                boolean z4 = true;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(f2c.h(pagetablecell));
                if (spannableStringBuilder2.length() <= 0 || (x2a.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) == 0) {
                    z4 = false;
                }
                f2c.l(pagetablecell, z2);
                if (!z) {
                    if (spannableStringBuilder2.length() > 0) {
                        x2a.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                    }
                } else if (z4) {
                    x2a.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                }
                f2c.d(pagetablecell, spannableStringBuilder2);
            }
        }
        k2aVar.invalidate();
        hy9 hy9Var = i2aVar.I;
        if (hy9Var != null && i2aVar.a != null) {
            hy9Var.a();
        }
        az9Var.R2();
    }

    private final void d() {
        Size size;
        int i;
        boolean z;
        u4a u4aVar = (u4a) this.b;
        boolean z2 = this.c;
        s3a s3aVar = (s3a) this.d;
        if (!u4aVar.p) {
            return;
        }
        if (!u4aVar.l0 && z2 != u4aVar.P && u4aVar.Y0 && u4aVar.O0 && u4aVar.M0 > 0 && u4aVar.P0 > 0) {
            u4aVar.O0 = false;
            u4aVar.d0 = SystemClock.elapsedRealtimeNanos();
            u4aVar.i0 = u4aVar.P;
        }
        u4aVar.P = z2;
        if (z2) {
            size = u4aVar.m;
        } else {
            size = u4aVar.l;
        }
        u4aVar.k = size;
        if (z2) {
            i = u4aVar.v;
        } else {
            i = u4aVar.u;
        }
        u4aVar.t = i;
        if (z2) {
            z = u4aVar.y;
        } else {
            z = u4aVar.x;
        }
        u4aVar.w = z;
        d5a d5aVar = u4aVar.X;
        if (d5aVar != null) {
            d5aVar.D(size, i);
        }
        u4aVar.t0 = -1L;
        u4aVar.a1 = s3aVar;
        f4a f4aVar = u4aVar.s;
        f4aVar.b("GL dual input selected: input=" + (z2 ? 1 : 0));
    }

    private final void e() {
        long cameraFlipElapsedMs;
        z3a z3aVar = (z3a) this.d;
        f6a f6aVar = (f6a) ((ap8) this.b).b;
        if (!f6aVar.r()) {
            y5a y5aVar = z3aVar.a;
            a6a a6aVar = z3aVar.c;
            z5a z5aVar = z3aVar.b;
            f6aVar.v = y5aVar;
            f6aVar.w = z5aVar;
            f6aVar.x = a6aVar;
            f6aVar.y = z3aVar.e;
            f6aVar.h0 = z3aVar.f;
            f6aVar.I();
            f6aVar.u();
            f4a f4aVar = f6aVar.o;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(y5aVar);
            sb.append(", mode=");
            sb.append(z5aVar);
            sb.append(", recording=");
            sb.append(z3aVar.d);
            sb.append(", fps=");
            sb.append((int) a6aVar.a);
            sb.append(", maxZoom=");
            sb.append(f6aVar.y);
            sb.append(", flash=");
            sb.append(hd9.z(f6aVar.m0));
            sb.append(", switch=");
            boolean z = this.c;
            sb.append(z);
            f4aVar.b(sb.toString());
            if (!z && !f6aVar.D) {
                return;
            }
            f6aVar.D = false;
            if (f6aVar.A && f6aVar.l0 == 3 && f6aVar.m0 != 1) {
                f6aVar.z = true;
                f6aVar.a();
            }
            f6aVar.A = false;
            s sVar = (s) f6aVar.d.b;
            sVar.t0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(y5aVar);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            rk4.b(sb2.toString());
            sVar.B();
            f6aVar.v();
        }
    }

    private final void f() {
        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent;
        k3b k3bVar = (k3b) this.b;
        boolean z = this.c;
        td7 td7Var = (td7) this.d;
        m3b m3bVar = k3bVar.R;
        if (z) {
            inputsimbinddiagnosticevent = k3bVar.j("logout");
        } else {
            inputsimbinddiagnosticevent = null;
        }
        if (!z) {
            m3bVar.b();
            td7Var.run();
            return;
        }
        m3bVar.g = true;
        m3bVar.d(inputsimbinddiagnosticevent);
        pxa pxaVar = new pxa(m3bVar, new boolean[1], td7Var, (byte) 8);
        if (ConnectionsManager.getInstance(m3bVar.a).getCurrentTime() >= m3bVar.f && m3bVar.k(pxaVar)) {
            Utilities.d.c(pxaVar, 5000L);
        } else {
            pxaVar.run();
        }
    }

    private final void g() {
        k3b k3bVar = (k3b) this.b;
        k3bVar.J = null;
        k3bVar.d((String) this.d, this.c);
    }

    private final void h() {
        ((vwc) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void i() {
        ((e55) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r47.run():void");
    }

    public r47(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
