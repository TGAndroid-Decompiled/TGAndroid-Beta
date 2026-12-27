package defpackage;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class tl1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public tl1(f34 f34Var, boolean z, v6d v6dVar, String str) {
        this.a = (byte) 4;
        this.c = f34Var;
        this.b = z;
        this.d = v6dVar;
        this.e = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.e;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                an.h3(new roa((jm1) obj3, tL_error, (TwoStepVerificationActivity) obj, (Activity) obj2, this.b, tLObject, (byte) 2));
                return;
            case 1:
                an.h3(new io7((Object) ((rx1) obj3), (Object) ((ws1) obj), (Object) tLObject, (Object) ((kp1) obj2), this.b, (byte) 7));
                return;
            case 2:
                an.h3(new roa((od2) obj3, (wzc) obj, tLObject, (cgc) obj2, this.b, tL_error));
                return;
            case 3:
                an.h3(new roa((b63) obj3, tLObject, (z71) obj, this.b, (HashSet) obj2, tL_error));
                return;
            case 4:
                an.h3(new io7((f34) obj3, tLObject, this.b, (v6d) obj, (String) obj2, (byte) 11));
                return;
            case 5:
                an.h3(new io7((r84) obj3, (String) obj, this.b, (String) obj2, tLObject, (byte) 12));
                return;
            case 6:
                an.h3(new io7((yf4) obj3, tLObject, (TLRPC.TL_textWithEntities) obj, this.b, (df) obj2, (byte) 13));
                return;
            default:
                an.h3(new roa((geb) obj3, tL_error, (pg5) obj2, (TwoStepVerificationActivity) obj, this.b, tLObject, (byte) 14));
                return;
        }
    }

    public tl1(geb gebVar, pg5 pg5Var, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.a = (byte) 7;
        this.c = gebVar;
        this.e = pg5Var;
        this.d = twoStepVerificationActivity;
        this.b = z;
    }

    public tl1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public tl1(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
