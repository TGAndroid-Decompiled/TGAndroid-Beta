package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c66 implements Runnable {
    public final byte a;
    public final d66 b;
    public final String c;

    public c66(d66 d66Var, String str, byte b) {
        this.a = b;
        this.b = d66Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        int i;
        String K;
        String str;
        char c;
        ?? r3 = 0;
        switch (this.a) {
            case 0:
                d66 d66Var = this.b;
                String str2 = this.c;
                d66Var.getClass();
                cn.g3(new c66(d66Var, str2, (byte) 1));
                return;
            case 1:
                d66 d66Var2 = this.b;
                String str3 = this.c;
                wca wcaVar = d66Var2.e;
                yx3 yx3Var = d66Var2.n.f2;
                if (yx3Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (yx3Var != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                wcaVar.g(str3, true, z, true, z2, 0L, false, 0, 0);
                nv3 nv3Var = Utilities.g;
                c66 c66Var = new c66(d66Var2, str3, (byte) 2);
                d66Var2.h = c66Var;
                nv3Var.b(c66Var);
                return;
            default:
                d66 d66Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = d66Var3.n.X1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    cn.g3(new h56(d66Var3, new ArrayList(), new ArrayList(), (byte) 3));
                    return;
                }
                String S0 = uo6.D0().S0(lowerCase, true, false);
                S0 = (lowerCase.equals(S0) || S0.length() == 0) ? null : null;
                if (S0 != null) {
                    i = 1;
                } else {
                    i = 0;
                }
                int i2 = i + 1;
                String[] strArr = new String[i2];
                strArr[0] = lowerCase;
                if (S0 != null) {
                    strArr[1] = S0;
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    TLObject tLObject = (TLObject) arrayList.get(i3);
                    boolean z3 = tLObject instanceof TLRPC.User;
                    if (z3) {
                        TLRPC.User user = (TLRPC.User) tLObject;
                        str = h03.m(r3, user.first_name, user.last_name).toLowerCase();
                        K = lvc.p(user);
                    } else {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        String str5 = chat.title;
                        K = fh2.K(chat, r3);
                        str = str5;
                    }
                    String S02 = uo6.D0().S0(str, true, r3);
                    if (str.equals(S02)) {
                        S02 = null;
                    }
                    char c2 = r3;
                    int i4 = r3;
                    while (true) {
                        if (i4 < i2) {
                            String str6 = strArr[i4];
                            if (!str.startsWith(str6) && !hd9.s(" ", str6, str) && (S02 == null || (!S02.startsWith(str6) && !hd9.s(" ", str6, S02)))) {
                                if (K != null && K.startsWith(str6)) {
                                    c = 2;
                                } else {
                                    c = c2;
                                }
                            } else {
                                c = 1;
                            }
                            if (c != 0) {
                                if (c == 1) {
                                    if (z3) {
                                        TLRPC.User user2 = (TLRPC.User) tLObject;
                                        arrayList3.add(cn.s0(user2.first_name, user2.last_name, str6));
                                    } else {
                                        arrayList3.add(cn.s0(((TLRPC.Chat) tLObject).title, null, str6));
                                    }
                                } else {
                                    arrayList3.add(cn.s0(y50.i("@", K), null, "@" + str6));
                                }
                                arrayList2.add(tLObject);
                            } else {
                                c2 = c;
                                i4++;
                            }
                        }
                    }
                    i3++;
                    r3 = 0;
                }
                cn.g3(new h56(d66Var3, arrayList2, arrayList3, (byte) 3));
                return;
        }
    }
}
