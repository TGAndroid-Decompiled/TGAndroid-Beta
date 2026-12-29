package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.ProfileActivity;
public final class fz8 implements Runnable {
    public final byte a;
    public final ProfileActivity b;
    public final k2d c;

    public fz8(ProfileActivity profileActivity, k2d k2dVar, byte b) {
        this.a = b;
        this.b = profileActivity;
        this.c = k2dVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = this.b;
                k2d k2dVar = this.c;
                RectF rectF = ProfileActivity.o7;
                profileActivity.presentFragment(yv1.ra(k2dVar.id));
                return;
            case 1:
                ProfileActivity profileActivity2 = this.b;
                k2d k2dVar2 = this.c;
                RectF rectF2 = ProfileActivity.o7;
                if (profileActivity2.getParentActivity() != null) {
                    l2d l2dVar = profileActivity2.z2;
                    if (l2dVar != null && l2dVar.video_calls_available) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ulf.m(k2dVar2, false, z, profileActivity2.getParentActivity(), profileActivity2.z2, profileActivity2.getAccountInstance());
                    return;
                }
                return;
            case 2:
                ProfileActivity profileActivity3 = this.b;
                k2d k2dVar3 = this.c;
                RectF rectF3 = ProfileActivity.o7;
                if (profileActivity3.getParentActivity() != null) {
                    l2d l2dVar2 = profileActivity3.z2;
                    if (l2dVar2 != null && l2dVar2.video_calls_available) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ulf.m(k2dVar3, true, z2, profileActivity3.getParentActivity(), profileActivity3.z2, profileActivity3.getAccountInstance());
                    return;
                }
                return;
            case 3:
                ProfileActivity profileActivity4 = this.b;
                k2d k2dVar4 = this.c;
                RectF rectF4 = ProfileActivity.o7;
                try {
                    Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:+" + k2dVar4.phone));
                    intent.addFlags(268435456);
                    profileActivity4.getParentActivity().startActivityForResult(intent, 500);
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            default:
                ProfileActivity profileActivity5 = this.b;
                k2d k2dVar5 = this.c;
                RectF rectF5 = ProfileActivity.o7;
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "+" + k2dVar5.phone));
                    if (nm.H3()) {
                        v41.b0(profileActivity5).i(fj6.M0(2131746827, null)).j();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
        }
    }
}
