package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class k86 implements cqc {
    public final byte a;
    public final int b;
    public final String c;
    public final Object d;
    public final Object e;
    public final Object f;

    public k86(int i, String str, TLRPC.User user, yoc yocVar, k28 k28Var) {
        this.a = (byte) 2;
        this.b = i;
        this.c = str;
        this.d = user;
        this.e = yocVar;
        this.f = k28Var;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.User user;
        byte b = this.a;
        String str = this.c;
        int i = this.b;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                pk7 pk7Var = (pk7) obj3;
                r11 r11Var = (r11) obj2;
                Long l = (Long) obj;
                String str2 = LaunchActivity.G1;
                if (l != null && l.longValue() > 0 && l.longValue() != Long.MAX_VALUE) {
                    user = pk7Var.Z1(l);
                } else {
                    user = null;
                }
                if (user != null && !moc.D(user)) {
                    launchActivity.Y(i, user, str, r11Var);
                    return;
                }
                if (r11Var != null) {
                    r11Var.b();
                }
                if (user != null) {
                    launchActivity.n0(i, user.id, null);
                    return;
                }
                e R = LaunchActivity.R();
                if (R != null) {
                    m0c.x(null, 2131747731, j41.b0(R), null);
                    return;
                }
                return;
            case 1:
                Context context = (Context) obj3;
                k0c k0cVar = (k0c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new u2b(context, k0cVar, this.b, this.c, arrayList, false).show();
                    return;
                }
                return;
            default:
                TLRPC.User user2 = (TLRPC.User) obj4;
                yoc yocVar = (yoc) obj3;
                k28 k28Var = (k28) obj2;
                String str3 = (String) obj;
                if ("WALLET_SEND_UNCERTAIN".equals(str3)) {
                    fpc.h(i, str, user2.id);
                    if (yocVar != null) {
                        yocVar.run();
                    }
                    epc.j(epc.k(), str3);
                    return;
                }
                fpc.a(i, str);
                epc.j(k28Var.j(), str3);
                return;
        }
    }

    public k86(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }
}
