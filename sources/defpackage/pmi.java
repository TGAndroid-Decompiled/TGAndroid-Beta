package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class pmi {
    public static final Object g = new Object();
    public static pmi h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile od9 c;
    public final jt2 d;
    public final short e;
    public final int f;

    public pmi(Context context, Looper looper) {
        nii niiVar = new nii(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, niiVar);
        Looper.getMainLooper();
        this.c = handler;
        this.d = jt2.m();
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

    public final gt2 b(fgi fgiVar, z6h z6hVar, String str) {
        gt2 gt2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            pii piiVar = (pii) hashMap.get(fgiVar);
            if (piiVar == null) {
                piiVar = new pii(this, fgiVar);
                piiVar.a.put(z6hVar, z6hVar);
                gt2Var = piiVar.a(str);
                hashMap.put(fgiVar, piiVar);
            } else {
                this.c.removeMessages(0, fgiVar);
                if (!piiVar.a.containsKey(z6hVar)) {
                    piiVar.a.put(z6hVar, z6hVar);
                    byte b = piiVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            gt2Var = piiVar.a(str);
                        }
                    } else {
                        z6hVar.onServiceConnected(piiVar.f, piiVar.d);
                    }
                    gt2Var = null;
                } else {
                    String fgiVar2 = fgiVar.toString();
                    StringBuilder sb = new StringBuilder(fgiVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(fgiVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (piiVar.c) {
                return gt2.f;
            }
            if (gt2Var == null) {
                gt2Var = new gt2(-1, null, null);
            }
            return gt2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        fgi fgiVar = new fgi(str, str2, z);
        z6i.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            pii piiVar = (pii) hashMap.get(fgiVar);
            if (piiVar != null) {
                if (piiVar.a.containsKey(serviceConnection)) {
                    piiVar.a.remove(serviceConnection);
                    if (piiVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, fgiVar), this.e);
                    }
                } else {
                    String fgiVar2 = fgiVar.toString();
                    StringBuilder sb = new StringBuilder(fgiVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(fgiVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String fgiVar3 = fgiVar.toString();
                StringBuilder sb2 = new StringBuilder(fgiVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(fgiVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
