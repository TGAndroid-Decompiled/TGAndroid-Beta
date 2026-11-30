package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class pif {
    public static final Object g = new Object();
    public static pif h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile qc9 c;
    public final o15 d;
    public final short e;
    public final int f;

    public pif(Context context, Looper looper) {
        lef lefVar = new lef(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, lefVar);
        Looper.getMainLooper();
        this.c = handler;
        this.d = o15.F();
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

    public final gt2 b(dcf dcfVar, t2e t2eVar, String str) {
        gt2 gt2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            nef nefVar = (nef) hashMap.get(dcfVar);
            if (nefVar == null) {
                nefVar = new nef(this, dcfVar);
                nefVar.a.put(t2eVar, t2eVar);
                gt2Var = nefVar.a(str);
                hashMap.put(dcfVar, nefVar);
            } else {
                this.c.removeMessages(0, dcfVar);
                if (!nefVar.a.containsKey(t2eVar)) {
                    nefVar.a.put(t2eVar, t2eVar);
                    byte b = nefVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            gt2Var = nefVar.a(str);
                        }
                    } else {
                        t2eVar.onServiceConnected(nefVar.f, nefVar.d);
                    }
                    gt2Var = null;
                } else {
                    String dcfVar2 = dcfVar.toString();
                    StringBuilder sb = new StringBuilder(dcfVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(dcfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (nefVar.c) {
                return gt2.f;
            }
            if (gt2Var == null) {
                gt2Var = new gt2(-1, null, null);
            }
            return gt2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        dcf dcfVar = new dcf(str, str2, z);
        r0f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            nef nefVar = (nef) hashMap.get(dcfVar);
            if (nefVar != null) {
                if (nefVar.a.containsKey(serviceConnection)) {
                    nefVar.a.remove(serviceConnection);
                    if (nefVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, dcfVar), this.e);
                    }
                } else {
                    String dcfVar2 = dcfVar.toString();
                    StringBuilder sb = new StringBuilder(dcfVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(dcfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String dcfVar3 = dcfVar.toString();
                StringBuilder sb2 = new StringBuilder(dcfVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(dcfVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
