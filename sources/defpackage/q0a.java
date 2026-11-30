package defpackage;

import android.content.SharedPreferences;
import android.location.Location;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
public final class q0a implements Runnable {
    public final byte a;
    public final Object b;

    public q0a(Object obj, byte b) {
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
                ((mj3) obj).q();
                return;
            case 1:
                o1a o1aVar = (o1a) obj;
                ArrayList arrayList = o1aVar.f;
                if (!arrayList.isEmpty()) {
                    o1aVar.getMessagesController().X3(arrayList, null, null, false, 0);
                    arrayList.clear();
                    return;
                }
                return;
            case 2:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((fh8) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    return;
                }
                return;
            case 3:
                c2a c2aVar = (c2a) ((es8) obj).b;
                c2aVar.R = true;
                c2aVar.O.invalidate();
                return;
            case 4:
                ((f2a) obj).k();
                return;
            case 5:
                fc2 fc2Var = ((p2a) obj).n;
                if (fc2Var != null) {
                    fc2Var.invalidate();
                    return;
                }
                return;
            case 6:
                u2a u2aVar = (u2a) obj;
                u2aVar.q = false;
                u2aVar.b.run();
                return;
            case 7:
                hl.Q3(((w3a) obj).c, true, true);
                return;
            case 8:
                jdc jdcVar = ((u5a) obj).d2;
                if (jdcVar != null) {
                    jdcVar.O(true);
                    return;
                }
                return;
            case 9:
                ((n5a) obj).a();
                return;
            case 10:
                ((n6a) obj).f();
                return;
            case 11:
                new io8(((n7a) obj).d.L.f, 14, false).show();
                return;
            case 12:
                int i2 = r7a.c0;
                new io8(((r7a) obj).L.f, 14, false).show();
                return;
            case 13:
                hl.F3(((z7a) obj).m1);
                return;
            case 14:
                hl.d3((i9a) obj);
                return;
            case 15:
                ((z7b) obj).a(null);
                return;
            case 16:
                kba kbaVar = (kba) obj;
                kbaVar.getNotificationCenter().a(kbaVar, 139);
                kbaVar.getNotificationCenter().a(kbaVar, 141);
                kbaVar.getNotificationCenter().a(kbaVar, 140);
                kbaVar.getNotificationCenter().a(kbaVar, 145);
                kbaVar.getNotificationCenter().a(kbaVar, 146);
                kbaVar.getNotificationCenter().a(kbaVar, 147);
                kbaVar.getNotificationCenter().a(kbaVar, 137);
                kbaVar.getNotificationCenter().a(kbaVar, 136);
                kbaVar.getNotificationCenter().a(kbaVar, 143);
                kbaVar.getNotificationCenter().a(kbaVar, 144);
                return;
            case 17:
                ep epVar = (ep) obj;
                gba gbaVar = (gba) epVar.a;
                Location location = (Location) epVar.f;
                if (location != null) {
                    gbaVar.P(location);
                } else {
                    gbaVar.L();
                }
                epVar.c();
                return;
            case 18:
                ((SessionsActivity) obj).l0();
                return;
            case 19:
                ((jha) obj).b.X0(1);
                return;
            case 20:
                ((kw3) obj).setVisibility(8);
                return;
            case 21:
                lia liaVar = (lia) obj;
                kw3[] kw3VarArr = liaVar.a;
                if (liaVar.b != 1) {
                    for (kw3 kw3Var : kw3VarArr) {
                        xpa xpaVar = (xpa) kw3Var.e;
                        xpaVar.setAlpha(1.0f);
                        xpaVar.setScaleX(1.0f);
                        xpaVar.setScaleY(1.0f);
                        ((xpa) kw3Var.f).setAlpha(0.0f);
                    }
                    liaVar.F = false;
                    hl.e3(liaVar.H, 4000L);
                    return;
                }
                liaVar.F = !liaVar.F;
                int length = kw3VarArr.length;
                while (i < length) {
                    kw3 kw3Var2 = kw3VarArr[i];
                    xpa xpaVar2 = (xpa) kw3Var2.f;
                    ((xpa) kw3Var2.e).setPivotX(0.0f);
                    xpaVar2.setPivotX(0.0f);
                    boolean z = liaVar.F;
                    xpa xpaVar3 = (xpa) kw3Var2.e;
                    if (z) {
                        xpaVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        xpaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        xpaVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        xpaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i++;
                }
                hl.e3(liaVar.H, 4000L);
                return;
            case 22:
                yma ymaVar = ((vja) obj).H;
                if (ymaVar.F1) {
                    ymaVar.l1(false);
                    return;
                }
                return;
            case 23:
                ((dla) obj).a.z1(false);
                return;
            case 24:
                e eVar = ((kla) obj).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 25:
                ((q0a) obj).run();
                return;
            case 26:
                jma jmaVar = (jma) obj;
                ArrayList arrayList2 = jmaVar.f;
                if (jmaVar.h) {
                    jmaVar.h = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        if (((dx9) arrayList2.get(i)).b) {
                            arrayList3.add(Long.valueOf(((dx9) arrayList2.get(i)).a));
                        }
                        i++;
                    }
                    ex9 F1 = jmaVar.y.y1.getMessagesController().F1();
                    ArrayList d = ex9.d(F1.j);
                    int i3 = F1.a;
                    if (wec.h(i3).p()) {
                        f = ef7.s1(i3).l4.r2.f();
                    } else {
                        f = ef7.s1(i3).l4.q2.f();
                    }
                    if (arrayList3.size() <= f && !ex9.j(d, arrayList3)) {
                        F1.o(arrayList3);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                ((kma) obj).F();
                return;
            case 28:
                ((cna) obj).h();
                return;
            default:
                er9 er9Var = (er9) obj;
                synchronized (((ArrayDeque) er9Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) er9Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) er9Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
        }
    }
}
