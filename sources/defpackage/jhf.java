package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class jhf {
    public static final Object g = new Object();
    public static jhf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile tb9 c;
    public final p15 d;
    public final short e;
    public final int f;

    public jhf(Context context, Looper looper) {
        fdf fdfVar = new fdf(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, fdfVar);
        Looper.getMainLooper();
        this.c = handler;
        this.d = p15.F();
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

    public final cu2 b(xaf xafVar, n1e n1eVar, String str) {
        cu2 cu2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            hdf hdfVar = (hdf) hashMap.get(xafVar);
            if (hdfVar == null) {
                hdfVar = new hdf(this, xafVar);
                hdfVar.a.put(n1eVar, n1eVar);
                cu2Var = hdfVar.a(str);
                hashMap.put(xafVar, hdfVar);
            } else {
                this.c.removeMessages(0, xafVar);
                if (!hdfVar.a.containsKey(n1eVar)) {
                    hdfVar.a.put(n1eVar, n1eVar);
                    byte b = hdfVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            cu2Var = hdfVar.a(str);
                        }
                    } else {
                        n1eVar.onServiceConnected(hdfVar.f, hdfVar.d);
                    }
                    cu2Var = null;
                } else {
                    String xafVar2 = xafVar.toString();
                    StringBuilder sb = new StringBuilder(xafVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(xafVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (hdfVar.c) {
                return cu2.f;
            }
            if (cu2Var == null) {
                cu2Var = new cu2(-1, null, null);
            }
            return cu2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        xaf xafVar = new xaf(str, str2, z);
        hze.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            hdf hdfVar = (hdf) hashMap.get(xafVar);
            if (hdfVar != null) {
                if (hdfVar.a.containsKey(serviceConnection)) {
                    hdfVar.a.remove(serviceConnection);
                    if (hdfVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, xafVar), this.e);
                    }
                } else {
                    String xafVar2 = xafVar.toString();
                    StringBuilder sb = new StringBuilder(xafVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(xafVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String xafVar3 = xafVar.toString();
                StringBuilder sb2 = new StringBuilder(xafVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(xafVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
