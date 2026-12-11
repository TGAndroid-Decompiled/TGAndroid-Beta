package defpackage;

import android.location.Location;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
import org.telegram.ui.SaveToGallerySettingsActivity;
import org.telegram.ui.SecretMediaViewer;
import org.webrtc.ScreenCapturerAndroid;
public final class mw9 implements Runnable {
    public final byte a;
    public final Object b;

    public mw9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                r rVar = (r) ((dd3) obj).b;
                rVar.s0 = true;
                lf4.b("RoundVideo camera flip first frame: elapsedMs=" + r.b(rVar));
                rVar.n(true);
                rVar.q();
                return;
            case 1:
                ((qx9) obj).a.C(false);
                return;
            case 2:
                tx9 tx9Var = ((sx9) obj).a;
                if (!tx9Var.w && tx9Var.V != null) {
                    lf4.b("[LivePlayer] stream asks to rejoin");
                    tx9Var.X = true;
                    tx9Var.n();
                    return;
                }
                return;
            case 3:
                ay9 ay9Var = ((yx9) obj).a;
                if (!ay9Var.w && ay9Var.O != null) {
                    lf4.b("[LivePlayer] stream asks to rejoin");
                    ay9Var.K();
                    return;
                }
                return;
            case 4:
                tf6 tf6Var = ((zx9) obj).a.Y;
                if (tf6Var != null) {
                    tf6Var.run();
                    return;
                }
                return;
            case 5:
                yy9 yy9Var = ((vy9) obj).h;
                dm8 dm8Var = yy9Var.a;
                if (dm8Var != null) {
                    dm8Var.e();
                }
                xy9 xy9Var = yy9Var.f;
                if (xy9Var != null) {
                    xy9Var.a();
                    return;
                }
                return;
            case 6:
                SaveToGallerySettingsActivity saveToGallerySettingsActivity = (SaveToGallerySettingsActivity) obj;
                saveToGallerySettingsActivity.w.clear();
                saveToGallerySettingsActivity.getUserConfig().z(saveToGallerySettingsActivity.a, saveToGallerySettingsActivity.w);
                saveToGallerySettingsActivity.f0();
                return;
            case 7:
                ScreenCapturerAndroid.a((ScreenCapturerAndroid) obj);
                return;
            case 8:
                jj5 jj5Var = (jj5) obj;
                jj5Var.dismiss();
                v11.u(jj5Var.getContext(), jh6.M0(2131746276, null));
                return;
            case 9:
                p3a p3aVar = (p3a) obj;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                int i = p3aVar.d;
                gf4.H(i).z(arrayList);
                gf4.H(i).R(arrayList2);
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    gf4.H(i);
                    if (gf4.O(((ca7) arrayList.get(i2)).k, false, true).exists()) {
                        arrayList3.add((ca7) arrayList.get(i2));
                    }
                }
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    gf4.H(i);
                    if (!gf4.O(((ca7) arrayList2.get(i3)).k, false, true).exists()) {
                        arrayList4.add((ca7) arrayList2.get(i3));
                    }
                }
                am.f3(new ep9(p3aVar, arrayList3, arrayList4, (byte) 11));
                return;
            case 10:
                ((s3a) obj).invalidateSelf();
                return;
            case 11:
                ((d4a) obj).f.setVisibility(8);
                return;
            case 12:
                ((hl3) obj).o();
                return;
            case 13:
                l5a l5aVar = (l5a) obj;
                ArrayList arrayList5 = l5aVar.f;
                if (!arrayList5.isEmpty()) {
                    l5aVar.getMessagesController().Y3(arrayList5, null, null, false, 0);
                    arrayList5.clear();
                    return;
                }
                return;
            case 14:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ((hj8) obj).c;
                Runnable runnable = secretMediaViewer.n0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.n0 = null;
                    return;
                }
                return;
            case 15:
                z5a z5aVar = (z5a) ((q79) obj).b;
                z5aVar.R = true;
                z5aVar.O.invalidate();
                z5aVar.c.invalidate();
                return;
            case 16:
                ((c6a) obj).k();
                return;
            case 17:
                td2 td2Var = ((o6a) obj).n;
                if (td2Var != null) {
                    td2Var.invalidate();
                    return;
                }
                return;
            case 18:
                t6a t6aVar = (t6a) obj;
                t6aVar.q = false;
                t6aVar.b.run();
                return;
            case 19:
                am.S3(((v7a) obj).c, true, true);
                return;
            case 20:
                rhc rhcVar = ((s9a) obj).Z1;
                if (rhcVar != null) {
                    rhcVar.O(true);
                    return;
                }
                return;
            case 21:
                ((l9a) obj).a();
                return;
            case 22:
                ((laa) obj).f();
                return;
            case 23:
                new os8(((mba) obj).d.L.f, 14, false).show();
                return;
            case 24:
                int i4 = qba.c0;
                new os8(((qba) obj).L.f, 14, false).show();
                return;
            case 25:
                am.H3(((yba) obj).i1);
                return;
            case 26:
                am.f3((hda) obj);
                return;
            case 27:
                ((lcb) obj).a(null);
                return;
            case 28:
                ifa ifaVar = (ifa) obj;
                ifaVar.getNotificationCenter().a(ifaVar, 141);
                ifaVar.getNotificationCenter().a(ifaVar, 143);
                ifaVar.getNotificationCenter().a(ifaVar, 142);
                ifaVar.getNotificationCenter().a(ifaVar, 147);
                ifaVar.getNotificationCenter().a(ifaVar, 148);
                ifaVar.getNotificationCenter().a(ifaVar, 149);
                ifaVar.getNotificationCenter().a(ifaVar, 139);
                ifaVar.getNotificationCenter().a(ifaVar, 138);
                ifaVar.getNotificationCenter().a(ifaVar, 145);
                ifaVar.getNotificationCenter().a(ifaVar, 146);
                return;
            default:
                dq dqVar = (dq) obj;
                efa efaVar = (efa) dqVar.a;
                Location location = (Location) dqVar.f;
                if (location != null) {
                    efaVar.K(location);
                } else {
                    efaVar.H();
                }
                dqVar.c();
                return;
        }
    }
}
