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
public final class qna implements RequestDelegate {
    public final byte a = 2;
    public final epa b;
    public final Object c;
    public final qh7 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public qna(epa epaVar, String str, List list, boolean z, qh7 qh7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, wx1 wx1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = epaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = qh7Var;
        this.c = keyboardButtonProto;
        this.f = wx1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    @Override
    public final void run(final org.telegram.tgnet.TLObject r22, final org.telegram.tgnet.TLRPC.TL_error r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qna.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public qna(epa epaVar, TLMethod tLMethod, qh7 qh7Var, String str, qoa qoaVar, boolean z, qoa qoaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = epaVar;
        this.c = tLMethod;
        this.d = qh7Var;
        this.e = str;
        this.f = qoaVar;
        this.g = z;
        this.h = qoaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public qna(epa epaVar, TLMethod_messages_addPollAnswer tLMethod_messages_addPollAnswer, TLMethod tLMethod, qh7 qh7Var, String str, qoa qoaVar, boolean z, qoa qoaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = epaVar;
        this.l = tLMethod_messages_addPollAnswer;
        this.c = tLMethod;
        this.d = qh7Var;
        this.e = str;
        this.f = qoaVar;
        this.g = z;
        this.h = qoaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
