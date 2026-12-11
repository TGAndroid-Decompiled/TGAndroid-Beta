package defpackage;

import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.TwoStepVerificationActivity;
public final class cea implements RequestDelegate {
    public final byte a = 2;
    public final ifa b;
    public final Object c;
    public final ca7 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public cea(ifa ifaVar, String str, List list, boolean z, ca7 ca7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, hw1 hw1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = ifaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = ca7Var;
        this.c = keyboardButtonProto;
        this.f = hw1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    @Override
    public final void run(final org.telegram.tgnet.TLObject r21, final org.telegram.tgnet.TLRPC.TL_error r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cea.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public cea(ifa ifaVar, TLObject tLObject, ca7 ca7Var, String str, uea ueaVar, boolean z, uea ueaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = ifaVar;
        this.c = tLObject;
        this.d = ca7Var;
        this.e = str;
        this.f = ueaVar;
        this.g = z;
        this.h = ueaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public cea(ifa ifaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, ca7 ca7Var, String str, uea ueaVar, boolean z, uea ueaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = ifaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = ca7Var;
        this.e = str;
        this.f = ueaVar;
        this.g = z;
        this.h = ueaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
