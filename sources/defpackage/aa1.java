package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ExternalActionActivity;
public final class aa1 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public aa1(int i, c2c c2cVar, String[] strArr, FrameLayout frameLayout, aa6 aa6Var, sy0 sy0Var, wue wueVar) {
        this.a = (byte) 0;
        this.b = i;
        this.c = c2cVar;
        this.d = strArr;
        this.e = frameLayout;
        this.f = aa6Var;
        this.g = sy0Var;
        this.h = wueVar;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                c2c c2cVar = (c2c) obj6;
                String[] strArr = (String[]) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                aa6 aa6Var = (aa6) obj3;
                sy0 sy0Var = (sy0) obj2;
                wue wueVar = (wue) obj;
                boolean z = tLObject instanceof g8d;
                int i = this.b;
                if (z) {
                    gg7.w1(i).d4((g8d) tLObject, false);
                }
                ?? tLMethod = new TLMethod();
                tLMethod.call = c2cVar;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new zo0(strArr, frameLayout, aa6Var, sy0Var, wueVar, (byte) 2));
                return;
            case 1:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj6;
                int[] iArr = (int[]) obj5;
                bf bfVar = (bf) obj4;
                iwd iwdVar = (iwd) obj3;
                String str = (String) obj2;
                String str2 = (String) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                tdd tddVar = (tdd) tLObject;
                if (tddVar != null) {
                    TLMethod<?> tLMethod2 = new TLMethod<>();
                    int i2 = this.b;
                    iArr[0] = ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new aa1(externalActionActivity, bfVar, i2, tddVar, iwdVar, str, str2, (byte) 2));
                    return;
                }
                pm.h3(new ov2(externalActionActivity, bfVar, jxbVar, (byte) 22));
                return;
            case 2:
                String str3 = (String) obj2;
                String str4 = (String) obj;
                ArrayList arrayList2 = ExternalActionActivity.y;
                pm.h3(new ul0((ExternalActionActivity) obj6, (bf) obj5, tLObject, this.b, (tdd) obj4, (iwd) obj3, str3, str4));
                return;
            default:
                pm.h3(new ey1((dl6) obj6, tLObject, jxbVar, (wt8) obj5, this.b, (zt8) obj4, (i7c) obj3, (String) obj2, (pge) obj));
                return;
        }
    }

    public aa1(KeyEvent.Callback callback, Object obj, int i, Object obj2, TLObject tLObject, String str, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = tLObject;
        this.g = str;
        this.h = obj3;
    }
}
