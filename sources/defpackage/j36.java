package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;
public final class j36 implements RequestDelegate {
    public final byte a;
    public final LaunchActivity b;
    public final int c;
    public final b36 d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public j36(LaunchActivity launchActivity, b36 b36Var, int i, tdd tddVar, iwd iwdVar, String str, String str2, String str3) {
        this.a = (byte) 0;
        this.b = launchActivity;
        this.d = b36Var;
        this.c = i;
        this.i = tddVar;
        this.e = iwdVar;
        this.f = str;
        this.g = str2;
        this.h = str3;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.i;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                pm.h3(new ey1(this.b, this.d, tLObject, this.c, (tdd) obj5, (iwd) obj4, (String) obj3, (String) obj2, (String) obj, (byte) 3));
                return;
            case 1:
                int[] iArr = (int[]) obj5;
                iwd iwdVar = (iwd) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                String str5 = LaunchActivity.I1;
                tdd tddVar = (tdd) tLObject;
                LaunchActivity launchActivity = this.b;
                b36 b36Var = this.d;
                if (tddVar != null) {
                    TLMethod<?> tLMethod = new TLMethod<>();
                    int i = this.c;
                    iArr[0] = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new j36(launchActivity, b36Var, i, tddVar, iwdVar, str2, str3, str4));
                    return;
                }
                pm.h3(new vv5(launchActivity, b36Var, jxbVar, (byte) 6));
                return;
            default:
                String str6 = LaunchActivity.I1;
                pm.h3(new ey1(this.b, tLObject, (int[]) obj5, this.c, this.d, (Integer) obj4, (Integer) obj3, (Long) obj2, (Integer) obj, (byte) 2));
                return;
        }
    }

    public j36(LaunchActivity launchActivity, int[] iArr, int i, b36 b36Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.i = iArr;
        this.c = i;
        this.d = b36Var;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.h = obj4;
    }
}
