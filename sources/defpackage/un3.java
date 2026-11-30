package defpackage;

import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;
public final class un3 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public un3(vn3 vn3Var, boolean z, float[] fArr, long j, int i) {
        this.e = vn3Var;
        this.d = z;
        this.f = fArr;
        this.c = j;
        this.b = i;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un3.run():void");
    }

    public un3(rg7 rg7Var, long j, List list, boolean z, int i) {
        this.e = rg7Var;
        this.c = j;
        this.f = list;
        this.d = z;
        this.b = i;
    }

    public un3(rg7 rg7Var, boolean z, String str, long j, int i, String str2) {
        this.e = rg7Var;
        this.d = z;
        this.f = str;
        this.c = j;
        this.b = i;
    }

    public un3(LaunchActivity launchActivity, TLObject tLObject, int i, long j, boolean z) {
        this.e = launchActivity;
        this.f = tLObject;
        this.b = i;
        this.c = j;
        this.d = z;
    }
}
