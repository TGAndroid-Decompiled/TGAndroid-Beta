package defpackage;

import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ioa implements RequestDelegate {
    public final byte a = 2;
    public final wpa b;
    public final Object c;
    public final vh7 d;
    public final String e;
    public final Object f;
    public final boolean g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final boolean k;
    public final Object l;

    public ioa(wpa wpaVar, m3d m3dVar, TLMethod tLMethod, vh7 vh7Var, String str, ipa ipaVar, boolean z, ipa ipaVar2, Object obj, HashMap hashMap, boolean z2) {
        this.b = wpaVar;
        this.l = m3dVar;
        this.c = tLMethod;
        this.d = vh7Var;
        this.e = str;
        this.f = ipaVar;
        this.g = z;
        this.h = ipaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
    }

    @Override
    public final void run(final org.telegram.tgnet.TLObject r22, final org.telegram.tgnet.TLRPC.TL_error r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ioa.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public ioa(wpa wpaVar, String str, List list, boolean z, vh7 vh7Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto, rx1 rx1Var, TwoStepVerificationActivity twoStepVerificationActivity, TLObject[] tLObjectArr, d4c d4cVar, boolean z2) {
        this.b = wpaVar;
        this.e = str;
        this.l = list;
        this.g = z;
        this.d = vh7Var;
        this.c = keyboardButtonProto;
        this.f = rx1Var;
        this.h = twoStepVerificationActivity;
        this.i = tLObjectArr;
        this.j = d4cVar;
        this.k = z2;
    }

    public ioa(wpa wpaVar, TLMethod tLMethod, vh7 vh7Var, String str, ipa ipaVar, boolean z, ipa ipaVar2, Object obj, HashMap hashMap, boolean z2, TLRPC.Message message) {
        this.b = wpaVar;
        this.c = tLMethod;
        this.d = vh7Var;
        this.e = str;
        this.f = ipaVar;
        this.g = z;
        this.h = ipaVar2;
        this.i = obj;
        this.j = hashMap;
        this.k = z2;
        this.l = message;
    }
}
