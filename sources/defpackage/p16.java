package defpackage;

import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProxyListActivity;
public final class p16 implements Runnable {
    public final byte a;
    public final LaunchActivity b;

    public p16(LaunchActivity launchActivity, byte b) {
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
                String str = LaunchActivity.C1;
                launchActivity.v1 = null;
                return;
            case 1:
                String str2 = LaunchActivity.C1;
                launchActivity.getClass();
                c31 c31Var = new c31(launchActivity, null);
                c31Var.h(2131624009, new String[0]);
                c31Var.b.setText(nd6.M0(2131742410, null));
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    v31.g(Q, c31Var, 1500).j();
                    try {
                        Q.fragmentView.performHapticFeedback(3, 2);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 2:
                String str3 = LaunchActivity.C1;
                if (!launchActivity.w1) {
                    try {
                        ie z = jk.z(launchActivity);
                        z.setOnDismissListener(new i26(launchActivity, (byte) 0));
                        launchActivity.w1 = true;
                        z.show();
                        return;
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                return;
            case 3:
                String str4 = LaunchActivity.C1;
                if (!launchActivity.p0.getFragmentStack().isEmpty()) {
                    launchActivity.p0.getFragmentStack().get(0).showDialog(new p7b(launchActivity, launchActivity.k0, launchActivity.i0, launchActivity.j0));
                    return;
                }
                return;
            case 4:
                String str5 = LaunchActivity.C1;
                mc5.g0 = false;
                mc5.k(launchActivity);
                return;
            case 5:
                String str6 = LaunchActivity.C1;
                if (hm.g != -10 && hm.f == -10 && launchActivity.getResources().getConfiguration().smallestScreenWidthDp < 600 && (weakReference = hm.i) != null && weakReference.get() == launchActivity) {
                    int i = hm.h;
                    int i2 = hm.g;
                    hm.g = -10;
                    hm.h = -10;
                    hm.i = null;
                    try {
                        launchActivity.setRequestedOrientation(i);
                        launchActivity.setRequestedOrientation(i2);
                        return;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return;
                    }
                }
                return;
            case 6:
                String str7 = LaunchActivity.C1;
                if (launchActivity.W0) {
                    launchActivity.W0 = false;
                    launchActivity.H(false, false, true);
                    return;
                }
                return;
            case 7:
                String str8 = LaunchActivity.C1;
                ArrayList arrayList = launchActivity.e0;
                ArrayList arrayList2 = launchActivity.f0;
                if (hm.O1()) {
                    if (!arrayList2.isEmpty()) {
                        eVar = (e) b10.g(1, arrayList2);
                    }
                } else if (!arrayList.isEmpty()) {
                    eVar = (e) b10.g(1, arrayList);
                }
                if (!(eVar instanceof ProxyListActivity) && !(eVar instanceof d09)) {
                    launchActivity.t0(new ProxyListActivity());
                    return;
                }
                return;
            case 8:
                String str9 = LaunchActivity.C1;
                launchActivity.H(false, true, false);
                if (LaunchActivity.Q() != null && LaunchActivity.Q().getLastStoryViewer() != null) {
                    LaunchActivity.Q().getLastStoryViewer().U();
                    return;
                }
                return;
            case 9:
                String str10 = LaunchActivity.C1;
                launchActivity.t0(new oa6());
                return;
            case 10:
                String str11 = LaunchActivity.C1;
                launchActivity.u1 = null;
                return;
            default:
                String str12 = LaunchActivity.C1;
                if (launchActivity.T0 != null) {
                    File file = new File(a.h(), ow6.p(new StringBuilder("remote"), launchActivity.T0.id, ".attheme"));
                    TLRPC.TL_theme tL_theme = launchActivity.T0;
                    arb u = brb.u(file, tL_theme.title, tL_theme, true);
                    if (u != null) {
                        launchActivity.t0(new stb(u, true, 0, false, false));
                    }
                    launchActivity.i0();
                    return;
                }
                return;
        }
    }
}
