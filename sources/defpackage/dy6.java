package defpackage;

import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.util.Size;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.s;
public final class dy6 implements Runnable {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;

    public dy6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dy6.a():void");
    }

    private final void b() {
        int intValue;
        int intValue2;
        ol9 ol9Var = (ol9) this.b;
        b25 b25Var = (b25) this.d;
        ol9Var.getClass();
        ArrayList arrayList = new ArrayList();
        dl9 dl9Var = ol9Var.d;
        int i = 0;
        if (this.c) {
            ArrayList arrayList2 = dl9Var.i;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                rpc rpcVar = (rpc) obj;
                y15 y15Var = new y15();
                int i2 = rpcVar.backdrop_id;
                y15Var.a = i2;
                y15Var.b = rpcVar.name;
                y15Var.f = rpcVar;
                Integer num = (Integer) dl9Var.p.get(Integer.valueOf(i2));
                if (num == null) {
                    intValue2 = -1;
                } else {
                    intValue2 = num.intValue();
                }
                y15Var.c = intValue2;
                arrayList.add(y15Var);
            }
        } else {
            ArrayList arrayList3 = dl9Var.j;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                xpc xpcVar = (xpc) obj2;
                TLRPC.Document document = xpcVar.document;
                if (document != null) {
                    y15 y15Var2 = new y15();
                    long j = document.id;
                    y15Var2.a = j;
                    y15Var2.b = xpcVar.name;
                    y15Var2.e = document;
                    Integer num2 = (Integer) dl9Var.q.get(Long.valueOf(j));
                    if (num2 == null) {
                        intValue = -1;
                    } else {
                        intValue = num2.intValue();
                    }
                    y15Var2.c = intValue;
                    arrayList.add(y15Var2);
                }
            }
        }
        b25Var.D0(arrayList);
    }

    private final void c() {
        mq9 mq9Var = (mq9) this.b;
        ut9 ut9Var = (ut9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        wt9 wt9Var = ut9Var.w;
        Iterator it = ut9Var.L.iterator();
        while (it.hasNext()) {
            qhc qhcVar = (qhc) it.next();
            xt9 m = wt9Var.m(qhcVar);
            boolean z3 = true;
            if (m != null) {
                if (m.b != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m.a.getText());
                    if (spannableStringBuilder.length() <= 0 || (ju9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                        z3 = false;
                    }
                    hee.l(m.b, z2);
                    if (!z) {
                        if (spannableStringBuilder.length() > 0) {
                            ju9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                    } else if (z3) {
                        ju9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                    hee.d(m.b, spannableStringBuilder);
                    m.b(m.b);
                }
            } else {
                boolean z4 = true;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(hee.h(qhcVar));
                if (spannableStringBuilder2.length() <= 0 || (ju9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) == 0) {
                    z4 = false;
                }
                hee.l(qhcVar, z2);
                if (!z) {
                    if (spannableStringBuilder2.length() > 0) {
                        ju9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                    }
                } else if (z4) {
                    ju9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                }
                hee.d(qhcVar, spannableStringBuilder2);
            }
        }
        wt9Var.invalidate();
        up9 up9Var = ut9Var.I;
        if (up9Var != null && ut9Var.a != null) {
            up9Var.a();
        }
        mq9Var.R2();
    }

    private final void d() {
        Size size;
        int i;
        boolean z;
        ew9 ew9Var = (ew9) this.b;
        boolean z2 = this.c;
        ev9 ev9Var = (ev9) this.d;
        if (!ew9Var.p) {
            return;
        }
        if (!ew9Var.l0 && z2 != ew9Var.P && ew9Var.Y0 && ew9Var.O0 && ew9Var.M0 > 0 && ew9Var.P0 > 0) {
            ew9Var.O0 = false;
            ew9Var.d0 = SystemClock.elapsedRealtimeNanos();
            ew9Var.i0 = ew9Var.P;
        }
        ew9Var.P = z2;
        if (z2) {
            size = ew9Var.m;
        } else {
            size = ew9Var.l;
        }
        ew9Var.k = size;
        if (z2) {
            i = ew9Var.v;
        } else {
            i = ew9Var.u;
        }
        ew9Var.t = i;
        if (z2) {
            z = ew9Var.y;
        } else {
            z = ew9Var.x;
        }
        ew9Var.w = z;
        nw9 nw9Var = ew9Var.X;
        if (nw9Var != null) {
            nw9Var.D(size, i);
        }
        ew9Var.t0 = -1L;
        ew9Var.a1 = ev9Var;
        rv9 rv9Var = ew9Var.s;
        rv9Var.b("GL dual input selected: input=" + (z2 ? 1 : 0));
    }

    private final void e() {
        long cameraFlipElapsedMs;
        lv9 lv9Var = (lv9) this.d;
        ox9 ox9Var = (ox9) ((p77) this.b).b;
        if (!ox9Var.r()) {
            ix9 ix9Var = lv9Var.a;
            kx9 kx9Var = lv9Var.c;
            jx9 jx9Var = lv9Var.b;
            ox9Var.v = ix9Var;
            ox9Var.w = jx9Var;
            ox9Var.x = kx9Var;
            ox9Var.y = lv9Var.e;
            ox9Var.h0 = lv9Var.f;
            ox9Var.I();
            ox9Var.u();
            rv9 rv9Var = ox9Var.o;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(ix9Var);
            sb.append(", mode=");
            sb.append(jx9Var);
            sb.append(", recording=");
            sb.append(lv9Var.d);
            sb.append(", fps=");
            sb.append((int) kx9Var.a);
            sb.append(", maxZoom=");
            sb.append(ox9Var.y);
            sb.append(", flash=");
            sb.append(g59.z(ox9Var.m0));
            sb.append(", switch=");
            boolean z = this.c;
            sb.append(z);
            rv9Var.b(sb.toString());
            if (!z && !ox9Var.D) {
                return;
            }
            ox9Var.D = false;
            if (ox9Var.A && ox9Var.l0 == 3 && ox9Var.m0 != 1) {
                ox9Var.z = true;
                ox9Var.a();
            }
            ox9Var.A = false;
            s sVar = (s) ox9Var.d.a;
            sVar.t0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(ix9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            tg4.b(sb2.toString());
            sVar.B();
            ox9Var.v();
        }
    }

    private final void f() {
        n7c n7cVar;
        eta etaVar = (eta) this.b;
        boolean z = this.c;
        d77 d77Var = (d77) this.d;
        gta gtaVar = etaVar.R;
        if (z) {
            n7cVar = etaVar.j("logout");
        } else {
            n7cVar = null;
        }
        if (!z) {
            gtaVar.b();
            d77Var.run();
            return;
        }
        gtaVar.g = true;
        gtaVar.d(n7cVar);
        xna xnaVar = new xna(gtaVar, new boolean[1], d77Var, (byte) 8);
        if (ConnectionsManager.getInstance(gtaVar.a).getCurrentTime() >= gtaVar.f && gtaVar.k(xnaVar)) {
            Utilities.d.c(xnaVar, 5000L);
        } else {
            xnaVar.run();
        }
    }

    private final void g() {
        eta etaVar = (eta) this.b;
        etaVar.J = null;
        etaVar.d((String) this.d, this.c);
    }

    private final void h() {
        ((w7f) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void i() {
        ((a15) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dy6.run():void");
    }

    public dy6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
