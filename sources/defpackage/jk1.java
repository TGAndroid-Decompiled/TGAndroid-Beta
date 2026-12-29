package defpackage;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class jk1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public jk1(d04 d04Var, boolean z, r1e r1eVar, String str) {
        this.a = (byte) 4;
        this.c = d04Var;
        this.b = z;
        this.d = r1eVar;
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
                nm.h3(new jga((zk1) obj3, tL_error, (TwoStepVerificationActivity) obj, (Activity) obj2, this.b, tLObject, (byte) 2));
                return;
            case 1:
                nm.h3(new li7((Object) ((yv1) obj3), (Object) ((mr1) obj), (Object) tLObject, (Object) ((ao1) obj2), this.b, (byte) 7));
                return;
            case 2:
                nm.h3(new jga((mb2) obj3, (uud) obj, tLObject, (a4d) obj2, this.b, tL_error));
                return;
            case 3:
                nm.h3(new jga((f33) obj3, tLObject, (w61) obj, this.b, (HashSet) obj2, tL_error));
                return;
            case 4:
                nm.h3(new li7((d04) obj3, tLObject, this.b, (r1e) obj, (String) obj2, (byte) 11));
                return;
            case 5:
                nm.h3(new li7((d54) obj3, (String) obj, this.b, (String) obj2, tLObject, (byte) 12));
                return;
            case 6:
                nm.h3(new li7((jc4) obj3, tLObject, (TLRPC.TL_textWithEntities) obj, this.b, (ze) obj2, (byte) 13));
                return;
            default:
                nm.h3(new jga((v4b) obj3, tL_error, (mc5) obj2, (TwoStepVerificationActivity) obj, this.b, tLObject, (byte) 14));
                return;
        }
    }

    public jk1(v4b v4bVar, mc5 mc5Var, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.a = (byte) 7;
        this.c = v4bVar;
        this.e = mc5Var;
        this.d = twoStepVerificationActivity;
        this.b = z;
    }

    public jk1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public jk1(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
