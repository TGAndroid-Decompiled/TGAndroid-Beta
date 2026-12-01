package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hw5 implements Runnable {
    public final byte a;
    public final iw5 b;
    public final String c;

    public hw5(iw5 iw5Var, String str, byte b) {
        this.a = b;
        this.b = iw5Var;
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
                iw5 iw5Var = this.b;
                String str2 = this.c;
                iw5Var.getClass();
                gl.d3(new hw5(iw5Var, str2, (byte) 1));
                return;
            case 1:
                iw5 iw5Var2 = this.b;
                String str3 = this.c;
                m0a m0aVar = iw5Var2.e;
                ov3 ov3Var = iw5Var2.n.c2;
                if (ov3Var != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (ov3Var != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                m0aVar.g(str3, true, z, true, z2, 0L, false, 0, 0);
                zp3 zp3Var = Utilities.g;
                hw5 hw5Var = new hw5(iw5Var2, str3, (byte) 2);
                iw5Var2.h = hw5Var;
                zp3Var.c(hw5Var);
                return;
            default:
                iw5 iw5Var3 = this.b;
                String str4 = this.c;
                ArrayList arrayList = iw5Var3.n.U1;
                String lowerCase = str4.trim().toLowerCase();
                if (lowerCase.length() == 0) {
                    gl.d3(new uv5(iw5Var3, new ArrayList(), new ArrayList(), (byte) 2));
                    return;
                }
                String S0 = ue6.D0().S0(lowerCase, true, false);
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
                        str = pw2.m(r2, user.first_name, user.last_name).toLowerCase();
                        K = rgc.p(user);
                    } else {
                        TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                        str = chat.title;
                        K = ae2.K(chat, r2);
                    }
                    String S02 = ue6.D0().S0(str, true, r2);
                    if (str.equals(S02)) {
                        S02 = null;
                    }
                    char c2 = r2;
                    int i4 = r2;
                    while (true) {
                        if (i4 < i2) {
                            String str5 = strArr[i4];
                            if (!str.startsWith(str5) && !nm9.s(" ", str5, str) && (S02 == null || (!S02.startsWith(str5) && !nm9.s(" ", str5, S02)))) {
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
                                        arrayList3.add(gl.s0(user2.first_name, user2.last_name, str5));
                                    } else {
                                        arrayList3.add(gl.s0(((TLRPC.Chat) tLObject).title, null, str5));
                                    }
                                } else {
                                    arrayList3.add(gl.s0(m00.i("@", K), null, "@" + str5));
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
                gl.d3(new uv5(iw5Var3, arrayList2, arrayList3, (byte) 2));
                return;
        }
    }
}
