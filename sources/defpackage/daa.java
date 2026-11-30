package defpackage;

import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.TwoStepVerificationActivity;
public final class daa implements RequestDelegate {
    public final byte a = 2;
    public final kba b;
    public final Object c;
    public final a77 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public daa(kba kbaVar, String str, List list, boolean z, a77 a77Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, cv1 cv1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = kbaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = a77Var;
        this.c = keyboardButtonProto;
        this.f = cv1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    @Override
    public final void run(final org.telegram.tgnet.TLObject r21, final org.telegram.tgnet.TLRPC.TL_error r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.daa.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public daa(kba kbaVar, TLObject tLObject, a77 a77Var, String str, vaa vaaVar, boolean z, vaa vaaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = kbaVar;
        this.c = tLObject;
        this.d = a77Var;
        this.e = str;
        this.f = vaaVar;
        this.g = z;
        this.h = vaaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public daa(kba kbaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, a77 a77Var, String str, vaa vaaVar, boolean z, vaa vaaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = kbaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = a77Var;
        this.e = str;
        this.f = vaaVar;
        this.g = z;
        this.h = vaaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
