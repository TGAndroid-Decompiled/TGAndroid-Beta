package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ua8 implements RequestDelegate {
    public final kf4 a;
    public final String b;
    public final yod c;
    public final upc d;
    public final upc e;
    public final ArrayList f;
    public final n8a g;
    public final n8a h;
    public final n8a i;
    public final ArrayList j;
    public final String k;
    public final String l;
    public final Runnable m;
    public final l01 n;
    public final dac o;
    public final l01 p;

    public ua8(l01 l01Var, kf4 kf4Var, String str, yod yodVar, upc upcVar, upc upcVar2, ArrayList arrayList, n8a n8aVar, n8a n8aVar2, n8a n8aVar3, ArrayList arrayList2, String str2, String str3, Runnable runnable, l01 l01Var2, dac dacVar) {
        this.p = l01Var;
        this.a = kf4Var;
        this.b = str;
        this.c = yodVar;
        this.d = upcVar;
        this.e = upcVar2;
        this.f = arrayList;
        this.g = n8aVar;
        this.h = n8aVar2;
        this.i = n8aVar3;
        this.j = arrayList2;
        this.k = str2;
        this.l = str3;
        this.m = runnable;
        this.n = l01Var2;
        this.o = dacVar;
    }

    public final void a(final TLRPC.TL_error tL_error, final xpc xpcVar, final xpc xpcVar2) {
        l01 l01Var = this.p;
        final boolean z = l01Var.b;
        final int i = l01Var.c;
        final kf4 kf4Var = this.a;
        final String str = this.b;
        final yod yodVar = this.c;
        final upc upcVar = this.d;
        final upc upcVar2 = this.e;
        final ArrayList arrayList = this.f;
        final n8a n8aVar = this.g;
        final n8a n8aVar2 = this.h;
        final n8a n8aVar3 = this.i;
        final ArrayList arrayList2 = this.j;
        final String str2 = this.k;
        final String str3 = this.l;
        final Runnable runnable = this.m;
        nm.h3(new Runnable() {
            @Override
            public final void run() {
                upc upcVar3;
                int i2;
                l01 l01Var2 = ua8.this.p;
                TLRPC.TL_error tL_error2 = tL_error;
                String str4 = str;
                if (tL_error2 != null) {
                    kf4 kf4Var2 = kf4Var;
                    if (kf4Var2 != null) {
                        kf4Var2.Q(tL_error2.text, str4);
                    }
                    i2 = ((e) ((mb8) l01Var2.e)).currentAccount;
                    qk.c0(i2, tL_error2, (mb8) l01Var2.e, yodVar, str4);
                    return;
                }
                boolean z2 = z;
                upc upcVar4 = upcVar;
                upc upcVar5 = upcVar2;
                if (z2) {
                    if (upcVar4 != null) {
                        ((mb8) l01Var2.e).S1(upcVar4);
                    } else {
                        ((mb8) l01Var2.e).S1(upcVar5);
                    }
                } else {
                    ((mb8) l01Var2.e).S1(upcVar5);
                    ((mb8) l01Var2.e).S1(upcVar4);
                }
                xpc xpcVar3 = xpcVar;
                if (xpcVar3 != null) {
                    ((mb8) l01Var2.e).H.values.add(xpcVar3);
                }
                xpc xpcVar4 = xpcVar2;
                if (xpcVar4 != null) {
                    ((mb8) l01Var2.e).H.values.add(xpcVar4);
                }
                ArrayList arrayList3 = arrayList;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    int size = arrayList3.size();
                    int i3 = 0;
                    while (i3 < size) {
                        n8a n8aVar4 = (n8a) arrayList3.get(i3);
                        if (n8aVar4.d != null) {
                            int size2 = xpcVar3.files.size();
                            int i4 = 0;
                            while (i4 < size2) {
                                ipc ipcVar = xpcVar3.files.get(i4);
                                if (ipcVar instanceof jpc) {
                                    jpc jpcVar = (jpc) ipcVar;
                                    upcVar3 = upcVar5;
                                    if (Utilities.d(n8aVar4.e, jpcVar.secret, 0)) {
                                        l01Var2.getClass();
                                        l01.o(n8aVar4, jpcVar);
                                        break;
                                    }
                                } else {
                                    upcVar3 = upcVar5;
                                }
                                i4++;
                                upcVar5 = upcVar3;
                            }
                        }
                        upcVar3 = upcVar5;
                        i3++;
                        upcVar5 = upcVar3;
                    }
                }
                upc upcVar6 = upcVar5;
                n8a n8aVar5 = n8aVar;
                if (n8aVar5 != null && n8aVar5.d != null) {
                    ipc ipcVar2 = xpcVar3.selfie;
                    if (ipcVar2 instanceof jpc) {
                        jpc jpcVar2 = (jpc) ipcVar2;
                        if (Utilities.d(n8aVar5.e, jpcVar2.secret, 0)) {
                            l01Var2.getClass();
                            l01.o(n8aVar5, jpcVar2);
                        }
                    }
                }
                n8a n8aVar6 = n8aVar2;
                if (n8aVar6 != null && n8aVar6.d != null) {
                    ipc ipcVar3 = xpcVar3.front_side;
                    if (ipcVar3 instanceof jpc) {
                        jpc jpcVar3 = (jpc) ipcVar3;
                        if (Utilities.d(n8aVar6.e, jpcVar3.secret, 0)) {
                            l01Var2.getClass();
                            l01.o(n8aVar6, jpcVar3);
                        }
                    }
                }
                n8a n8aVar7 = n8aVar3;
                if (n8aVar7 != null && n8aVar7.d != null) {
                    ipc ipcVar4 = xpcVar3.reverse_side;
                    if (ipcVar4 instanceof jpc) {
                        jpc jpcVar4 = (jpc) ipcVar4;
                        if (Utilities.d(n8aVar7.e, jpcVar4.secret, 0)) {
                            l01Var2.getClass();
                            l01.o(n8aVar7, jpcVar4);
                        }
                    }
                }
                ArrayList arrayList4 = arrayList2;
                if (arrayList4 != null && !arrayList4.isEmpty()) {
                    int size3 = arrayList4.size();
                    for (int i5 = 0; i5 < size3; i5++) {
                        n8a n8aVar8 = (n8a) arrayList4.get(i5);
                        if (n8aVar8.d != null) {
                            int size4 = xpcVar3.translation.size();
                            int i6 = 0;
                            while (true) {
                                if (i6 < size4) {
                                    ipc ipcVar5 = xpcVar3.translation.get(i6);
                                    if (ipcVar5 instanceof jpc) {
                                        jpc jpcVar5 = (jpc) ipcVar5;
                                        if (Utilities.d(n8aVar8.e, jpcVar5.secret, 0)) {
                                            l01Var2.getClass();
                                            l01.o(n8aVar8, jpcVar5);
                                            break;
                                        }
                                    }
                                    i6++;
                                }
                            }
                        }
                    }
                }
                ((mb8) l01Var2.e).W1(upcVar6, str4, str2, upcVar4, str3, z2, i);
                runnable.run();
            }
        });
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        int i2;
        l01 l01Var = this.p;
        if (tL_error != null) {
            boolean equals = tL_error.text.equals("EMAIL_VERIFICATION_NEEDED");
            String str = this.b;
            if (equals) {
                ?? tLMethod = new TLMethod();
                tLMethod.purpose = new p1c((byte) 1);
                tLMethod.email = str;
                i2 = ((e) ((mb8) l01Var.e)).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new hp0(this, this.b, this.e, this.n, this.a, (byte) 12));
                return;
            } else if (tL_error.text.equals("PHONE_VERIFICATION_NEEDED")) {
                nm.h3(new s28(this.a, tL_error, str, (byte) 5));
                return;
            }
        } else {
            dac dacVar = this.o;
            if (dacVar != null) {
                ?? tLMethod2 = new TLMethod();
                tLMethod2.value = dacVar;
                mb8 mb8Var = (mb8) l01Var.e;
                tLMethod2.secure_secret_id = mb8Var.f1;
                i = ((e) mb8Var).currentAccount;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod2, new se7(this, (xpc) tLObject, (byte) 5));
                return;
            }
        }
        a(tL_error, (xpc) tLObject, null);
    }
}
