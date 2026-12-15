package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class pof {
    public static final Object g = new Object();
    public static pof h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile xh9 c;
    public final pv2 d;
    public final short e;
    public final int f;

    public pof(Context context, Looper looper) {
        lkf lkfVar = new lkf(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, lkfVar);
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

    public final mv2 b(dif difVar, u8e u8eVar, String str) {
        mv2 mv2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            nkf nkfVar = (nkf) hashMap.get(difVar);
            if (nkfVar == null) {
                nkfVar = new nkf(this, difVar);
                nkfVar.a.put(u8eVar, u8eVar);
                mv2Var = nkfVar.a(str);
                hashMap.put(difVar, nkfVar);
            } else {
                this.c.removeMessages(0, difVar);
                if (!nkfVar.a.containsKey(u8eVar)) {
                    nkfVar.a.put(u8eVar, u8eVar);
                    byte b = nkfVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            mv2Var = nkfVar.a(str);
                        }
                    } else {
                        u8eVar.onServiceConnected(nkfVar.f, nkfVar.d);
                    }
                    mv2Var = null;
                } else {
                    String difVar2 = difVar.toString();
                    StringBuilder sb = new StringBuilder(difVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(difVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (nkfVar.c) {
                return mv2.f;
            }
            if (mv2Var == null) {
                mv2Var = new mv2(-1, null, null);
            }
            return mv2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        dif difVar = new dif(str, str2, z);
        z6f.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            nkf nkfVar = (nkf) hashMap.get(difVar);
            if (nkfVar != null) {
                if (nkfVar.a.containsKey(serviceConnection)) {
                    nkfVar.a.remove(serviceConnection);
                    if (nkfVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, difVar), this.e);
                    }
                } else {
                    String difVar2 = difVar.toString();
                    StringBuilder sb = new StringBuilder(difVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(difVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String difVar3 = difVar.toString();
                StringBuilder sb2 = new StringBuilder(difVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(difVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
