package defpackage;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class tj1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public tj1(my3 my3Var, boolean z, sae saeVar, String str) {
        this.a = (byte) 4;
        this.c = my3Var;
        this.b = z;
        this.d = saeVar;
        this.e = str;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                pm.h3(new oaa((gk1) obj3, jxbVar, (TwoStepVerificationActivity) obj, (Activity) obj2, this.b, tLObject, (byte) 2));
                return;
            case 1:
                pm.h3(new sd7((Object) ((wu1) obj3), (Object) ((tq1) obj), (Object) tLObject, (Object) ((bn1) obj2), this.b, (byte) 7));
                return;
            case 2:
                pm.h3(new oaa((qf1) obj3, (w3e) obj, tLObject, (sad) obj2, this.b, jxbVar));
                return;
            case 3:
                pm.h3(new oaa((r13) obj3, tLObject, (k61) obj, this.b, (HashSet) obj2, jxbVar));
                return;
            case 4:
                pm.h3(new sd7((my3) obj3, tLObject, this.b, (sae) obj, (String) obj2, (byte) 11));
                return;
            case 5:
                pm.h3(new sd7((oj3) obj3, (String) obj, this.b, (String) obj2, tLObject, (byte) 12));
                return;
            case 6:
                pm.h3(new sd7((ia4) obj3, tLObject, (TLRPC.TL_textWithEntities) obj, this.b, (bf) obj2, (byte) 13));
                return;
            default:
                pm.h3(new oaa((zxa) obj3, jxbVar, (s95) obj2, (TwoStepVerificationActivity) obj, this.b, tLObject, (byte) 14));
                return;
        }
    }

    public tj1(zxa zxaVar, s95 s95Var, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.a = (byte) 7;
        this.c = zxaVar;
        this.e = s95Var;
        this.d = twoStepVerificationActivity;
        this.b = z;
    }

    public tj1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public tj1(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
