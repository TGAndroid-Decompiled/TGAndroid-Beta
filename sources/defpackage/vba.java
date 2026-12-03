package defpackage;

import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.TwoStepVerificationActivity;
public final class vba implements RequestDelegate {
    public final byte a = 2;
    public final cda b;
    public final Object c;
    public final s87 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public vba(cda cdaVar, String str, List list, boolean z, s87 s87Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, bw1 bw1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = cdaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = s87Var;
        this.c = keyboardButtonProto;
        this.f = bw1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    @Override
    public final void run(final org.telegram.tgnet.TLObject r21, final org.telegram.tgnet.TLRPC.TL_error r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vba.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public vba(cda cdaVar, TLObject tLObject, s87 s87Var, String str, oca ocaVar, boolean z, oca ocaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = cdaVar;
        this.c = tLObject;
        this.d = s87Var;
        this.e = str;
        this.f = ocaVar;
        this.g = z;
        this.h = ocaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public vba(cda cdaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, s87 s87Var, String str, oca ocaVar, boolean z, oca ocaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = cdaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = s87Var;
        this.e = str;
        this.f = ocaVar;
        this.g = z;
        this.h = ocaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
