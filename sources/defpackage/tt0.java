package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class tt0 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public tt0(int i, TLRPC.TL_error tL_error, iu0 iu0Var, p5c p5cVar, TwoStepVerificationActivity twoStepVerificationActivity, v00 v00Var, e eVar, long j) {
        this.b = i;
        this.d = tL_error;
        this.e = iu0Var;
        this.f = p5cVar;
        this.h = twoStepVerificationActivity;
        this.n = v00Var;
        this.r = eVar;
        this.c = j;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tt0.run():void");
    }

    public tt0(ne neVar, int i, String str, g6c g6cVar, b6c b6cVar, byte[] bArr, byte[] bArr2, long j) {
        this.d = neVar;
        this.b = i;
        this.e = str;
        this.f = g6cVar;
        this.h = b6cVar;
        this.n = bArr;
        this.r = bArr2;
        this.c = j;
    }

    public tt0(TLObject tLObject, int i, ze zeVar, Context context, long j, ule uleVar, sv0 sv0Var, p pVar) {
        this.d = tLObject;
        this.b = i;
        this.e = zeVar;
        this.f = context;
        this.c = j;
        this.h = uleVar;
        this.n = sv0Var;
        this.r = pVar;
    }

    public tt0(TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, iu0 iu0Var, v00 v00Var, int i) {
        this.e = tL_error;
        this.d = tLObject;
        this.f = twoStepVerificationActivity;
        this.h = eVar;
        this.c = j;
        this.n = iu0Var;
        this.r = v00Var;
        this.b = i;
    }

    public tt0(LaunchActivity launchActivity, TLObject tLObject, int i, String str, String str2, k2d k2dVar, String str3, long j) {
        this.e = launchActivity;
        this.d = tLObject;
        this.b = i;
        this.f = str;
        this.h = str2;
        this.n = k2dVar;
        this.r = str3;
        this.c = j;
    }
}
