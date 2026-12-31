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
public final class d5a implements Runnable {
    public final byte a;
    public final Object b;

    public d5a(Object obj, byte b) {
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
                pm.U3(((h4a) obj).c, true, true);
                return;
            case 1:
                kgf kgfVar = ((y5a) obj).c2;
                if (kgfVar != null) {
                    kgfVar.O(true);
                    return;
                }
                return;
            case 2:
                ((m00) obj).G();
                return;
            case 3:
                ((s6a) obj).f();
                return;
            case 4:
                new gq8(((u7a) ((st) obj).e).O.f, 14, false).show();
                return;
            case 5:
                int i2 = u7a.f0;
                new gq8(((u7a) obj).O.f, 14, false).show();
                return;
            case 6:
                pm.J3(((c8a) obj).l1);
                return;
            case 7:
                pm.h3((h9a) obj);
                return;
            case 8:
                ((y6b) obj).a(null);
                return;
            case 9:
                hba hbaVar = (hba) obj;
                hbaVar.getNotificationCenter().a(hbaVar, 141);
                hbaVar.getNotificationCenter().a(hbaVar, 143);
                hbaVar.getNotificationCenter().a(hbaVar, 142);
                hbaVar.getNotificationCenter().a(hbaVar, 147);
                hbaVar.getNotificationCenter().a(hbaVar, 148);
                hbaVar.getNotificationCenter().a(hbaVar, 149);
                hbaVar.getNotificationCenter().a(hbaVar, 139);
                hbaVar.getNotificationCenter().a(hbaVar, 138);
                hbaVar.getNotificationCenter().a(hbaVar, 145);
                hbaVar.getNotificationCenter().a(hbaVar, 146);
                return;
            case 10:
                sq sqVar = (sq) obj;
                dba dbaVar = (dba) sqVar.a;
                Location location = (Location) sqVar.f;
                if (location != null) {
                    dbaVar.Z(location);
                } else {
                    dbaVar.B();
                }
                sqVar.d();
                return;
            case 11:
                Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16777216);
                ((yba) obj).i(createBitmap);
                return;
            case 12:
                ((wba) obj).a();
                return;
            case 13:
                xba xbaVar = (xba) obj;
                try {
                    if (!xbaVar.d.v) {
                        xbaVar.d.h();
                        xbaVar.c += xbaVar.d.x;
                        xbaVar.d.n.release();
                        yba ybaVar = xbaVar.d;
                        ybaVar.l = false;
                        int i3 = ybaVar.m + 1;
                        ybaVar.m = i3;
                        wd9 wd9Var = ybaVar.a;
                        if (i3 == wd9Var.d) {
                            ybaVar.m = 0;
                            ybaVar.r++;
                        } else {
                            i = i3;
                        }
                        yba ybaVar2 = xbaVar.d;
                        k49 k49Var = ybaVar2.c;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        yba ybaVar3 = xbaVar.d;
                        ybaVar2.n = k49Var.r((tw3) wd9Var.get(i), myLooper, ybaVar3, ybaVar3.d);
                        xbaVar.d.n.start();
                        return;
                    }
                    return;
                } catch (RuntimeException e) {
                    xbaVar.d.a(b94.a(1000, e));
                    return;
                }
            case 14:
                ((SessionsActivity) obj).t0();
                return;
            case 15:
                ((iha) obj).b.S0(1);
                return;
            case 16:
                ((gy3) obj).setVisibility(8);
                return;
            case 17:
                jia jiaVar = (jia) obj;
                gy3[] gy3VarArr = jiaVar.a;
                if (jiaVar.b != 1) {
                    for (gy3 gy3Var : gy3VarArr) {
                        kpa kpaVar = (kpa) gy3Var.e;
                        kpaVar.setAlpha(1.0f);
                        kpaVar.setScaleX(1.0f);
                        kpaVar.setScaleY(1.0f);
                        ((kpa) gy3Var.f).setAlpha(0.0f);
                    }
                    jiaVar.I = false;
                    pm.i3(jiaVar.K, 4000L);
                    return;
                }
                jiaVar.I = !jiaVar.I;
                int length = gy3VarArr.length;
                while (i < length) {
                    gy3 gy3Var2 = gy3VarArr[i];
                    kpa kpaVar2 = (kpa) gy3Var2.f;
                    ((kpa) gy3Var2.e).setPivotX(0.0f);
                    kpaVar2.setPivotX(0.0f);
                    boolean z = jiaVar.I;
                    kpa kpaVar3 = (kpa) gy3Var2.e;
                    if (z) {
                        kpaVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        kpaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        kpaVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        kpaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i++;
                }
                pm.i3(jiaVar.K, 4000L);
                return;
            case 18:
                tla tlaVar = ((rja) obj).L;
                if (tlaVar.r1) {
                    tlaVar.s1(false);
                    return;
                }
                return;
            case 19:
                ((tla) ((n30) obj).b).E1(false);
                return;
            case 20:
                e eVar = ((mka) obj).f.k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 21:
                ((d5a) obj).run();
                return;
            case 22:
                gla glaVar = (gla) obj;
                ArrayList arrayList = glaVar.f;
                if (glaVar.h) {
                    glaVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i < arrayList.size()) {
                        if (((ox9) arrayList.get(i)).b) {
                            arrayList2.add(Long.valueOf(((ox9) arrayList.get(i)).a));
                        }
                        i++;
                    }
                    px9 J1 = glaVar.y.k1.getMessagesController().J1();
                    ArrayList d = px9.d(J1.j);
                    int i4 = J1.a;
                    if (zhf.h(i4).p()) {
                        f = gg7.w1(i4).r4.A2.f();
                    } else {
                        f = gg7.w1(i4).r4.z2.f();
                    }
                    if (arrayList2.size() <= f && !px9.j(d, arrayList2)) {
                        J1.o(arrayList2);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                ((hla) obj).F();
                return;
            case 24:
                ((wla) obj).i();
                return;
            case 25:
                c27 c27Var = (c27) obj;
                synchronized (((ArrayDeque) c27Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) c27Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) c27Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 26:
                hh2 hh2Var = (hh2) obj;
                ((mpa) hh2Var.c).d.a(hh2Var.b);
                return;
            case 27:
                ((cqa) obj).E();
                return;
            case 28:
                ((zra) obj).f();
                return;
            default:
                ((iua) obj).onBackPressed();
                return;
        }
    }
}
