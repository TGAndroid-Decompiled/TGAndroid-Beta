package defpackage;

import android.net.Uri;
public final class hl implements Runnable {
    public final byte a;
    public final jl b;

    public hl(jl jlVar, byte b) {
        this.a = b;
        this.b = jlVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jl jlVar = this.b;
        switch (b) {
            case 0:
                jlVar.a.unregisterReceiver(jlVar.d);
                return;
            case 1:
                jlVar.a();
                return;
            default:
                Uri uri = jl.g;
                jlVar.b();
                return;
        }
    }
}
