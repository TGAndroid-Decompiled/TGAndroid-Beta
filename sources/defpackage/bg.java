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
public final class bg implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public bg(Object obj, Object obj2, byte b) {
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
        v4d v4dVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                bm.w1((EditText) obj2);
                bm.w1((EditText) obj);
                return;
            case 1:
                fw2 fw2Var = (fw2) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    fw2Var.accept(Boolean.FALSE);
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
                kh0 kh0Var = (kh0) obj;
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                if (kh0Var != null && (runnable = kh0Var.b) != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                hu huVar = (hu) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    huVar.run();
                    return;
                }
                return;
            case 5:
                boolean[] zArr = (boolean[]) obj2;
                tv0 tv0Var = (tv0) obj;
                if (!zArr[0]) {
                    tv0Var.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            case 6:
                boolean[] zArr2 = (boolean[]) obj2;
                qv0 qv0Var = (qv0) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    qv0Var.a(null);
                    return;
                }
                return;
            case 7:
                ((Runnable) obj).run();
                ((zw0) obj2).d0 = null;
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
                de deVar = (de) obj;
                String str = LaunchActivity.D1;
                if (deVar == launchActivity.G0) {
                    ActionBarLayout actionBarLayout = launchActivity.p0;
                    if (actionBarLayout == null) {
                        lastFragment = null;
                    } else {
                        lastFragment = actionBarLayout.getLastFragment();
                    }
                    try {
                        String str2 = ii6.D0().B.c;
                        if (lastFragment != null) {
                            m41 b0 = m41.b0(lastFragment);
                            if (str2.equals("en")) {
                                hashMap2 = launchActivity.J0;
                            } else {
                                hashMap2 = launchActivity.I0;
                            }
                            e41 Q = b0.Q(2131624105, 36, LaunchActivity.T(2131752520, "ChangeLanguageLater", hashMap2));
                            Q.j = 5000;
                            Q.j();
                        } else {
                            m41 m41Var = new m41(x21.a(launchActivity), null);
                            if (str2.equals("en")) {
                                hashMap = launchActivity.J0;
                            } else {
                                hashMap = launchActivity.I0;
                            }
                            e41 Q2 = m41Var.Q(2131624105, 36, LaunchActivity.T(2131752520, "ChangeLanguageLater", hashMap));
                            Q2.j = 5000;
                            Q2.j();
                        }
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                    launchActivity.G0 = null;
                } else if (deVar == launchActivity.E0) {
                    mj7.e1();
                    SharedPreferences.Editor edit = mj7.e1().edit();
                    edit.putBoolean("proxy_enabled", false);
                    edit.commit();
                    ConnectionsManager.setProxySettings(false, null);
                    sv7.e().k(283, new Object[0]);
                    launchActivity.E0 = null;
                }
                launchActivity.D0.remove(deVar);
                return;
            case 11:
                x77 x77Var = (x77) obj2;
                if (!((boolean[]) obj)[0]) {
                    x77Var.Q();
                    return;
                }
                return;
            case 12:
                on1 on1Var = (on1) obj;
                if (!((boolean[]) obj2)[0]) {
                    on1Var.run();
                    return;
                }
                return;
            case 13:
                vb8 vb8Var = (vb8) obj;
                if (!((boolean[]) obj2)[0]) {
                    vb8Var.a(Boolean.FALSE);
                    return;
                }
                return;
            case 14:
                b9a b9aVar = (b9a) obj2;
                if (!((boolean[]) obj)[0]) {
                    b9aVar.a(true);
                }
                b9aVar.x = null;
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
                oda odaVar = (oda) obj2;
                if (!((boolean[]) obj)[0]) {
                    odaVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            case 17:
                yuc yucVar = (yuc) obj2;
                if (!((boolean[]) obj)[0]) {
                    yucVar.u0.b();
                    return;
                }
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj2;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (user != null) {
                        v4dVar = new v4d(user);
                    } else {
                        v4dVar = new v4d(wallettransactionpeeruser.address);
                        v4dVar.B0(wallettransactionpeeruser.domain);
                    }
                    S.presentFragment(v4dVar);
                    return;
                }
                return;
        }
    }
}
