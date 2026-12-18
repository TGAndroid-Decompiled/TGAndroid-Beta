package defpackage;

import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProxyListActivity;
public final class sb6 implements Runnable {
    public final byte a;
    public final LaunchActivity b;

    public sb6(LaunchActivity launchActivity, byte b) {
        this.a = b;
        this.b = launchActivity;
    }

    @Override
    public final void run() {
        WeakReference weakReference;
        byte b = this.a;
        e eVar = null;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                launchActivity.z1 = null;
                return;
            case 1:
                String str2 = LaunchActivity.G1;
                if (launchActivity.W0 != null) {
                    File file = new File(a.h(), ny6.p(new StringBuilder("remote"), launchActivity.W0.id, ".attheme"));
                    TLRPC.TL_theme tL_theme = launchActivity.W0;
                    i6c r = j6c.r(file, tL_theme.title, tL_theme, true);
                    if (r != null) {
                        launchActivity.t0(new f9c(r, true, 0, false, false));
                    }
                    launchActivity.i0();
                    return;
                }
                return;
            case 2:
                String str3 = LaunchActivity.G1;
                if (!launchActivity.A1) {
                    try {
                        ee z = ek.z(launchActivity);
                        z.setOnDismissListener(new gc6(launchActivity, (byte) 0));
                        launchActivity.A1 = true;
                        z.show();
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
            case 3:
                String str4 = LaunchActivity.G1;
                launchActivity.y1 = null;
                return;
            case 4:
                String str5 = LaunchActivity.G1;
                launchActivity.getClass();
                d41 d41Var = new d41(launchActivity, null);
                d41Var.h(2131624009, new String[0]);
                d41Var.b.setText(on6.M0(2131742230, null));
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    w41.g(Q, d41Var, 1500).j();
                    try {
                        Q.fragmentView.performHapticFeedback(3, 2);
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                }
                return;
            case 5:
                String str6 = LaunchActivity.G1;
                if (!launchActivity.s0.getFragmentStack().isEmpty()) {
                    launchActivity.s0.getFragmentStack().get(0).showDialog(new lmb(launchActivity, launchActivity.n0, launchActivity.l0, launchActivity.m0));
                    return;
                }
                return;
            case 6:
                String str7 = LaunchActivity.G1;
                yl5.j0 = false;
                yl5.k(launchActivity);
                return;
            case 7:
                String str8 = LaunchActivity.G1;
                if (cm.g != -10 && cm.f == -10 && launchActivity.getResources().getConfiguration().smallestScreenWidthDp < 600 && (weakReference = cm.i) != null && weakReference.get() == launchActivity) {
                    int i = cm.h;
                    int i2 = cm.g;
                    cm.g = -10;
                    cm.h = -10;
                    cm.i = null;
                    try {
                        launchActivity.setRequestedOrientation(i);
                        launchActivity.setRequestedOrientation(i2);
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                return;
            case 8:
                String str9 = LaunchActivity.G1;
                if (launchActivity.Z0) {
                    launchActivity.Z0 = false;
                    launchActivity.G(false, false, true);
                    return;
                }
                return;
            case 9:
                String str10 = LaunchActivity.G1;
                launchActivity.G(false, true, false);
                if (LaunchActivity.Q() != null && LaunchActivity.Q().getLastStoryViewer() != null) {
                    LaunchActivity.Q().getLastStoryViewer().U();
                    return;
                }
                return;
            case 10:
                String str11 = LaunchActivity.G1;
                ArrayList arrayList = launchActivity.h0;
                ArrayList arrayList2 = launchActivity.i0;
                if (cm.R1()) {
                    if (!arrayList2.isEmpty()) {
                        eVar = (e) y40.g(1, arrayList2);
                    }
                } else if (!arrayList.isEmpty()) {
                    eVar = (e) y40.g(1, arrayList);
                }
                if (!(eVar instanceof ProxyListActivity) && !(eVar instanceof od9)) {
                    launchActivity.t0(new ProxyListActivity());
                    return;
                }
                return;
            default:
                String str12 = LaunchActivity.G1;
                launchActivity.t0(new nk6());
                return;
        }
    }
}
