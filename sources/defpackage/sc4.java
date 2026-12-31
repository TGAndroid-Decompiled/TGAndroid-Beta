package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.BubbleActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public abstract class sc4 {
    public static final le9 a = new le9((byte) 1);
    public static long b;
    public static long c;
    public static final HashMap d;
    public static final uq3 e;
    public static final HashMap f;
    public static final HashMap g;
    public static final oj3 h;
    public static vc4 i;
    public static String j;
    public static final wc4 k;

    static {
        ht htVar = ht.f;
        if (htVar != null) {
            htVar.d.add(new Object());
        }
        d = new HashMap();
        e = new uq3("feedEvents", true);
        f = new HashMap();
        g = new HashMap();
        h = new oj3((byte) 6, false);
        k = new wc4((byte) 0);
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

    public static void c(int i2, vc4 vc4Var, String str) {
        vc4 vc4Var2;
        if (str != null) {
            vc4Var2 = vc4Var;
        } else {
            vc4Var2 = null;
        }
        i = vc4Var2;
        j = str;
        String i3 = i(i2);
        vc4 a2 = vc4.a(vc4Var.b());
        if (i3 != null) {
            e.postRunnable(new oc4(i3, a2, (byte) 1));
        }
    }

    public static boolean d(rb9 rb9Var) {
        if (rb9Var != null && rb9Var.isShown() && rb9Var.getWidth() > 0) {
            float f2 = 1.0f;
            rb9 rb9Var2 = rb9Var;
            while (rb9Var2 != 0) {
                f2 *= rb9Var2.getAlpha();
                if (rb9Var2.getParent() instanceof View) {
                    rb9Var2 = (View) rb9Var2.getParent();
                } else {
                    rb9Var2 = 0;
                }
            }
            int[] iArr = new int[2];
            rb9Var.getLocationInWindow(iArr);
            if (f2 >= 0.5f) {
                if (Math.min(rb9Var.getWidth() + iArr[0], rb9Var.getRootView().getWidth()) - Math.max(iArr[0], 0) >= rb9Var.getWidth() / 2.0f) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e(e eVar) {
        Activity parentActivity;
        fo5 parentLayout;
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        fo5 fo5Var = null;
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
                fo5Var = (fo5) c50.g(1, arrayList);
            }
        }
        if (parentLayout != null && parentLayout.getSafeLastFragment() == eVar && !e.hasSheets(eVar) && !b(eVar) && !oia.A) {
            if (actionBarLayout == null || actionBarLayout == parentLayout || actionBarLayout.getLastFragment() == null) {
                if (fo5Var == null || fo5Var == parentLayout) {
                    if (!PhotoViewer.B0() || !PhotoViewer.q0().W0()) {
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

    public static String f(z77 z77Var) {
        if (!z77Var.G4() && !z77Var.V2()) {
            if (z77Var.u4()) {
                return "round";
            }
            if (z77.H3(z77Var.k)) {
                return "gif";
            }
            if (z77.Z4(z77Var.k)) {
                return "video";
            }
            if (z77.f5(z77Var.k)) {
                return "voice";
            }
            if (z77Var.I0() != null) {
                return "document";
            }
            return "photo";
        }
        return null;
    }

    public static int g(int i2) {
        return ConnectionsManager.getInstance(i2).getCurrentTime();
    }

    public static yc4 h(String str) {
        HashMap hashMap = f;
        if (hashMap.get(str) == null) {
            hashMap.put(str, new yc4(new ud3(str)));
        }
        return (yc4) hashMap.get(str);
    }

    public static String i(int i2) {
        String str;
        zhf h2 = zhf.h(i2);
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

    public static h4c j(int i2, long j2, long j3, long j4, int i3) {
        iqb O0;
        h4c h4cVar;
        if (j3 != 0) {
            O0 = null;
        } else {
            O0 = gg7.w1(i2).O0(Long.valueOf(-j2));
        }
        if (O0 != null && !O0.min) {
            long j5 = O0.access_hash;
            if (j5 != 0) {
                j3 = j5;
            }
        }
        if (j3 != 0) {
            ?? tLObject = new TLObject();
            tLObject.channel_id = -j2;
            tLObject.access_hash = j3;
            return tLObject;
        }
        if (j4 != 0) {
            h4cVar = gg7.w1(i2).n1(j4);
        } else {
            h4cVar = null;
        }
        if (h4cVar == null || (h4cVar instanceof p4c)) {
            return null;
        }
        ?? tLObject2 = new TLObject();
        tLObject2.peer = h4cVar;
        tLObject2.msg_id = i3;
        tLObject2.channel_id = -j2;
        return tLObject2;
    }

    public static int k(String str, int i2, TLMethod tLMethod, RequestDelegate requestDelegate, int i3) {
        if (str == null || !str.equals(i(i2))) {
            return 0;
        }
        int[] iArr = {0};
        int sendRequestSync = ConnectionsManager.getInstance(i2).sendRequestSync(tLMethod, new ue7(i2, iArr, requestDelegate, (byte) 5), null, null, 2, Integer.MAX_VALUE, 1, true);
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
                return ((fo5) c50.g(1, arrayList)).getLastFragment();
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
