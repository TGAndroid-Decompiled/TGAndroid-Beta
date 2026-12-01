package defpackage;

import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.TwoStepVerificationActivity;
public final class dba implements RequestDelegate {
    public final byte a = 2;
    public final kca b;
    public final Object c;
    public final z77 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public dba(kca kcaVar, String str, List list, boolean z, z77 z77Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, ov1 ov1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = kcaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = z77Var;
        this.c = keyboardButtonProto;
        this.f = ov1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    @Override
    public final void run(final org.telegram.tgnet.TLObject r21, final org.telegram.tgnet.TLRPC.TL_error r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dba.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public dba(kca kcaVar, TLObject tLObject, z77 z77Var, String str, vba vbaVar, boolean z, vba vbaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = kcaVar;
        this.c = tLObject;
        this.d = z77Var;
        this.e = str;
        this.f = vbaVar;
        this.g = z;
        this.h = vbaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public dba(kca kcaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, z77 z77Var, String str, vba vbaVar, boolean z, vba vbaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = kcaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = z77Var;
        this.e = str;
        this.f = vbaVar;
        this.g = z;
        this.h = vbaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
