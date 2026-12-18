package defpackage;

import android.content.Context;
public final class ncd extends ucd {
    public final pcd H;

    public ncd(pcd pcdVar, Context context, lcd lcdVar) {
        super(context, lcdVar, 2);
        this.H = pcdVar;
    }

    @Override
    public final void a() {
        this.H.s = true;
    }
}
