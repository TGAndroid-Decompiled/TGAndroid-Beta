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
public final class l8a implements Runnable {
    public final byte a;
    public final Object b;

    public l8a(Object obj, byte b) {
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
                ((m8a) obj).k();
                return;
            case 1:
                pd2 pd2Var = ((z8a) obj).n;
                if (pd2Var != null) {
                    pd2Var.invalidate();
                    return;
                }
                return;
            case 2:
                e9a e9aVar = (e9a) obj;
                e9aVar.q = false;
                e9aVar.b.run();
                return;
            case 3:
                nm.U3(((iaa) obj).c, true, true);
                return;
            case 4:
                f8f f8fVar = ((yba) obj).c2;
                if (f8fVar != null) {
                    f8fVar.O(true);
                    return;
                }
                return;
            case 5:
                ((q00) obj).E();
                return;
            case 6:
                ((sca) obj).f();
                return;
            case 7:
                new dv8(((sda) obj).d.O.f, 14, false).show();
                return;
            case 8:
                int i2 = wda.f0;
                new dv8(((wda) obj).O.f, 14, false).show();
                return;
            case 9:
                nm.J3(((eea) obj).l1);
                return;
            case 10:
                nm.h3((qfa) obj);
                return;
            case 11:
                ((ydb) obj).a(null);
                return;
            case 12:
                oha ohaVar = (oha) obj;
                ohaVar.getNotificationCenter().a(ohaVar, 141);
                ohaVar.getNotificationCenter().a(ohaVar, 143);
                ohaVar.getNotificationCenter().a(ohaVar, 142);
                ohaVar.getNotificationCenter().a(ohaVar, 147);
                ohaVar.getNotificationCenter().a(ohaVar, 148);
                ohaVar.getNotificationCenter().a(ohaVar, 149);
                ohaVar.getNotificationCenter().a(ohaVar, 139);
                ohaVar.getNotificationCenter().a(ohaVar, 138);
                ohaVar.getNotificationCenter().a(ohaVar, 145);
                ohaVar.getNotificationCenter().a(ohaVar, 146);
                return;
            case 13:
                qq qqVar = (qq) obj;
                kha khaVar = (kha) qqVar.a;
                Location location = (Location) qqVar.f;
                if (location != null) {
                    khaVar.Q(location);
                } else {
                    khaVar.P();
                }
                qqVar.c();
                return;
            case 14:
                Bitmap createBitmap = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
                createBitmap.eraseColor(-16777216);
                ((fia) obj).i(createBitmap);
                return;
            case 15:
                ((dia) obj).a();
                return;
            case 16:
                eia eiaVar = (eia) obj;
                try {
                    if (!eiaVar.d.v) {
                        eiaVar.d.h();
                        eiaVar.c += eiaVar.d.x;
                        eiaVar.d.n.release();
                        fia fiaVar = eiaVar.d;
                        fiaVar.l = false;
                        int i3 = fiaVar.m + 1;
                        fiaVar.m = i3;
                        gj9 gj9Var = fiaVar.a;
                        if (i3 == gj9Var.d) {
                            fiaVar.m = 0;
                            fiaVar.r++;
                        } else {
                            i = i3;
                        }
                        fia fiaVar2 = eiaVar.d;
                        uk9 uk9Var = fiaVar2.c;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        fia fiaVar3 = eiaVar.d;
                        fiaVar2.n = uk9Var.n0((ky3) gj9Var.get(i), myLooper, fiaVar3, fiaVar3.d);
                        eiaVar.d.n.start();
                        return;
                    }
                    return;
                } catch (RuntimeException e) {
                    eiaVar.d.a(cb4.a(1000, e));
                    return;
                }
            case 17:
                ((SessionsActivity) obj).u0();
                return;
            case 18:
                ((tna) obj).b.S0(1);
                return;
            case 19:
                ((xz3) obj).setVisibility(8);
                return;
            case 20:
                voa voaVar = (voa) obj;
                xz3[] xz3VarArr = voaVar.a;
                if (voaVar.b != 1) {
                    for (xz3 xz3Var : xz3VarArr) {
                        bwa bwaVar = (bwa) xz3Var.e;
                        bwaVar.setAlpha(1.0f);
                        bwaVar.setScaleX(1.0f);
                        bwaVar.setScaleY(1.0f);
                        ((bwa) xz3Var.f).setAlpha(0.0f);
                    }
                    voaVar.I = false;
                    nm.i3(voaVar.K, 4000L);
                    return;
                }
                voaVar.I = !voaVar.I;
                int length = xz3VarArr.length;
                while (i < length) {
                    xz3 xz3Var2 = xz3VarArr[i];
                    bwa bwaVar2 = (bwa) xz3Var2.f;
                    ((bwa) xz3Var2.e).setPivotX(0.0f);
                    bwaVar2.setPivotX(0.0f);
                    boolean z = voaVar.I;
                    bwa bwaVar3 = (bwa) xz3Var2.e;
                    if (z) {
                        bwaVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        bwaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        bwaVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        bwaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                    i++;
                }
                nm.i3(voaVar.K, 4000L);
                return;
            case 21:
                nsa nsaVar = ((dqa) obj).L;
                if (nsaVar.r1) {
                    nsaVar.s1(false);
                    return;
                }
                return;
            case 22:
                ((nsa) ((s30) obj).b).E1(false);
                return;
            case 23:
                e eVar = ((bra) obj).f.k1;
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "similar_channels"));
                    return;
                }
                return;
            case 24:
                ((l8a) obj).run();
                return;
            case 25:
                zra zraVar = (zra) obj;
                ArrayList arrayList = zraVar.f;
                if (zraVar.h) {
                    zraVar.h = false;
                    ArrayList arrayList2 = new ArrayList();
                    while (i < arrayList.size()) {
                        if (((m3a) arrayList.get(i)).b) {
                            arrayList2.add(Long.valueOf(((m3a) arrayList.get(i)).a));
                        }
                        i++;
                    }
                    n3a J1 = zraVar.y.k1.getMessagesController().J1();
                    ArrayList d = n3a.d(J1.j);
                    int i4 = J1.a;
                    if (t9f.h(i4).p()) {
                        f = mk7.w1(i4).r4.A2.f();
                    } else {
                        f = mk7.w1(i4).r4.z2.f();
                    }
                    if (arrayList2.size() <= f && !n3a.j(d, arrayList2)) {
                        J1.o(arrayList2);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                ((asa) obj).F();
                return;
            case 27:
                ((qsa) obj).i();
                return;
            case 28:
                cc7 cc7Var = (cc7) obj;
                synchronized (((ArrayDeque) cc7Var.c)) {
                    SharedPreferences.Editor edit = ((SharedPreferences) cc7Var.b).edit();
                    StringBuilder sb = new StringBuilder();
                    Iterator it = ((ArrayDeque) cc7Var.c).iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(",");
                    }
                    edit.putString("topic_operation_queue", sb.toString()).apply();
                }
                return;
            default:
                ui2 ui2Var = (ui2) obj;
                ((dwa) ui2Var.c).d.a(ui2Var.b);
                return;
        }
    }
}
