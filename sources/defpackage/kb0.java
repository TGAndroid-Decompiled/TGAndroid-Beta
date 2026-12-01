package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.ArrayList;
import org.telegram.messenger.FilesMigrationService;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
public final class kb0 extends yx0 {
    public final byte h1 = 1;
    public e i1;

    public kb0(yb0 yb0Var, Activity activity) {
        super(activity, true);
        this.i1 = yb0Var;
    }

    @Override
    public final boolean A() {
        switch (this.h1) {
            case 1:
                return false;
            default:
                return super.A();
        }
    }

    @Override
    public final boolean C() {
        switch (this.h1) {
            case 1:
                return false;
            default:
                return super.C();
        }
    }

    @Override
    public final void F() {
        switch (this.h1) {
            case 0:
                super.F();
                yb0 yb0Var = (yb0) this.i1;
                gl.W2(yb0Var.getParentActivity(), yb0Var.getClassGuid());
                yb0Var.T = null;
                return;
            default:
                super.F();
                return;
        }
    }

    @Override
    public final void dismiss() {
        switch (this.h1) {
            case 0:
                super.dismiss();
                yb0 yb0Var = (yb0) this.i1;
                yb0Var.K.F1(yb0Var.Z);
                yb0Var.f = true;
                yb0Var.fragmentView.invalidate();
                yb0Var.e.animate().setListener(new h0(this, (byte) 17)).alpha(0.0f).setDuration(200L).start();
                return;
            default:
                super.dismiss();
                FilesMigrationService.e = null;
                return;
        }
    }

    public final void y0() {
        boolean z;
        Activity parentActivity = ((yk3) this.i1).getParentActivity();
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

    public kb0(Context context, boolean z) {
        super(context, z);
    }
}
