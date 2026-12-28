package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class i61 {
    public static volatile i61[] e = new i61[4];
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

    public i61(int i) {
        this.a = i;
    }

    public static i61 d(int i) {
        i61 i61Var;
        i61 i61Var2 = e[i];
        if (i61Var2 == null) {
            synchronized (f[i]) {
                i61Var = e[i];
                if (i61Var == null) {
                    i61[] i61VarArr = e;
                    i61 i61Var3 = new i61(i);
                    i61VarArr[i] = i61Var3;
                    i61Var = i61Var3;
                }
            }
            return i61Var;
        }
        return i61Var2;
    }

    public final void a(e61 e61Var, String str) {
        wrb c = c(str);
        if (c != null) {
            ArrayList arrayList = this.b;
            int indexOf = arrayList.indexOf(c);
            arrayList.remove(c);
            yv7.f(this.a).k(yv7.L1, new Object[0]);
            u41.b0(e61Var).U(ki6.M0(2131752658, null), true, new ll7(this, indexOf, c, (byte) 8), new fx0(this, str, c, (byte) 7)).j();
        }
    }

    public final void b(wrb wrbVar, d2c d2cVar, hx1 hx1Var) {
        ?? tLMethod = new TLMethod();
        tLMethod.slug = wrbVar.link;
        if (!d2cVar.entities.isEmpty()) {
            d2cVar.flags |= 1;
        }
        if (!TextUtils.isEmpty(d2cVar.title)) {
            d2cVar.flags |= 2;
        }
        tLMethod.link = d2cVar;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new dp0(this, wrbVar, hx1Var, (byte) 9));
    }

    public final wrb c(String str) {
        wrb wrbVar;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                wrbVar = (wrb) arrayList.get(i);
                if (!TextUtils.equals(wrbVar.link, str)) {
                    String str2 = wrbVar.link;
                    if (!TextUtils.equals(str2, "https://" + str)) {
                        String str3 = wrbVar.link;
                        if (!TextUtils.equals(str3, "https://t.me/m/" + str)) {
                            String str4 = wrbVar.link;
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
        return wrbVar;
    }

    public final void e(boolean z, boolean z2) {
        if (!this.c) {
            if (!this.d || (z2 && !z)) {
                this.c = true;
                int i = this.a;
                if (z) {
                    xl7 b0 = xl7.b0(i);
                    b0.a.b(new eg7(this, b0, z2, (byte) 6));
                    return;
                }
                ConnectionsManager.getInstance(i).sendRequest(new hkd((byte) 4), new g61(this, (byte) 0));
            }
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList(this.b);
        xl7 b0 = xl7.b0(this.a);
        b0.a.b(new h61(b0, arrayList, (byte) 0));
    }
}
