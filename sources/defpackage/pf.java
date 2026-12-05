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
public final class pf implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public pf(Object obj, Object obj2, byte b) {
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
        x1d x1dVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                pl.v1((EditText) obj2);
                pl.v1((EditText) obj);
                return;
            case 1:
                lv2 lv2Var = (lv2) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    lv2Var.accept(Boolean.FALSE);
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
                zg0 zg0Var = (zg0) obj;
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                if (zg0Var != null && (runnable = zg0Var.b) != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                wt wtVar = (wt) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    wtVar.run();
                    return;
                }
                return;
            case 5:
                boolean[] zArr = (boolean[]) obj2;
                jv0 jv0Var = (jv0) obj;
                if (!zArr[0]) {
                    jv0Var.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            case 6:
                boolean[] zArr2 = (boolean[]) obj2;
                gv0 gv0Var = (gv0) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    gv0Var.a(null);
                    return;
                }
                return;
            case 7:
                ((Runnable) obj).run();
                ((pw0) obj2).d0 = null;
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
                qd qdVar = (qd) obj;
                String str = LaunchActivity.C1;
                if (qdVar == launchActivity.G0) {
                    ActionBarLayout actionBarLayout = launchActivity.p0;
                    if (actionBarLayout == null) {
                        lastFragment = null;
                    } else {
                        lastFragment = actionBarLayout.getLastFragment();
                    }
                    try {
                        String str2 = ag6.D0().B.c;
                        if (lastFragment != null) {
                            c41 b0 = c41.b0(lastFragment);
                            if (str2.equals("en")) {
                                hashMap2 = launchActivity.J0;
                            } else {
                                hashMap2 = launchActivity.I0;
                            }
                            u31 Q = b0.Q(2131624104, 36, LaunchActivity.T(2131752518, "ChangeLanguageLater", hashMap2));
                            Q.j = 5000;
                            Q.j();
                        } else {
                            c41 c41Var = new c41(n21.a(launchActivity), null);
                            if (str2.equals("en")) {
                                hashMap = launchActivity.J0;
                            } else {
                                hashMap = launchActivity.I0;
                            }
                            u31 Q2 = c41Var.Q(2131624104, 36, LaunchActivity.T(2131752518, "ChangeLanguageLater", hashMap));
                            Q2.j = 5000;
                            Q2.j();
                        }
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                    launchActivity.G0 = null;
                } else if (qdVar == launchActivity.E0) {
                    kh7.e1();
                    SharedPreferences.Editor edit = kh7.e1().edit();
                    edit.putBoolean("proxy_enabled", false);
                    edit.commit();
                    ConnectionsManager.setProxySettings(false, null);
                    rt7.e().k(283, new Object[0]);
                    launchActivity.E0 = null;
                }
                launchActivity.D0.remove(qdVar);
                return;
            case 11:
                a67 a67Var = (a67) obj2;
                if (!((boolean[]) obj)[0]) {
                    a67Var.Q();
                    return;
                }
                return;
            case 12:
                hn1 hn1Var = (hn1) obj;
                if (!((boolean[]) obj2)[0]) {
                    hn1Var.run();
                    return;
                }
                return;
            case 13:
                m98 m98Var = (m98) obj;
                if (!((boolean[]) obj2)[0]) {
                    m98Var.a(Boolean.FALSE);
                    return;
                }
                return;
            case 14:
                v6a v6aVar = (v6a) obj2;
                if (!((boolean[]) obj)[0]) {
                    v6aVar.a(true);
                }
                v6aVar.x = null;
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
                iba ibaVar = (iba) obj2;
                if (!((boolean[]) obj)[0]) {
                    ibaVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            case 17:
                esc escVar = (esc) obj2;
                if (!((boolean[]) obj)[0]) {
                    escVar.u0.b();
                    return;
                }
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj2;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (user != null) {
                        x1dVar = new x1d(user);
                    } else {
                        x1dVar = new x1d(wallettransactionpeeruser.address);
                        x1dVar.A0(wallettransactionpeeruser.domain);
                    }
                    S.presentFragment(x1dVar);
                    return;
                }
                return;
        }
    }
}
