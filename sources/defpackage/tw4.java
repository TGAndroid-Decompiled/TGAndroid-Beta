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
public final class tw4 implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public tw4(ej0 ej0Var, dw2 dw2Var, cw2 cw2Var) {
        this.a = (byte) 17;
        this.b = ej0Var;
        this.c = dw2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        rmf rmfVar = (rmf) this.b;
        synchronized (rmfVar) {
            if (iBinder == null) {
                rmfVar.b("Null service connection");
                return;
            }
            try {
                rmfVar.c = new bza(iBinder);
                rmfVar.a = (byte) 2;
                ((ScheduledExecutorService) rmfVar.f.c).execute(new z1f(rmfVar, (byte) 1));
            } catch (RemoteException e) {
                rmfVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        rmf rmfVar = (rmf) this.b;
        int i = ((kqf) this.c).a;
        synchronized (rmfVar) {
            SparseArray sparseArray = rmfVar.e;
            kqf kqfVar = (kqf) sparseArray.get(i);
            if (kqfVar != 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                kqfVar.c(new Exception("Timed out waiting for response", null));
                rmfVar.d();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tw4.c():void");
    }

    @Override
    public final void run() {
        f87 f87Var;
        boolean z;
        boolean z2 = true;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                sw4 sw4Var = (sw4) this.c;
                le6 le6Var = (le6) this.b;
                if (le6Var instanceof u2) {
                    u2 u2Var = (u2) le6Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        sw4Var.k(th);
                        return;
                    }
                }
                try {
                    sw4Var.onSuccess(dye.a(le6Var));
                    return;
                } catch (ExecutionException e) {
                    sw4Var.k(e.getCause());
                    return;
                } catch (Throwable th2) {
                    sw4Var.k(th2);
                    return;
                }
            case 1:
                b9 b9Var = (b9) this.b;
                e9 e9Var = (e9) this.c;
                h87 h87Var = e9Var.c;
                if (h87Var != null && (f87Var = h87Var.e) != null) {
                    f87Var.R1(h87Var);
                }
                View view = (View) e9Var.n;
                if (view != null && view.getWindowToken() != null) {
                    if (!b9Var.b()) {
                        if (b9Var.e != null) {
                            b9Var.d(0, 0, false, false);
                        }
                    }
                    e9Var.J = b9Var;
                }
                e9Var.L = null;
                return;
            case 2:
                ((Application) this.b).unregisterActivityLifecycleCallbacks((r9) this.c);
                return;
            case 3:
                wk0 wk0Var = ((lk0) this.c).m0;
                u3e u3eVar = wk0Var.c;
                u3e u3eVar2 = u3eVar;
                if (u3eVar == null) {
                    ?? obj2 = new Object();
                    wk0Var.c = obj2;
                    u3eVar2 = obj2;
                }
                u3eVar2.c((qk0) this.b);
                return;
            case 4:
                gw1 gw1Var = ((ru1) this.c).b;
                if (this == gw1Var.b6) {
                    gw1Var.rb((CharSequence) this.b, false);
                    gw1Var.b6 = null;
                    return;
                }
                return;
            case 5:
                sub subVar = (sub) this.b;
                boolean z3 = subVar.d.h;
                subVar.setChecked(!z3);
                ji2 ji2Var = ((fi2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = ji2Var.E;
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
                bm.Y3(ji2Var.c);
                di2 B0 = ji2Var.B0();
                ji2Var.G0();
                ji2Var.E0(B0);
                return;
            case 6:
                ve3 ve3Var = (ve3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    te3 te3Var = (te3) obj3;
                    ve3Var.B(te3Var);
                    ve3Var.x.add(te3Var);
                }
                arrayList.clear();
                ve3Var.v.remove(arrayList);
                return;
            case 7:
                ((e41) this.b).j();
                ((sy3) this.c).F = null;
                return;
            case 8:
                s06 s06Var = (s06) this.b;
                bh9 bh9Var = s06Var.e;
                w06 w06Var = (w06) this.c;
                RecyclerView recyclerView = w06Var.I;
                if (recyclerView != null && recyclerView.H && !s06Var.w && bh9Var.b() != -1) {
                    kg9 itemAnimator = w06Var.I.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.k()) {
                        ArrayList arrayList2 = w06Var.G;
                        int size2 = arrayList2.size();
                        while (i < size2) {
                            if (((s06) arrayList2.get(i)).x) {
                                i++;
                            }
                        }
                        w06Var.y.r(bh9Var);
                        return;
                    }
                    w06Var.I.post(this);
                    return;
                }
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((ug2) arrayList3.get(i2)).a != null) {
                        ((ug2) arrayList3.get(i2)).a.m(0);
                    }
                }
                bm.f3(new lo6(this, arrayList3, (byte) 13));
                return;
            case 10:
                ((tr4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((kha) this.c).b) {
                        ((kha) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                jm9 jm9Var = (jm9) this.c;
                try {
                    ((jm9) this.b).get();
                    jm9Var.k(null);
                    return;
                } catch (Exception e3) {
                    jm9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                pt ptVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((jt) ptVar.values()).iterator();
                while (it.hasNext()) {
                    ((le6) it.next()).cancel(false);
                }
                ptVar.clear();
                shortcutInfoCompatSaverImpl.h((jm9) this.b);
                return;
            case 14:
                if (!(((jm9) this.b).a instanceof u3)) {
                    try {
                        ((Runnable) this.c).run();
                        ((jm9) this.b).k(null);
                        return;
                    } catch (Exception e4) {
                        ((jm9) this.b).l(e4);
                        return;
                    }
                }
                return;
            case 15:
                ne6 ne6Var = (ne6) this.c;
                me6 me6Var = ((oe6) this.b).b;
                if (me6Var != null) {
                    ne6Var.b(me6Var.a);
                    return;
                }
                return;
            case 16:
                ej0 ej0Var = (ej0) this.b;
                qj0 qj0Var = (qj0) this.c;
                mj0 mj0Var = (mj0) ej0Var.f.c;
                pj0 pj0Var = ej0Var.f;
                if (mj0Var != null) {
                    ((mj0) pj0Var.c).m(qj0Var, null, null);
                    return;
                } else {
                    ewd.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                qj0 qj0Var2 = yyd.i;
                ((ej0) this.b).y(24, 4, qj0Var2);
                ((dw2) this.c).d(qj0Var2);
                return;
            case 18:
                qj0 qj0Var3 = yyd.i;
                ((ej0) this.b).y(24, 9, qj0Var3);
                aud audVar = mud.b;
                ((i79) this.c).a(qj0Var3, uwd.e);
                return;
            case 19:
                ((yrd) this.b).V((d27) this.c);
                return;
            case 20:
                iud iudVar = ((bud) this.b).c;
                zk6 zk6Var = iud.H;
                String str = ((kkd) this.c).a;
                if (!ef1.d(str, iudVar.v)) {
                    iudVar.v = str;
                    z = true;
                } else {
                    z = false;
                }
                iud.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(iudVar.o));
                axf axfVar = iudVar.E;
                if (axfVar != null && (z || iudVar.o)) {
                    axfVar.d();
                }
                iudVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((okd) this.c).c;
                oke okeVar = (oke) this.b;
                String str2 = okeVar.b;
                String str3 = okeVar.d;
                byte[] bArr = okeVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        zf4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                bm.f3(new szc(str2, str3, bArr, (byte) 11));
                return;
            case 24:
                tl4 tl4Var = (tl4) this.b;
                AtomicReference atomicReference = (AtomicReference) tl4Var.d;
                if (((Thread) atomicReference.getAndSet(Thread.currentThread())) != null) {
                    z2 = false;
                }
                z6f.k(z2);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    tl4Var.N();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        tl4Var.N();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                dsd dsdVar = (dsd) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((okd) this.c).c;
                dsdVar.b(wearAuthListenerService2);
                dsdVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        String str;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                jp3 jp3Var = new jp3(tw4.class.getSimpleName(), (byte) 24);
                vt4 vt4Var = new vt4((byte) 11, false);
                ((vt4) jp3Var.d).c = vt4Var;
                jp3Var.d = vt4Var;
                vt4Var.b = (sw4) obj;
                return jp3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((kha) obj).c;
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

    public tw4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public tw4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public tw4(kha khaVar) {
        this.a = (byte) 11;
        this.c = khaVar;
    }

    public tw4(w06 w06Var, s06 s06Var, int i) {
        this.a = (byte) 8;
        this.c = w06Var;
        this.b = s06Var;
    }
}
