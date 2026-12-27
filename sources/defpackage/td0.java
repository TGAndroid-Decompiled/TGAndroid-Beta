package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
public final class td0 extends d01 {
    public final byte k1 = 1;
    public e l1;

    public td0(ge0 ge0Var, Activity activity) {
        super(activity, true);
        this.l1 = ge0Var;
    }

    @Override
    public final boolean A() {
        switch (this.k1) {
            case 1:
                return false;
            default:
                return super.A();
        }
    }

    @Override
    public final void C() {
        switch (this.k1) {
            case 0:
                super.C();
                ge0 ge0Var = (ge0) this.l1;
                an.a3(ge0Var.getParentActivity(), ge0Var.getClassGuid());
                ge0Var.U = null;
                return;
            default:
                super.C();
                return;
        }
    }

    @Override
    public final void dismiss() {
        switch (this.k1) {
            case 0:
                super.dismiss();
                ge0 ge0Var = (ge0) this.l1;
                ge0Var.M.I1(ge0Var.h0);
                ge0Var.f = true;
                ge0Var.fragmentView.invalidate();
                ge0Var.e.animate().setListener(new g0(this, (byte) 19)).alpha(0.0f).setDuration(200L).start();
                return;
            default:
                super.dismiss();
                FilesMigrationService.e = null;
                return;
        }
    }

    @Override
    public final boolean z() {
        switch (this.k1) {
            case 1:
                return false;
            default:
                return super.z();
        }
    }

    public final void z0() {
        boolean z;
        Activity parentActivity = ((zp3) this.l1).getParentActivity();
        boolean z2 = false;
        if (parentActivity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            z = true;
        } else {
            z = false;
        }
        int i = Build.VERSION.SDK_INT;
        if ((i >= 33 && parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 && parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0) || (i < 33 && parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0)) {
            z2 = true;
        }
        if (z2 && z) {
            boolean z3 = FilesMigrationService.c;
            a.b.startService(new Intent(a.b, FilesMigrationService.class));
            dismiss();
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!z2) {
            if (i >= 33) {
                arrayList.add("android.permission.READ_MEDIA_IMAGES");
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
                arrayList.add("android.permission.READ_MEDIA_AUDIO");
            } else {
                arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
            }
        }
        if (!z) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        parentActivity.requestPermissions((String[]) arrayList.toArray(new String[arrayList.size()]), 4);
    }

    public td0(Context context, boolean z) {
        super(context, z);
    }
}
