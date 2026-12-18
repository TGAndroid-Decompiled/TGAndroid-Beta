package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class kzf {
    public static final Object g = new Object();
    public static kzf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile yo9 c;
    public final ha5 d;
    public final short e;
    public final int f;

    public kzf(Context context, Looper looper) {
        gvf gvfVar = new gvf(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, gvfVar);
        Looper.getMainLooper();
        this.c = handler;
        this.d = ha5.u();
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

    public final sw2 b(xsf xsfVar, oje ojeVar, String str) {
        sw2 sw2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            ivf ivfVar = (ivf) hashMap.get(xsfVar);
            if (ivfVar == null) {
                ivfVar = new ivf(this, xsfVar);
                ivfVar.a.put(ojeVar, ojeVar);
                sw2Var = ivfVar.a(str);
                hashMap.put(xsfVar, ivfVar);
            } else {
                this.c.removeMessages(0, xsfVar);
                if (!ivfVar.a.containsKey(ojeVar)) {
                    ivfVar.a.put(ojeVar, ojeVar);
                    byte b = ivfVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            sw2Var = ivfVar.a(str);
                        }
                    } else {
                        ojeVar.onServiceConnected(ivfVar.f, ivfVar.d);
                    }
                    sw2Var = null;
                } else {
                    String xsfVar2 = xsfVar.toString();
                    StringBuilder sb = new StringBuilder(xsfVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(xsfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (ivfVar.c) {
                return sw2.f;
            }
            if (sw2Var == null) {
                sw2Var = new sw2(-1, null, null);
            }
            return sw2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        xsf xsfVar = new xsf(str, str2, z);
        mif.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            ivf ivfVar = (ivf) hashMap.get(xsfVar);
            if (ivfVar != null) {
                if (ivfVar.a.containsKey(serviceConnection)) {
                    ivfVar.a.remove(serviceConnection);
                    if (ivfVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, xsfVar), this.e);
                    }
                } else {
                    String xsfVar2 = xsfVar.toString();
                    StringBuilder sb = new StringBuilder(xsfVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(xsfVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String xsfVar3 = xsfVar.toString();
                StringBuilder sb2 = new StringBuilder(xsfVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(xsfVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
