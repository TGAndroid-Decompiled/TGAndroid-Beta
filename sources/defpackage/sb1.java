package defpackage;

import android.view.KeyEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ExternalActionActivity;
public final class sb1 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public sb1(int i, TLRPC.InputGroupCall inputGroupCall, String[] strArr, FrameLayout frameLayout, pj6 pj6Var, d01 d01Var, krd krdVar) {
        this.a = (byte) 0;
        this.b = i;
        this.c = inputGroupCall;
        this.d = strArr;
        this.e = frameLayout;
        this.f = pj6Var;
        this.g = d01Var;
        this.h = krdVar;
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
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj6;
                String[] strArr = (String[]) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                pj6 pj6Var = (pj6) obj3;
                d01 d01Var = (d01) obj2;
                krd krdVar = (krd) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                int i = this.b;
                if (z) {
                    kq7.w1(i).f4((TLRPC.Updates) tLObject, false);
                }
                ?? tLMethod = new TLMethod();
                tLMethod.call = inputGroupCall;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new dq0(strArr, frameLayout, pj6Var, d01Var, krdVar, (byte) 2));
                return;
            case 1:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj6;
                int[] iArr = (int[]) obj5;
                df dfVar = (df) obj4;
                csc cscVar = (csc) obj3;
                String str = (String) obj2;
                String str2 = (String) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) tLObject;
                if (authorizationform != null) {
                    TLMethod<?> tLMethod2 = new TLMethod<>();
                    int i2 = this.b;
                    iArr[0] = ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new sb1(externalActionActivity, dfVar, i2, authorizationform, cscVar, str, str2, (byte) 2));
                    return;
                }
                an.h3(new p33(externalActionActivity, dfVar, tL_error, (byte) 21));
                return;
            case 2:
                String str3 = (String) obj2;
                String str4 = (String) obj;
                ArrayList arrayList2 = ExternalActionActivity.y;
                an.h3(new wm0((ExternalActionActivity) obj6, (df) obj5, tLObject, this.b, (TL_account.authorizationForm) obj4, (csc) obj3, str3, str4));
                return;
            default:
                an.h3(new z02((hu6) obj6, tLObject, tL_error, (t59) obj5, this.b, (w59) obj4, (TLRPC.TL_inputStorePaymentAuthCode) obj3, (String) obj2, (tcd) obj));
                return;
        }
    }

    public sb1(KeyEvent.Callback callback, Object obj, int i, Object obj2, TLObject tLObject, String str, Object obj3, byte b) {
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
