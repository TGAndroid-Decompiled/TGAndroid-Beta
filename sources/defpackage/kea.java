package defpackage;

import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.TwoStepVerificationActivity;
public final class kea implements RequestDelegate {
    public final byte a = 2;
    public final qfa b;
    public final Object c;
    public final pa7 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public kea(qfa qfaVar, String str, List list, boolean z, pa7 pa7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, kw1 kw1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = qfaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = pa7Var;
        this.c = keyboardButtonProto;
        this.f = kw1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    @Override
    public final void run(final org.telegram.tgnet.TLObject r21, final org.telegram.tgnet.TLRPC.TL_error r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kea.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public kea(qfa qfaVar, TLObject tLObject, pa7 pa7Var, String str, cfa cfaVar, boolean z, cfa cfaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = qfaVar;
        this.c = tLObject;
        this.d = pa7Var;
        this.e = str;
        this.f = cfaVar;
        this.g = z;
        this.h = cfaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public kea(qfa qfaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, pa7 pa7Var, String str, cfa cfaVar, boolean z, cfa cfaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = qfaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = pa7Var;
        this.e = str;
        this.f = cfaVar;
        this.g = z;
        this.h = cfaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
