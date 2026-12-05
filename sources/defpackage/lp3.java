package defpackage;

import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class lp3 implements Runnable {
    public final byte a = 3;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public lp3(mp3 mp3Var, boolean z, float[] fArr, long j, int i) {
        this.e = mp3Var;
        this.d = z;
        this.f = fArr;
        this.c = j;
        this.b = i;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lp3.run():void");
    }

    public lp3(ak7 ak7Var, long j, List list, boolean z, int i) {
        this.e = ak7Var;
        this.c = j;
        this.f = list;
        this.d = z;
        this.b = i;
    }

    public lp3(ak7 ak7Var, boolean z, String str, long j, int i, String str2) {
        this.e = ak7Var;
        this.d = z;
        this.f = str;
        this.c = j;
        this.b = i;
    }

    public lp3(TLRPC.TL_error tL_error, boolean z, int i, long j, fkc fkcVar) {
        this.e = tL_error;
        this.d = z;
        this.b = i;
        this.c = j;
        this.f = fkcVar;
    }

    public lp3(LaunchActivity launchActivity, TLObject tLObject, int i, long j, boolean z) {
        this.e = launchActivity;
        this.f = tLObject;
        this.b = i;
        this.c = j;
        this.d = z;
    }
}
