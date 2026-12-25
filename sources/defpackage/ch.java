package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.webkit.JsPromptResult;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
public final class ch implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public ch(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        Runnable runnable;
        e lastFragment;
        HashMap hashMap;
        HashMap hashMap2;
        kgd kgdVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                cn.x1((EditText) obj2);
                cn.x1((EditText) obj);
                return;
            case 1:
                my2 my2Var = (my2) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    my2Var.accept(Boolean.FALSE);
                    return;
                }
                return;
            case 2:
                e eVar = (e) obj2;
                DialogInterface.OnDismissListener onDismissListener = (DialogInterface.OnDismissListener) obj;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(dialogInterface);
                }
                eVar.onDialogDismiss((Dialog) dialogInterface);
                if (dialogInterface == eVar.visibleDialog) {
                    eVar.visibleDialog = null;
                    return;
                }
                return;
            case 3:
                e eVar2 = (e) obj2;
                wi0 wi0Var = (wi0) obj;
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                if (wi0Var != null && (runnable = wi0Var.b) != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                t5a t5aVar = (t5a) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    t5aVar.run();
                    return;
                }
                return;
            case 5:
                boolean[] zArr = (boolean[]) obj2;
                fx0 fx0Var = (fx0) obj;
                if (!zArr[0]) {
                    fx0Var.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            case 6:
                boolean[] zArr2 = (boolean[]) obj2;
                cx0 cx0Var = (cx0) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    cx0Var.a(null);
                    return;
                }
                return;
            case 7:
                ((Runnable) obj).run();
                ((ly0) obj2).g0 = null;
                return;
            case 8:
                boolean[] zArr3 = (boolean[]) obj2;
                JsPromptResult jsPromptResult = (JsPromptResult) obj;
                if (!zArr3[0]) {
                    zArr3[0] = true;
                    jsPromptResult.cancel();
                    return;
                }
                return;
            case 9:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj2;
                ArrayList arrayList = ExternalActionActivity.y;
                externalActionActivity.setResult(1, new Intent().putExtra("error", ((TLRPC.TL_error) obj).text));
                externalActionActivity.finish();
                return;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                ef efVar = (ef) obj;
                String str = LaunchActivity.I1;
                if (efVar == launchActivity.J0) {
                    ActionBarLayout actionBarLayout = launchActivity.s0;
                    if (actionBarLayout == null) {
                        lastFragment = null;
                    } else {
                        lastFragment = actionBarLayout.getLastFragment();
                    }
                    try {
                        String str2 = uo6.D0().B.c;
                        if (lastFragment != null) {
                            b61 b0 = b61.b0(lastFragment);
                            if (str2.equals("en")) {
                                hashMap2 = launchActivity.M0;
                            } else {
                                hashMap2 = launchActivity.L0;
                            }
                            u51 Q = b0.Q(2131624122, 36, LaunchActivity.U(2131752488, "ChangeLanguageLater", hashMap2));
                            Q.j = 5000;
                            Q.j();
                        } else {
                            b61 b61Var = new b61(n41.a(launchActivity), null);
                            if (str2.equals("en")) {
                                hashMap = launchActivity.M0;
                            } else {
                                hashMap = launchActivity.L0;
                            }
                            u51 Q2 = b61Var.Q(2131624122, 36, LaunchActivity.U(2131752488, "ChangeLanguageLater", hashMap));
                            Q2.j = 5000;
                            Q2.j();
                        }
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                    launchActivity.J0 = null;
                } else if (efVar == launchActivity.H0) {
                    cq7.g1();
                    SharedPreferences.Editor edit = cq7.g1().edit();
                    edit.putBoolean("proxy_enabled", false);
                    edit.commit();
                    ConnectionsManager.setProxySettings(false, null);
                    v28.e().k(287, new Object[0]);
                    launchActivity.H0 = null;
                }
                launchActivity.G0.remove(efVar);
                return;
            case 11:
                ne7 ne7Var = (ne7) obj2;
                if (!((boolean[]) obj)[0]) {
                    ne7Var.Q();
                    return;
                }
                return;
            case 12:
                vo1 vo1Var = (vo1) obj;
                if (!((boolean[]) obj2)[0]) {
                    vo1Var.run();
                    return;
                }
                return;
            case 13:
                zi8 zi8Var = (zi8) obj;
                if (!((boolean[]) obj2)[0]) {
                    zi8Var.a(Boolean.FALSE);
                    return;
                }
                return;
            case 14:
                mha mhaVar = (mha) obj2;
                if (!((boolean[]) obj)[0]) {
                    mhaVar.a(true);
                }
                mhaVar.x = null;
                return;
            case 15:
                ((boolean[]) obj2)[0] = true;
                Runnable runnable2 = ((Runnable[]) obj)[0];
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
            case 16:
                cma cmaVar = (cma) obj2;
                if (!((boolean[]) obj)[0]) {
                    cmaVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            case 17:
                h6d h6dVar = (h6d) obj2;
                if (!((boolean[]) obj)[0]) {
                    h6dVar.x0.b();
                    return;
                }
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj2;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (user != null) {
                        kgdVar = new kgd(user);
                    } else {
                        kgdVar = new kgd(wallettransactionpeeruser.address);
                        kgdVar.I0(wallettransactionpeeruser.domain);
                    }
                    T.presentFragment(kgdVar);
                    return;
                }
                return;
        }
    }
}
