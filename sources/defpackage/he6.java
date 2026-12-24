package defpackage;

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class he6 implements we {
    public final byte a;
    public final LaunchActivity b;
    public final int c;

    public he6(LaunchActivity launchActivity, int i, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = i;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        int i2 = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.J1;
                ArrayList arrayList = launchActivity.h0;
                if (!arrayList.isEmpty()) {
                    pq7.v1(i2).M3("spambot", (e) y50.g(1, arrayList), 1, null);
                    return;
                }
                return;
            default:
                String str2 = LaunchActivity.J1;
                launchActivity.q1 = i2;
                launchActivity.requestPermissions(new String[]{p4b.c()}, 240);
                return;
        }
    }
}
