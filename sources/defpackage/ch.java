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
        thd thdVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                cn.x1((EditText) obj2);
                cn.x1((EditText) obj);
                return;
            case 1:
                oy2 oy2Var = (oy2) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    oy2Var.accept(Boolean.FALSE);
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
                yx9 yx9Var = (yx9) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    yx9Var.run();
                    return;
                }
                return;
            case 5:
                boolean[] zArr = (boolean[]) obj2;
                gx0 gx0Var = (gx0) obj;
                if (!zArr[0]) {
                    gx0Var.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            case 6:
                boolean[] zArr2 = (boolean[]) obj2;
                dx0 dx0Var = (dx0) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    dx0Var.a(null);
                    return;
                }
                return;
            case 7:
                ((Runnable) obj).run();
                ((my0) obj2).g0 = null;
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
                String str = LaunchActivity.J1;
                if (efVar == launchActivity.J0) {
                    ActionBarLayout actionBarLayout = launchActivity.s0;
                    if (actionBarLayout == null) {
                        lastFragment = null;
                    } else {
                        lastFragment = actionBarLayout.getLastFragment();
                    }
                    try {
                        String str2 = xo6.D0().B.c;
                        if (lastFragment != null) {
                            d61 b0 = d61.b0(lastFragment);
                            if (str2.equals("en")) {
                                hashMap2 = launchActivity.M0;
                            } else {
                                hashMap2 = launchActivity.L0;
                            }
                            w51 Q = b0.Q(2131624122, 36, LaunchActivity.U(2131752488, "ChangeLanguageLater", hashMap2));
                            Q.j = 5000;
                            Q.j();
                        } else {
                            d61 d61Var = new d61(p41.a(launchActivity), null);
                            if (str2.equals("en")) {
                                hashMap = launchActivity.M0;
                            } else {
                                hashMap = launchActivity.L0;
                            }
                            w51 Q2 = d61Var.Q(2131624122, 36, LaunchActivity.U(2131752488, "ChangeLanguageLater", hashMap));
                            Q2.j = 5000;
                            Q2.j();
                        }
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                    launchActivity.J0 = null;
                } else if (efVar == launchActivity.H0) {
                    pq7.f1();
                    SharedPreferences.Editor edit = pq7.f1().edit();
                    edit.putBoolean("proxy_enabled", false);
                    edit.commit();
                    ConnectionsManager.setProxySettings(false, null);
                    j38.e().k(287, new Object[0]);
                    launchActivity.H0 = null;
                }
                launchActivity.G0.remove(efVar);
                return;
            case 11:
                cf7 cf7Var = (cf7) obj2;
                if (!((boolean[]) obj)[0]) {
                    cf7Var.Q();
                    return;
                }
                return;
            case 12:
                xo1 xo1Var = (xo1) obj;
                if (!((boolean[]) obj2)[0]) {
                    xo1Var.run();
                    return;
                }
                return;
            case 13:
                bk8 bk8Var = (bk8) obj;
                if (!((boolean[]) obj2)[0]) {
                    bk8Var.a(Boolean.FALSE);
                    return;
                }
                return;
            case 14:
                nia niaVar = (nia) obj2;
                if (!((boolean[]) obj)[0]) {
                    niaVar.a(true);
                }
                niaVar.x = null;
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
                cna cnaVar = (cna) obj2;
                if (!((boolean[]) obj)[0]) {
                    cnaVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            case 17:
                r7d r7dVar = (r7d) obj2;
                if (!((boolean[]) obj)[0]) {
                    r7dVar.x0.b();
                    return;
                }
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj2;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    if (user != null) {
                        thdVar = new thd(user);
                    } else {
                        thdVar = new thd(wallettransactionpeeruser.address);
                        thdVar.I0(wallettransactionpeeruser.domain);
                    }
                    T.presentFragment(thdVar);
                    return;
                }
                return;
        }
    }
}
