package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ExternalActionActivity;
public final class na1 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public na1(int i, h4c h4cVar, String[] strArr, FrameLayout frameLayout, kd6 kd6Var, dz0 dz0Var, wie wieVar) {
        this.a = (byte) 0;
        this.b = i;
        this.c = h4cVar;
        this.d = strArr;
        this.e = frameLayout;
        this.f = kd6Var;
        this.g = dz0Var;
        this.h = wieVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                h4c h4cVar = (h4c) obj6;
                String[] strArr = (String[]) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                kd6 kd6Var = (kd6) obj3;
                dz0 dz0Var = (dz0) obj2;
                wie wieVar = (wie) obj;
                boolean z = tLObject instanceof ezc;
                int i = this.b;
                if (z) {
                    gj7.w1(i).f4((ezc) tLObject, false);
                }
                ?? tLMethod = new TLMethod();
                tLMethod.call = h4cVar;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new hp0(strArr, frameLayout, kd6Var, dz0Var, wieVar, (byte) 2));
                return;
            case 1:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj6;
                int[] iArr = (int[]) obj5;
                ze zeVar = (ze) obj4;
                lkd lkdVar = (lkd) obj3;
                String str = (String) obj2;
                String str2 = (String) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                x2d x2dVar = (x2d) tLObject;
                if (x2dVar != null) {
                    TLMethod<?> tLMethod2 = new TLMethod<>();
                    int i2 = this.b;
                    iArr[0] = ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new na1(externalActionActivity, zeVar, i2, x2dVar, lkdVar, str, str2, (byte) 2));
                    return;
                }
                nm.h3(new u03(externalActionActivity, zeVar, tL_error, (byte) 21));
                return;
            case 2:
                String str3 = (String) obj2;
                String str4 = (String) obj;
                ArrayList arrayList2 = ExternalActionActivity.y;
                nm.h3(new am0((ExternalActionActivity) obj6, (ze) obj5, tLObject, this.b, (x2d) obj4, (lkd) obj3, str3, str4));
                return;
            default:
                nm.h3(new ez1((zn6) obj6, tLObject, tL_error, (fx8) obj5, this.b, (ix8) obj4, (n8c) obj3, (String) obj2, (r4e) obj));
                return;
        }
    }

    public na1(KeyEvent.Callback callback, Object obj, int i, Object obj2, TLObject tLObject, String str, Object obj3, byte b) {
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
