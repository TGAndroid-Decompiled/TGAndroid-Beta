package defpackage;

import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;
public final class fp3 implements Runnable {
    public final byte a = 0;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public fp3(ip3 ip3Var, boolean z, float[] fArr, long j, int i) {
        this.e = ip3Var;
        this.d = z;
        this.f = fArr;
        this.c = j;
        this.b = i;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fp3.run():void");
    }

    public fp3(wi7 wi7Var, long j, List list, boolean z, int i) {
        this.e = wi7Var;
        this.c = j;
        this.f = list;
        this.d = z;
        this.b = i;
    }

    public fp3(wi7 wi7Var, boolean z, String str, long j, int i, String str2) {
        this.e = wi7Var;
        this.d = z;
        this.f = str;
        this.c = j;
        this.b = i;
    }

    public fp3(jxb jxbVar, boolean z, int i, long j, yjf yjfVar) {
        this.e = jxbVar;
        this.d = z;
        this.b = i;
        this.c = j;
        this.f = yjfVar;
    }

    public fp3(LaunchActivity launchActivity, TLObject tLObject, int i, long j, boolean z) {
        this.e = launchActivity;
        this.f = tLObject;
        this.b = i;
        this.c = j;
        this.d = z;
    }
}
