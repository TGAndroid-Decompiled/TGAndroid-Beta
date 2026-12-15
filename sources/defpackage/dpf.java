package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class dpf {
    public static final Object g = new Object();
    public static dpf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile di9 c;
    public final pv2 d;
    public final short e;
    public final int f;

    public dpf(Context context, Looper looper) {
        zkf zkfVar = new zkf(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, zkfVar);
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

    public final mv2 b(rif rifVar, i9e i9eVar, String str) {
        mv2 mv2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            blf blfVar = (blf) hashMap.get(rifVar);
            if (blfVar == null) {
                blfVar = new blf(this, rifVar);
                blfVar.a.put(i9eVar, i9eVar);
                mv2Var = blfVar.a(str);
                hashMap.put(rifVar, blfVar);
            } else {
                this.c.removeMessages(0, rifVar);
                if (!blfVar.a.containsKey(i9eVar)) {
                    blfVar.a.put(i9eVar, i9eVar);
                    byte b = blfVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            mv2Var = blfVar.a(str);
                        }
                    } else {
                        i9eVar.onServiceConnected(blfVar.f, blfVar.d);
                    }
                    mv2Var = null;
                } else {
                    String rifVar2 = rifVar.toString();
                    StringBuilder sb = new StringBuilder(rifVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(rifVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (blfVar.c) {
                return mv2.f;
            }
            if (mv2Var == null) {
                mv2Var = new mv2(-1, null, null);
            }
            return mv2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        rif rifVar = new rif(str, str2, z);
        n7f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            blf blfVar = (blf) hashMap.get(rifVar);
            if (blfVar != null) {
                if (blfVar.a.containsKey(serviceConnection)) {
                    blfVar.a.remove(serviceConnection);
                    if (blfVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, rifVar), this.e);
                    }
                } else {
                    String rifVar2 = rifVar.toString();
                    StringBuilder sb = new StringBuilder(rifVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(rifVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String rifVar3 = rifVar.toString();
                StringBuilder sb2 = new StringBuilder(rifVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(rifVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
