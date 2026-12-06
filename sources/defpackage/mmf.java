package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class mmf {
    public static final Object g = new Object();
    public static mmf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile ag9 c;
    public final zu2 d;
    public final short e;
    public final int f;

    public mmf(Context context, Looper looper) {
        iif iifVar = new iif(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, iifVar);
        Looper.getMainLooper();
        this.c = handler;
        this.d = zu2.a();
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

    public final wu2 b(agf agfVar, q6e q6eVar, String str) {
        wu2 wu2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            kif kifVar = (kif) hashMap.get(agfVar);
            if (kifVar == null) {
                kifVar = new kif(this, agfVar);
                kifVar.a.put(q6eVar, q6eVar);
                wu2Var = kifVar.a(str);
                hashMap.put(agfVar, kifVar);
            } else {
                this.c.removeMessages(0, agfVar);
                if (!kifVar.a.containsKey(q6eVar)) {
                    kifVar.a.put(q6eVar, q6eVar);
                    byte b = kifVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            wu2Var = kifVar.a(str);
                        }
                    } else {
                        q6eVar.onServiceConnected(kifVar.f, kifVar.d);
                    }
                    wu2Var = null;
                } else {
                    String agfVar2 = agfVar.toString();
                    StringBuilder sb = new StringBuilder(agfVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(agfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (kifVar.c) {
                return wu2.f;
            }
            if (wu2Var == null) {
                wu2Var = new wu2(-1, null, null);
            }
            return wu2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        agf agfVar = new agf(str, str2, z);
        r4f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            kif kifVar = (kif) hashMap.get(agfVar);
            if (kifVar != null) {
                if (kifVar.a.containsKey(serviceConnection)) {
                    kifVar.a.remove(serviceConnection);
                    if (kifVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, agfVar), this.e);
                    }
                } else {
                    String agfVar2 = agfVar.toString();
                    StringBuilder sb = new StringBuilder(agfVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(agfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String agfVar3 = agfVar.toString();
                StringBuilder sb2 = new StringBuilder(agfVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(agfVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
