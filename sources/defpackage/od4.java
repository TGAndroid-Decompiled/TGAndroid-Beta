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
public abstract class od4 {
    public static final bi9 a = new bi9();
    public static long b;
    public static long c;
    public static final HashMap d;
    public static final er3 e;
    public static final HashMap f;
    public static final jj2 g;
    public static rd4 h;
    public static String i;
    public static final oj2 j;

    static {
        ss ssVar = ss.f;
        if (ssVar != null) {
            ssVar.d.add(new Object());
        }
        d = new HashMap();
        e = new er3("feedEvents", true);
        f = new HashMap();
        g = new jj2((byte) 27, false);
        j = new oj2((byte) 1);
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

    public static void c(int i2, rd4 rd4Var, String str) {
        rd4 rd4Var2;
        if (str != null) {
            rd4Var2 = rd4Var;
        } else {
            rd4Var2 = null;
        }
        h = rd4Var2;
        i = str;
        String i3 = i(i2);
        rd4 a2 = rd4.a(rd4Var.b());
        if (i3 != null) {
            e.postRunnable(new hd4(i3, a2, (byte) 1));
        }
    }

    public static boolean d(hf9 hf9Var) {
        if (hf9Var != null && hf9Var.isShown() && hf9Var.getWidth() > 0) {
            float f2 = 1.0f;
            hf9 hf9Var2 = hf9Var;
            while (hf9Var2 != 0) {
                f2 *= hf9Var2.getAlpha();
                if (hf9Var2.getParent() instanceof View) {
                    hf9Var2 = (View) hf9Var2.getParent();
                } else {
                    hf9Var2 = 0;
                }
            }
            int[] iArr = new int[2];
            hf9Var.getLocationInWindow(iArr);
            if (f2 >= 0.5f) {
                if (Math.min(hf9Var.getWidth() + iArr[0], hf9Var.getRootView().getWidth()) - Math.max(iArr[0], 0) >= hf9Var.getWidth() / 2.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e(e eVar) {
        Activity parentActivity;
        jq5 parentLayout;
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        jq5 jq5Var = null;
        if (eVar == null) {
            parentActivity = null;
        } else {
            parentActivity = eVar.getParentActivity();
        }
        if (parentActivity instanceof BubbleActivity) {
            if (a.E) {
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
            actionBarLayout = launchActivity.q0;
        } else {
            actionBarLayout = null;
        }
        if (launchActivity != null) {
            ArrayList arrayList = launchActivity.Q;
            if (!arrayList.isEmpty()) {
                jq5Var = (jq5) k10.g(1, arrayList);
            }
        }
        if (parentLayout != null && parentLayout.getSafeLastFragment() == eVar && !e.hasSheets(eVar) && !b(eVar) && !bna.B) {
            if (actionBarLayout == null || actionBarLayout == parentLayout || actionBarLayout.getLastFragment() == null) {
                if (jq5Var == null || jq5Var == parentLayout) {
                    if (!PhotoViewer.C0() || !PhotoViewer.r0().V0()) {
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

    public static String f(pa7 pa7Var) {
        if (!pa7Var.t4() && !pa7Var.K2()) {
            if (pa7Var.h4()) {
                return "round";
            }
            if (pa7.u3(pa7Var.k)) {
                return "gif";
            }
            if (pa7.L4(pa7Var.k)) {
                return "video";
            }
            if (pa7.R4(pa7Var.k)) {
                return "voice";
            }
            if (pa7Var.F0() != null) {
                return "document";
            }
            return "photo";
        }
        return null;
    }

    public static int g(int i2) {
        return ConnectionsManager.getInstance(i2).getCurrentTime();
    }

    public static td4 h(String str) {
        HashMap hashMap = f;
        if (hashMap.get(str) == null) {
            hashMap.put(str, new td4(new md4(str)));
        }
        return (td4) hashMap.get(str);
    }

    public static String i(int i2) {
        String str;
        njc h2 = njc.h(i2);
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
        TLRPC.Chat M0;
        TLRPC.InputPeer inputPeer;
        if (j3 != 0) {
            M0 = null;
        } else {
            M0 = xi7.s1(i2).M0(Long.valueOf(-j2));
        }
        if (M0 != null && !M0.min) {
            long j5 = M0.access_hash;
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
            inputPeer = xi7.s1(i2).j1(j4);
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
        int sendRequestSync = ConnectionsManager.getInstance(i2).sendRequestSync(tLMethod, new jh7(i2, iArr, requestDelegate, (byte) 5), null, null, 2, Integer.MAX_VALUE, 1, true);
        iArr[0] = sendRequestSync;
        j.a.add(new int[]{i2, sendRequestSync, i3});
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
            ArrayList arrayList = launchActivity.Q;
            if (!arrayList.isEmpty()) {
                return ((jq5) k10.g(1, arrayList)).getLastFragment();
            }
            actionBarLayout = launchActivity.q0;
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
