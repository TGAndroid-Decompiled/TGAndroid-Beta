package defpackage;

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
import org.telegram.ui.Components.r;
public final class ox6 implements Runnable {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;

    public ox6(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ox6.a():void");
    }

    private final void b() {
        int intValue;
        int intValue2;
        jl9 jl9Var = (jl9) this.b;
        g05 g05Var = (g05) this.d;
        jl9Var.getClass();
        ArrayList arrayList = new ArrayList();
        al9 al9Var = jl9Var.d;
        int i = 0;
        if (this.c) {
            ArrayList arrayList2 = al9Var.h;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj;
                c05 c05Var = new c05();
                int i2 = stargiftattributebackdrop.backdrop_id;
                c05Var.a = i2;
                c05Var.b = stargiftattributebackdrop.name;
                c05Var.e = stargiftattributebackdrop;
                Integer num = (Integer) al9Var.o.get(Integer.valueOf(i2));
                if (num == null) {
                    intValue2 = -1;
                } else {
                    intValue2 = num.intValue();
                }
                c05Var.c = intValue2;
                arrayList.add(c05Var);
            }
        } else {
            ArrayList arrayList3 = al9Var.i;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj2;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null) {
                    c05 c05Var2 = new c05();
                    long j = document.id;
                    c05Var2.a = j;
                    c05Var2.b = stargiftattributepattern.name;
                    c05Var2.d = document;
                    Integer num2 = (Integer) al9Var.p.get(Long.valueOf(j));
                    if (num2 == null) {
                        intValue = -1;
                    } else {
                        intValue = num2.intValue();
                    }
                    c05Var2.c = intValue;
                    arrayList.add(c05Var2);
                }
            }
        }
        g05Var.D0(arrayList);
    }

    private final void c() {
        jq9 jq9Var = (jq9) this.b;
        rt9 rt9Var = (rt9) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        tt9 tt9Var = rt9Var.w;
        Iterator it = rt9Var.I.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            ut9 m = tt9Var.m(pagetablecell);
            boolean z3 = true;
            if (m != null) {
                if (m.b != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m.a.getText());
                    if (spannableStringBuilder.length() <= 0 || (hu9.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                        z3 = false;
                    }
                    orb.l(m.b, z2);
                    if (!z) {
                        if (spannableStringBuilder.length() > 0) {
                            hu9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                    } else if (z3) {
                        hu9.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                    orb.d(m.b, spannableStringBuilder);
                    m.b(m.b);
                }
            } else {
                boolean z4 = true;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(orb.h(pagetablecell));
                if (spannableStringBuilder2.length() <= 0 || (hu9.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) == 0) {
                    z4 = false;
                }
                orb.l(pagetablecell, z2);
                if (!z) {
                    if (spannableStringBuilder2.length() > 0) {
                        hu9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                    }
                } else if (z4) {
                    hu9.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                }
                orb.d(pagetablecell, spannableStringBuilder2);
            }
        }
        tt9Var.invalidate();
        rp9 rp9Var = rt9Var.F;
        if (rp9Var != null && rt9Var.a != null) {
            rp9Var.a();
        }
        jq9Var.P2();
    }

    private final void d() {
        Size size;
        int i;
        boolean z;
        vv9 vv9Var = (vv9) this.b;
        boolean z2 = this.c;
        cv9 cv9Var = (cv9) this.d;
        if (!vv9Var.f) {
            return;
        }
        vv9Var.F = z2;
        if (z2) {
            size = vv9Var.c;
        } else {
            size = vv9Var.b;
        }
        vv9Var.a = size;
        if (z2) {
            i = vv9Var.l;
        } else {
            i = vv9Var.k;
        }
        vv9Var.j = i;
        if (z2) {
            z = vv9Var.o;
        } else {
            z = vv9Var.n;
        }
        vv9Var.m = z;
        fw9 fw9Var = vv9Var.N;
        if (fw9Var != null) {
            fw9Var.c = size;
            fw9Var.d = i;
            fw9Var.v();
            fw9Var.B = false;
            fw9Var.A = 0L;
        }
        vv9Var.Q = -1L;
        vv9Var.v0 = cv9Var;
        qv9 qv9Var = vv9Var.i;
        qv9Var.b("GL dual input selected: input=" + (z2 ? 1 : 0));
    }

    private final void e() {
        int i;
        String str;
        long cameraFlipElapsedMs;
        iv9 iv9Var = (iv9) this.d;
        fx9 fx9Var = (fx9) ((dk9) this.b).b;
        int i2 = fx9Var.b0;
        if (i2 != 7 && i2 != 8 && i2 != 9 && i2 != 10) {
            yw9 yw9Var = iv9Var.a;
            ax9 ax9Var = iv9Var.c;
            zw9 zw9Var = iv9Var.b;
            fx9Var.t = yw9Var;
            fx9Var.u = zw9Var;
            fx9Var.v = ax9Var;
            fx9Var.w = iv9Var.e;
            if (yw9Var == yw9.a) {
                if (fx9Var.f != null) {
                    i = 3;
                }
                i = 1;
            } else {
                if (iv9Var.f) {
                    i = 2;
                }
                i = 1;
            }
            fx9Var.c0 = i;
            fx9Var.n();
            qv9 qv9Var = fx9Var.m;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(yw9Var);
            sb.append(", mode=");
            sb.append(zw9Var);
            sb.append(", recording=");
            sb.append(iv9Var.d);
            sb.append(", fps=");
            sb.append((int) ax9Var.a);
            sb.append(", maxZoom=");
            sb.append(fx9Var.w);
            sb.append(", flash=");
            int i3 = fx9Var.c0;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        str = "null";
                    } else {
                        str = "SCREEN";
                    }
                } else {
                    str = "TORCH";
                }
            } else {
                str = "NONE";
            }
            sb.append(str);
            sb.append(", switch=");
            boolean z = this.c;
            sb.append(z);
            qv9Var.b(sb.toString());
            if (!z && !fx9Var.z) {
                return;
            }
            fx9Var.z = false;
            r rVar = (r) fx9Var.d.b;
            rVar.r0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(yw9Var);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = rVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            mf4.b(sb2.toString());
            rVar.q();
            fx9Var.o();
        }
    }

    private final void f() {
        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent;
        ota otaVar = (ota) this.b;
        boolean z = this.c;
        le7 le7Var = (le7) this.d;
        qta qtaVar = otaVar.a;
        if (z) {
            inputsimbinddiagnosticevent = otaVar.a("logout");
        } else {
            inputsimbinddiagnosticevent = null;
        }
        if (!z) {
            qtaVar.a();
            le7Var.run();
            return;
        }
        qtaVar.g = true;
        qtaVar.c(inputsimbinddiagnosticevent);
        zt9 zt9Var = new zt9(qtaVar, new boolean[1], le7Var, (byte) 26);
        if (ConnectionsManager.getInstance(qtaVar.a).getCurrentTime() >= qtaVar.f && qtaVar.i(zt9Var)) {
            Utilities.d.c(zt9Var, 5000L);
        } else {
            zt9Var.run();
        }
    }

    private final void g() {
        ((zkc) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void h() {
        ((kz4) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void i() {
        ((pg2) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ox6.run():void");
    }

    public ox6(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
