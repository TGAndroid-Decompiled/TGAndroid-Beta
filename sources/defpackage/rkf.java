package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class rkf {
    public static final Object g = new Object();
    public static rkf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile ke9 c;
    public final uu2 d;
    public final short e;
    public final int f;

    public rkf(Context context, Looper looper) {
        ngf ngfVar = new ngf(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, ngfVar);
        Looper.getMainLooper();
        this.c = handler;
        this.d = uu2.H();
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

    public final ru2 b(fef fefVar, v4e v4eVar, String str) {
        ru2 ru2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            pgf pgfVar = (pgf) hashMap.get(fefVar);
            if (pgfVar == null) {
                pgfVar = new pgf(this, fefVar);
                pgfVar.a.put(v4eVar, v4eVar);
                ru2Var = pgfVar.a(str);
                hashMap.put(fefVar, pgfVar);
            } else {
                this.c.removeMessages(0, fefVar);
                if (!pgfVar.a.containsKey(v4eVar)) {
                    pgfVar.a.put(v4eVar, v4eVar);
                    byte b = pgfVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            ru2Var = pgfVar.a(str);
                        }
                    } else {
                        v4eVar.onServiceConnected(pgfVar.f, pgfVar.d);
                    }
                    ru2Var = null;
                } else {
                    String fefVar2 = fefVar.toString();
                    StringBuilder sb = new StringBuilder(fefVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(fefVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (pgfVar.c) {
                return ru2.f;
            }
            if (ru2Var == null) {
                ru2Var = new ru2(-1, null, null);
            }
            return ru2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        fef fefVar = new fef(str, str2, z);
        u2f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            pgf pgfVar = (pgf) hashMap.get(fefVar);
            if (pgfVar != null) {
                if (pgfVar.a.containsKey(serviceConnection)) {
                    pgfVar.a.remove(serviceConnection);
                    if (pgfVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, fefVar), this.e);
                    }
                } else {
                    String fefVar2 = fefVar.toString();
                    StringBuilder sb = new StringBuilder(fefVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(fefVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String fefVar3 = fefVar.toString();
                StringBuilder sb2 = new StringBuilder(fefVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(fefVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
