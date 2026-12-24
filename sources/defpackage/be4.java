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
public abstract class be4 {
    public static final d65 a = new d65((byte) 28);
    public static long b;
    public static long c;
    public static final HashMap d;
    public static final xr3 e;
    public static final HashMap f;
    public static final HashMap g;
    public static final vj2 h;
    public static ee4 i;
    public static String j;
    public static final ak2 k;

    static {
        ts tsVar = ts.f;
        if (tsVar != null) {
            tsVar.d.add(new Object());
        }
        d = new HashMap();
        e = new xr3("feedEvents", true);
        f = new HashMap();
        g = new HashMap();
        h = new vj2((byte) 28, false);
        ?? obj = new Object();
        obj.a = new ArrayList();
        k = obj;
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

    public static void c(int i2, ee4 ee4Var, String str) {
        ee4 ee4Var2;
        if (str != null) {
            ee4Var2 = ee4Var;
        } else {
            ee4Var2 = null;
        }
        i = ee4Var2;
        j = str;
        String i3 = i(i2);
        ee4 a2 = ee4.a(ee4Var.b());
        if (i3 != null) {
            e.postRunnable(new ud4(i3, a2, (byte) 1));
        }
    }

    public static boolean d(bi9 bi9Var) {
        if (bi9Var != null && bi9Var.isShown() && bi9Var.getWidth() > 0) {
            float f2 = 1.0f;
            bi9 bi9Var2 = bi9Var;
            while (bi9Var2 != 0) {
                f2 *= bi9Var2.getAlpha();
                if (bi9Var2.getParent() instanceof View) {
                    bi9Var2 = (View) bi9Var2.getParent();
                } else {
                    bi9Var2 = 0;
                }
            }
            int[] iArr = new int[2];
            bi9Var.getLocationInWindow(iArr);
            if (f2 >= 0.5f) {
                if (Math.min(bi9Var.getWidth() + iArr[0], bi9Var.getRootView().getWidth()) - Math.max(iArr[0], 0) >= bi9Var.getWidth() / 2.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e(e eVar) {
        Activity parentActivity;
        tr5 parentLayout;
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        tr5 tr5Var = null;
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
                tr5Var = (tr5) o40.h(1, arrayList);
            }
        }
        if (parentLayout != null && parentLayout.getSafeLastFragment() == eVar && !e.hasSheets(eVar) && !b(eVar) && !hqa.A) {
            if (actionBarLayout == null || actionBarLayout == parentLayout || actionBarLayout.getLastFragment() == null) {
                if (tr5Var == null || tr5Var == parentLayout) {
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

    public static String f(fc7 fc7Var) {
        if (!fc7Var.C4() && !fc7Var.P2()) {
            if (fc7Var.q4()) {
                return "round";
            }
            if (fc7.D3(fc7Var.k)) {
                return "gif";
            }
            if (fc7.V4(fc7Var.k)) {
                return "video";
            }
            if (fc7.b5(fc7Var.k)) {
                return "voice";
            }
            if (fc7Var.I0() != null) {
                return "document";
            }
            return "photo";
        }
        return null;
    }

    public static int g(int i2) {
        return ConnectionsManager.getInstance(i2).getCurrentTime();
    }

    public static ge4 h(String str) {
        HashMap hashMap = f;
        if (hashMap.get(str) == null) {
            hashMap.put(str, new ge4(new zd4(str)));
        }
        return (ge4) hashMap.get(str);
    }

    public static String i(int i2) {
        String str;
        znc h2 = znc.h(i2);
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
            M0 = pk7.u1(i2).M0(Long.valueOf(-j2));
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
            inputPeer = pk7.u1(i2).l1(j4);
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
        int sendRequestSync = ConnectionsManager.getInstance(i2).sendRequestSync(tLMethod, new aj7(i2, iArr, requestDelegate, (byte) 5), null, null, 2, Integer.MAX_VALUE, 1, true);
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
            ArrayList arrayList = launchActivity.Q;
            if (!arrayList.isEmpty()) {
                return ((tr5) o40.h(1, arrayList)).getLastFragment();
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
