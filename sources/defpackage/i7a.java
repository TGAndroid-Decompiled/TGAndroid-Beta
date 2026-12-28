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
public final class i7a implements Runnable {
    public final byte a;
    public final Object b;

    public i7a(Object obj, byte b) {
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
                j7a j7aVar = (j7a) obj;
                j7aVar.q = false;
                j7aVar.b.run();
                return;
            case 1:
                nm.U3(((n8a) obj).c, true, true);
                return;
            case 2:
                o4f o4fVar = ((daa) obj).c2;
                if (o4fVar != null) {
                    o4fVar.O(true);
                    return;
                }
                return;
            case 3:
                ((q00) obj).E();
                return;
            case 4:
                ((yaa) obj).f();
                return;
            case 5:
                new lt8(((yba) obj).d.O.f, 14, false).show();
                return;
            case 6:
                int i2 = cca.f0;
                new lt8(((cca) obj).O.f, 14, false).show();
                return;
            case 7:
                nm.J3(((kca) obj).l1);
                return;
            case 8:
                nm.h3((xda) obj);
                return;
            case 9:
                ((fcb) obj).a(null);
                return;
            case 10:
                vfa vfaVar = (vfa) obj;
                vfaVar.getNotificationCenter().a(vfaVar, 141);
                vfaVar.getNotificationCenter().a(vfaVar, 143);
                vfaVar.getNotificationCenter().a(vfaVar, 142);
                vfaVar.getNotificationCenter().a(vfaVar, 147);
                vfaVar.getNotificationCenter().a(vfaVar, 148);
                vfaVar.getNotificationCenter().a(vfaVar, 149);
                vfaVar.getNotificationCenter().a(vfaVar, 139);
                vfaVar.getNotificationCenter().a(vfaVar, 138);
                vfaVar.getNotificationCenter().a(vfaVar, 145);
                vfaVar.getNotificationCenter().a(vfaVar, 146);
                return;
            case 11:
                qq qqVar = (qq) obj;
                rfa rfaVar = (rfa) qqVar.a;
                Location location = (Location) qqVar.f;
                if (location != null) {
                    rfaVar.Q(location);
                } else {
                    rfaVar.P();
                }
                qqVar.c();
                return;
            case 12:
                Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16777216);
                ((lga) obj).i(createBitmap);
                return;
            case 13:
                ((jga) obj).a();
                return;
            case 14:
                kga kgaVar = (kga) obj;
                try {
                    if (!kgaVar.d.v) {
                        kgaVar.d.h();
                        kgaVar.c += kgaVar.d.x;
                        kgaVar.d.n.release();
                        lga lgaVar = kgaVar.d;
                        lgaVar.l = false;
                        int i3 = lgaVar.m + 1;
                        lgaVar.m = i3;
                        oh9 oh9Var = lgaVar.a;
                        if (i3 == oh9Var.d) {
                            lgaVar.m = 0;
                            lgaVar.r++;
                        } else {
                            i = i3;
                        }
                        lga lgaVar2 = kgaVar.d;
                        cj9 cj9Var = lgaVar2.c;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        lga lgaVar3 = kgaVar.d;
                        lgaVar2.n = cj9Var.o0((jy3) oh9Var.get(i), myLooper, lgaVar3, lgaVar3.d);
                        kgaVar.d.n.start();
                        return;
                    }
                    return;
                } catch (RuntimeException e) {
                    kgaVar.d.a(bb4.a(1000, e));
                    return;
                }
            case 15:
                ((SessionsActivity) obj).u0();
                return;
            case 16:
                ((xla) obj).b.S0(1);
                return;
            case 17:
                ((wz3) obj).setVisibility(8);
                return;
            case 18:
                ana anaVar = (ana) obj;
                wz3[] wz3VarArr = anaVar.a;
                if (anaVar.b != 1) {
                    for (wz3 wz3Var : wz3VarArr) {
                        hua huaVar = (hua) wz3Var.e;
                        huaVar.setAlpha(1.0f);
                        huaVar.setScaleX(1.0f);
                        huaVar.setScaleY(1.0f);
                        ((hua) wz3Var.f).setAlpha(0.0f);
                    }
                    anaVar.I = false;
                    nm.i3(anaVar.K, 4000L);
                    return;
                }
                anaVar.I = !anaVar.I;
                int length = wz3VarArr.length;
                while (i < length) {
                    wz3 wz3Var2 = wz3VarArr[i];
                    hua huaVar2 = (hua) wz3Var2.f;
                    ((hua) wz3Var2.e).setPivotX(0.0f);
                    huaVar2.setPivotX(0.0f);
                    boolean z = anaVar.I;
                    hua huaVar3 = (hua) wz3Var2.e;
                    if (z) {
                        huaVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        huaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        huaVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        huaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i++;
                }
                nm.i3(anaVar.K, 4000L);
                return;
            case 19:
                uqa uqaVar = ((koa) obj).L;
                if (uqaVar.r1) {
                    uqaVar.s1(false);
                    return;
                }
                return;
            case 20:
                ((uqa) ((s30) obj).b).E1(false);
                return;
            case 21:
                e eVar = ((ipa) obj).f.k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 22:
                ((i7a) obj).run();
                return;
            case 23:
                gqa gqaVar = (gqa) obj;
                ArrayList arrayList = gqaVar.f;
                if (gqaVar.h) {
                    gqaVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i < arrayList.size()) {
                        if (((r1a) arrayList.get(i)).b) {
                            arrayList2.add(Long.valueOf(((r1a) arrayList.get(i)).a));
                        }
                        i++;
                    }
                    s1a J1 = gqaVar.y.k1.getMessagesController().J1();
                    ArrayList d = s1a.d(J1.j);
                    int i4 = J1.a;
                    if (b6f.h(i4).p()) {
                        f = gj7.w1(i4).r4.y2.f();
                    } else {
                        f = gj7.w1(i4).r4.x2.f();
                    }
                    if (arrayList2.size() <= f && !s1a.j(d, arrayList2)) {
                        J1.o(arrayList2);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                ((hqa) obj).F();
                return;
            case 25:
                ((xqa) obj).i();
                return;
            case 26:
                wa7 wa7Var = (wa7) obj;
                synchronized (((ArrayDeque) wa7Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) wa7Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) wa7Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            case 27:
                ti2 ti2Var = (ti2) obj;
                ((jua) ti2Var.c).d.a(ti2Var.b);
                return;
            case 28:
                ((zua) obj).E();
                return;
            default:
                ((wwa) obj).f();
                return;
        }
    }
}
