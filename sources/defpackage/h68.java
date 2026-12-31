package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class h68 implements RequestDelegate {
    public final nw3 a;
    public final String b;
    public final ayd c;
    public final duc d;
    public final duc e;
    public final ArrayList f;
    public final m2a g;
    public final m2a h;
    public final m2a i;
    public final ArrayList j;
    public final String k;
    public final String l;
    public final Runnable m;
    public final a01 n;
    public final f6c o;
    public final a01 p;

    public h68(a01 a01Var, nw3 nw3Var, String str, ayd aydVar, duc ducVar, duc ducVar2, ArrayList arrayList, m2a m2aVar, m2a m2aVar2, m2a m2aVar3, ArrayList arrayList2, String str2, String str3, Runnable runnable, a01 a01Var2, f6c f6cVar) {
        this.p = a01Var;
        this.a = nw3Var;
        this.b = str;
        this.c = aydVar;
        this.d = ducVar;
        this.e = ducVar2;
        this.f = arrayList;
        this.g = m2aVar;
        this.h = m2aVar2;
        this.i = m2aVar3;
        this.j = arrayList2;
        this.k = str2;
        this.l = str3;
        this.m = runnable;
        this.n = a01Var2;
        this.o = f6cVar;
    }

    public final void a(final jxb jxbVar, final guc gucVar, final guc gucVar2) {
        a01 a01Var = this.p;
        final boolean z = a01Var.b;
        final int i = a01Var.c;
        final nw3 nw3Var = this.a;
        final String str = this.b;
        final ayd aydVar = this.c;
        final duc ducVar = this.d;
        final duc ducVar2 = this.e;
        final ArrayList arrayList = this.f;
        final m2a m2aVar = this.g;
        final m2a m2aVar2 = this.h;
        final m2a m2aVar3 = this.i;
        final ArrayList arrayList2 = this.j;
        final String str2 = this.k;
        final String str3 = this.l;
        final Runnable runnable = this.m;
        pm.h3(new Runnable() {
            @Override
            public final void run() {
                duc ducVar3;
                int i2;
                a01 a01Var2 = h68.this.p;
                jxb jxbVar2 = jxbVar;
                String str4 = str;
                if (jxbVar2 != null) {
                    nw3 nw3Var2 = nw3Var;
                    if (nw3Var2 != null) {
                        nw3Var2.W(jxbVar2.text, str4);
                    }
                    i2 = ((e) ((x68) a01Var2.e)).currentAccount;
                    sk.c0(i2, jxbVar2, (x68) a01Var2.e, aydVar, str4);
                    return;
                }
                boolean z2 = z;
                duc ducVar4 = ducVar;
                duc ducVar5 = ducVar2;
                if (z2) {
                    if (ducVar4 != null) {
                        ((x68) a01Var2.e).S1(ducVar4);
                    } else {
                        ((x68) a01Var2.e).S1(ducVar5);
                    }
                } else {
                    ((x68) a01Var2.e).S1(ducVar5);
                    ((x68) a01Var2.e).S1(ducVar4);
                }
                guc gucVar3 = gucVar;
                if (gucVar3 != null) {
                    ((x68) a01Var2.e).H.values.add(gucVar3);
                }
                guc gucVar4 = gucVar2;
                if (gucVar4 != null) {
                    ((x68) a01Var2.e).H.values.add(gucVar4);
                }
                ArrayList arrayList3 = arrayList;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        m2a m2aVar4 = (m2a) arrayList3.get(i3);
                        if (m2aVar4.d != null) {
                            int size2 = gucVar3.files.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                rtc rtcVar = gucVar3.files.get(i4);
                                if (rtcVar instanceof stc) {
                                    stc stcVar = (stc) rtcVar;
                                    ducVar3 = ducVar5;
                                    if (Utilities.d(m2aVar4.e, stcVar.secret, 0)) {
                                        a01Var2.getClass();
                                        a01.o(m2aVar4, stcVar);
                                        break;
                                    }
                                } else {
                                    ducVar3 = ducVar5;
                                }
                                i4++;
                                ducVar5 = ducVar3;
                            }
                        }
                        ducVar3 = ducVar5;
                        i3++;
                        ducVar5 = ducVar3;
                    }
                }
                duc ducVar6 = ducVar5;
                m2a m2aVar5 = m2aVar;
                if (m2aVar5 != null && m2aVar5.d != null) {
                    rtc rtcVar2 = gucVar3.selfie;
                    if (rtcVar2 instanceof stc) {
                        stc stcVar2 = (stc) rtcVar2;
                        if (Utilities.d(m2aVar5.e, stcVar2.secret, 0)) {
                            a01Var2.getClass();
                            a01.o(m2aVar5, stcVar2);
                        }
                    }
                }
                m2a m2aVar6 = m2aVar2;
                if (m2aVar6 != null && m2aVar6.d != null) {
                    rtc rtcVar3 = gucVar3.front_side;
                    if (rtcVar3 instanceof stc) {
                        stc stcVar3 = (stc) rtcVar3;
                        if (Utilities.d(m2aVar6.e, stcVar3.secret, 0)) {
                            a01Var2.getClass();
                            a01.o(m2aVar6, stcVar3);
                        }
                    }
                }
                m2a m2aVar7 = m2aVar3;
                if (m2aVar7 != null && m2aVar7.d != null) {
                    rtc rtcVar4 = gucVar3.reverse_side;
                    if (rtcVar4 instanceof stc) {
                        stc stcVar4 = (stc) rtcVar4;
                        if (Utilities.d(m2aVar7.e, stcVar4.secret, 0)) {
                            a01Var2.getClass();
                            a01.o(m2aVar7, stcVar4);
                        }
                    }
                }
                ArrayList arrayList4 = arrayList2;
                if (arrayList4 != null && !arrayList4.isEmpty()) {
                    int size3 = arrayList4.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        m2a m2aVar8 = (m2a) arrayList4.get(i5);
                        if (m2aVar8.d != null) {
                            int size4 = gucVar3.translation.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size4) {
                                    rtc rtcVar5 = gucVar3.translation.get(i6);
                                    if (rtcVar5 instanceof stc) {
                                        stc stcVar5 = (stc) rtcVar5;
                                        if (Utilities.d(m2aVar8.e, stcVar5.secret, 0)) {
                                            a01Var2.getClass();
                                            a01.o(m2aVar8, stcVar5);
                                            break;
                                        }
                                    }
                                    i6++;
                                }
                            }
                        }
                    }
                }
                ((x68) a01Var2.e).W1(ducVar6, str4, str2, ducVar4, str3, z2, i);
                runnable.run();
            }
        });
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        int i;
        int i2;
        a01 a01Var = this.p;
        if (jxbVar != null) {
            boolean equals = jxbVar.text.equals("EMAIL_VERIFICATION_NEEDED");
            String str = this.b;
            if (equals) {
                ?? tLMethod = new TLMethod();
                tLMethod.purpose = new ewb((byte) 1);
                tLMethod.email = str;
                i2 = ((e) ((x68) a01Var.e)).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new zo0(this, this.b, this.e, this.n, this.a, (byte) 12));
                return;
            } else if (jxbVar.text.equals("PHONE_VERIFICATION_NEEDED")) {
                pm.h3(new ky7(this.a, jxbVar, str, (byte) 5));
                return;
            }
        } else {
            f6c f6cVar = this.o;
            if (f6cVar != null) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.value = f6cVar;
                x68 x68Var = (x68) a01Var.e;
                tLMethod2.secure_secret_id = x68Var.f1;
                i = ((e) x68Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod2, new pa7(this, (guc) tLObject, (byte) 5));
                return;
            }
        }
        a(jxbVar, (guc) tLObject, null);
    }
}
