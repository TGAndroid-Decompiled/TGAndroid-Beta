package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class bpf {
    public static final Object g = new Object();
    public static bpf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile bi9 c;
    public final pv2 d;
    public final short e;
    public final int f;

    public bpf(Context context, Looper looper) {
        xkf xkfVar = new xkf(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, xkfVar);
        Looper.getMainLooper();
        this.c = handler;
        this.d = pv2.R();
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

    public final mv2 b(pif pifVar, g9e g9eVar, String str) {
        mv2 mv2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            zkf zkfVar = (zkf) hashMap.get(pifVar);
            if (zkfVar == null) {
                zkfVar = new zkf(this, pifVar);
                zkfVar.a.put(g9eVar, g9eVar);
                mv2Var = zkfVar.a(str);
                hashMap.put(pifVar, zkfVar);
            } else {
                this.c.removeMessages(0, pifVar);
                if (!zkfVar.a.containsKey(g9eVar)) {
                    zkfVar.a.put(g9eVar, g9eVar);
                    byte b = zkfVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            mv2Var = zkfVar.a(str);
                        }
                    } else {
                        g9eVar.onServiceConnected(zkfVar.f, zkfVar.d);
                    }
                    mv2Var = null;
                } else {
                    String pifVar2 = pifVar.toString();
                    StringBuilder sb = new StringBuilder(pifVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(pifVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (zkfVar.c) {
                return mv2.f;
            }
            if (mv2Var == null) {
                mv2Var = new mv2(-1, null, null);
            }
            return mv2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        pif pifVar = new pif(str, str2, z);
        l7f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            zkf zkfVar = (zkf) hashMap.get(pifVar);
            if (zkfVar != null) {
                if (zkfVar.a.containsKey(serviceConnection)) {
                    zkfVar.a.remove(serviceConnection);
                    if (zkfVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, pifVar), this.e);
                    }
                } else {
                    String pifVar2 = pifVar.toString();
                    StringBuilder sb = new StringBuilder(pifVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(pifVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String pifVar3 = pifVar.toString();
                StringBuilder sb2 = new StringBuilder(pifVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(pifVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
