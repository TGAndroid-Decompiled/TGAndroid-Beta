package defpackage;

import android.view.View;
import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class d96 {
    public final byte a = 1;
    public boolean b;
    public boolean c;
    public final Object d;

    public d96(LaunchActivity launchActivity, boolean z) {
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
                        tx5 tx5Var = launchActivity.y0;
                        if (tx5Var != null) {
                            if (i5 <= 0) {
                                i2 = 0;
                            }
                            tx5Var.setVisibility(i2);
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
                    hcf hcfVar = (hcf) obj;
                    if (z) {
                        i = hcfVar.b + 1;
                        hcfVar.b = i;
                    } else {
                        i = hcfVar.b - 1;
                        hcfVar.b = i;
                    }
                    if (i <= 0) {
                        z2 = false;
                    }
                    if (hcfVar.a != z2) {
                        hcfVar.a = z2;
                        Window window = (Window) ((WeakReference) ((nhf) hcfVar.c).b).get();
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

    public d96(hcf hcfVar) {
        this.d = hcfVar;
    }
}
