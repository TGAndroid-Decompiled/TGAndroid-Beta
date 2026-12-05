package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class gmf {
    public static final Object g = new Object();
    public static gmf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile qf9 c;
    public final p35 d;
    public final short e;
    public final int f;

    public gmf(Context context, Looper looper) {
        cif cifVar = new cif(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, cifVar);
        Looper.getMainLooper();
        this.c = handler;
        this.d = p35.N();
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

    public final su2 b(uff uffVar, l6e l6eVar, String str) {
        su2 su2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            eif eifVar = (eif) hashMap.get(uffVar);
            if (eifVar == null) {
                eifVar = new eif(this, uffVar);
                eifVar.a.put(l6eVar, l6eVar);
                su2Var = eifVar.a(str);
                hashMap.put(uffVar, eifVar);
            } else {
                this.c.removeMessages(0, uffVar);
                if (!eifVar.a.containsKey(l6eVar)) {
                    eifVar.a.put(l6eVar, l6eVar);
                    byte b = eifVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            su2Var = eifVar.a(str);
                        }
                    } else {
                        l6eVar.onServiceConnected(eifVar.f, eifVar.d);
                    }
                    su2Var = null;
                } else {
                    String uffVar2 = uffVar.toString();
                    StringBuilder sb = new StringBuilder(uffVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(uffVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (eifVar.c) {
                return su2.f;
            }
            if (su2Var == null) {
                su2Var = new su2(-1, null, null);
            }
            return su2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        uff uffVar = new uff(str, str2, z);
        n4f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            eif eifVar = (eif) hashMap.get(uffVar);
            if (eifVar != null) {
                if (eifVar.a.containsKey(serviceConnection)) {
                    eifVar.a.remove(serviceConnection);
                    if (eifVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, uffVar), this.e);
                    }
                } else {
                    String uffVar2 = uffVar.toString();
                    StringBuilder sb = new StringBuilder(uffVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(uffVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String uffVar3 = uffVar.toString();
                StringBuilder sb2 = new StringBuilder(uffVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(uffVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
