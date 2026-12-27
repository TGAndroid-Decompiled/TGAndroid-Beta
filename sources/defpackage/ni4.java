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
public abstract class ni4 {
    public static final ir9 a = new ir9();
    public static long b;
    public static long c;
    public static final HashMap d;
    public static final kv3 e;
    public static final HashMap f;
    public static final HashMap g;
    public static final ti4 h;
    public static qi4 i;
    public static String j;
    public static final xl2 k;

    static {
        tt ttVar = tt.f;
        if (ttVar != null) {
            ttVar.d.add(new Object());
        }
        d = new HashMap();
        e = new kv3("feedEvents", true);
        f = new HashMap();
        g = new HashMap();
        h = new ti4((byte) 0, false);
        k = new xl2();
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

    public static void c(int i2, qi4 qi4Var, String str) {
        qi4 qi4Var2;
        if (str != null) {
            qi4Var2 = qi4Var;
        } else {
            qi4Var2 = null;
        }
        i = qi4Var2;
        j = str;
        String i3 = i(i2);
        qi4 a2 = qi4.a(qi4Var.b());
        if (i3 != null) {
            e.postRunnable(new hi4(i3, a2, (byte) 1));
        }
    }

    public static boolean d(oo9 oo9Var) {
        if (oo9Var != null && oo9Var.isShown() && oo9Var.getWidth() > 0) {
            float f2 = 1.0f;
            oo9 oo9Var2 = oo9Var;
            while (oo9Var2 != 0) {
                f2 *= oo9Var2.getAlpha();
                if (oo9Var2.getParent() instanceof View) {
                    oo9Var2 = (View) oo9Var2.getParent();
                } else {
                    oo9Var2 = 0;
                }
            }
            int[] iArr = new int[2];
            oo9Var.getLocationInWindow(iArr);
            if (f2 >= 0.5f) {
                if (Math.min(oo9Var.getWidth() + iArr[0], oo9Var.getRootView().getWidth()) - Math.max(iArr[0], 0) >= oo9Var.getWidth() / 2.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e(e eVar) {
        Activity parentActivity;
        yw5 parentLayout;
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        yw5 yw5Var = null;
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
                yw5Var = (yw5) w50.g(1, arrayList);
            }
        }
        if (parentLayout != null && parentLayout.getSafeLastFragment() == eVar && !e.hasSheets(eVar) && !b(eVar) && !pxa.A) {
            if (actionBarLayout == null || actionBarLayout == parentLayout || actionBarLayout.getLastFragment() == null) {
                if (yw5Var == null || yw5Var == parentLayout) {
                    if (!PhotoViewer.D0() || !PhotoViewer.s0().W0()) {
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

    public static String f(vh7 vh7Var) {
        if (!vh7Var.E4() && !vh7Var.T2()) {
            if (vh7Var.s4()) {
                return "round";
            }
            if (vh7.F3(vh7Var.k)) {
                return "gif";
            }
            if (vh7.X4(vh7Var.k)) {
                return "video";
            }
            if (vh7.d5(vh7Var.k)) {
                return "voice";
            }
            if (vh7Var.I0() != null) {
                return "document";
            }
            return "photo";
        }
        return null;
    }

    public static int g(int i2) {
        return ConnectionsManager.getInstance(i2).getCurrentTime();
    }

    public static si4 h(String str) {
        HashMap hashMap = f;
        if (hashMap.get(str) == null) {
            hashMap.put(str, new si4(new li4(str)));
        }
        return (si4) hashMap.get(str);
    }

    public static String i(int i2) {
        String str;
        mfe h2 = mfe.h(i2);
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
        TLRPC.Chat O0;
        TLRPC.InputPeer inputPeer;
        if (j3 != 0) {
            O0 = null;
        } else {
            O0 = kq7.w1(i2).O0(Long.valueOf(-j2));
        }
        if (O0 != null && !O0.min) {
            long j5 = O0.access_hash;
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
            inputPeer = kq7.w1(i2).n1(j4);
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
        int sendRequestSync = ConnectionsManager.getInstance(i2).sendRequestSync(tLMethod, new wo7(i2, iArr, requestDelegate, (byte) 5), null, null, 2, Integer.MAX_VALUE, 1, true);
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
                return ((yw5) w50.g(1, arrayList)).getLastFragment();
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
