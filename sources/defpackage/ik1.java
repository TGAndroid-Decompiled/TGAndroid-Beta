package defpackage;

import android.app.Activity;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ik1 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ik1(c04 c04Var, boolean z, wyd wydVar, String str) {
        this.a = (byte) 4;
        this.c = c04Var;
        this.b = z;
        this.d = wydVar;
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
                nm.h3(new qea((yk1) obj3, tL_error, (TwoStepVerificationActivity) obj, (Activity) obj2, this.b, tLObject, (byte) 2));
                return;
            case 1:
                nm.h3(new gh7((Object) ((yv1) obj3), (Object) ((kr1) obj), (Object) tLObject, (Object) ((zn1) obj2), this.b, (byte) 7));
                return;
            case 2:
                nm.h3(new qea((lb2) obj3, (zrd) obj, tLObject, (g1d) obj2, this.b, tL_error));
                return;
            case 3:
                nm.h3(new qea((e33) obj3, tLObject, (v61) obj, this.b, (HashSet) obj2, tL_error));
                return;
            case 4:
                nm.h3(new gh7((c04) obj3, tLObject, this.b, (wyd) obj, (String) obj2, (byte) 11));
                return;
            case 5:
                nm.h3(new gh7((c54) obj3, (String) obj, this.b, (String) obj2, tLObject, (byte) 12));
                return;
            case 6:
                nm.h3(new gh7((ic4) obj3, tLObject, (TLRPC.TL_textWithEntities) obj, this.b, (ze) obj2, (byte) 13));
                return;
            default:
                nm.h3(new qea((c3b) obj3, tL_error, (kc5) obj2, (TwoStepVerificationActivity) obj, this.b, tLObject, (byte) 14));
                return;
        }
    }

    public ik1(c3b c3bVar, kc5 kc5Var, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        this.a = (byte) 7;
        this.c = c3bVar;
        this.e = kc5Var;
        this.d = twoStepVerificationActivity;
        this.b = z;
    }

    public ik1(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public ik1(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
