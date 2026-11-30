package defpackage;

import android.util.Log;
public final class snc implements Runnable {
    public final byte a;
    public final Object b;

    public snc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        a6d a6dVar = (a6d) this.b;
        Log.w("FirebaseMessaging", "Service took too long to process intent: " + a6dVar.a.getAction() + " finishing.");
        a6dVar.b.trySetResult(null);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.snc.run():void");
    }
}
