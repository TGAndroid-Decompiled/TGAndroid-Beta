package defpackage;

import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.TwoStepVerificationActivity;
public final class pda implements RequestDelegate {
    public final byte a = 2;
    public final vea b;
    public final Object c;
    public final k97 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public pda(vea veaVar, String str, List list, boolean z, k97 k97Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, gw1 gw1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = veaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = k97Var;
        this.c = keyboardButtonProto;
        this.f = gw1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    @Override
    public final void run(final org.telegram.tgnet.TLObject r21, final org.telegram.tgnet.TLRPC.TL_error r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pda.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public pda(vea veaVar, TLObject tLObject, k97 k97Var, String str, hea heaVar, boolean z, hea heaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = veaVar;
        this.c = tLObject;
        this.d = k97Var;
        this.e = str;
        this.f = heaVar;
        this.g = z;
        this.h = heaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public pda(vea veaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, k97 k97Var, String str, hea heaVar, boolean z, hea heaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = veaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = k97Var;
        this.e = str;
        this.f = heaVar;
        this.g = z;
        this.h = heaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
