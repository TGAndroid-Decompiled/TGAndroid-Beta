package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class msf {
    public static final Object g = new Object();
    public static msf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile yj9 c;
    public final d65 d;
    public final short e;
    public final int f;

    public msf(Context context, Looper looper) {
        iof iofVar = new iof(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, iofVar);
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

    public final kv2 b(amf amfVar, qce qceVar, String str) {
        kv2 kv2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            kof kofVar = (kof) hashMap.get(amfVar);
            if (kofVar == null) {
                kofVar = new kof(this, amfVar);
                kofVar.a.put(qceVar, qceVar);
                kv2Var = kofVar.a(str);
                hashMap.put(amfVar, kofVar);
            } else {
                this.c.removeMessages(0, amfVar);
                if (!kofVar.a.containsKey(qceVar)) {
                    kofVar.a.put(qceVar, qceVar);
                    byte b = kofVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            kv2Var = kofVar.a(str);
                        }
                    } else {
                        qceVar.onServiceConnected(kofVar.f, kofVar.d);
                    }
                    kv2Var = null;
                } else {
                    String amfVar2 = amfVar.toString();
                    StringBuilder sb = new StringBuilder(amfVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(amfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (kofVar.c) {
                return kv2.f;
            }
            if (kv2Var == null) {
                kv2Var = new kv2(-1, null, null);
            }
            return kv2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        amf amfVar = new amf(str, str2, z);
        saf.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            kof kofVar = (kof) hashMap.get(amfVar);
            if (kofVar != null) {
                if (kofVar.a.containsKey(serviceConnection)) {
                    kofVar.a.remove(serviceConnection);
                    if (kofVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, amfVar), this.e);
                    }
                } else {
                    String amfVar2 = amfVar.toString();
                    StringBuilder sb = new StringBuilder(amfVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(amfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String amfVar3 = amfVar.toString();
                StringBuilder sb2 = new StringBuilder(amfVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(amfVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
