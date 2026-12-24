package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class f86 implements vd {
    public final byte a;
    public final LaunchActivity b;
    public final int c;

    public f86(LaunchActivity launchActivity, int i, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = i;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        int i2 = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                ArrayList arrayList = launchActivity.e0;
                if (!arrayList.isEmpty()) {
                    pk7.u1(i2).K3("spambot", (e) o40.h(1, arrayList), 1, null);
                    return;
                }
                return;
            default:
                String str2 = LaunchActivity.G1;
                launchActivity.n1 = i2;
                launchActivity.requestPermissions(new String[]{xwa.c()}, 240);
                return;
        }
    }
}
