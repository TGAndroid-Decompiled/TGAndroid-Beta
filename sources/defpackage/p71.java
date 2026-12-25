package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_editBusinessChatLink;
import org.telegram.tlgen.TLMethod_account_getBusinessChatLinks;
public final class p71 {
    public static volatile p71[] e = new p71[4];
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

    public p71(int i) {
        this.a = i;
    }

    public static p71 d(int i) {
        p71 p71Var;
        p71 p71Var2 = e[i];
        if (p71Var2 == null) {
            synchronized (f[i]) {
                p71Var = e[i];
                if (p71Var == null) {
                    p71[] p71VarArr = e;
                    p71 p71Var3 = new p71(i);
                    p71VarArr[i] = p71Var3;
                    p71Var = p71Var3;
                }
            }
            return p71Var;
        }
        return p71Var2;
    }

    public final void a(l71 l71Var, String str) {
        TL_account.TL_businessChatLink c = c(str);
        if (c != null) {
            ArrayList arrayList = this.b;
            int indexOf = arrayList.indexOf(c);
            arrayList.remove(c);
            v28.f(this.a).k(v28.L1, new Object[0]);
            b61.b0(l71Var).U(uo6.M0(2131752658, null), true, new gs7(this, indexOf, c, (byte) 8), new jy0(this, str, c, (byte) 7)).j();
        }
    }

    public final void b(TL_account.TL_businessChatLink tL_businessChatLink, TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink, gz1 gz1Var) {
        TLMethod_account_editBusinessChatLink tLMethod_account_editBusinessChatLink = new TLMethod_account_editBusinessChatLink();
        tLMethod_account_editBusinessChatLink.slug = tL_businessChatLink.link;
        if (!tL_inputBusinessChatLink.entities.isEmpty()) {
            tL_inputBusinessChatLink.flags |= 1;
        }
        if (!TextUtils.isEmpty(tL_inputBusinessChatLink.title)) {
            tL_inputBusinessChatLink.flags |= 2;
        }
        tLMethod_account_editBusinessChatLink.link = tL_inputBusinessChatLink;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_account_editBusinessChatLink, new dq0(this, tL_businessChatLink, gz1Var, (byte) 9));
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
                    qs7 a0 = qs7.a0(i);
                    a0.a.b(new jn7(this, a0, z2, (byte) 6));
                    return;
                }
                ConnectionsManager.getInstance(i).sendRequest(new TLMethod_account_getBusinessChatLinks(), new n71(this, (byte) 0));
            }
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList(this.b);
        qs7 a0 = qs7.a0(this.a);
        a0.a.b(new o71(a0, arrayList, (byte) 0));
    }
}
