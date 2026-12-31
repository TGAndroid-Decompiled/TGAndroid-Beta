package defpackage;

import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProxyListActivity;
public final class i36 implements Runnable {
    public final byte a;
    public final LaunchActivity b;

    public i36(LaunchActivity launchActivity, byte b) {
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
                    File file = new File(a.h(), zo6.r(new StringBuilder("remote"), launchActivity.W0.id, ".attheme"));
                    c1d c1dVar = launchActivity.W0;
                    zue r = ave.r(file, c1dVar.title, c1dVar, true);
                    if (r != null) {
                        launchActivity.u0(new kxe(r, true, 0, false, false));
                    }
                    launchActivity.j0();
                    return;
                }
                return;
            case 3:
                String str4 = LaunchActivity.I1;
                launchActivity.getClass();
                j31 j31Var = new j31(launchActivity, null);
                j31Var.h(2131624009, new String[0]);
                j31Var.b.setText(rf6.M0(2131742120, null));
                e R = LaunchActivity.R();
                if (R != null) {
                    c41.g(R, j31Var, 1500).j();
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
                    launchActivity.s0.getFragmentStack().get(0).showDialog(new l7b(launchActivity, launchActivity.n0, launchActivity.l0, launchActivity.m0));
                    return;
                }
                return;
            case 5:
                String str6 = LaunchActivity.I1;
                we5.j0 = false;
                we5.k(launchActivity);
                return;
            case 6:
                String str7 = LaunchActivity.I1;
                if (pm.g != -10 && pm.f == -10 && launchActivity.getResources().getConfiguration().smallestScreenWidthDp < 600 && (weakReference = pm.i) != null && weakReference.get() == launchActivity) {
                    int i = pm.h;
                    int i2 = pm.g;
                    pm.g = -10;
                    pm.h = -10;
                    pm.i = null;
                    try {
                        launchActivity.setRequestedOrientation(i);
                        launchActivity.setRequestedOrientation(i2);
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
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
                if (pm.S1()) {
                    if (!arrayList2.isEmpty()) {
                        eVar = (e) c50.g(1, arrayList2);
                    }
                } else if (!arrayList.isEmpty()) {
                    eVar = (e) c50.g(1, arrayList);
                }
                if (!(eVar instanceof ProxyListActivity) && !(eVar instanceof n29)) {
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
                launchActivity.u0(new ac6());
                return;
            default:
                String str12 = LaunchActivity.I1;
                if (!launchActivity.C1) {
                    try {
                        bf z = sk.z(launchActivity);
                        z.setOnDismissListener(new t36(launchActivity, (byte) 0));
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
