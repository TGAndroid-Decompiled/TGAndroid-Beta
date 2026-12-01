package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class sjf {
    public static final Object g = new Object();
    public static sjf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile vd9 c;
    public final l25 d;
    public final short e;
    public final int f;

    public sjf(Context context, Looper looper) {
        off offVar = new off(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, offVar);
        Looper.getMainLooper();
        this.c = handler;
        this.d = l25.N();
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

    public final zt2 b(gdf gdfVar, x3e x3eVar, String str) {
        zt2 zt2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            qff qffVar = (qff) hashMap.get(gdfVar);
            if (qffVar == null) {
                qffVar = new qff(this, gdfVar);
                qffVar.a.put(x3eVar, x3eVar);
                zt2Var = qffVar.a(str);
                hashMap.put(gdfVar, qffVar);
            } else {
                this.c.removeMessages(0, gdfVar);
                if (!qffVar.a.containsKey(x3eVar)) {
                    qffVar.a.put(x3eVar, x3eVar);
                    byte b = qffVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            zt2Var = qffVar.a(str);
                        }
                    } else {
                        x3eVar.onServiceConnected(qffVar.f, qffVar.d);
                    }
                    zt2Var = null;
                } else {
                    String gdfVar2 = gdfVar.toString();
                    StringBuilder sb = new StringBuilder(gdfVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(gdfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (qffVar.c) {
                return zt2.f;
            }
            if (zt2Var == null) {
                zt2Var = new zt2(-1, null, null);
            }
            return zt2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        gdf gdfVar = new gdf(str, str2, z);
        x1f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            qff qffVar = (qff) hashMap.get(gdfVar);
            if (qffVar != null) {
                if (qffVar.a.containsKey(serviceConnection)) {
                    qffVar.a.remove(serviceConnection);
                    if (qffVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, gdfVar), this.e);
                    }
                } else {
                    String gdfVar2 = gdfVar.toString();
                    StringBuilder sb = new StringBuilder(gdfVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(gdfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String gdfVar3 = gdfVar.toString();
                StringBuilder sb2 = new StringBuilder(gdfVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(gdfVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
