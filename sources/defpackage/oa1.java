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
public final class oa1 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public oa1(int i, y6c y6cVar, String[] strArr, FrameLayout frameLayout, od6 od6Var, dz0 dz0Var, ule uleVar) {
        this.a = (byte) 0;
        this.b = i;
        this.c = y6cVar;
        this.d = strArr;
        this.e = frameLayout;
        this.f = od6Var;
        this.g = dz0Var;
        this.h = uleVar;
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
                y6c y6cVar = (y6c) obj6;
                String[] strArr = (String[]) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                od6 od6Var = (od6) obj3;
                dz0 dz0Var = (dz0) obj2;
                ule uleVar = (ule) obj;
                boolean z = tLObject instanceof y1d;
                int i = this.b;
                if (z) {
                    mk7.w1(i).d4((y1d) tLObject, false);
                }
                ?? tLMethod = new TLMethod();
                tLMethod.call = y6cVar;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new hp0(strArr, frameLayout, od6Var, dz0Var, uleVar, (byte) 2));
                return;
            case 1:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj6;
                int[] iArr = (int[]) obj5;
                ze zeVar = (ze) obj4;
                gnd gndVar = (gnd) obj3;
                String str = (String) obj2;
                String str2 = (String) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                r5d r5dVar = (r5d) tLObject;
                if (r5dVar != null) {
                    TLMethod<?> tLMethod2 = new TLMethod<>();
                    int i2 = this.b;
                    iArr[0] = ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new oa1(externalActionActivity, zeVar, i2, r5dVar, gndVar, str, str2, (byte) 2));
                    return;
                }
                nm.h3(new ex2(externalActionActivity, zeVar, tL_error, (byte) 22));
                return;
            case 2:
                String str3 = (String) obj2;
                String str4 = (String) obj;
                ArrayList arrayList2 = ExternalActionActivity.y;
                nm.h3(new am0((ExternalActionActivity) obj6, (ze) obj5, tLObject, this.b, (r5d) obj4, (gnd) obj3, str3, str4));
                return;
            default:
                nm.h3(new fz1((uo6) obj6, tLObject, tL_error, (wy8) obj5, this.b, (zy8) obj4, (ebc) obj3, (String) obj2, (o7e) obj));
                return;
        }
    }

    public oa1(KeyEvent.Callback callback, Object obj, int i, Object obj2, TLObject tLObject, String str, Object obj3, byte b) {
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
