package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class d86 implements re {
    public final byte a;
    public final LaunchActivity b;
    public final int c;

    public d86(LaunchActivity launchActivity, int i, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = i;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        int i2 = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                ArrayList arrayList = launchActivity.h0;
                if (!arrayList.isEmpty()) {
                    gj7.w1(i2).O3("spambot", (e) h50.g(1, arrayList), 1, null);
                    return;
                }
                return;
            default:
                String str2 = LaunchActivity.I1;
                launchActivity.q1 = i2;
                launchActivity.requestPermissions(new String[]{t4.l()}, 240);
                return;
        }
    }
}
