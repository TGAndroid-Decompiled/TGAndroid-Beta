package defpackage;

import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.TwoStepVerificationActivity;
public final class nfa implements RequestDelegate {
    public final byte a = 2;
    public final tga b;
    public final Object c;
    public final db7 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public nfa(tga tgaVar, String str, List list, boolean z, db7 db7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, gw1 gw1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, boolean z2) {
        this.b = tgaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = db7Var;
        this.c = keyboardButtonProto;
        this.f = gw1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = tL_inputCheckPasswordSRP;
        this.k = z2;
    }

    @Override
    public final void run(final org.telegram.tgnet.TLObject r21, final org.telegram.tgnet.TLRPC.TL_error r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nfa.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public nfa(tga tgaVar, TLObject tLObject, db7 db7Var, String str, fga fgaVar, boolean z, fga fgaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = tgaVar;
        this.c = tLObject;
        this.d = db7Var;
        this.e = str;
        this.f = fgaVar;
        this.g = z;
        this.h = fgaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }

    public nfa(tga tgaVar, TLRPC.TL_messages_addPollAnswer tL_messages_addPollAnswer, TLObject tLObject, db7 db7Var, String str, fga fgaVar, boolean z, fga fgaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = tgaVar;
        this.l = tL_messages_addPollAnswer;
        this.c = tLObject;
        this.d = db7Var;
        this.e = str;
        this.f = fgaVar;
        this.g = z;
        this.h = fgaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }
}
