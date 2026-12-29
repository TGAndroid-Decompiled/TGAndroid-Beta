package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
public final class efi {
    public static final Object g = new Object();
    public static efi h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile yi9 c;
    public final j75 d;
    public final short e;
    public final int f;

    public efi(Context context, Looper looper) {
        abi abiVar = new abi(this, (byte) 1);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, abiVar);
        Looper.getMainLooper();
        this.c = handler;
        this.d = j75.A();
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

    public final wu2 b(s8i s8iVar, lzg lzgVar, String str) {
        wu2 wu2Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            cbi cbiVar = (cbi) hashMap.get(s8iVar);
            if (cbiVar == null) {
                cbiVar = new cbi(this, s8iVar);
                cbiVar.a.put(lzgVar, lzgVar);
                wu2Var = cbiVar.a(str);
                hashMap.put(s8iVar, cbiVar);
            } else {
                this.c.removeMessages(0, s8iVar);
                if (!cbiVar.a.containsKey(lzgVar)) {
                    cbiVar.a.put(lzgVar, lzgVar);
                    byte b = cbiVar.b;
                    if (b != 1) {
                        if (b == 2) {
                            wu2Var = cbiVar.a(str);
                        }
                    } else {
                        lzgVar.onServiceConnected(cbiVar.f, cbiVar.d);
                    }
                    wu2Var = null;
                } else {
                    String s8iVar2 = s8iVar.toString();
                    StringBuilder sb = new StringBuilder(s8iVar2.length() + 81);
                    sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                    sb.append(s8iVar2);
                    throw new IllegalStateException(sb.toString());
                }
            }
            if (cbiVar.c) {
                return wu2.f;
            }
            if (wu2Var == null) {
                wu2Var = new wu2(-1, null, null);
            }
            return wu2Var;
        }
    }

    public final void c(String str, String str2, ServiceConnection serviceConnection, boolean z) {
        s8i s8iVar = new s8i(str, str2, z);
        ryh.i(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            cbi cbiVar = (cbi) hashMap.get(s8iVar);
            if (cbiVar != null) {
                if (cbiVar.a.containsKey(serviceConnection)) {
                    cbiVar.a.remove(serviceConnection);
                    if (cbiVar.a.isEmpty()) {
                        this.c.sendMessageDelayed(this.c.obtainMessage(0, s8iVar), this.e);
                    }
                } else {
                    String s8iVar2 = s8iVar.toString();
                    StringBuilder sb = new StringBuilder(s8iVar2.length() + 76);
                    sb.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb.append(s8iVar2);
                    throw new IllegalStateException(sb.toString());
                }
            } else {
                String s8iVar3 = s8iVar.toString();
                StringBuilder sb2 = new StringBuilder(s8iVar3.length() + 50);
                sb2.append("Nonexistent connection status for service config: ");
                sb2.append(s8iVar3);
                throw new IllegalStateException(sb2.toString());
            }
        }
    }
}
