package defpackage;

import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tlgen.TLMethod_messages_addPollAnswer;
import org.telegram.ui.TwoStepVerificationActivity;
public final class qoa implements RequestDelegate {
    public final byte a = 2;
    public final eqa b;
    public final Object c;
    public final fi7 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public qoa(eqa eqaVar, String str, List list, boolean z, fi7 fi7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, yx1 yx1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = eqaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = fi7Var;
        this.c = keyboardButtonProto;
        this.f = yx1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    @Override
    public final void run(final org.telegram.tgnet.TLObject r22, final org.telegram.tgnet.TLRPC.TL_error r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qoa.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public qoa(eqa eqaVar, TLMethod tLMethod, fi7 fi7Var, String str, qpa qpaVar, boolean z, qpa qpaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = eqaVar;
        this.c = tLMethod;
        this.d = fi7Var;
        this.e = str;
        this.f = qpaVar;
        this.g = z;
        this.h = qpaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public qoa(eqa eqaVar, TLMethod_messages_addPollAnswer tLMethod_messages_addPollAnswer, TLMethod tLMethod, fi7 fi7Var, String str, qpa qpaVar, boolean z, qpa qpaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = eqaVar;
        this.l = tLMethod_messages_addPollAnswer;
        this.c = tLMethod;
        this.d = fi7Var;
        this.e = str;
        this.f = qpaVar;
        this.g = z;
        this.h = qpaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
