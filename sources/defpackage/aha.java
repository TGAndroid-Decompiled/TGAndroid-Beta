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
public final class aha implements RequestDelegate {
    public final byte a = 2;
    public final pia b;
    public final Object c;
    public final fc7 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public aha(pia piaVar, String str, List list, boolean z, fc7 fc7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, zv1 zv1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = piaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = fc7Var;
        this.c = keyboardButtonProto;
        this.f = zv1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    @Override
    public final void run(final org.telegram.tgnet.TLObject r22, final org.telegram.tgnet.TLRPC.TL_error r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aha.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public aha(pia piaVar, TLMethod tLMethod, fc7 fc7Var, String str, bia biaVar, boolean z, bia biaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = piaVar;
        this.c = tLMethod;
        this.d = fc7Var;
        this.e = str;
        this.f = biaVar;
        this.g = z;
        this.h = biaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public aha(pia piaVar, TLMethod_messages_addPollAnswer tLMethod_messages_addPollAnswer, TLMethod tLMethod, fc7 fc7Var, String str, bia biaVar, boolean z, bia biaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = piaVar;
        this.l = tLMethod_messages_addPollAnswer;
        this.c = tLMethod;
        this.d = fc7Var;
        this.e = str;
        this.f = biaVar;
        this.g = z;
        this.h = biaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
