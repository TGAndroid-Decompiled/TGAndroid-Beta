package defpackage;

import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.TwoStepVerificationActivity;
public final class lfa implements RequestDelegate {
    public final byte a = 2;
    public final rga b;
    public final Object c;
    public final bb7 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public lfa(rga rgaVar, String str, List list, boolean z, bb7 bb7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, gw1 gw1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = rgaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = bb7Var;
        this.c = keyboardButtonProto;
        this.f = gw1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    @Override
    public final void run(final org.telegram.tgnet.TLObject r21, final org.telegram.tgnet.TLRPC.TL_error r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lfa.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public lfa(rga rgaVar, TLObject tLObject, bb7 bb7Var, String str, dga dgaVar, boolean z, dga dgaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = rgaVar;
        this.c = tLObject;
        this.d = bb7Var;
        this.e = str;
        this.f = dgaVar;
        this.g = z;
        this.h = dgaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public lfa(rga rgaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, bb7 bb7Var, String str, dga dgaVar, boolean z, dga dgaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = rgaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = bb7Var;
        this.e = str;
        this.f = dgaVar;
        this.g = z;
        this.h = dgaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
