package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tz5 implements Runnable {
    public final byte a;
    public final vz5 b;
    public final String c;

    public tz5(vz5 vz5Var, String str, byte b) {
        this.a = b;
        this.b = vz5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        int i;
        String str;
        String K;
        int i2;
        ?? r4 = 0;
        switch (this.a) {
            case 0:
                vz5 vz5Var = this.b;
                String str2 = this.c;
                vz5Var.getClass();
                bm.f3(new tz5(vz5Var, str2, (byte) 1));
                return;
            case 1:
                vz5 vz5Var2 = this.b;
                String str3 = this.c;
                s4a s4aVar = vz5Var2.e;
                hx3 hx3Var = vz5Var2.n.c2;
                if (hx3Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (hx3Var != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                s4aVar.g(str3, true, z, true, z2, 0L, false, 0, 0);
                tr3 tr3Var = Utilities.g;
                tz5 tz5Var = new tz5(vz5Var2, str3, (byte) 2);
                vz5Var2.h = tz5Var;
                tr3Var.b(tz5Var);
                return;
            default:
                vz5 vz5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = vz5Var3.n.U1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    bm.f3(new uz5(vz5Var3, new ArrayList(), new ArrayList(), (byte) 0));
                    return;
                }
                String S0 = ki6.D0().S0(lowerCase, true, false);
                S0 = (lowerCase.equals(S0) || S0.length() == 0) ? null : null;
                if (S0 != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                int i3 = i + 1;
                String[] strArr = new String[i3];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int i4 = 0;
                while (i4 < arrayList.size()) {
                    TLObject tLObject = (TLObject) arrayList.get(i4);
                    boolean z3 = tLObject instanceof TLRPC.User;
                    if (z3) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        str = by2.m(r4, user.first_name, user.last_name).toLowerCase();
                        K = wlc.p(user);
                    } else {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        str = chat.title;
                        K = bf2.K(chat, r4);
                    }
                    String S02 = ki6.D0().S0(str, true, r4);
                    if (str.equals(S02)) {
                        S02 = null;
                    }
                    int i5 = r4;
                    int i6 = i5;
                    while (true) {
                        if (i5 < i3) {
                            String str5 = strArr[i5];
                            if (!str.startsWith(str5) && !ss9.s(" ", str5, str) && (S02 == null || (!S02.startsWith(str5) && !ss9.s(" ", str5, S02)))) {
                                if (K != null && K.startsWith(str5)) {
                                    i2 = 2;
                                } else {
                                    i2 = i6;
                                }
                            } else {
                                i2 = 1;
                            }
                            if (i2 != 0) {
                                if (i2 == 1) {
                                    if (z3) {
                                        TLRPC.User user2 = (TLRPC.User) tLObject;
                                        arrayList3.add(bm.s0(user2.first_name, user2.last_name, str5));
                                    } else {
                                        arrayList3.add(bm.s0(((TLRPC.Chat) tLObject).title, null, str5));
                                    }
                                } else {
                                    arrayList3.add(bm.s0(o40.j("@", K), null, "@" + str5));
                                }
                                arrayList2.add(tLObject);
                            } else {
                                i5++;
                                i6 = i2;
                            }
                        }
                    }
                    i4++;
                    r4 = 0;
                }
                bm.f3(new uz5(vz5Var3, arrayList2, arrayList3, (byte) 0));
                return;
        }
    }
}
