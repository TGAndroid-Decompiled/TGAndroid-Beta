package defpackage;

import android.util.Log;
public final class s7d implements Runnable {
    public final byte a;
    public final Object b;

    public s7d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7d t7dVar = (t7d) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + t7dVar.a.getAction() + " finishing.");
                t7dVar.b.trySetResult(null);
                return;
            default:
                nca ncaVar = (nca) obj;
                ((uv9) ncaVar.d).f(new dxb(ncaVar, (byte) 27));
                return;
        }
    }
}
