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
public final class jz9 implements Runnable {
    public final byte a;
    public final Object b;

    public jz9(Object obj, byte b) {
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
                ((kj3) obj).q();
                return;
            case 1:
                h0a h0aVar = (h0a) obj;
                ArrayList arrayList = h0aVar.f;
                if (!arrayList.isEmpty()) {
                    h0aVar.getMessagesController().X3(arrayList, null, null, false, 0);
                    arrayList.clear();
                    return;
                }
                return;
            case 2:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((xf8) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    return;
                }
                return;
            case 3:
                v0a v0aVar = (v0a) ((gh9) obj).b;
                v0aVar.R = true;
                v0aVar.O.invalidate();
                return;
            case 4:
                ((y0a) obj).k();
                return;
            case 5:
                ec2 ec2Var = ((i1a) obj).n;
                if (ec2Var != null) {
                    ec2Var.invalidate();
                    return;
                }
                return;
            case 6:
                n1a n1aVar = (n1a) obj;
                n1aVar.q = false;
                n1aVar.b.run();
                return;
            case 7:
                gl.Q3(((p2a) obj).c, true, true);
                return;
            case 8:
                ccc cccVar = ((m4a) obj).d2;
                if (cccVar != null) {
                    cccVar.O(true);
                    return;
                }
                return;
            case 9:
                ((f4a) obj).a();
                return;
            case 10:
                ((g5a) obj).f();
                return;
            case 11:
                new an8(((g6a) obj).d.L.f, 14, false).show();
                return;
            case 12:
                int i2 = k6a.c0;
                new an8(((k6a) obj).L.f, 14, false).show();
                return;
            case 13:
                gl.F3(((s6a) obj).m1);
                return;
            case 14:
                gl.d3((b8a) obj);
                return;
            case 15:
                ((t6b) obj).a(null);
                return;
            case 16:
                eaa eaaVar = (eaa) obj;
                eaaVar.getNotificationCenter().a(eaaVar, 139);
                eaaVar.getNotificationCenter().a(eaaVar, 141);
                eaaVar.getNotificationCenter().a(eaaVar, 140);
                eaaVar.getNotificationCenter().a(eaaVar, 145);
                eaaVar.getNotificationCenter().a(eaaVar, 146);
                eaaVar.getNotificationCenter().a(eaaVar, 147);
                eaaVar.getNotificationCenter().a(eaaVar, 137);
                eaaVar.getNotificationCenter().a(eaaVar, 136);
                eaaVar.getNotificationCenter().a(eaaVar, 143);
                eaaVar.getNotificationCenter().a(eaaVar, 144);
                return;
            case 17:
                ep epVar = (ep) obj;
                aaa aaaVar = (aaa) epVar.a;
                Location location = (Location) epVar.f;
                if (location != null) {
                    aaaVar.T(location);
                } else {
                    aaaVar.O();
                }
                epVar.c();
                return;
            case 18:
                ((SessionsActivity) obj).k0();
                return;
            case 19:
                ((dga) obj).b.X0(1);
                return;
            case 20:
                ((hw3) obj).setVisibility(8);
                return;
            case 21:
                fha fhaVar = (fha) obj;
                hw3[] hw3VarArr = fhaVar.a;
                if (fhaVar.b != 1) {
                    for (hw3 hw3Var : hw3VarArr) {
                        qoa qoaVar = (qoa) hw3Var.e;
                        qoaVar.setAlpha(1.0f);
                        qoaVar.setScaleX(1.0f);
                        qoaVar.setScaleY(1.0f);
                        ((qoa) hw3Var.f).setAlpha(0.0f);
                    }
                    fhaVar.F = false;
                    gl.e3(fhaVar.H, 4000L);
                    return;
                }
                fhaVar.F = !fhaVar.F;
                int length = hw3VarArr.length;
                while (i < length) {
                    hw3 hw3Var2 = hw3VarArr[i];
                    qoa qoaVar2 = (qoa) hw3Var2.f;
                    ((qoa) hw3Var2.e).setPivotX(0.0f);
                    qoaVar2.setPivotX(0.0f);
                    boolean z = fhaVar.F;
                    qoa qoaVar3 = (qoa) hw3Var2.e;
                    if (z) {
                        qoaVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        qoaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        qoaVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        qoaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i++;
                }
                gl.e3(fhaVar.H, 4000L);
                return;
            case 22:
                sla slaVar = ((oia) obj).H;
                if (slaVar.F1) {
                    slaVar.l1(false);
                    return;
                }
                return;
            case 23:
                ((xja) obj).a.z1(false);
                return;
            case 24:
                e eVar = ((eka) obj).f.y1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 25:
                ((jz9) obj).run();
                return;
            case 26:
                dla dlaVar = (dla) obj;
                ArrayList arrayList2 = dlaVar.f;
                if (dlaVar.h) {
                    dlaVar.h = false;
                    ArrayList arrayList3 = new ArrayList();
                    while (i < arrayList2.size()) {
                        if (((vv9) arrayList2.get(i)).b) {
                            arrayList3.add(Long.valueOf(((vv9) arrayList2.get(i)).a));
                        }
                        i++;
                    }
                    wv9 F1 = dlaVar.y.y1.getMessagesController().F1();
                    ArrayList d = wv9.d(F1.j);
                    int i3 = F1.a;
                    if (pdc.h(i3).p()) {
                        f = ce7.s1(i3).l4.q2.f();
                    } else {
                        f = ce7.s1(i3).l4.p2.f();
                    }
                    if (arrayList3.size() <= f && !wv9.j(d, arrayList3)) {
                        F1.o(arrayList3);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                ((ela) obj).F();
                return;
            case 28:
                ((vla) obj).h();
                return;
            default:
                uq9 uq9Var = (uq9) obj;
                synchronized (((ArrayDeque) uq9Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) uq9Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) uq9Var.c).iterator();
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
