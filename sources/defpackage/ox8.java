package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import org.telegram.messenger.a;
import org.telegram.ui.ProfileActivity;
public final class ox8 implements Runnable {
    public final byte a;
    public final ProfileActivity b;
    public final qzc c;

    public ox8(ProfileActivity profileActivity, qzc qzcVar, byte b) {
        this.a = b;
        this.b = profileActivity;
        this.c = qzcVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = this.b;
                qzc qzcVar = this.c;
                RectF rectF = ProfileActivity.o7;
                profileActivity.presentFragment(yv1.ra(qzcVar.id));
                return;
            case 1:
                ProfileActivity profileActivity2 = this.b;
                qzc qzcVar2 = this.c;
                RectF rectF2 = ProfileActivity.o7;
                if (profileActivity2.getParentActivity() != null) {
                    rzc rzcVar = profileActivity2.z2;
                    if (rzcVar != null && rzcVar.video_calls_available) {
                        z = true;
                    } else {
                        z = false;
                    }
                    yhf.m(qzcVar2, false, z, profileActivity2.getParentActivity(), profileActivity2.z2, profileActivity2.getAccountInstance());
                    return;
                }
                return;
            case 2:
                ProfileActivity profileActivity3 = this.b;
                qzc qzcVar3 = this.c;
                RectF rectF3 = ProfileActivity.o7;
                if (profileActivity3.getParentActivity() != null) {
                    rzc rzcVar2 = profileActivity3.z2;
                    if (rzcVar2 != null && rzcVar2.video_calls_available) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    yhf.m(qzcVar3, true, z2, profileActivity3.getParentActivity(), profileActivity3.z2, profileActivity3.getAccountInstance());
                    return;
                }
                return;
            case 3:
                ProfileActivity profileActivity4 = this.b;
                qzc qzcVar4 = this.c;
                RectF rectF4 = ProfileActivity.o7;
                try {
                    Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:+" + qzcVar4.phone));
                    intent.addFlags(268435456);
                    profileActivity4.getParentActivity().startActivityForResult(intent, 500);
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            default:
                ProfileActivity profileActivity5 = this.b;
                qzc qzcVar5 = this.c;
                RectF rectF5 = ProfileActivity.o7;
                try {
                    ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", "+" + qzcVar5.phone));
                    if (nm.H3()) {
                        u41.b0(profileActivity5).i(ki6.M0(2131746860, null)).j();
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
        }
    }
}
