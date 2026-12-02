package defpackage;

import android.app.Application;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.WearAuthListenerService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class pv4 implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public pv4(si0 si0Var, jv2 jv2Var, iv2 iv2Var) {
        this.a = (byte) 17;
        this.b = si0Var;
        this.c = jv2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        uif uifVar = (uif) this.b;
        synchronized (uifVar) {
            if (iBinder == null) {
                uifVar.b("Null service connection");
                return;
            }
            try {
                uifVar.c = new qib(iBinder);
                uifVar.a = (byte) 2;
                ((ScheduledExecutorService) uifVar.f.c).execute(new bye(uifVar, (byte) 1));
            } catch (RemoteException e) {
                uifVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        uif uifVar = (uif) this.b;
        int i = ((mmf) this.c).a;
        synchronized (uifVar) {
            SparseArray sparseArray = uifVar.e;
            mmf mmfVar = (mmf) sparseArray.get(i);
            if (mmfVar != 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                mmfVar.c(new Exception("Timed out waiting for response", null));
                uifVar.d();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pv4.c():void");
    }

    @Override
    public final void run() {
        b67 b67Var;
        boolean z;
        boolean z2 = true;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                ov4 ov4Var = (ov4) this.c;
                vb6 vb6Var = (vb6) this.b;
                if (vb6Var instanceof u2) {
                    u2 u2Var = (u2) vb6Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        ov4Var.k(th);
                        return;
                    }
                }
                try {
                    ov4Var.onSuccess(eue.a(vb6Var));
                    return;
                } catch (ExecutionException e) {
                    ov4Var.k(e.getCause());
                    return;
                } catch (Throwable th2) {
                    ov4Var.k(th2);
                    return;
                }
            case 1:
                y8 y8Var = (y8) this.b;
                b9 b9Var = (b9) this.c;
                d67 d67Var = b9Var.c;
                if (d67Var != null && (b67Var = d67Var.e) != null) {
                    b67Var.Q1(d67Var);
                }
                View view = (View) b9Var.n;
                if (view != null && view.getWindowToken() != null) {
                    if (!y8Var.b()) {
                        if (y8Var.e != null) {
                            y8Var.d(0, 0, false, false);
                        }
                    }
                    b9Var.J = y8Var;
                }
                b9Var.L = null;
                return;
            case 2:
                ((Application) this.b).unregisterActivityLifecycleCallbacks((o9) this.c);
                return;
            case 3:
                kk0 kk0Var = ((zj0) this.c).m0;
                wzd wzdVar = kk0Var.c;
                wzd wzdVar2 = wzdVar;
                if (wzdVar == null) {
                    ?? obj2 = new Object();
                    kk0Var.c = obj2;
                    wzdVar2 = obj2;
                }
                wzdVar2.c((ek0) this.b);
                return;
            case 4:
                bw1 bw1Var = ((mu1) this.c).b;
                if (this == bw1Var.b6) {
                    bw1Var.ub((CharSequence) this.b, false);
                    bw1Var.b6 = null;
                    return;
                }
                return;
            case 5:
                tqb tqbVar = (tqb) this.b;
                boolean z3 = tqbVar.d.h;
                tqbVar.setChecked(!z3);
                rh2 rh2Var = ((nh2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = rh2Var.E;
                tL_chatBannedRights.send_media = z3;
                tL_chatBannedRights.send_gifs = z3;
                tL_chatBannedRights.send_inline = z3;
                tL_chatBannedRights.send_games = z3;
                tL_chatBannedRights.send_photos = z3;
                tL_chatBannedRights.send_videos = z3;
                tL_chatBannedRights.send_stickers = z3;
                tL_chatBannedRights.send_audios = z3;
                tL_chatBannedRights.send_docs = z3;
                tL_chatBannedRights.send_voices = z3;
                tL_chatBannedRights.send_roundvideos = z3;
                tL_chatBannedRights.embed_links = z3;
                tL_chatBannedRights.send_polls = z3;
                tL_chatBannedRights.send_reactions = z3;
                ol.W3(rh2Var.c);
                lh2 A0 = rh2Var.A0();
                rh2Var.F0();
                rh2Var.D0(A0);
                return;
            case 6:
                yd3 yd3Var = (yd3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    wd3 wd3Var = (wd3) obj3;
                    yd3Var.B(wd3Var);
                    yd3Var.x.add(wd3Var);
                }
                arrayList.clear();
                yd3Var.v.remove(arrayList);
                return;
            case 7:
                ((t31) this.b).j();
                ((wx3) this.c).F = null;
                return;
            case 8:
                ey5 ey5Var = (ey5) this.b;
                pd9 pd9Var = ey5Var.e;
                iy5 iy5Var = (iy5) this.c;
                RecyclerView recyclerView = iy5Var.I;
                if (recyclerView != null && recyclerView.H && !ey5Var.w && pd9Var.b() != -1) {
                    xc9 itemAnimator = iy5Var.I.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.k()) {
                        ArrayList arrayList2 = iy5Var.G;
                        int size2 = arrayList2.size();
                        while (i < size2) {
                            if (((ey5) arrayList2.get(i)).x) {
                                i++;
                            }
                        }
                        iy5Var.y.r(pd9Var);
                        return;
                    }
                    iy5Var.I.post(this);
                    return;
                }
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((dg2) arrayList3.get(i2)).a != null) {
                        ((dg2) arrayList3.get(i2)).a.m(0);
                    }
                }
                ol.d3(new mr6(this, arrayList3, (byte) 9));
                return;
            case 10:
                ((rq4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((aea) this.c).b) {
                        ((aea) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                dj9 dj9Var = (dj9) this.c;
                try {
                    ((dj9) this.b).get();
                    dj9Var.k(null);
                    return;
                } catch (Exception e3) {
                    dj9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                bt btVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((vs) btVar.values()).iterator();
                while (it.hasNext()) {
                    ((vb6) it.next()).cancel(false);
                }
                btVar.clear();
                shortcutInfoCompatSaverImpl.h((dj9) this.b);
                return;
            case 14:
                if (!(((dj9) this.b).a instanceof u3)) {
                    try {
                        ((Runnable) this.c).run();
                        ((dj9) this.b).k(null);
                        return;
                    } catch (Exception e4) {
                        ((dj9) this.b).l(e4);
                        return;
                    }
                }
                return;
            case 15:
                xb6 xb6Var = (xb6) this.c;
                wb6 wb6Var = ((yb6) this.b).b;
                if (wb6Var != null) {
                    xb6Var.R(wb6Var.a);
                    return;
                }
                return;
            case 16:
                si0 si0Var = (si0) this.b;
                ej0 ej0Var = (ej0) this.c;
                aj0 aj0Var = (aj0) si0Var.f.c;
                dj0 dj0Var = si0Var.f;
                if (aj0Var != null) {
                    ((aj0) dj0Var.c).m(ej0Var, null, null);
                    return;
                } else {
                    hsd.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                ej0 ej0Var2 = avd.i;
                ((si0) this.b).y(24, 4, ej0Var2);
                ((jv2) this.c).d(ej0Var2);
                return;
            case 18:
                ej0 ej0Var3 = avd.i;
                ((si0) this.b).y(24, 9, ej0Var3);
                dqd dqdVar = pqd.b;
                ((r39) this.c).a(ej0Var3, xsd.e);
                return;
            case 19:
                ((bod) this.b).V((a07) this.c);
                return;
            case 20:
                lqd lqdVar = ((eqd) this.b).c;
                ji6 ji6Var = lqd.H;
                String str = ((lgd) this.c).a;
                if (!qe1.d(str, lqdVar.v)) {
                    lqdVar.v = str;
                    z = true;
                } else {
                    z = false;
                }
                lqd.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(lqdVar.o));
                ctf ctfVar = lqdVar.E;
                if (ctfVar != null && (z || lqdVar.o)) {
                    ctfVar.d();
                }
                lqdVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((pgd) this.c).c;
                qge qgeVar = (qge) this.b;
                String str2 = qgeVar.b;
                String str3 = qgeVar.d;
                byte[] bArr = qgeVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        ve4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                ol.d3(new lyc(bArr, str2, str3));
                return;
            case 24:
                qk4 qk4Var = (qk4) this.b;
                AtomicReference atomicReference = (AtomicReference) qk4Var.d;
                if (((Thread) atomicReference.getAndSet(Thread.currentThread())) != null) {
                    z2 = false;
                }
                v2f.k(z2);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    qk4Var.N();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        qk4Var.N();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                god godVar = (god) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((pgd) this.c).c;
                godVar.b(wearAuthListenerService2);
                godVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        String str;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                no3 no3Var = new no3(pv4.class.getSimpleName(), (byte) 23);
                tp4 tp4Var = new tp4((byte) 12);
                ((tp4) no3Var.d).c = tp4Var;
                no3Var.d = tp4Var;
                tp4Var.b = (ov4) obj;
                return no3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((aea) obj).c;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                str = "null";
                            } else {
                                str = "RUNNING";
                            }
                        } else {
                            str = "QUEUED";
                        }
                    } else {
                        str = "QUEUING";
                    }
                } else {
                    str = "IDLE";
                }
                sb.append(str);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public pv4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public pv4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public pv4(aea aeaVar) {
        this.a = (byte) 11;
        this.c = aeaVar;
    }

    public pv4(iy5 iy5Var, ey5 ey5Var, int i) {
        this.a = (byte) 8;
        this.c = iy5Var;
        this.b = ey5Var;
    }
}
