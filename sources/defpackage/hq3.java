package defpackage;

import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class hq3 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public hq3(iq3 iq3Var, boolean z, float[] fArr, long j, int i) {
        this.e = iq3Var;
        this.d = z;
        this.f = fArr;
        this.c = j;
        this.b = i;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq3.run():void");
    }

    public hq3(zl7 zl7Var, long j, List list, boolean z, int i) {
        this.e = zl7Var;
        this.c = j;
        this.f = list;
        this.d = z;
        this.b = i;
    }

    public hq3(zl7 zl7Var, boolean z, String str, long j, int i, String str2) {
        this.e = zl7Var;
        this.d = z;
        this.f = str;
        this.c = j;
        this.b = i;
    }

    public hq3(TLRPC.TL_error tL_error, boolean z, int i, long j, xmc xmcVar) {
        this.e = tL_error;
        this.d = z;
        this.b = i;
        this.c = j;
        this.f = xmcVar;
    }

    public hq3(LaunchActivity launchActivity, TLObject tLObject, int i, long j, boolean z) {
        this.e = launchActivity;
        this.f = tLObject;
        this.b = i;
        this.c = j;
        this.d = z;
    }
}
