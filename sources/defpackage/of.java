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
public final class of implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public of(Object obj, Object obj2, byte b) {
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
        j0d j0dVar;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ol.u1((EditText) obj2);
                ol.u1((EditText) obj);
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
                yg0 yg0Var = (yg0) obj;
                eVar2.onPause();
                eVar2.onFragmentDestroy();
                if (yg0Var != null && (runnable = yg0Var.b) != null) {
                    runnable.run();
                    return;
                }
                return;
            case 4:
                vt vtVar = (vt) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    vtVar.run();
                    return;
                }
                return;
            case 5:
                boolean[] zArr = (boolean[]) obj2;
                iv0 iv0Var = (iv0) obj;
                if (!zArr[0]) {
                    iv0Var.a(Boolean.FALSE);
                    zArr[0] = true;
                    return;
                }
                return;
            case 6:
                boolean[] zArr2 = (boolean[]) obj2;
                fv0 fv0Var = (fv0) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    fv0Var.a(null);
                    return;
                }
                return;
            case 7:
                ((Runnable) obj).run();
                ((ow0) obj2).d0 = null;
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
                pd pdVar = (pd) obj;
                String str = LaunchActivity.C1;
                if (pdVar == launchActivity.G0) {
                    ActionBarLayout actionBarLayout = launchActivity.p0;
                    if (actionBarLayout == null) {
                        lastFragment = null;
                    } else {
                        lastFragment = actionBarLayout.getLastFragment();
                    }
                    try {
                        String str2 = of6.D0().B.c;
                        if (lastFragment != null) {
                            b41 b0 = b41.b0(lastFragment);
                            if (str2.equals("en")) {
                                hashMap2 = launchActivity.J0;
                            } else {
                                hashMap2 = launchActivity.I0;
                            }
                            t31 Q = b0.Q(2131624104, 36, LaunchActivity.T(2131752518, "ChangeLanguageLater", hashMap2));
                            Q.j = 5000;
                            Q.j();
                        } else {
                            b41 b41Var = new b41(m21.a(launchActivity), null);
                            if (str2.equals("en")) {
                                hashMap = launchActivity.J0;
                            } else {
                                hashMap = launchActivity.I0;
                            }
                            t31 Q2 = b41Var.Q(2131624104, 36, LaunchActivity.T(2131752518, "ChangeLanguageLater", hashMap));
                            Q2.j = 5000;
                            Q2.j();
                        }
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                    launchActivity.G0 = null;
                } else if (pdVar == launchActivity.E0) {
                    yg7.e1();
                    SharedPreferences.Editor edit = yg7.e1().edit();
                    edit.putBoolean("proxy_enabled", false);
                    edit.commit();
                    ConnectionsManager.setProxySettings(false, null);
                    ds7.e().k(281, new Object[0]);
                    launchActivity.E0 = null;
                }
                launchActivity.D0.remove(pdVar);
                return;
            case 11:
                o57 o57Var = (o57) obj2;
                if (!((boolean[]) obj)[0]) {
                    o57Var.Q();
                    return;
                }
                return;
            case 12:
                ho1 ho1Var = (ho1) obj;
                if (!((boolean[]) obj2)[0]) {
                    ho1Var.run();
                    return;
                }
                return;
            case 13:
                d88 d88Var = (d88) obj;
                if (!((boolean[]) obj2)[0]) {
                    d88Var.a(Boolean.FALSE);
                    return;
                }
                return;
            case 14:
                m5a m5aVar = (m5a) obj2;
                if (!((boolean[]) obj)[0]) {
                    m5aVar.a(true);
                }
                m5aVar.x = null;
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
                z9a z9aVar = (z9a) obj2;
                if (!((boolean[]) obj)[0]) {
                    z9aVar.a(Boolean.FALSE, null);
                    return;
                }
                return;
            case 17:
                pqc pqcVar = (pqc) obj2;
                if (!((boolean[]) obj)[0]) {
                    pqcVar.u0.b();
                    return;
                }
                return;
            default:
                TLRPC.User user = (TLRPC.User) obj2;
                TL_wallet.walletTransactionPeerUser wallettransactionpeeruser = (TL_wallet.walletTransactionPeerUser) obj;
                e S = LaunchActivity.S();
                if (S != null) {
                    if (user != null) {
                        j0dVar = new j0d(user);
                    } else {
                        j0dVar = new j0d(wallettransactionpeeruser.address);
                        j0dVar.A0(wallettransactionpeeruser.domain);
                    }
                    S.presentFragment(j0dVar);
                    return;
                }
                return;
        }
    }
}
