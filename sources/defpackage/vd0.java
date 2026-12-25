package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
public final class vd0 extends h01 {
    public final byte k1 = 1;
    public e l1;

    public vd0(ie0 ie0Var, Activity activity) {
        super(activity, true);
        this.l1 = ie0Var;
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
    public final boolean B() {
        switch (this.k1) {
            case 1:
                return false;
            default:
                return super.B();
        }
    }

    @Override
    public final void D() {
        switch (this.k1) {
            case 0:
                super.D();
                ie0 ie0Var = (ie0) this.l1;
                cn.Z2(ie0Var.getParentActivity(), ie0Var.getClassGuid());
                ie0Var.U = null;
                return;
            default:
                super.D();
                return;
        }
    }

    @Override
    public final void dismiss() {
        switch (this.k1) {
            case 0:
                super.dismiss();
                ie0 ie0Var = (ie0) this.l1;
                ie0Var.M.I1(ie0Var.h0);
                ie0Var.f = true;
                ie0Var.fragmentView.invalidate();
                ie0Var.e.animate().setListener(new g0(this, (byte) 19)).alpha(0.0f).setDuration(200L).start();
                return;
            default:
                super.dismiss();
                FilesMigrationService.e = null;
                return;
        }
    }

    public final void z0() {
        boolean z;
        Activity parentActivity = ((eq3) this.l1).getParentActivity();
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

    public vd0(Context context, boolean z) {
        super(context, z);
    }
}
