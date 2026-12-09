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
public final class iw4 implements Runnable {
    public final byte a;
    public Object b;
    public final Object c;

    public iw4(dj0 dj0Var, tv2 tv2Var, sv2 sv2Var) {
        this.a = (byte) 17;
        this.b = dj0Var;
        this.c = tv2Var;
    }

    private final void a() {
        IBinder iBinder = (IBinder) this.c;
        hlf hlfVar = (hlf) this.b;
        synchronized (hlfVar) {
            if (iBinder == null) {
                hlfVar.b("Null service connection");
                return;
            }
            try {
                hlfVar.c = new vec(iBinder);
                hlfVar.a = (byte) 2;
                ((ScheduledExecutorService) hlfVar.f.c).execute(new p0f(hlfVar, (byte) 1));
            } catch (RemoteException e) {
                hlfVar.b(e.getMessage());
            }
        }
    }

    private final void b() {
        hlf hlfVar = (hlf) this.b;
        int i = ((zof) this.c).a;
        synchronized (hlfVar) {
            SparseArray sparseArray = hlfVar.e;
            zof zofVar = (zof) sparseArray.get(i);
            if (zofVar != 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Timing out request: ");
                sb.append(i);
                Log.w("MessengerIpcClient", sb.toString());
                sparseArray.remove(i);
                zofVar.c(new Exception("Timed out waiting for response", null));
                hlfVar.d();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw4.c():void");
    }

    @Override
    public final void run() {
        w77 w77Var;
        boolean z;
        boolean z2 = true;
        Throwable th = null;
        int i = 0;
        switch (this.a) {
            case 0:
                hw4 hw4Var = (hw4) this.c;
                qd6 qd6Var = (qd6) this.b;
                if (qd6Var instanceof u2) {
                    u2 u2Var = (u2) qd6Var;
                    if (u2Var instanceof p2) {
                        Object obj = u2Var.a;
                        if (obj instanceof k2) {
                            th = ((k2) obj).a;
                        }
                    }
                    if (th != null) {
                        hw4Var.k(th);
                        return;
                    }
                }
                try {
                    hw4Var.onSuccess(rwe.a(qd6Var));
                    return;
                } catch (ExecutionException e) {
                    hw4Var.k(e.getCause());
                    return;
                } catch (Throwable th2) {
                    hw4Var.k(th2);
                    return;
                }
            case 1:
                a9 a9Var = (a9) this.b;
                d9 d9Var = (d9) this.c;
                y77 y77Var = d9Var.c;
                if (y77Var != null && (w77Var = y77Var.e) != null) {
                    w77Var.R1(y77Var);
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
                vk0 vk0Var = ((kk0) this.c).m0;
                j2e j2eVar = vk0Var.c;
                j2e j2eVar2 = j2eVar;
                if (j2eVar == null) {
                    ?? obj2 = new Object();
                    vk0Var.c = obj2;
                    j2eVar2 = obj2;
                }
                j2eVar2.c((pk0) this.b);
                return;
            case 4:
                kw1 kw1Var = ((vu1) this.c).b;
                if (this == kw1Var.b6) {
                    kw1Var.ub((CharSequence) this.b, false);
                    kw1Var.b6 = null;
                    return;
                }
                return;
            case 5:
                jtb jtbVar = (jtb) this.b;
                boolean z3 = jtbVar.d.h;
                jtbVar.setChecked(!z3);
                ai2 ai2Var = ((wh2) this.c).d;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = ai2Var.E;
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
                bm.Y3(ai2Var.c);
                uh2 A0 = ai2Var.A0();
                ai2Var.F0();
                ai2Var.D0(A0);
                return;
            case 6:
                je3 je3Var = (je3) this.c;
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    he3 he3Var = (he3) obj3;
                    je3Var.B(he3Var);
                    je3Var.x.add(he3Var);
                }
                arrayList.clear();
                je3Var.v.remove(arrayList);
                return;
            case 7:
                ((e41) this.b).j();
                ((hy3) this.c).F = null;
                return;
            case 8:
                yz5 yz5Var = (yz5) this.b;
                ig9 ig9Var = yz5Var.e;
                c06 c06Var = (c06) this.c;
                RecyclerView recyclerView = c06Var.I;
                if (recyclerView != null && recyclerView.H && !yz5Var.w && ig9Var.b() != -1) {
                    rf9 itemAnimator = c06Var.I.getItemAnimator();
                    if (itemAnimator == null || !itemAnimator.k()) {
                        ArrayList arrayList2 = c06Var.G;
                        int size2 = arrayList2.size();
                        while (i < size2) {
                            if (((yz5) arrayList2.get(i)).x) {
                                i++;
                            }
                        }
                        c06Var.y.r(ig9Var);
                        return;
                    }
                    c06Var.I.post(this);
                    return;
                }
                return;
            case 9:
                ArrayList arrayList3 = (ArrayList) this.b;
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    if (arrayList3.get(i2) != null && ((mg2) arrayList3.get(i2)).a != null) {
                        ((mg2) arrayList3.get(i2)).a.m(0);
                    }
                }
                bm.f3(new qn6(this, arrayList3, (byte) 14));
                return;
            case 10:
                ((ir4) this.b).accept(this.c);
                return;
            case 11:
                try {
                    c();
                    return;
                } catch (Error e2) {
                    synchronized (((nga) this.c).b) {
                        ((nga) this.c).c = 1;
                        throw e2;
                    }
                }
            case 12:
                ol9 ol9Var = (ol9) this.c;
                try {
                    ((ol9) this.b).get();
                    ol9Var.k(null);
                    return;
                } catch (Exception e3) {
                    ol9Var.l(e3);
                    return;
                }
            case 13:
                ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this.c;
                shortcutInfoCompatSaverImpl.b.clear();
                ot otVar = shortcutInfoCompatSaverImpl.c;
                Iterator it = ((ht) otVar.values()).iterator();
                while (it.hasNext()) {
                    ((qd6) it.next()).cancel(false);
                }
                otVar.clear();
                shortcutInfoCompatSaverImpl.h((ol9) this.b);
                return;
            case 14:
                if (!(((ol9) this.b).a instanceof u3)) {
                    try {
                        ((Runnable) this.c).run();
                        ((ol9) this.b).k(null);
                        return;
                    } catch (Exception e4) {
                        ((ol9) this.b).l(e4);
                        return;
                    }
                }
                return;
            case 15:
                sd6 sd6Var = (sd6) this.c;
                rd6 rd6Var = ((td6) this.b).b;
                if (rd6Var != null) {
                    sd6Var.c(rd6Var.a);
                    return;
                }
                return;
            case 16:
                dj0 dj0Var = (dj0) this.b;
                pj0 pj0Var = (pj0) this.c;
                lj0 lj0Var = (lj0) dj0Var.f.c;
                oj0 oj0Var = dj0Var.f;
                if (lj0Var != null) {
                    ((lj0) oj0Var.c).m(pj0Var, null, null);
                    return;
                } else {
                    tud.h("BillingClient", "No valid listener is set in BroadcastManager");
                    return;
                }
            case 17:
                pj0 pj0Var2 = nxd.i;
                ((dj0) this.b).y(24, 4, pj0Var2);
                ((tv2) this.c).e(pj0Var2);
                return;
            case 18:
                pj0 pj0Var3 = nxd.i;
                ((dj0) this.b).y(24, 9, pj0Var3);
                psd psdVar = btd.b;
                ((r69) this.c).a(pj0Var3, jvd.e);
                return;
            case 19:
                ((nqd) this.b).V((v17) this.c);
                return;
            case 20:
                xsd xsdVar = ((qsd) this.b).c;
                ek6 ek6Var = xsd.H;
                String str = ((yid) this.c).a;
                if (!bf1.d(str, xsdVar.v)) {
                    xsdVar.v = str;
                    z = true;
                } else {
                    z = false;
                }
                xsd.H.b("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(xsdVar.o));
                qvf qvfVar = xsdVar.E;
                if (qvfVar != null && (z || xsdVar.o)) {
                    qvfVar.d();
                }
                xsdVar.o = false;
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                WearAuthListenerService wearAuthListenerService = ((cjd) this.c).c;
                dje djeVar = (dje) this.b;
                String str2 = djeVar.b;
                String str3 = djeVar.d;
                byte[] bArr = djeVar.c;
                if ("/tg-wear-auth/offer".equals(str2)) {
                    try {
                        Intent intent = new Intent(wearAuthListenerService, LaunchActivity.class);
                        intent.addFlags(268566528);
                        wearAuthListenerService.startActivity(intent);
                    } catch (Exception e5) {
                        mf4.e("wear-auth: failed to pop LaunchActivity", e5);
                    }
                }
                bm.f3(new szc(str2, str3, bArr, (byte) 8));
                return;
            case 24:
                hl4 hl4Var = (hl4) this.b;
                AtomicReference atomicReference = (AtomicReference) hl4Var.d;
                if (((Thread) atomicReference.getAndSet(Thread.currentThread())) != null) {
                    z2 = false;
                }
                o5f.k(z2);
                try {
                    ((Runnable) this.c).run();
                    atomicReference.set(null);
                    hl4Var.N();
                    return;
                } catch (Throwable th3) {
                    try {
                        atomicReference.set(null);
                        hl4Var.N();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            default:
                sqd sqdVar = (sqd) this.b;
                WearAuthListenerService wearAuthListenerService2 = ((cjd) this.c).c;
                sqdVar.b(wearAuthListenerService2);
                sqdVar.b(wearAuthListenerService2.n);
                return;
        }
    }

    public final String toString() {
        String str;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                xo3 xo3Var = new xo3(iw4.class.getSimpleName(), (byte) 23);
                kt4 kt4Var = new kt4((byte) 11, false);
                ((kt4) xo3Var.d).c = kt4Var;
                xo3Var.d = kt4Var;
                kt4Var.b = (hw4) obj;
                return xo3Var.toString();
            case 11:
                Runnable runnable = (Runnable) this.b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((nga) obj).c;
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

    public iw4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public iw4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public iw4(nga ngaVar) {
        this.a = (byte) 11;
        this.c = ngaVar;
    }

    public iw4(c06 c06Var, yz5 yz5Var, int i) {
        this.a = (byte) 8;
        this.c = c06Var;
        this.b = yz5Var;
    }
}
