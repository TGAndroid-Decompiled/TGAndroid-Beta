package defpackage;

import android.view.View;
import android.view.Window;
import java.lang.ref.WeakReference;
import org.telegram.ui.LaunchActivity;
public final class i96 {
    public final byte a = 0;
    public boolean b;
    public boolean c;
    public final Object d;

    public i96(LaunchActivity launchActivity, boolean z) {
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
                        String str = LaunchActivity.G1;
                        int i4 = launchActivity.F1;
                        if (!z) {
                            i3 = -1;
                        }
                        int i5 = i4 + i3;
                        launchActivity.F1 = i5;
                        kd kdVar = launchActivity.v0;
                        if (kdVar != null) {
                            if (i5 <= 0) {
                                i2 = 0;
                            }
                            kdVar.setVisibility(i2);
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
                    pqc pqcVar = (pqc) obj;
                    if (z) {
                        i = pqcVar.b + 1;
                        pqcVar.b = i;
                    } else {
                        i = pqcVar.b - 1;
                        pqcVar.b = i;
                    }
                    if (i <= 0) {
                        z2 = false;
                    }
                    if (pqcVar.a != z2) {
                        pqcVar.a = z2;
                        Window window = (Window) ((WeakReference) ((oed) pqcVar.c).b).get();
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

    public i96(pqc pqcVar) {
        this.d = pqcVar;
    }
}
