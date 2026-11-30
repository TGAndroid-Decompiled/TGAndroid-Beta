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
public final class ut4 implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public ut4(vh0 vh0Var, wt2 wt2Var, vt2 vt2Var) {
        this.a = (byte) 17;
        this.b = vh0Var;
        this.c = wt2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        zef zefVar = (zef) this.b;
        synchronized (zefVar) {
            if (iBinder == null) {
                zefVar.b("Null service connection");
                return;
            }
            try {
                zefVar.c = new qkc(iBinder);
                zefVar.a = (byte) 2;
                ((ScheduledExecutorService) zefVar.f.c).execute(new hue(zefVar, (byte) 1));
            } catch (RemoteException e) {
                zefVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        zef zefVar = (zef) this.b;
        int i = ((rif) this.c).a;
        synchronized (zefVar) {
            SparseArray sparseArray = zefVar.e;
            rif rifVar = (rif) sparseArray.get(i);
            if (rifVar != 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                rifVar.c(new Exception("Timed out waiting for response", null));
                zefVar.d();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut4.c():void");
    }

    @Override
    public final void run() {
        h37 h37Var;
        boolean z;
        boolean z2 = true;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                tt4 tt4Var = (tt4) this.c;
                a96 a96Var = (a96) this.b;
                if (a96Var instanceof u2) {
                    u2 u2Var = (u2) a96Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        tt4Var.k(th);
                        return;
                    }
                }
                try {
                    tt4Var.onSuccess(cqe.a(a96Var));
                    return;
                } catch (ExecutionException e) {
                    tt4Var.k(e.getCause());
                    return;
                } catch (Throwable th2) {
                    tt4Var.k(th2);
                    return;
                }
            case 1:
                y8 y8Var = (y8) this.b;
                b9 b9Var = (b9) this.c;
                j37 j37Var = b9Var.c;
                if (j37Var != null && (h37Var = j37Var.e) != null) {
                    h37Var.Q1(j37Var);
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
                mj0 mj0Var = ((bj0) this.c).m0;
                ovd ovdVar = mj0Var.c;
                ovd ovdVar2 = ovdVar;
                if (ovdVar == null) {
                    ?? obj2 = new Object();
                    mj0Var.c = obj2;
                    ovdVar2 = obj2;
                }
                ovdVar2.c((gj0) this.b);
                return;
            case 4:
                cv1 cv1Var = ((nt1) this.c).b;
                if (this == cv1Var.b6) {
                    cv1Var.tb((CharSequence) this.b, false);
                    cv1Var.b6 = null;
                    return;
                }
                return;
            case 5:
                knb knbVar = (knb) this.b;
                boolean z3 = knbVar.d.h;
                knbVar.setChecked(!z3);
                kg2 kg2Var = ((gg2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = kg2Var.E;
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
                gl.W3(kg2Var.c);
                eg2 z0 = kg2Var.z0();
                kg2Var.E0();
                kg2Var.C0(z0);
                return;
            case 6:
                ic3 ic3Var = (ic3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    gc3 gc3Var = (gc3) obj3;
                    ic3Var.B(gc3Var);
                    ic3Var.x.add(gc3Var);
                }
                arrayList.clear();
                ic3Var.v.remove(arrayList);
                return;
            case 7:
                ((w21) this.b).j();
                ((cw3) this.c).F = null;
                return;
            case 8:
                iv5 iv5Var = (iv5) this.b;
                na9 na9Var = iv5Var.e;
                mv5 mv5Var = (mv5) this.c;
                RecyclerView recyclerView = mv5Var.I;
                if (recyclerView != null && recyclerView.H && !iv5Var.w && na9Var.b() != -1) {
                    w99 itemAnimator = mv5Var.I.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.k()) {
                        ArrayList arrayList2 = mv5Var.G;
                        int size2 = arrayList2.size();
                        while (i < size2) {
                            if (((iv5) arrayList2.get(i)).x) {
                                i++;
                            }
                        }
                        mv5Var.y.r(na9Var);
                        return;
                    }
                    mv5Var.I.post(this);
                    return;
                }
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((we2) arrayList3.get(i2)).a != null) {
                        ((we2) arrayList3.get(i2)).a.m(0);
                    }
                }
                gl.d3(new ro6(this, arrayList3, (byte) 9));
                return;
            case 10:
                ((wo4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((aba) this.c).b) {
                        ((aba) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                cg9 cg9Var = (cg9) this.c;
                try {
                    ((cg9) this.b).get();
                    cg9Var.k(null);
                    return;
                } catch (Exception e3) {
                    cg9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                ps psVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((js) psVar.values()).iterator();
                while (it.hasNext()) {
                    ((a96) it.next()).cancel(false);
                }
                psVar.clear();
                shortcutInfoCompatSaverImpl.h((cg9) this.b);
                return;
            case 14:
                if (!(((cg9) this.b).a instanceof u3)) {
                    try {
                        ((Runnable) this.c).run();
                        ((cg9) this.b).k(null);
                        return;
                    } catch (Exception e4) {
                        ((cg9) this.b).l(e4);
                        return;
                    }
                }
                return;
            case 15:
                c96 c96Var = (c96) this.c;
                b96 b96Var = ((d96) this.b).b;
                if (b96Var != null) {
                    c96Var.R(b96Var.a);
                    return;
                }
                return;
            case 16:
                vh0 vh0Var = (vh0) this.b;
                gi0 gi0Var = (gi0) this.c;
                di0 di0Var = (di0) vh0Var.f.c;
                fi0 fi0Var = vh0Var.f;
                if (di0Var != null) {
                    ((di0) fi0Var.c).m(gi0Var, null, null);
                    return;
                } else {
                    lod.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                gi0 gi0Var2 = erd.i;
                ((vh0) this.b).x(24, 4, gi0Var2);
                ((wt2) this.c).e(gi0Var2);
                return;
            case 18:
                gi0 gi0Var3 = erd.i;
                ((vh0) this.b).x(24, 9, gi0Var3);
                gmd gmdVar = smd.b;
                ((n09) this.c).a(gi0Var3, bpd.e);
                return;
            case 19:
                ((ekd) this.b).V((hx6) this.c);
                return;
            case 20:
                omd omdVar = ((hmd) this.b).c;
                mf6 mf6Var = omd.H;
                String str = ((qcd) this.c).a;
                if (!sd1.d(str, omdVar.v)) {
                    omdVar.v = str;
                    z = true;
                } else {
                    z = false;
                }
                omd.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(omdVar.o));
                hpf hpfVar = omdVar.E;
                if (hpfVar != null && (z || omdVar.o)) {
                    hpfVar.d();
                }
                omdVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((ucd) this.c).c;
                uce uceVar = (uce) this.b;
                String str2 = uceVar.b;
                String str3 = uceVar.d;
                byte[] bArr = uceVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        yc4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                gl.d3(new avc(bArr, str2, str3));
                return;
            case 24:
                si4 si4Var = (si4) this.b;
                AtomicReference atomicReference = (AtomicReference) si4Var.d;
                if (((Thread) atomicReference.getAndSet(Thread.currentThread())) != null) {
                    z2 = false;
                }
                vye.k(z2);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    si4Var.N();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        si4Var.N();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                jkd jkdVar = (jkd) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((ucd) this.c).c;
                jkdVar.b(wearAuthListenerService2);
                jkdVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        String str;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                zm3 zm3Var = new zm3(ut4.class.getSimpleName(), (byte) 22);
                rn4 rn4Var = new rn4((byte) 13);
                ((rn4) zm3Var.d).c = rn4Var;
                zm3Var.d = rn4Var;
                rn4Var.b = (tt4) obj;
                return zm3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((aba) obj).c;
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

    public ut4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ut4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ut4(aba abaVar) {
        this.a = (byte) 11;
        this.c = abaVar;
    }

    public ut4(mv5 mv5Var, iv5 iv5Var, int i) {
        this.a = (byte) 8;
        this.c = mv5Var;
        this.b = iv5Var;
    }
}
