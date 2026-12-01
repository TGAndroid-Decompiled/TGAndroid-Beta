package defpackage;

import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.TwoStepVerificationActivity;
public final class gba implements RequestDelegate {
    public final byte a = 2;
    public final nca b;
    public final Object c;
    public final a87 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public gba(nca ncaVar, String str, List list, boolean z, a87 a87Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, ov1 ov1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = ncaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = a87Var;
        this.c = keyboardButtonProto;
        this.f = ov1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    @Override
    public final void run(final org.telegram.tgnet.TLObject r21, final org.telegram.tgnet.TLRPC.TL_error r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gba.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public gba(nca ncaVar, TLObject tLObject, a87 a87Var, String str, yba ybaVar, boolean z, yba ybaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = ncaVar;
        this.c = tLObject;
        this.d = a87Var;
        this.e = str;
        this.f = ybaVar;
        this.g = z;
        this.h = ybaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public gba(nca ncaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, a87 a87Var, String str, yba ybaVar, boolean z, yba ybaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = ncaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = a87Var;
        this.e = str;
        this.f = ybaVar;
        this.g = z;
        this.h = ybaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
