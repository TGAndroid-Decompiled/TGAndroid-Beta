package defpackage;

import android.location.Location;
import java.util.ArrayList;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.SessionsActivity;
import org.webrtc.ScreenCapturerAndroid;
public final class ax9 implements Runnable {
    public final byte a;
    public final Object b;

    public ax9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ke6 ke6Var = ((bx9) obj).a.Y;
                if (ke6Var != null) {
                    ke6Var.run();
                    return;
                }
                return;
            case 1:
                by9 by9Var = ((yx9) obj).h;
                zk8 zk8Var = by9Var.a;
                if (zk8Var != null) {
                    zk8Var.e();
                }
                ay9 ay9Var = by9Var.f;
                if (ay9Var != null) {
                    ay9Var.a();
                    return;
                }
                return;
            case 2:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.e0();
                return;
            case 3:
                ScreenCapturerAndroid.a((ScreenCapturerAndroid) obj);
                return;
            case 4:
                ai5 ai5Var = (ai5) obj;
                ai5Var.dismiss();
                l11.u(ai5Var.getContext(), ag6.M0(2131746292, null));
                return;
            case 5:
                r2a r2aVar = (r2a) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = r2aVar.d;
                ze4.H(i).z(arrayList);
                ze4.H(i).R(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ze4.H(i);
                    if (ze4.O(((e97) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((e97) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ze4.H(i);
                    if (!ze4.O(((e97) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((e97) arrayList2.get(i3));
                    }
                }
                pl.e3(new ts9(r2aVar, arrayList3, arrayList4, (byte) 10));
                return;
            case 6:
                ((u2a) obj).invalidateSelf();
                return;
            case 7:
                ((g3a) obj).f.setVisibility(8);
                return;
            case 8:
                ((yk3) obj).q();
                return;
            case 9:
                p4a p4aVar = (p4a) obj;
                ArrayList arrayList5 = p4aVar.f;
                if (!arrayList5.isEmpty()) {
                    p4aVar.getMessagesController().Y3(arrayList5, null, null, false, 0);
                    arrayList5.clear();
                    return;
                }
                return;
            case 10:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((ik8) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    return;
                }
                return;
            case 11:
                d5a d5aVar = (d5a) ((vp8) obj).b;
                d5aVar.R = true;
                d5aVar.O.invalidate();
                d5aVar.c.invalidate();
                return;
            case 12:
                ((g5a) obj).k();
                return;
            case 13:
                ld2 ld2Var = ((q5a) obj).n;
                if (ld2Var != null) {
                    ld2Var.invalidate();
                    return;
                }
                return;
            case 14:
                v5a v5aVar = (v5a) obj;
                v5aVar.q = false;
                v5aVar.b.run();
                return;
            case 15:
                pl.R3(((x6a) obj).c, true, true);
                return;
            case 16:
                ahc ahcVar = ((u8a) obj).Z1;
                if (ahcVar != null) {
                    ahcVar.O(true);
                    return;
                }
                return;
            case 17:
                ((n8a) obj).a();
                return;
            case 18:
                ((n9a) obj).f();
                return;
            case 19:
                new mr8(((naa) obj).d.L.f, 14, false).show();
                return;
            case 20:
                int i4 = raa.c0;
                new mr8(((raa) obj).L.f, 14, false).show();
                return;
            case 21:
                pl.G3(((aba) obj).i1);
                return;
            case 22:
                pl.e3((jca) obj);
                return;
            case 23:
                ((lbb) obj).a(null);
                return;
            case 24:
                kea keaVar = (kea) obj;
                keaVar.getNotificationCenter().a(keaVar, 141);
                keaVar.getNotificationCenter().a(keaVar, 143);
                keaVar.getNotificationCenter().a(keaVar, 142);
                keaVar.getNotificationCenter().a(keaVar, 147);
                keaVar.getNotificationCenter().a(keaVar, 148);
                keaVar.getNotificationCenter().a(keaVar, 149);
                keaVar.getNotificationCenter().a(keaVar, 139);
                keaVar.getNotificationCenter().a(keaVar, 138);
                keaVar.getNotificationCenter().a(keaVar, 145);
                keaVar.getNotificationCenter().a(keaVar, 146);
                return;
            case 25:
                rp rpVar = (rp) obj;
                gea geaVar = (gea) rpVar.a;
                Location location = (Location) rpVar.f;
                if (location != null) {
                    geaVar.O(location);
                } else {
                    geaVar.L();
                }
                rpVar.c();
                return;
            case 26:
                ((SessionsActivity) obj).m0();
                return;
            case 27:
                ((lka) obj).b.R0(1);
                return;
            case 28:
                ((ey3) obj).setVisibility(8);
                return;
            default:
                nla nlaVar = (nla) obj;
                ey3[] ey3VarArr = nlaVar.a;
                if (nlaVar.b != 1) {
                    for (ey3 ey3Var : ey3VarArr) {
                        gta gtaVar = (gta) ey3Var.e;
                        gtaVar.setAlpha(1.0f);
                        gtaVar.setScaleX(1.0f);
                        gtaVar.setScaleY(1.0f);
                        ((gta) ey3Var.f).setAlpha(0.0f);
                    }
                    nlaVar.F = false;
                    pl.f3(nlaVar.H, 4000L);
                    return;
                }
                nlaVar.F = !nlaVar.F;
                for (ey3 ey3Var2 : ey3VarArr) {
                    gta gtaVar2 = (gta) ey3Var2.f;
                    ((gta) ey3Var2.e).setPivotX(0.0f);
                    gtaVar2.setPivotX(0.0f);
                    boolean z = nlaVar.F;
                    gta gtaVar3 = (gta) ey3Var2.e;
                    if (z) {
                        gtaVar3.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                        gtaVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    } else {
                        gtaVar3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                        gtaVar2.animate().alpha(0.0f).scaleX(0.98f).scaleY(0.98f).setDuration(150L).start();
                    }
                }
                pl.f3(nlaVar.H, 4000L);
                return;
        }
    }
}
