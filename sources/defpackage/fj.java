package defpackage;

import android.net.Uri;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class fj implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public fj(int i, qi0 qi0Var, e eVar, rcd rcdVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = qi0Var;
        this.e = eVar;
        this.d = rcdVar;
    }

    @Override
    public final void run(org.telegram.tgnet.TLObject r21, org.telegram.tgnet.TLRPC.TL_error r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public fj(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public fj(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public fj(LaunchActivity launchActivity, Uri uri, int i, df dfVar) {
        this.a = (byte) 4;
        this.c = launchActivity;
        this.e = uri;
        this.b = i;
        this.d = dfVar;
    }
}
