package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.utils.twidget.z;
public final class nfd implements Runnable {
    public final byte a;
    public final z b;
    public final Object c;

    public nfd(z zVar, Object obj, byte b) {
        this.a = b;
        this.b = zVar;
        this.c = obj;
    }

    @Override
    public final void run() {
        ffd ffdVar;
        e T;
        int i;
        ffd ffdVar2;
        switch (this.a) {
            case 0:
                z zVar = this.b;
                JSONObject jSONObject = (JSONObject) this.c;
                if (!zVar.A && (ffdVar = zVar.R) != null && ffdVar.d != null) {
                    wed g = zed.g(ffdVar);
                    String optString = jSONObject.optString("kind");
                    View view = null;
                    if (!"openLink".equals(optString) && !"openTelegramLink".equals(optString)) {
                        if ("haptic".equals(optString)) {
                            if (g != null && g.z != 0) {
                                hx9 hx9Var = g.y;
                                if (hx9Var != null) {
                                    view = hx9Var.Y;
                                } else {
                                    ws0 ws0Var = g.p;
                                    if (ws0Var != null) {
                                        view = ws0Var.h;
                                    }
                                }
                            }
                            if (view != null) {
                                String optString2 = jSONObject.optString("haptic");
                                if ("selection".equals(optString2)) {
                                    i = 4;
                                } else if ("notification".equals(optString2)) {
                                    i = 16;
                                } else {
                                    i = 3;
                                }
                                view.performHapticFeedback(i);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    String optString3 = jSONObject.optString("url");
                    boolean equals = "openTelegramLink".equals(optString);
                    if (!TextUtils.isEmpty(optString3) && !zed.i && (T = LaunchActivity.T()) != null && T.getParentActivity() != null) {
                        Activity parentActivity = T.getParentActivity();
                        if (equals) {
                            s11.u(parentActivity, optString3);
                            return;
                        }
                        zed.i = true;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, T.getResourceProvider(), parentActivity);
                        alertDialog$Builder.a.S = wi6.M0(2131742246, null);
                        alertDialog$Builder.a.U = wi6.a0(null, null, 2131742247, optString3);
                        alertDialog$Builder.j(wi6.M0(2131747410, null), new vad(parentActivity, optString3));
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                        de deVar = alertDialog$Builder.a;
                        deVar.setOnDismissListener(new h5((byte) 7));
                        if (T.showDialog(deVar) == null) {
                            zed.i = false;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                z zVar2 = this.b;
                zVar2.U = ((Exception) this.c).toString();
                if (!zVar2.A && (ffdVar2 = zVar2.R) != null) {
                    ffdVar2.g(zVar2.U);
                    return;
                }
                return;
        }
    }
}
