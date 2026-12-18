package defpackage;

import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.TwoStepVerificationActivity;
public final class hna implements RequestDelegate {
    public final byte a = 2;
    public final noa b;
    public final Object c;
    public final ug7 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public hna(noa noaVar, String str, List list, boolean z, ug7 ug7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, zw1 zw1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = noaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = ug7Var;
        this.c = keyboardButtonProto;
        this.f = zw1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    @Override
    public final void run(final org.telegram.tgnet.TLObject r21, final org.telegram.tgnet.TLRPC.TL_error r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hna.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public hna(noa noaVar, TLObject tLObject, ug7 ug7Var, String str, zna znaVar, boolean z, zna znaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = noaVar;
        this.c = tLObject;
        this.d = ug7Var;
        this.e = str;
        this.f = znaVar;
        this.g = z;
        this.h = znaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public hna(noa noaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, ug7 ug7Var, String str, zna znaVar, boolean z, zna znaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = noaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = ug7Var;
        this.e = str;
        this.f = znaVar;
        this.g = z;
        this.h = znaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
