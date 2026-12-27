package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ru0 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public ru0(int i, TLRPC.TL_error tL_error, iv0 iv0Var, d4c d4cVar, TwoStepVerificationActivity twoStepVerificationActivity, k10 k10Var, e eVar, long j) {
        this.b = i;
        this.d = tL_error;
        this.e = iv0Var;
        this.f = d4cVar;
        this.h = twoStepVerificationActivity;
        this.n = k10Var;
        this.r = eVar;
        this.c = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ru0.run():void");
    }

    public ru0(xy5 xy5Var, int i, String str, TLRPC.InputFile inputFile, TLRPC.InputEncryptedFile inputEncryptedFile, byte[] bArr, byte[] bArr2, long j) {
        this.d = xy5Var;
        this.b = i;
        this.e = str;
        this.f = inputFile;
        this.h = inputEncryptedFile;
        this.n = bArr;
        this.r = bArr2;
        this.c = j;
    }

    public ru0(TLObject tLObject, int i, df dfVar, Context context, long j, krd krdVar, sw0 sw0Var, o oVar) {
        this.d = tLObject;
        this.b = i;
        this.e = dfVar;
        this.f = context;
        this.c = j;
        this.h = krdVar;
        this.n = sw0Var;
        this.r = oVar;
    }

    public ru0(TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, iv0 iv0Var, k10 k10Var, int i) {
        this.e = tL_error;
        this.d = tLObject;
        this.f = twoStepVerificationActivity;
        this.h = eVar;
        this.c = j;
        this.n = iv0Var;
        this.r = k10Var;
        this.b = i;
    }

    public ru0(LaunchActivity launchActivity, TLObject tLObject, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.e = launchActivity;
        this.d = tLObject;
        this.b = i;
        this.f = str;
        this.h = str2;
        this.n = user;
        this.r = str3;
        this.c = j;
    }
}
