package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public final class l71 {
    public static volatile l71[] e = new l71[4];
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

    public l71(int i) {
        this.a = i;
    }

    public static l71 d(int i) {
        l71 l71Var;
        l71 l71Var2 = e[i];
        if (l71Var2 == null) {
            synchronized (f[i]) {
                l71Var = e[i];
                if (l71Var == null) {
                    l71[] l71VarArr = e;
                    l71 l71Var3 = new l71(i);
                    l71VarArr[i] = l71Var3;
                    l71Var = l71Var3;
                }
            }
            return l71Var;
        }
        return l71Var2;
    }

    public final void a(h71 h71Var, String str) {
        TL_account.TL_businessChatLink c = c(str);
        if (c != null) {
            ArrayList arrayList = this.b;
            int indexOf = arrayList.indexOf(c);
            arrayList.remove(c);
            e38.f(this.a).k(e38.L1, new Object[0]);
            x51.b0(h71Var).U(qo6.M0(2131752658, null), true, new ps7(this, indexOf, c, (byte) 8), new fy0(this, str, c, (byte) 7)).j();
        }
    }

    public final void b(TL_account.TL_businessChatLink tL_businessChatLink, TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink, bz1 bz1Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.slug = tL_businessChatLink.link;
        if (!tL_inputBusinessChatLink.entities.isEmpty()) {
            tL_inputBusinessChatLink.flags |= 1;
        }
        if (!TextUtils.isEmpty(tL_inputBusinessChatLink.title)) {
            tL_inputBusinessChatLink.flags |= 2;
        }
        tLMethod.link = tL_inputBusinessChatLink;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new aq0(this, tL_businessChatLink, bz1Var, (byte) 9));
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
                    at7 b0 = at7.b0(i);
                    b0.a.b(new pn7(this, b0, z2, (byte) 6));
                    return;
                }
                ConnectionsManager.getInstance(i).sendRequest(new asc((byte) 2), new j71(this, (byte) 0));
            }
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList(this.b);
        at7 b0 = at7.b0(this.a);
        b0.a.b(new k71(b0, arrayList, (byte) 0));
    }
}
