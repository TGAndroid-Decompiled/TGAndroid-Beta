package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public abstract class ui4 {
    public static final qb5 a = new qb5((byte) 29);
    public static long b;
    public static long c;
    public static final HashMap d;
    public static final qv3 e;
    public static final HashMap f;
    public static final HashMap g;
    public static final aj4 h;
    public static xi4 i;
    public static String j;
    public static final gm2 k;

    static {
        vt vtVar = vt.f;
        if (vtVar != null) {
            vtVar.d.add(new Object());
        }
        d = new HashMap();
        e = new qv3("feedEvents", true);
        f = new HashMap();
        g = new HashMap();
        h = new aj4((byte) 0, false);
        k = new gm2((byte) 1);
    }

    public static void a(ArrayList arrayList) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            int[] iArr = (int[]) obj;
            ConnectionsManager.getInstance(iArr[0]).cancelRequest(iArr[1], false);
        }
    }

    public static boolean b(e eVar) {
        if (eVar.getVisibleDialog() != null && eVar.getVisibleDialog().isShowing()) {
            return true;
        }
        return false;
    }

    public static void c(int i2, xi4 xi4Var, String str) {
        xi4 xi4Var2;
        if (str != null) {
            xi4Var2 = xi4Var;
        } else {
            xi4Var2 = null;
        }
        i = xi4Var2;
        j = str;
        String i3 = i(i2);
        xi4 a2 = xi4.a(xi4Var.b());
        if (i3 != null) {
            e.postRunnable(new oi4(i3, a2, (byte) 1));
        }
    }

    public static boolean d(uo9 uo9Var) {
        if (uo9Var != null && uo9Var.isShown() && uo9Var.getWidth() > 0) {
            float f2 = 1.0f;
            uo9 uo9Var2 = uo9Var;
            while (uo9Var2 != 0) {
                f2 *= uo9Var2.getAlpha();
                if (uo9Var2.getParent() instanceof View) {
                    uo9Var2 = (View) uo9Var2.getParent();
                } else {
                    uo9Var2 = 0;
                }
            }
            int[] iArr = new int[2];
            uo9Var.getLocationInWindow(iArr);
            if (f2 >= 0.5f) {
                if (Math.min(uo9Var.getWidth() + iArr[0], uo9Var.getRootView().getWidth()) - Math.max(iArr[0], 0) >= uo9Var.getWidth() / 2.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e(e eVar) {
        Activity parentActivity;
        hx5 parentLayout;
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        hx5 hx5Var = null;
        if (eVar == null) {
            parentActivity = null;
        } else {
            parentActivity = eVar.getParentActivity();
        }
        if (parentActivity instanceof BubbleActivity) {
            if (a.H) {
                return false;
            }
        } else if (a.x) {
            return false;
        }
        if (eVar == null) {
            parentLayout = null;
        } else {
            parentLayout = eVar.getParentLayout();
        }
        if (eVar != null && (eVar.getParentActivity() instanceof LaunchActivity)) {
            launchActivity = (LaunchActivity) eVar.getParentActivity();
        } else {
            launchActivity = null;
        }
        if (launchActivity != null) {
            actionBarLayout = launchActivity.t0;
        } else {
            actionBarLayout = null;
        }
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.T;
            if (!arrayList.isEmpty()) {
                hx5Var = (hx5) y50.g(1, arrayList);
            }
        }
        if (parentLayout != null && parentLayout.getSafeLastFragment() == eVar && !e.hasSheets(eVar) && !b(eVar) && !yxa.A) {
            if (actionBarLayout == null || actionBarLayout == parentLayout || actionBarLayout.getLastFragment() == null) {
                if (hx5Var == null || hx5Var == parentLayout) {
                    if (!PhotoViewer.D0() || !PhotoViewer.r0().W0()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static String f(fi7 fi7Var) {
        if (!fi7Var.E4() && !fi7Var.T2()) {
            if (fi7Var.s4()) {
                return "round";
            }
            if (fi7.F3(fi7Var.k)) {
                return "gif";
            }
            if (fi7.X4(fi7Var.k)) {
                return "video";
            }
            if (fi7.d5(fi7Var.k)) {
                return "voice";
            }
            if (fi7Var.I0() != null) {
                return "document";
            }
            return "photo";
        }
        return null;
    }

    public static int g(int i2) {
        return ConnectionsManager.getInstance(i2).getCurrentTime();
    }

    public static zi4 h(String str) {
        HashMap hashMap = f;
        if (hashMap.get(str) == null) {
            hashMap.put(str, new zi4(new si4(str)));
        }
        return (zi4) hashMap.get(str);
    }

    public static String i(int i2) {
        String str;
        hwc h2 = hwc.h(i2);
        if (h2.o()) {
            StringBuilder sb = new StringBuilder();
            sb.append(h2.e());
            if (ConnectionsManager.getInstance(i2).isTestBackend()) {
                str = "t";
            } else {
                str = "";
            }
            sb.append(str);
            return sb.toString();
        }
        return null;
    }

    public static TLRPC.InputPeer j(int i2, long j2, long j3, long j4, int i3) {
        TLRPC.Chat N0;
        TLRPC.InputPeer inputPeer;
        if (j3 != 0) {
            N0 = null;
        } else {
            N0 = pq7.v1(i2).N0(Long.valueOf(-j2));
        }
        if (N0 != null && !N0.min) {
            long j5 = N0.access_hash;
            if (j5 != 0) {
                j3 = j5;
            }
        }
        if (j3 != 0) {
            TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
            tL_inputPeerChannel.channel_id = -j2;
            tL_inputPeerChannel.access_hash = j3;
            return tL_inputPeerChannel;
        }
        if (j4 != 0) {
            inputPeer = pq7.v1(i2).m1(j4);
        } else {
            inputPeer = null;
        }
        if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerEmpty)) {
            return null;
        }
        TLRPC.TL_inputPeerChannelFromMessage tL_inputPeerChannelFromMessage = new TLRPC.TL_inputPeerChannelFromMessage();
        tL_inputPeerChannelFromMessage.peer = inputPeer;
        tL_inputPeerChannelFromMessage.msg_id = i3;
        tL_inputPeerChannelFromMessage.channel_id = -j2;
        return tL_inputPeerChannelFromMessage;
    }

    public static int k(String str, int i2, TLMethod tLMethod, RequestDelegate requestDelegate, int i3) {
        if (str == null || !str.equals(i(i2))) {
            return 0;
        }
        int[] iArr = {0};
        int sendRequestSync = ConnectionsManager.getInstance(i2).sendRequestSync(tLMethod, new ap7(i2, iArr, requestDelegate, (byte) 5), null, null, 2, Integer.MAX_VALUE, 1, true);
        iArr[0] = sendRequestSync;
        k.a.add(new int[]{i2, sendRequestSync, i3});
        return iArr[0];
    }

    public static e l(e eVar) {
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        if (eVar != null && (eVar.getParentActivity() instanceof LaunchActivity)) {
            launchActivity = (LaunchActivity) eVar.getParentActivity();
        } else {
            launchActivity = null;
        }
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.T;
            if (!arrayList.isEmpty()) {
                return ((hx5) y50.g(1, arrayList)).getLastFragment();
            }
            actionBarLayout = launchActivity.t0;
        } else {
            actionBarLayout = null;
        }
        if (actionBarLayout != null && actionBarLayout.getLastFragment() != null) {
            return actionBarLayout.getLastFragment();
        }
        if (eVar == null || eVar.getParentLayout() == null) {
            return null;
        }
        return eVar.getParentLayout().getSafeLastFragment();
    }
}
