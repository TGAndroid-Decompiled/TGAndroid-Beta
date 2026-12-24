package defpackage;

import android.view.View;
import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class jf6 {
    public final byte a = 0;
    public boolean b;
    public boolean c;
    public final Object d;

    public jf6(LaunchActivity launchActivity, boolean z) {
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
                        String str = LaunchActivity.J1;
                        int i4 = launchActivity.I1;
                        if (!z) {
                            i3 = -1;
                        }
                        int i5 = i4 + i3;
                        launchActivity.I1 = i5;
                        if6 if6Var = launchActivity.y0;
                        if (if6Var != null) {
                            if (i5 <= 0) {
                                i2 = 0;
                            }
                            if6Var.setVisibility(i2);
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
                    xyc xycVar = (xyc) obj;
                    if (z) {
                        i = xycVar.b + 1;
                        xycVar.b = i;
                    } else {
                        i = xycVar.b - 1;
                        xycVar.b = i;
                    }
                    if (i <= 0) {
                        z2 = false;
                    }
                    if (xycVar.a != z2) {
                        xycVar.a = z2;
                        Window window = (Window) ((WeakReference) ((red) xycVar.c).b).get();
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

    public jf6(xyc xycVar) {
        this.d = xycVar;
    }
}
