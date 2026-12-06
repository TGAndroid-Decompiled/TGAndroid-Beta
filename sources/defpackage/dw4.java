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
public final class dw4 implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public dw4(yi0 yi0Var, nv2 nv2Var, mv2 mv2Var) {
        this.a = (byte) 17;
        this.b = yi0Var;
        this.c = nv2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        okf okfVar = (okf) this.b;
        synchronized (okfVar) {
            if (iBinder == null) {
                okfVar.b("Null service connection");
                return;
            }
            try {
                okfVar.c = new bec(iBinder);
                okfVar.a = (byte) 2;
                ((ScheduledExecutorService) okfVar.f.c).execute(new vze(okfVar, (byte) 1));
            } catch (RemoteException e) {
                okfVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        okf okfVar = (okf) this.b;
        int i = ((gof) this.c).a;
        synchronized (okfVar) {
            SparseArray sparseArray = okfVar.e;
            gof gofVar = (gof) sparseArray.get(i);
            if (gofVar != 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                gofVar.c(new Exception("Timed out waiting for response", null));
                okfVar.d();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dw4.c():void");
    }

    @Override
    public final void run() {
        s67 s67Var;
        boolean z;
        boolean z2 = true;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                cw4 cw4Var = (cw4) this.c;
                lc6 lc6Var = (lc6) this.b;
                if (lc6Var instanceof u2) {
                    u2 u2Var = (u2) lc6Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        cw4Var.k(th);
                        return;
                    }
                }
                try {
                    cw4Var.onSuccess(yve.a(lc6Var));
                    return;
                } catch (ExecutionException e) {
                    cw4Var.k(e.getCause());
                    return;
                } catch (Throwable th2) {
                    cw4Var.k(th2);
                    return;
                }
            case 1:
                a9 a9Var = (a9) this.b;
                d9 d9Var = (d9) this.c;
                u67 u67Var = d9Var.c;
                if (u67Var != null && (s67Var = u67Var.e) != null) {
                    s67Var.P1(u67Var);
                }
                View view = (View) d9Var.n;
                if (view != null && view.getWindowToken() != null) {
                    if (!a9Var.b()) {
                        if (a9Var.e != null) {
                            a9Var.d(0, 0, false, false);
                        }
                    }
                    d9Var.J = a9Var;
                }
                d9Var.L = null;
                return;
            case 2:
                ((Application) this.b).unregisterActivityLifecycleCallbacks((q9) this.c);
                return;
            case 3:
                qk0 qk0Var = ((fk0) this.c).m0;
                q1e q1eVar = qk0Var.c;
                q1e q1eVar2 = q1eVar;
                if (q1eVar == null) {
                    ?? obj2 = new Object();
                    qk0Var.c = obj2;
                    q1eVar2 = obj2;
                }
                q1eVar2.c((kk0) this.b);
                return;
            case 4:
                gw1 gw1Var = ((ru1) this.c).b;
                if (this == gw1Var.b6) {
                    gw1Var.ub((CharSequence) this.b, false);
                    gw1Var.b6 = null;
                    return;
                }
                return;
            case 5:
                nsb nsbVar = (nsb) this.b;
                boolean z3 = nsbVar.d.h;
                nsbVar.setChecked(!z3);
                wh2 wh2Var = ((sh2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = wh2Var.E;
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
                ul.X3(wh2Var.c);
                qh2 A0 = wh2Var.A0();
                wh2Var.F0();
                wh2Var.D0(A0);
                return;
            case 6:
                ee3 ee3Var = (ee3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    ce3 ce3Var = (ce3) obj3;
                    ee3Var.B(ce3Var);
                    ee3Var.x.add(ce3Var);
                }
                arrayList.clear();
                ee3Var.v.remove(arrayList);
                return;
            case 7:
                ((z31) this.b).j();
                ((cy3) this.c).F = null;
                return;
            case 8:
                uy5 uy5Var = (uy5) this.b;
                ef9 ef9Var = uy5Var.e;
                yy5 yy5Var = (yy5) this.c;
                RecyclerView recyclerView = yy5Var.I;
                if (recyclerView != null && recyclerView.H && !uy5Var.w && ef9Var.b() != -1) {
                    ne9 itemAnimator = yy5Var.I.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.k()) {
                        ArrayList arrayList2 = yy5Var.G;
                        int size2 = arrayList2.size();
                        while (i < size2) {
                            if (((uy5) arrayList2.get(i)).x) {
                                i++;
                            }
                        }
                        yy5Var.y.r(ef9Var);
                        return;
                    }
                    yy5Var.I.post(this);
                    return;
                }
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((ig2) arrayList3.get(i2)).a != null) {
                        ((ig2) arrayList3.get(i2)).a.m(0);
                    }
                }
                ul.e3(new qq6(this, arrayList3, (byte) 11));
                return;
            case 10:
                ((cr4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((sfa) this.c).b) {
                        ((sfa) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                uk9 uk9Var = (uk9) this.c;
                try {
                    ((uk9) this.b).get();
                    uk9Var.k(null);
                    return;
                } catch (Exception e3) {
                    uk9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                ht htVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((bt) htVar.values()).iterator();
                while (it.hasNext()) {
                    ((lc6) it.next()).cancel(false);
                }
                htVar.clear();
                shortcutInfoCompatSaverImpl.h((uk9) this.b);
                return;
            case 14:
                if (!(((uk9) this.b).a instanceof u3)) {
                    try {
                        ((Runnable) this.c).run();
                        ((uk9) this.b).k(null);
                        return;
                    } catch (Exception e4) {
                        ((uk9) this.b).l(e4);
                        return;
                    }
                }
                return;
            case 15:
                nc6 nc6Var = (nc6) this.c;
                mc6 mc6Var = ((oc6) this.b).b;
                if (mc6Var != null) {
                    nc6Var.Q(mc6Var.a);
                    return;
                }
                return;
            case 16:
                yi0 yi0Var = (yi0) this.b;
                kj0 kj0Var = (kj0) this.c;
                gj0 gj0Var = (gj0) yi0Var.f.c;
                jj0 jj0Var = yi0Var.f;
                if (gj0Var != null) {
                    ((gj0) jj0Var.c).m(kj0Var, null, null);
                    return;
                } else {
                    bud.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                kj0 kj0Var2 = uwd.i;
                ((yi0) this.b).y(24, 4, kj0Var2);
                ((nv2) this.c).e(kj0Var2);
                return;
            case 18:
                kj0 kj0Var3 = uwd.i;
                ((yi0) this.b).y(24, 9, kj0Var3);
                xrd xrdVar = jsd.b;
                ((j59) this.c).a(kj0Var3, rud.e);
                return;
            case 19:
                ((upd) this.b).V((r07) this.c);
                return;
            case 20:
                fsd fsdVar = ((yrd) this.b).c;
                zi6 zi6Var = fsd.H;
                String str = ((fid) this.c).a;
                if (!we1.d(str, fsdVar.v)) {
                    fsdVar.v = str;
                    z = true;
                } else {
                    z = false;
                }
                fsd.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(fsdVar.o));
                xuf xufVar = fsdVar.E;
                if (xufVar != null && (z || fsdVar.o)) {
                    xufVar.d();
                }
                fsdVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((jid) this.c).c;
                kie kieVar = (kie) this.b;
                String str2 = kieVar.b;
                String str3 = kieVar.d;
                byte[] bArr = kieVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        if4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                ul.e3(new azc(str2, str3, bArr, (byte) 8));
                return;
            case 24:
                dl4 dl4Var = (dl4) this.b;
                AtomicReference atomicReference = (AtomicReference) dl4Var.d;
                if (((Thread) atomicReference.getAndSet(Thread.currentThread())) != null) {
                    z2 = false;
                }
                r4f.k(z2);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    dl4Var.N();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        dl4Var.N();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                zpd zpdVar = (zpd) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((jid) this.c).c;
                zpdVar.b(wearAuthListenerService2);
                zpdVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        String str;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                uo3 uo3Var = new uo3(dw4.class.getSimpleName(), (byte) 23);
                et4 et4Var = new et4((byte) 11, false);
                ((et4) uo3Var.d).c = et4Var;
                uo3Var.d = et4Var;
                et4Var.b = (cw4) obj;
                return uo3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((sfa) obj).c;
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

    public dw4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public dw4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public dw4(sfa sfaVar) {
        this.a = (byte) 11;
        this.c = sfaVar;
    }

    public dw4(yy5 yy5Var, uy5 uy5Var, int i) {
        this.a = (byte) 8;
        this.c = yy5Var;
        this.b = uy5Var;
    }
}
