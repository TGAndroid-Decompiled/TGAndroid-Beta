package defpackage;

import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.TwoStepVerificationActivity;
public final class d9a implements RequestDelegate {
    public final byte a = 2;
    public final jaa b;
    public final Object c;
    public final s67 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public d9a(jaa jaaVar, String str, List list, boolean z, s67 s67Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, zv1 zv1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = jaaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = s67Var;
        this.c = keyboardButtonProto;
        this.f = zv1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    @Override
    public final void run(final org.telegram.tgnet.TLObject r21, final org.telegram.tgnet.TLRPC.TL_error r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d9a.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public d9a(jaa jaaVar, TLObject tLObject, s67 s67Var, String str, v9a v9aVar, boolean z, v9a v9aVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = jaaVar;
        this.c = tLObject;
        this.d = s67Var;
        this.e = str;
        this.f = v9aVar;
        this.g = z;
        this.h = v9aVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public d9a(jaa jaaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, s67 s67Var, String str, v9a v9aVar, boolean z, v9a v9aVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = jaaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = s67Var;
        this.e = str;
        this.f = v9aVar;
        this.g = z;
        this.h = v9aVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
