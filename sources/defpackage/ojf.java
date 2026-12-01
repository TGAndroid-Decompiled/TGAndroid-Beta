package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class ojf {
    public static final Object g = new Object();
    public static ojf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile rd9 c;
    public final l25 d;
    public final short e;
    public final int f;

    public ojf(Context context, Looper looper) {
        kff kffVar = new kff(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, kffVar);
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

    public final zt2 b(cdf cdfVar, t3e t3eVar, String str) {
        zt2 zt2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            mff mffVar = (mff) hashMap.get(cdfVar);
            if (mffVar == null) {
                mffVar = new mff(this, cdfVar);
                mffVar.a.put(t3eVar, t3eVar);
                zt2Var = mffVar.a(str);
                hashMap.put(cdfVar, mffVar);
            } else {
                this.c.removeMessages(0, cdfVar);
                if (!mffVar.a.containsKey(t3eVar)) {
                    mffVar.a.put(t3eVar, t3eVar);
                    byte b = mffVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            zt2Var = mffVar.a(str);
                        }
                    } else {
                        t3eVar.onServiceConnected(mffVar.f, mffVar.d);
                    }
                    zt2Var = null;
                } else {
                    String cdfVar2 = cdfVar.toString();
                    StringBuilder sb = new StringBuilder(cdfVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(cdfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (mffVar.c) {
                return zt2.f;
            }
            if (zt2Var == null) {
                zt2Var = new zt2(-1, null, null);
            }
            return zt2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        cdf cdfVar = new cdf(str, str2, z);
        t1f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            mff mffVar = (mff) hashMap.get(cdfVar);
            if (mffVar != null) {
                if (mffVar.a.containsKey(serviceConnection)) {
                    mffVar.a.remove(serviceConnection);
                    if (mffVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, cdfVar), this.e);
                    }
                } else {
                    String cdfVar2 = cdfVar.toString();
                    StringBuilder sb = new StringBuilder(cdfVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(cdfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String cdfVar3 = cdfVar.toString();
                StringBuilder sb2 = new StringBuilder(cdfVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(cdfVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
