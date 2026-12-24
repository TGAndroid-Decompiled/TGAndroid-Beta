package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class f06 implements Runnable {
    public final byte a;
    public final g06 b;
    public final String c;

    public f06(g06 g06Var, String str, byte b) {
        this.a = b;
        this.b = g06Var;
        this.c = str;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        int i;
        String str;
        String K;
        char c;
        ?? r2 = 0;
        switch (this.a) {
            case 0:
                g06 g06Var = this.b;
                String str2 = this.c;
                g06Var.getClass();
                bm.g3(new f06(g06Var, str2, (byte) 1));
                return;
            case 1:
                g06 g06Var2 = this.b;
                String str3 = this.c;
                m6a m6aVar = g06Var2.e;
                dx3 dx3Var = g06Var2.n.c2;
                if (dx3Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (dx3Var != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                m6aVar.g(str3, true, z, true, z2, 0L, false, 0, 0);
                wr3 wr3Var = Utilities.g;
                f06 f06Var = new f06(g06Var2, str3, (byte) 2);
                g06Var2.h = f06Var;
                wr3Var.b(f06Var);
                return;
            default:
                g06 g06Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = g06Var3.n.U1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    bm.g3(new sz5(g06Var3, new ArrayList(), new ArrayList(), (byte) 2));
                    return;
                }
                String S0 = wi6.D0().S0(lowerCase, true, false);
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
                        str = yx2.m(r2, user.first_name, user.last_name).toLowerCase();
                        K = moc.p(user);
                    } else {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        str = chat.title;
                        K = bf2.K(chat, r2);
                    }
                    String S02 = wi6.D0().S0(str, true, r2);
                    if (str.equals(S02)) {
                        S02 = null;
                    }
                    char c2 = r2;
                    int i4 = r2;
                    while (true) {
                        if (i4 < i2) {
                            String str5 = strArr[i4];
                            if (!str.startsWith(str5) && !nu9.t(" ", str5, str) && (S02 == null || (!S02.startsWith(str5) && !nu9.t(" ", str5, S02)))) {
                                if (K != null && K.startsWith(str5)) {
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
                                        arrayList3.add(bm.s0(user2.first_name, user2.last_name, str5));
                                    } else {
                                        arrayList3.add(bm.s0(((TLRPC.Chat) tLObject).title, null, str5));
                                    }
                                } else {
                                    arrayList3.add(bm.s0(o40.j("@", K), null, "@" + str5));
                                }
                                arrayList2.add(tLObject);
                            } else {
                                c2 = c;
                                i4++;
                            }
                        }
                    }
                    i3++;
                    r2 = 0;
                }
                bm.g3(new sz5(g06Var3, arrayList2, arrayList3, (byte) 2));
                return;
        }
    }
}
