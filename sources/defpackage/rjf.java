package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class rjf {
    public static final Object g = new Object();
    public static rjf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile ud9 c;
    public final m25 d;
    public final short e;
    public final int f;

    public rjf(Context context, Looper looper) {
        nff nffVar = new nff(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, nffVar);
        Looper.getMainLooper();
        this.c = handler;
        this.d = m25.N();
        this.e = (short) 5000;
        this.f = 300000;
    }

    public static HandlerThread a() {
        synchronized (g) {
            HandlerThread handlerThread = i;
            if (handlerThread != null) {
                return handlerThread;
            }
            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
            i = handlerThread2;
            handlerThread2.start();
            return i;
        }
    }

    public final zt2 b(fdf fdfVar, w3e w3eVar, String str) {
        zt2 zt2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            pff pffVar = (pff) hashMap.get(fdfVar);
            if (pffVar == null) {
                pffVar = new pff(this, fdfVar);
                pffVar.a.put(w3eVar, w3eVar);
                zt2Var = pffVar.a(str);
                hashMap.put(fdfVar, pffVar);
            } else {
                this.c.removeMessages(0, fdfVar);
                if (!pffVar.a.containsKey(w3eVar)) {
                    pffVar.a.put(w3eVar, w3eVar);
                    byte b = pffVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            zt2Var = pffVar.a(str);
                        }
                    } else {
                        w3eVar.onServiceConnected(pffVar.f, pffVar.d);
                    }
                    zt2Var = null;
                } else {
                    String fdfVar2 = fdfVar.toString();
                    StringBuilder sb = new StringBuilder(fdfVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(fdfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (pffVar.c) {
                return zt2.f;
            }
            if (zt2Var == null) {
                zt2Var = new zt2(-1, null, null);
            }
            return zt2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        fdf fdfVar = new fdf(str, str2, z);
        w1f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            pff pffVar = (pff) hashMap.get(fdfVar);
            if (pffVar != null) {
                if (pffVar.a.containsKey(serviceConnection)) {
                    pffVar.a.remove(serviceConnection);
                    if (pffVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, fdfVar), this.e);
                    }
                } else {
                    String fdfVar2 = fdfVar.toString();
                    StringBuilder sb = new StringBuilder(fdfVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(fdfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String fdfVar3 = fdfVar.toString();
                StringBuilder sb2 = new StringBuilder(fdfVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(fdfVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
