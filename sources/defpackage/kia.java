package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.location.Location;
import android.os.Looper;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SessionsActivity;
public final class kia implements Runnable {
    public final byte a;
    public final Object b;

    public kia(Object obj, byte b) {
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
                cn.T3(((oha) obj).c, true, true);
                return;
            case 1:
                jtc jtcVar = ((mja) obj).c2;
                if (jtcVar != null) {
                    jtcVar.O(true);
                    return;
                }
                return;
            case 2:
                ((fja) obj).a();
                return;
            case 3:
                ((hka) obj).f();
                return;
            case 4:
                new a19(((ila) obj).d.O.f, 14, false).show();
                return;
            case 5:
                int i2 = mla.f0;
                new a19(((mla) obj).O.f, 14, false).show();
                return;
            case 6:
                cn.I3(((ula) obj).l1);
                return;
            case 7:
                cn.g3((gna) obj);
                return;
            case 8:
                ((vmb) obj).a(null);
                return;
            case 9:
                epa epaVar = (epa) obj;
                epaVar.getNotificationCenter().a(epaVar, 141);
                epaVar.getNotificationCenter().a(epaVar, 143);
                epaVar.getNotificationCenter().a(epaVar, 142);
                epaVar.getNotificationCenter().a(epaVar, 147);
                epaVar.getNotificationCenter().a(epaVar, 148);
                epaVar.getNotificationCenter().a(epaVar, 149);
                epaVar.getNotificationCenter().a(epaVar, 139);
                epaVar.getNotificationCenter().a(epaVar, 138);
                epaVar.getNotificationCenter().a(epaVar, 145);
                epaVar.getNotificationCenter().a(epaVar, 146);
                return;
            case 10:
                fr frVar = (fr) obj;
                apa apaVar = (apa) frVar.a;
                Location location = (Location) frVar.f;
                if (location != null) {
                    apaVar.C1(location);
                } else {
                    apaVar.m1();
                }
                frVar.c();
                return;
            case 11:
                Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16777216);
                ((wpa) obj).i(createBitmap);
                return;
            case 12:
                ((upa) obj).a();
                return;
            case 13:
                vpa vpaVar = (vpa) obj;
                try {
                    if (!vpaVar.d.v) {
                        vpaVar.d.h();
                        vpaVar.c += vpaVar.d.x;
                        vpaVar.d.n.release();
                        wpa wpaVar = vpaVar.d;
                        wpaVar.l = false;
                        int i3 = wpaVar.m + 1;
                        wpaVar.m = i3;
                        zp9 zp9Var = wpaVar.a;
                        if (i3 == zp9Var.d) {
                            wpaVar.m = 0;
                            wpaVar.r++;
                        } else {
                            i = i3;
                        }
                        wpa wpaVar2 = vpaVar.d;
                        at4 at4Var = wpaVar2.c;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        wpa wpaVar3 = vpaVar.d;
                        wpaVar2.n = at4Var.q((o14) zp9Var.get(i), myLooper, wpaVar3, wpaVar3.d);
                        vpaVar.d.n.start();
                        return;
                    }
                    return;
                } catch (RuntimeException e) {
                    vpaVar.d.a(ve4.a(1000, e));
                    return;
                }
            case 14:
                ((SessionsActivity) obj).t0();
                return;
            case 15:
                ((pva) obj).b.S0(1);
                return;
            case 16:
                ((b34) obj).setVisibility(8);
                return;
            case 17:
                swa swaVar = (swa) obj;
                b34[] b34VarArr = swaVar.a;
                if (swaVar.b != 1) {
                    for (b34 b34Var : b34VarArr) {
                        q4b q4bVar = (q4b) b34Var.e;
                        q4bVar.setAlpha(1.0f);
                        q4bVar.setScaleX(1.0f);
                        q4bVar.setScaleY(1.0f);
                        ((q4b) b34Var.f).setAlpha(0.0f);
                    }
                    swaVar.I = false;
                    cn.h3(swaVar.K, 4000L);
                    return;
                }
                swaVar.I = !swaVar.I;
                int length = b34VarArr.length;
                while (i < length) {
                    b34 b34Var2 = b34VarArr[i];
                    q4b q4bVar2 = (q4b) b34Var2.f;
                    ((q4b) b34Var2.e).setPivotX(0.0f);
                    q4bVar2.setPivotX(0.0f);
                    boolean z = swaVar.I;
                    q4b q4bVar3 = (q4b) b34Var2.e;
                    if (z) {
                        q4bVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        q4bVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        q4bVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        q4bVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i++;
                }
                cn.h3(swaVar.K, 4000L);
                return;
            case 18:
                a1b a1bVar = ((cya) obj).L;
                if (a1bVar.r1) {
                    a1bVar.r1(false);
                    return;
                }
                return;
            case 19:
                ((hza) obj).a.D1(false);
                return;
            case 20:
                e eVar = ((nza) obj).f.k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 21:
                ((kia) obj).run();
                return;
            case 22:
                l0b l0bVar = (l0b) obj;
                ArrayList arrayList = l0bVar.f;
                if (l0bVar.h) {
                    l0bVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i < arrayList.size()) {
                        if (((paa) arrayList.get(i)).b) {
                            arrayList2.add(Long.valueOf(((paa) arrayList.get(i)).a));
                        }
                        i++;
                    }
                    qaa J1 = l0bVar.y.k1.getMessagesController().J1();
                    ArrayList d = qaa.d(J1.j);
                    int i4 = J1.a;
                    if (yuc.h(i4).p()) {
                        f = cq7.w1(i4).r4.x2.f();
                    } else {
                        f = cq7.w1(i4).r4.w2.f();
                    }
                    if (arrayList2.size() <= f && !qaa.j(d, arrayList2)) {
                        J1.o(arrayList2);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                ((m0b) obj).F();
                return;
            case 24:
                ((d1b) obj).i();
                return;
            case 25:
                xg8 xg8Var = (xg8) obj;
                synchronized (((ArrayDeque) xg8Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) xg8Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) xg8Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 26:
                nl2 nl2Var = (nl2) obj;
                ((s4b) nl2Var.c).d.a(nl2Var.b);
                return;
            case 27:
                ((j5b) obj).E();
                return;
            case 28:
                ((g7b) obj).f();
                return;
            default:
                ((q9b) obj).onBackPressed();
                return;
        }
    }
}
