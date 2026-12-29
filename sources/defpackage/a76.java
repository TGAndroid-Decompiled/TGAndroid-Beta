package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class a76 implements RequestDelegate {
    public final byte a;
    public final LaunchActivity b;
    public final int c;
    public final m66 d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public a76(LaunchActivity launchActivity, m66 m66Var, int i, r5d r5dVar, gnd gndVar, String str, String str2, String str3) {
        this.a = (byte) 0;
        this.b = launchActivity;
        this.d = m66Var;
        this.c = i;
        this.i = r5dVar;
        this.e = gndVar;
        this.f = str;
        this.g = str2;
        this.h = str3;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.i;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                nm.h3(new fz1(this.b, this.d, tLObject, this.c, (r5d) obj5, (gnd) obj4, (String) obj3, (String) obj2, (String) obj, (byte) 2));
                return;
            case 1:
                int[] iArr = (int[]) obj5;
                gnd gndVar = (gnd) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                String str5 = LaunchActivity.I1;
                r5d r5dVar = (r5d) tLObject;
                LaunchActivity launchActivity = this.b;
                m66 m66Var = this.d;
                if (r5dVar != null) {
                    TLMethod<?> tLMethod = new TLMethod<>();
                    int i = this.c;
                    iArr[0] = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new a76(launchActivity, m66Var, i, r5dVar, gndVar, str2, str3, str4));
                    return;
                }
                nm.h3(new hz5(launchActivity, m66Var, tL_error, (byte) 10));
                return;
            default:
                String str6 = LaunchActivity.I1;
                nm.h3(new fz1(this.b, tLObject, (int[]) obj5, this.c, this.d, (Integer) obj4, (Integer) obj3, (Long) obj2, (Integer) obj, (byte) 3));
                return;
        }
    }

    public a76(LaunchActivity launchActivity, int[] iArr, int i, m66 m66Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.i = iArr;
        this.c = i;
        this.d = m66Var;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.h = obj4;
    }
}
