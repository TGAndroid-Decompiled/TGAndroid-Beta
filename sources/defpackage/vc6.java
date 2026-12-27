package defpackage;

import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProxyListActivity;
public final class vc6 implements Runnable {
    public final byte a;
    public final LaunchActivity b;

    public vc6(LaunchActivity launchActivity, byte b) {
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
                String str = LaunchActivity.I1;
                launchActivity.B1 = null;
                return;
            case 1:
                String str2 = LaunchActivity.I1;
                launchActivity.A1 = null;
                return;
            case 2:
                String str3 = LaunchActivity.I1;
                if (launchActivity.W0 != null) {
                    File file = new File(a.h(), qz6.q(new StringBuilder("remote"), launchActivity.W0.id, ".attheme"));
                    TLRPC.TL_theme tL_theme = launchActivity.W0;
                    nrd r = ord.r(file, tL_theme.title, tL_theme, true);
                    if (r != null) {
                        launchActivity.u0(new jud(r, true, 0, false, false));
                    }
                    launchActivity.j0();
                    return;
                }
                return;
            case 3:
                String str4 = LaunchActivity.I1;
                launchActivity.getClass();
                x41 x41Var = new x41(launchActivity, null);
                x41Var.h(2131624009, new String[0]);
                x41Var.b.setText(qo6.M0(2131742157, null));
                e R = LaunchActivity.R();
                if (R != null) {
                    q51.g(R, x41Var, 1500).j();
                    try {
                        R.fragmentView.performHapticFeedback(3, 2);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 4:
                String str5 = LaunchActivity.I1;
                if (!launchActivity.s0.getFragmentStack().isEmpty()) {
                    launchActivity.s0.getFragmentStack().get(0).showDialog(new bob(launchActivity, launchActivity.n0, launchActivity.l0, launchActivity.m0));
                    return;
                }
                return;
            case 5:
                String str6 = LaunchActivity.I1;
                wm5.j0 = false;
                wm5.k(launchActivity);
                return;
            case 6:
                String str7 = LaunchActivity.I1;
                if (an.g != -10 && an.f == -10 && launchActivity.getResources().getConfiguration().smallestScreenWidthDp < 600 && (weakReference = an.i) != null && weakReference.get() == launchActivity) {
                    int i = an.h;
                    int i2 = an.g;
                    an.g = -10;
                    an.h = -10;
                    an.i = null;
                    try {
                        launchActivity.setRequestedOrientation(i);
                        launchActivity.setRequestedOrientation(i2);
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                return;
            case 7:
                String str8 = LaunchActivity.I1;
                if (launchActivity.Z0) {
                    launchActivity.Z0 = false;
                    launchActivity.H(false, false, true);
                    return;
                }
                return;
            case 8:
                String str9 = LaunchActivity.I1;
                ArrayList arrayList = launchActivity.h0;
                ArrayList arrayList2 = launchActivity.i0;
                if (an.S1()) {
                    if (!arrayList2.isEmpty()) {
                        eVar = (e) w50.g(1, arrayList2);
                    }
                } else if (!arrayList.isEmpty()) {
                    eVar = (e) w50.g(1, arrayList);
                }
                if (!(eVar instanceof ProxyListActivity) && !(eVar instanceof df9)) {
                    launchActivity.u0(new ProxyListActivity());
                    return;
                }
                return;
            case 9:
                String str10 = LaunchActivity.I1;
                launchActivity.H(false, true, false);
                if (LaunchActivity.R() != null && LaunchActivity.R().getLastStoryViewer() != null) {
                    LaunchActivity.R().getLastStoryViewer().U();
                    return;
                }
                return;
            case 10:
                String str11 = LaunchActivity.I1;
                launchActivity.u0(new ql6());
                return;
            default:
                String str12 = LaunchActivity.I1;
                if (!launchActivity.C1) {
                    try {
                        df z = dl.z(launchActivity);
                        z.setOnDismissListener(new zc6(launchActivity, (byte) 0));
                        launchActivity.C1 = true;
                        z.show();
                        return;
                    } catch (Throwable unused2) {
                        return;
                    }
                }
                return;
        }
    }
}
