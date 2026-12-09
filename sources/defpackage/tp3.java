package defpackage;

import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class tp3 implements Runnable {
    public final byte a = 3;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public tp3(up3 up3Var, boolean z, float[] fArr, long j, int i) {
        this.e = up3Var;
        this.d = z;
        this.f = fArr;
        this.c = j;
        this.b = i;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tp3.run():void");
    }

    public tp3(ml7 ml7Var, long j, List list, boolean z, int i) {
        this.e = ml7Var;
        this.c = j;
        this.f = list;
        this.d = z;
        this.b = i;
    }

    public tp3(ml7 ml7Var, boolean z, String str, long j, int i, String str2) {
        this.e = ml7Var;
        this.d = z;
        this.f = str;
        this.c = j;
        this.b = i;
    }

    public tp3(TLRPC.TL_error tL_error, boolean z, int i, long j, glc glcVar) {
        this.e = tL_error;
        this.d = z;
        this.b = i;
        this.c = j;
        this.f = glcVar;
    }

    public tp3(LaunchActivity launchActivity, TLObject tLObject, int i, long j, boolean z) {
        this.e = launchActivity;
        this.f = tLObject;
        this.b = i;
        this.c = j;
        this.d = z;
    }
}
