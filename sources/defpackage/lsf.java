package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class lsf {
    public static final Object g = new Object();
    public static lsf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile yj9 c;
    public final d65 d;
    public final short e;
    public final int f;

    public lsf(Context context, Looper looper) {
        hof hofVar = new hof(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, hofVar);
        Looper.getMainLooper();
        this.c = handler;
        this.d = d65.w();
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

    public final kv2 b(zlf zlfVar, qce qceVar, String str) {
        kv2 kv2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            jof jofVar = (jof) hashMap.get(zlfVar);
            if (jofVar == null) {
                jofVar = new jof(this, zlfVar);
                jofVar.a.put(qceVar, qceVar);
                kv2Var = jofVar.a(str);
                hashMap.put(zlfVar, jofVar);
            } else {
                this.c.removeMessages(0, zlfVar);
                if (!jofVar.a.containsKey(qceVar)) {
                    jofVar.a.put(qceVar, qceVar);
                    byte b = jofVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            kv2Var = jofVar.a(str);
                        }
                    } else {
                        qceVar.onServiceConnected(jofVar.f, jofVar.d);
                    }
                    kv2Var = null;
                } else {
                    String zlfVar2 = zlfVar.toString();
                    StringBuilder sb = new StringBuilder(zlfVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(zlfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (jofVar.c) {
                return kv2.f;
            }
            if (kv2Var == null) {
                kv2Var = new kv2(-1, null, null);
            }
            return kv2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        zlf zlfVar = new zlf(str, str2, z);
        raf.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            jof jofVar = (jof) hashMap.get(zlfVar);
            if (jofVar != null) {
                if (jofVar.a.containsKey(serviceConnection)) {
                    jofVar.a.remove(serviceConnection);
                    if (jofVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, zlfVar), this.e);
                    }
                } else {
                    String zlfVar2 = zlfVar.toString();
                    StringBuilder sb = new StringBuilder(zlfVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(zlfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String zlfVar3 = zlfVar.toString();
                StringBuilder sb2 = new StringBuilder(zlfVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(zlfVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
