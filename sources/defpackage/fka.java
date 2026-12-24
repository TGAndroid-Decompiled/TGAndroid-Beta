package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.location.Location;
import android.os.Looper;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
public final class fka implements Runnable {
    public final byte a;
    public final Object b;

    public fka(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        int f;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((gka) obj).a();
                return;
            case 1:
                ((ila) obj).f();
                return;
            case 2:
                new z19(((ima) obj).d.O.f, 14, false).show();
                return;
            case 3:
                int i2 = mma.f0;
                new z19(((mma) obj).O.f, 14, false).show();
                return;
            case 4:
                cn.I3(((uma) obj).l1);
                return;
            case 5:
                cn.g3((goa) obj);
                return;
            case 6:
                ((unb) obj).a(null);
                return;
            case 7:
                eqa eqaVar = (eqa) obj;
                eqaVar.getNotificationCenter().a(eqaVar, 141);
                eqaVar.getNotificationCenter().a(eqaVar, 143);
                eqaVar.getNotificationCenter().a(eqaVar, 142);
                eqaVar.getNotificationCenter().a(eqaVar, 147);
                eqaVar.getNotificationCenter().a(eqaVar, 148);
                eqaVar.getNotificationCenter().a(eqaVar, 149);
                eqaVar.getNotificationCenter().a(eqaVar, 139);
                eqaVar.getNotificationCenter().a(eqaVar, 138);
                eqaVar.getNotificationCenter().a(eqaVar, 145);
                eqaVar.getNotificationCenter().a(eqaVar, 146);
                return;
            case 8:
                fr frVar = (fr) obj;
                aqa aqaVar = (aqa) frVar.a;
                Location location = (Location) frVar.f;
                if (location != null) {
                    aqaVar.D1(location);
                } else {
                    aqaVar.n1();
                }
                frVar.c();
                return;
            case 9:
                Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16777216);
                ((wqa) obj).i(createBitmap);
                return;
            case 10:
                ((uqa) obj).a();
                return;
            case 11:
                vqa vqaVar = (vqa) obj;
                try {
                    if (!vqaVar.d.v) {
                        vqaVar.d.h();
                        vqaVar.c += vqaVar.d.x;
                        vqaVar.d.n.release();
                        wqa wqaVar = vqaVar.d;
                        wqaVar.l = false;
                        int i3 = wqaVar.m + 1;
                        wqaVar.m = i3;
                        zq9 zq9Var = wqaVar.a;
                        if (i3 == zq9Var.d) {
                            wqaVar.m = 0;
                            wqaVar.r++;
                        } else {
                            i = i3;
                        }
                        wqa wqaVar2 = vqaVar.d;
                        ct4 ct4Var = wqaVar2.c;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        wqa wqaVar3 = vqaVar.d;
                        wqaVar2.n = ct4Var.q((q14) zq9Var.get(i), myLooper, wqaVar3, wqaVar3.d);
                        vqaVar.d.n.start();
                        return;
                    }
                    return;
                } catch (RuntimeException e) {
                    vqaVar.d.a(xe4.a(1000, e));
                    return;
                }
            case 12:
                ((SessionsActivity) obj).t0();
                return;
            case 13:
                ((pwa) obj).b.S0(1);
                return;
            case 14:
                ((d34) obj).setVisibility(8);
                return;
            case 15:
                txa txaVar = (txa) obj;
                d34[] d34VarArr = txaVar.a;
                if (txaVar.b != 1) {
                    for (d34 d34Var : d34VarArr) {
                        p5b p5bVar = (p5b) d34Var.e;
                        p5bVar.setAlpha(1.0f);
                        p5bVar.setScaleX(1.0f);
                        p5bVar.setScaleY(1.0f);
                        ((p5b) d34Var.f).setAlpha(0.0f);
                    }
                    txaVar.I = false;
                    cn.h3(txaVar.K, 4000L);
                    return;
                }
                txaVar.I = !txaVar.I;
                int length = d34VarArr.length;
                while (i < length) {
                    d34 d34Var2 = d34VarArr[i];
                    p5b p5bVar2 = (p5b) d34Var2.f;
                    ((p5b) d34Var2.e).setPivotX(0.0f);
                    p5bVar2.setPivotX(0.0f);
                    boolean z = txaVar.I;
                    p5b p5bVar3 = (p5b) d34Var2.e;
                    if (z) {
                        p5bVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        p5bVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        p5bVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        p5bVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i++;
                }
                cn.h3(txaVar.K, 4000L);
                return;
            case 16:
                a2b a2bVar = ((cza) obj).L;
                if (a2bVar.r1) {
                    a2bVar.r1(false);
                    return;
                }
                return;
            case 17:
                ((h0b) obj).a.D1(false);
                return;
            case 18:
                e eVar = ((n0b) obj).f.k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 19:
                ((fka) obj).run();
                return;
            case 20:
                l1b l1bVar = (l1b) obj;
                ArrayList arrayList = l1bVar.f;
                if (l1bVar.h) {
                    l1bVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i < arrayList.size()) {
                        if (((pba) arrayList.get(i)).b) {
                            arrayList2.add(Long.valueOf(((pba) arrayList.get(i)).a));
                        }
                        i++;
                    }
                    qba I1 = l1bVar.y.k1.getMessagesController().I1();
                    ArrayList d = qba.d(I1.j);
                    int i4 = I1.a;
                    if (hwc.h(i4).p()) {
                        f = pq7.v1(i4).r4.x2.f();
                    } else {
                        f = pq7.v1(i4).r4.w2.f();
                    }
                    if (arrayList2.size() <= f && !qba.j(d, arrayList2)) {
                        I1.o(arrayList2);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ((m1b) obj).F();
                return;
            case 22:
                ((d2b) obj).i();
                return;
            case 23:
                xh8 xh8Var = (xh8) obj;
                synchronized (((ArrayDeque) xh8Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) xh8Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) xh8Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 24:
                pl2 pl2Var = (pl2) obj;
                ((r5b) pl2Var.c).d.a(pl2Var.b);
                return;
            case 25:
                ((i6b) obj).E();
                return;
            case 26:
                ((f8b) obj).f();
                return;
            case 27:
                ((pab) obj).onBackPressed();
                return;
            case 28:
                rdd rddVar = (rdd) obj;
                mgd mgdVar = rddVar.c.s0;
                if (mgdVar != null) {
                    TL_wallet.nftItem nftitem = rddVar.b;
                    if (mgdVar.B()) {
                        mgdVar.e0(mgdVar.w(nftitem));
                        return;
                    }
                    return;
                }
                return;
            default:
                sdd sddVar = (sdd) obj;
                mgd mgdVar2 = sddVar.b.s0;
                if (mgdVar2 != null) {
                    mgdVar2.d0(sddVar.a);
                    return;
                }
                return;
        }
    }
}
