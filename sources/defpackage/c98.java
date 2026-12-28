package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class c98 implements RequestDelegate {
    public final jf4 a;
    public final String b;
    public final dmd c;
    public final cnc d;
    public final cnc e;
    public final ArrayList f;
    public final r6a g;
    public final r6a h;
    public final r6a i;
    public final ArrayList j;
    public final String k;
    public final String l;
    public final Runnable m;
    public final l01 n;
    public final m7c o;
    public final l01 p;

    public c98(l01 l01Var, jf4 jf4Var, String str, dmd dmdVar, cnc cncVar, cnc cncVar2, ArrayList arrayList, r6a r6aVar, r6a r6aVar2, r6a r6aVar3, ArrayList arrayList2, String str2, String str3, Runnable runnable, l01 l01Var2, m7c m7cVar) {
        this.p = l01Var;
        this.a = jf4Var;
        this.b = str;
        this.c = dmdVar;
        this.d = cncVar;
        this.e = cncVar2;
        this.f = arrayList;
        this.g = r6aVar;
        this.h = r6aVar2;
        this.i = r6aVar3;
        this.j = arrayList2;
        this.k = str2;
        this.l = str3;
        this.m = runnable;
        this.n = l01Var2;
        this.o = m7cVar;
    }

    public final void a(final TLRPC.TL_error tL_error, final fnc fncVar, final fnc fncVar2) {
        l01 l01Var = this.p;
        final boolean z = l01Var.b;
        final int i = l01Var.c;
        final jf4 jf4Var = this.a;
        final String str = this.b;
        final dmd dmdVar = this.c;
        final cnc cncVar = this.d;
        final cnc cncVar2 = this.e;
        final ArrayList arrayList = this.f;
        final r6a r6aVar = this.g;
        final r6a r6aVar2 = this.h;
        final r6a r6aVar3 = this.i;
        final ArrayList arrayList2 = this.j;
        final String str2 = this.k;
        final String str3 = this.l;
        final Runnable runnable = this.m;
        nm.h3(new Runnable() {
            @Override
            public final void run() {
                cnc cncVar3;
                int i2;
                l01 l01Var2 = c98.this.p;
                TLRPC.TL_error tL_error2 = tL_error;
                String str4 = str;
                if (tL_error2 != null) {
                    jf4 jf4Var2 = jf4Var;
                    if (jf4Var2 != null) {
                        jf4Var2.Q(tL_error2.text, str4);
                    }
                    i2 = ((e) ((u98) l01Var2.e)).currentAccount;
                    qk.c0(i2, tL_error2, (u98) l01Var2.e, dmdVar, str4);
                    return;
                }
                boolean z2 = z;
                cnc cncVar4 = cncVar;
                cnc cncVar5 = cncVar2;
                if (z2) {
                    if (cncVar4 != null) {
                        ((u98) l01Var2.e).S1(cncVar4);
                    } else {
                        ((u98) l01Var2.e).S1(cncVar5);
                    }
                } else {
                    ((u98) l01Var2.e).S1(cncVar5);
                    ((u98) l01Var2.e).S1(cncVar4);
                }
                fnc fncVar3 = fncVar;
                if (fncVar3 != null) {
                    ((u98) l01Var2.e).H.values.add(fncVar3);
                }
                fnc fncVar4 = fncVar2;
                if (fncVar4 != null) {
                    ((u98) l01Var2.e).H.values.add(fncVar4);
                }
                ArrayList arrayList3 = arrayList;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        r6a r6aVar4 = (r6a) arrayList3.get(i3);
                        if (r6aVar4.d != null) {
                            int size2 = fncVar3.files.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                qmc qmcVar = fncVar3.files.get(i4);
                                if (qmcVar instanceof rmc) {
                                    rmc rmcVar = (rmc) qmcVar;
                                    cncVar3 = cncVar5;
                                    if (Utilities.d(r6aVar4.e, rmcVar.secret, 0)) {
                                        l01Var2.getClass();
                                        l01.o(r6aVar4, rmcVar);
                                        break;
                                    }
                                } else {
                                    cncVar3 = cncVar5;
                                }
                                i4++;
                                cncVar5 = cncVar3;
                            }
                        }
                        cncVar3 = cncVar5;
                        i3++;
                        cncVar5 = cncVar3;
                    }
                }
                cnc cncVar6 = cncVar5;
                r6a r6aVar5 = r6aVar;
                if (r6aVar5 != null && r6aVar5.d != null) {
                    qmc qmcVar2 = fncVar3.selfie;
                    if (qmcVar2 instanceof rmc) {
                        rmc rmcVar2 = (rmc) qmcVar2;
                        if (Utilities.d(r6aVar5.e, rmcVar2.secret, 0)) {
                            l01Var2.getClass();
                            l01.o(r6aVar5, rmcVar2);
                        }
                    }
                }
                r6a r6aVar6 = r6aVar2;
                if (r6aVar6 != null && r6aVar6.d != null) {
                    qmc qmcVar3 = fncVar3.front_side;
                    if (qmcVar3 instanceof rmc) {
                        rmc rmcVar3 = (rmc) qmcVar3;
                        if (Utilities.d(r6aVar6.e, rmcVar3.secret, 0)) {
                            l01Var2.getClass();
                            l01.o(r6aVar6, rmcVar3);
                        }
                    }
                }
                r6a r6aVar7 = r6aVar3;
                if (r6aVar7 != null && r6aVar7.d != null) {
                    qmc qmcVar4 = fncVar3.reverse_side;
                    if (qmcVar4 instanceof rmc) {
                        rmc rmcVar4 = (rmc) qmcVar4;
                        if (Utilities.d(r6aVar7.e, rmcVar4.secret, 0)) {
                            l01Var2.getClass();
                            l01.o(r6aVar7, rmcVar4);
                        }
                    }
                }
                ArrayList arrayList4 = arrayList2;
                if (arrayList4 != null && !arrayList4.isEmpty()) {
                    int size3 = arrayList4.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        r6a r6aVar8 = (r6a) arrayList4.get(i5);
                        if (r6aVar8.d != null) {
                            int size4 = fncVar3.translation.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size4) {
                                    qmc qmcVar5 = fncVar3.translation.get(i6);
                                    if (qmcVar5 instanceof rmc) {
                                        rmc rmcVar5 = (rmc) qmcVar5;
                                        if (Utilities.d(r6aVar8.e, rmcVar5.secret, 0)) {
                                            l01Var2.getClass();
                                            l01.o(r6aVar8, rmcVar5);
                                            break;
                                        }
                                    }
                                    i6++;
                                }
                            }
                        }
                    }
                }
                ((u98) l01Var2.e).W1(cncVar6, str4, str2, cncVar4, str3, z2, i);
                runnable.run();
            }
        });
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        c98 c98Var;
        int i;
        int i2;
        l01 l01Var = this.p;
        if (tL_error != null) {
            boolean equals = tL_error.text.equals("EMAIL_VERIFICATION_NEEDED");
            String str = this.b;
            if (equals) {
                ?? tLMethod = new TLMethod();
                tLMethod.purpose = new yyb((byte) 1);
                tLMethod.email = str;
                i2 = ((e) ((u98) l01Var.e)).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new hp0(this, this.b, this.e, this.n, this.a, (byte) 12));
                return;
            }
            c98Var = this;
            if (tL_error.text.equals("PHONE_VERIFICATION_NEEDED")) {
                nm.h3(new o28(c98Var.a, tL_error, str, (byte) 2));
                return;
            }
        } else {
            c98Var = this;
            m7c m7cVar = c98Var.o;
            if (m7cVar != null) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.value = m7cVar;
                u98 u98Var = (u98) l01Var.e;
                tLMethod2.secure_secret_id = u98Var.f1;
                i = ((e) u98Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod2, new eh7(c98Var, (fnc) tLObject, (byte) 4));
                return;
            }
        }
        c98Var.a(tL_error, (fnc) tLObject, null);
    }
}
