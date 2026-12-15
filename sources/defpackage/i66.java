package defpackage;

import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProxyListActivity;
public final class i66 implements Runnable {
    public final byte a;
    public final LaunchActivity b;

    public i66(LaunchActivity launchActivity, byte b) {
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
                String str = LaunchActivity.D1;
                launchActivity.w1 = null;
                return;
            case 1:
                String str2 = LaunchActivity.D1;
                if (launchActivity.T0 != null) {
                    File file = new File(a.h(), a37.p(new StringBuilder("remote"), launchActivity.T0.id, ".attheme"));
                    TLRPC.TL_theme tL_theme = launchActivity.T0;
                    uxb r = vxb.r(file, tL_theme.title, tL_theme, true);
                    if (r != null) {
                        launchActivity.t0(new p0c(r, true, 0, false, false));
                    }
                    launchActivity.i0();
                    return;
                }
                return;
            case 2:
                String str3 = LaunchActivity.D1;
                if (!launchActivity.x1) {
                    try {
                        de z = dk.z(launchActivity);
                        z.setOnDismissListener(new v66(launchActivity, (byte) 0));
                        launchActivity.x1 = true;
                        z.show();
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
            case 3:
                String str4 = LaunchActivity.D1;
                launchActivity.v1 = null;
                return;
            case 4:
                String str5 = LaunchActivity.D1;
                launchActivity.getClass();
                l31 l31Var = new l31(launchActivity, null);
                l31Var.h(2131624009, new String[0]);
                l31Var.b.setText(fi6.M0(2131742268, null));
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    e41.g(Q, l31Var, 1500).j();
                    try {
                        Q.fragmentView.performHapticFeedback(3, 2);
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                }
                return;
            case 5:
                String str6 = LaunchActivity.D1;
                if (!launchActivity.p0.getFragmentStack().isEmpty()) {
                    launchActivity.p0.getFragmentStack().get(0).showDialog(new meb(launchActivity, launchActivity.k0, launchActivity.i0, launchActivity.j0));
                    return;
                }
                return;
            case 6:
                String str7 = LaunchActivity.D1;
                ah5.g0 = false;
                ah5.k(launchActivity);
                return;
            case 7:
                String str8 = LaunchActivity.D1;
                if (bm.g != -10 && bm.f == -10 && launchActivity.getResources().getConfiguration().smallestScreenWidthDp < 600 && (weakReference = bm.i) != null && weakReference.get() == launchActivity) {
                    int i = bm.h;
                    int i2 = bm.g;
                    bm.g = -10;
                    bm.h = -10;
                    bm.i = null;
                    try {
                        launchActivity.setRequestedOrientation(i);
                        launchActivity.setRequestedOrientation(i2);
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                return;
            case 8:
                String str9 = LaunchActivity.D1;
                if (launchActivity.W0) {
                    launchActivity.W0 = false;
                    launchActivity.H(false, false, true);
                    return;
                }
                return;
            case 9:
                String str10 = LaunchActivity.D1;
                launchActivity.H(false, true, false);
                if (LaunchActivity.Q() != null && LaunchActivity.Q().getLastStoryViewer() != null) {
                    LaunchActivity.Q().getLastStoryViewer().U();
                    return;
                }
                return;
            case 10:
                String str11 = LaunchActivity.D1;
                ArrayList arrayList = launchActivity.e0;
                ArrayList arrayList2 = launchActivity.f0;
                if (bm.R1()) {
                    if (!arrayList2.isEmpty()) {
                        eVar = (e) o40.h(1, arrayList2);
                    }
                } else if (!arrayList.isEmpty()) {
                    eVar = (e) o40.h(1, arrayList);
                }
                if (!(eVar instanceof ProxyListActivity) && !(eVar instanceof q69)) {
                    launchActivity.t0(new ProxyListActivity());
                    return;
                }
                return;
            default:
                String str12 = LaunchActivity.D1;
                launchActivity.t0(new ef6());
                return;
        }
    }
}
