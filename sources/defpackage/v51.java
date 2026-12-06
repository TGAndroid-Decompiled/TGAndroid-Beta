package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class v51 {
    public static volatile v51[] e = new v51[4];
    public static final Object[] f = new Object[4];
    public final int a;
    public final ArrayList b = new ArrayList();
    public boolean c = false;
    public boolean d = false;

    static {
        for (int i = 0; i < 4; i++) {
            f[i] = new Object();
        }
    }

    public v51(int i) {
        this.a = i;
    }

    public static v51 d(int i) {
        v51 v51Var;
        v51 v51Var2 = e[i];
        if (v51Var2 == null) {
            synchronized (f[i]) {
                v51Var = e[i];
                if (v51Var == null) {
                    v51[] v51VarArr = e;
                    v51 v51Var3 = new v51(i);
                    v51VarArr[i] = v51Var3;
                    v51Var = v51Var3;
                }
            }
            return v51Var;
        }
        return v51Var2;
    }

    public final void a(r51 r51Var, String str) {
        TL_account.TL_businessChatLink c = c(str);
        if (c != null) {
            ArrayList arrayList = this.b;
            int indexOf = arrayList.indexOf(c);
            arrayList.remove(c);
            yt7.f(this.a).k(yt7.L1, new Object[0]);
            h41.b0(r51Var).U(fg6.M0(2131752689, null), true, new wj7(this, indexOf, c, (byte) 8), new xv0(this, str, c, (byte) 8)).j();
        }
    }

    public final void b(TL_account.TL_businessChatLink tL_businessChatLink, TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink, mx1 mx1Var) {
        TL_account.editBusinessChatLink editbusinesschatlink = new TL_account.editBusinessChatLink();
        editbusinesschatlink.slug = tL_businessChatLink.link;
        if (!tL_inputBusinessChatLink.entities.isEmpty()) {
            tL_inputBusinessChatLink.flags |= 1;
        }
        if (!TextUtils.isEmpty(tL_inputBusinessChatLink.title)) {
            tL_inputBusinessChatLink.flags |= 2;
        }
        editbusinesschatlink.link = tL_inputBusinessChatLink;
        ConnectionsManager.getInstance(this.a).sendRequest(editbusinesschatlink, new io0(this, tL_businessChatLink, mx1Var, (byte) 9));
    }

    public final TL_account.TL_businessChatLink c(String str) {
        TL_account.TL_businessChatLink tL_businessChatLink;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                tL_businessChatLink = (TL_account.TL_businessChatLink) arrayList.get(i);
                if (!TextUtils.equals(tL_businessChatLink.link, str)) {
                    String str2 = tL_businessChatLink.link;
                    if (!TextUtils.equals(str2, "https://" + str)) {
                        String str3 = tL_businessChatLink.link;
                        if (!TextUtils.equals(str3, "https://t.me/m/" + str)) {
                            String str4 = tL_businessChatLink.link;
                            if (TextUtils.equals(str4, "tg://message?slug=" + str)) {
                                break;
                            }
                            i++;
                        } else {
                            break;
                        }
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            } else {
                return null;
            }
        }
        return tL_businessChatLink;
    }

    public final void e(boolean z, boolean z2) {
        if (!this.c) {
            if (!this.d || (z2 && !z)) {
                this.c = true;
                int i = this.a;
                if (z) {
                    gk7 a0 = gk7.a0(i);
                    a0.a.b(new we7(this, a0, z2, (byte) 6));
                    return;
                }
                ConnectionsManager.getInstance(i).sendRequest(new TL_account.getBusinessChatLinks(), new t51(this, (byte) 0));
            }
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList(this.b);
        gk7 a0 = gk7.a0(this.a);
        a0.a.b(new u51(a0, arrayList, (byte) 0));
    }
}
