package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class bt0 implements Runnable {
    public final byte a = 2;
    public final Object b;
    public final long c;
    public final int d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public bt0(int i, TLRPC.TL_error tL_error, rt0 rt0Var, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, vz vzVar, e eVar, long j) {
        this.d = i;
        this.b = tL_error;
        this.e = rt0Var;
        this.f = tL_inputCheckPasswordSRP;
        this.h = twoStepVerificationActivity;
        this.n = vzVar;
        this.r = eVar;
        this.c = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bt0.run():void");
    }

    public bt0(mo5 mo5Var, int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.b = mo5Var;
        this.d = i;
        this.e = str;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.c = j;
    }

    public bt0(TLObject tLObject, int i, ie ieVar, Context context, long j, wqb wqbVar, bv0 bv0Var, p pVar) {
        this.b = tLObject;
        this.d = i;
        this.e = ieVar;
        this.f = context;
        this.c = j;
        this.h = wqbVar;
        this.n = bv0Var;
        this.r = pVar;
    }

    public bt0(TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, rt0 rt0Var, vz vzVar, int i) {
        this.e = tL_error;
        this.b = tLObject;
        this.f = twoStepVerificationActivity;
        this.h = eVar;
        this.c = j;
        this.n = rt0Var;
        this.r = vzVar;
        this.d = i;
    }

    public bt0(LaunchActivity launchActivity, TLObject tLObject, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.e = launchActivity;
        this.b = tLObject;
        this.d = i;
        this.f = str;
        this.h = str2;
        this.n = user;
        this.r = str3;
        this.c = j;
    }
}
