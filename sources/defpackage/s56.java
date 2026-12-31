package defpackage;

import android.view.View;
import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class s56 {
    public final byte a = 1;
    public boolean b;
    public boolean c;
    public final Object d;

    public s56(LaunchActivity launchActivity, boolean z) {
        this.d = new WeakReference(launchActivity);
    }

    public final void a() {
        switch (this.a) {
            case 0:
                b(false);
                this.c = true;
                return;
            default:
                b(false);
                this.c = true;
                return;
        }
    }

    public final void b(boolean z) {
        int i;
        byte b = this.a;
        int i2 = 8;
        Object obj = this.d;
        int i3 = 1;
        boolean z2 = true;
        switch (b) {
            case 0:
                if (this.b != z && !this.c) {
                    this.b = z;
                    LaunchActivity launchActivity = (LaunchActivity) ((WeakReference) obj).get();
                    if (launchActivity != null) {
                        String str = LaunchActivity.I1;
                        int i4 = launchActivity.H1;
                        if (!z) {
                            i3 = -1;
                        }
                        int i5 = i4 + i3;
                        launchActivity.H1 = i5;
                        ju5 ju5Var = launchActivity.y0;
                        if (ju5Var != null) {
                            if (i5 <= 0) {
                                i2 = 0;
                            }
                            ju5Var.setVisibility(i2);
                        }
                        launchActivity.getWindow();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (this.b != z && !this.c) {
                    this.b = z;
                    lkf lkfVar = (lkf) obj;
                    if (z) {
                        i = lkfVar.b + 1;
                        lkfVar.b = i;
                    } else {
                        i = lkfVar.b - 1;
                        lkfVar.b = i;
                    }
                    if (i <= 0) {
                        z2 = false;
                    }
                    if (lkfVar.a != z2) {
                        lkfVar.a = z2;
                        Window window = (Window) ((WeakReference) ((gpf) lkfVar.c).b).get();
                        if (window != null) {
                            View decorView = window.getDecorView();
                            if (!z2) {
                                i2 = 0;
                            }
                            decorView.setVisibility(i2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public s56(lkf lkfVar) {
        this.d = lkfVar;
    }
}
