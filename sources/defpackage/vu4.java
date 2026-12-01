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
public final class vu4 implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public vu4(fi0 fi0Var, qu2 qu2Var, pu2 pu2Var) {
        this.a = (byte) 17;
        this.b = fi0Var;
        this.c = qu2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        uhf uhfVar = (uhf) this.b;
        synchronized (uhfVar) {
            if (iBinder == null) {
                uhfVar.b("Null service connection");
                return;
            }
            try {
                uhfVar.c = new qob(iBinder);
                uhfVar.a = (byte) 2;
                ((ScheduledExecutorService) uhfVar.f.c).execute(new dxe(uhfVar, (byte) 1));
            } catch (RemoteException e) {
                uhfVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        uhf uhfVar = (uhf) this.b;
        int i = ((mlf) this.c).a;
        synchronized (uhfVar) {
            SparseArray sparseArray = uhfVar.e;
            mlf mlfVar = (mlf) sparseArray.get(i);
            if (mlfVar != 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                mlfVar.c(new Exception("Timed out waiting for response", null));
                uhfVar.d();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vu4.c():void");
    }

    @Override
    public final void run() {
        h57 h57Var;
        boolean z;
        boolean z2 = true;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                uu4 uu4Var = (uu4) this.c;
                bb6 bb6Var = (bb6) this.b;
                if (bb6Var instanceof u2) {
                    u2 u2Var = (u2) bb6Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        uu4Var.j(th);
                        return;
                    }
                }
                try {
                    uu4Var.onSuccess(fte.a(bb6Var));
                    return;
                } catch (ExecutionException e) {
                    uu4Var.j(e.getCause());
                    return;
                } catch (Throwable th2) {
                    uu4Var.j(th2);
                    return;
                }
            case 1:
                y8 y8Var = (y8) this.b;
                b9 b9Var = (b9) this.c;
                j57 j57Var = b9Var.c;
                if (j57Var != null && (h57Var = j57Var.e) != null) {
                    h57Var.T1(j57Var);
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
                xj0 xj0Var = ((mj0) this.c).m0;
                wyd wydVar = xj0Var.c;
                wyd wydVar2 = wydVar;
                if (wydVar == null) {
                    ?? obj2 = new Object();
                    xj0Var.c = obj2;
                    wydVar2 = obj2;
                }
                wydVar2.c((rj0) this.b);
                return;
            case 4:
                ov1 ov1Var = ((zt1) this.c).b;
                if (this == ov1Var.b6) {
                    ov1Var.ub((CharSequence) this.b, false);
                    ov1Var.b6 = null;
                    return;
                }
                return;
            case 5:
                aqb aqbVar = (aqb) this.b;
                boolean z3 = aqbVar.d.h;
                aqbVar.setChecked(!z3);
                eh2 eh2Var = ((ah2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = eh2Var.E;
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
                gl.W3(eh2Var.c);
                yg2 A0 = eh2Var.A0();
                eh2Var.F0();
                eh2Var.D0(A0);
                return;
            case 6:
                fd3 fd3Var = (fd3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    dd3 dd3Var = (dd3) obj3;
                    fd3Var.B(dd3Var);
                    fd3Var.x.add(dd3Var);
                }
                arrayList.clear();
                fd3Var.v.remove(arrayList);
                return;
            case 7:
                ((h31) this.b).j();
                ((dx3) this.c).F = null;
                return;
            case 8:
                jx5 jx5Var = (jx5) this.b;
                zc9 zc9Var = jx5Var.e;
                nx5 nx5Var = (nx5) this.c;
                RecyclerView recyclerView = nx5Var.I;
                if (recyclerView != null && recyclerView.H && !jx5Var.w && zc9Var.b() != -1) {
                    hc9 itemAnimator = nx5Var.I.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.k()) {
                        ArrayList arrayList2 = nx5Var.G;
                        int size2 = arrayList2.size();
                        while (i < size2) {
                            if (((jx5) arrayList2.get(i)).x) {
                                i++;
                            }
                        }
                        nx5Var.y.r(zc9Var);
                        return;
                    }
                    nx5Var.I.post(this);
                    return;
                }
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((qf2) arrayList3.get(i2)).a != null) {
                        ((qf2) arrayList3.get(i2)).a.m(0);
                    }
                }
                gl.d3(new sq6(this, arrayList3, (byte) 9));
                return;
            case 10:
                ((xp4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((lda) this.c).b) {
                        ((lda) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                ni9 ni9Var = (ni9) this.c;
                try {
                    ((ni9) this.b).get();
                    ni9Var.k(null);
                    return;
                } catch (Exception e3) {
                    ni9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                os osVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((is) osVar.values()).iterator();
                while (it.hasNext()) {
                    ((bb6) it.next()).cancel(false);
                }
                osVar.clear();
                shortcutInfoCompatSaverImpl.h((ni9) this.b);
                return;
            case 14:
                if (!(((ni9) this.b).a instanceof u3)) {
                    try {
                        ((Runnable) this.c).run();
                        ((ni9) this.b).k(null);
                        return;
                    } catch (Exception e4) {
                        ((ni9) this.b).l(e4);
                        return;
                    }
                }
                return;
            case 15:
                db6 db6Var = (db6) this.c;
                cb6 cb6Var = ((eb6) this.b).b;
                if (cb6Var != null) {
                    db6Var.a(cb6Var.a);
                    return;
                }
                return;
            case 16:
                fi0 fi0Var = (fi0) this.b;
                ri0 ri0Var = (ri0) this.c;
                ni0 ni0Var = (ni0) fi0Var.f.c;
                qi0 qi0Var = fi0Var.f;
                if (ni0Var != null) {
                    ((ni0) qi0Var.c).m(ri0Var, null, null);
                    return;
                } else {
                    hrd.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                ri0 ri0Var2 = bud.i;
                ((fi0) this.b).y(24, 4, ri0Var2);
                ((qu2) this.c).d(ri0Var2);
                return;
            case 18:
                ri0 ri0Var3 = bud.i;
                ((fi0) this.b).y(24, 9, ri0Var3);
                dpd dpdVar = ppd.b;
                ((a39) this.c).a(ri0Var3, xrd.e);
                return;
            case 19:
                ((bnd) this.b).V((gz6) this.c);
                return;
            case 20:
                lpd lpdVar = ((epd) this.b).c;
                oh6 oh6Var = lpd.H;
                String str = ((mfd) this.c).a;
                if (!ee1.d(str, lpdVar.v)) {
                    lpdVar.v = str;
                    z = true;
                } else {
                    z = false;
                }
                lpd.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(lpdVar.o));
                csf csfVar = lpdVar.E;
                if (csfVar != null && (z || lpdVar.o)) {
                    csfVar.d();
                }
                lpdVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((qfd) this.c).c;
                rfe rfeVar = (rfe) this.b;
                String str2 = rfeVar.b;
                String str3 = rfeVar.d;
                byte[] bArr = rfeVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        zd4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                gl.d3(new pxc(bArr, str2, str3));
                return;
            case 24:
                wj4 wj4Var = (wj4) this.b;
                AtomicReference atomicReference = (AtomicReference) wj4Var.d;
                if (((Thread) atomicReference.getAndSet(Thread.currentThread())) != null) {
                    z2 = false;
                }
                x1f.k(z2);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    wj4Var.N();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        wj4Var.N();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                gnd gndVar = (gnd) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((qfd) this.c).c;
                gndVar.b(wearAuthListenerService2);
                gndVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        String str;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                un3 un3Var = new un3(vu4.class.getSimpleName(), (byte) 23);
                zo4 zo4Var = new zo4((byte) 12);
                ((zo4) un3Var.d).c = zo4Var;
                un3Var.d = zo4Var;
                zo4Var.b = (uu4) obj;
                return un3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((lda) obj).c;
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

    public vu4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public vu4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public vu4(lda ldaVar) {
        this.a = (byte) 11;
        this.c = ldaVar;
    }

    public vu4(nx5 nx5Var, jx5 jx5Var, int i) {
        this.a = (byte) 8;
        this.c = nx5Var;
        this.b = jx5Var;
    }
}
