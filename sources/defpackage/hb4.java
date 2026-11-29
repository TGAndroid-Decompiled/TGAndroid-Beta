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
public abstract class hb4 {
    public static final p15 a = new p15((byte) 29);
    public static long b;
    public static long c;
    public static final HashMap d;
    public static final bq3 e;
    public static final HashMap f;
    public static final si2 g;
    public static kb4 h;
    public static String i;
    public static final xi2 j;

    static {
        us usVar = us.f;
        if (usVar != null) {
            usVar.d.add(new Object());
        }
        d = new HashMap();
        e = new bq3("feedEvents", true);
        f = new HashMap();
        g = new si2((byte) 28, false);
        ?? obj = new Object();
        obj.a = new ArrayList();
        j = obj;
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

    public static void c(int i2, kb4 kb4Var, String str) {
        kb4 kb4Var2;
        if (str != null) {
            kb4Var2 = kb4Var;
        } else {
            kb4Var2 = null;
        }
        h = kb4Var2;
        i = str;
        String i3 = i(i2);
        kb4 a2 = kb4.a(kb4Var.b());
        if (i3 != null) {
            e.postRunnable(new ab4(i3, a2, (byte) 1));
        }
    }

    public static boolean d(u99 u99Var) {
        if (u99Var != null && u99Var.isShown() && u99Var.getWidth() > 0) {
            float f2 = 1.0f;
            u99 u99Var2 = u99Var;
            while (u99Var2 != 0) {
                f2 *= u99Var2.getAlpha();
                if (u99Var2.getParent() instanceof View) {
                    u99Var2 = (View) u99Var2.getParent();
                } else {
                    u99Var2 = 0;
                }
            }
            int[] iArr = new int[2];
            u99Var.getLocationInWindow(iArr);
            if (f2 >= 0.5f) {
                if (Math.min(u99Var.getWidth() + iArr[0], u99Var.getRootView().getWidth()) - Math.max(iArr[0], 0) >= u99Var.getWidth() / 2.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e(e eVar) {
        Activity parentActivity;
        qm5 parentLayout;
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        qm5 qm5Var = null;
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
                qm5Var = (qm5) b10.g(1, arrayList);
            }
        }
        if (parentLayout != null && parentLayout.getSafeLastFragment() == eVar && !e.hasSheets(eVar) && !b(eVar) && !rha.B) {
            if (actionBarLayout == null || actionBarLayout == parentLayout || actionBarLayout.getLastFragment() == null) {
                if (qm5Var == null || qm5Var == parentLayout) {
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

    public static String f(s67 s67Var) {
        if (!s67Var.s4() && !s67Var.J2()) {
            if (s67Var.g4()) {
                return "round";
            }
            if (s67.t3(s67Var.k)) {
                return "gif";
            }
            if (s67.K4(s67Var.k)) {
                return "video";
            }
            if (s67.Q4(s67Var.k)) {
                return "voice";
            }
            if (s67Var.F0() != null) {
                return "document";
            }
            return "photo";
        }
        return null;
    }

    public static int g(int i2) {
        return ConnectionsManager.getInstance(i2).getCurrentTime();
    }

    public static mb4 h(String str) {
        HashMap hashMap = f;
        if (hashMap.get(str) == null) {
            hashMap.put(str, new mb4(new fb4(str)));
        }
        return (mb4) hashMap.get(str);
    }

    public static String i(int i2) {
        String str;
        aec h2 = aec.h(i2);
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
            N0 = ye7.t1(i2).N0(Long.valueOf(-j2));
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
            inputPeer = ye7.t1(i2).k1(j4);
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
        int sendRequestSync = ConnectionsManager.getInstance(i2).sendRequestSync(tLMethod, new ld7(i2, iArr, requestDelegate, (byte) 5), null, null, 2, Integer.MAX_VALUE, 1, true);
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
                return ((qm5) b10.g(1, arrayList)).getLastFragment();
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
