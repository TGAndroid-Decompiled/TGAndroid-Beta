package defpackage;

import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class au3 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public au3(cu3 cu3Var, boolean z, float[] fArr, long j, int i) {
        this.e = cu3Var;
        this.d = z;
        this.f = fArr;
        this.c = j;
        this.b = i;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au3.run():void");
    }

    public au3(qs7 qs7Var, long j, List list, boolean z, int i) {
        this.e = qs7Var;
        this.c = j;
        this.f = list;
        this.d = z;
        this.b = i;
    }

    public au3(qs7 qs7Var, boolean z, String str, long j, int i, String str2) {
        this.e = qs7Var;
        this.d = z;
        this.f = str;
        this.c = j;
        this.b = i;
    }

    public au3(TLRPC.TL_error tL_error, boolean z, int i, long j, cxc cxcVar) {
        this.e = tL_error;
        this.d = z;
        this.b = i;
        this.c = j;
        this.f = cxcVar;
    }

    public au3(LaunchActivity launchActivity, TLObject tLObject, int i, long j, boolean z) {
        this.e = launchActivity;
        this.f = tLObject;
        this.b = i;
        this.c = j;
        this.d = z;
    }
}
