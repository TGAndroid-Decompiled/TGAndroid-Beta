package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ProfileActivity;
public final class j50 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;

    public j50(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        w50 w50Var;
        String str;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                g6a g6aVar = (g6a) obj;
                kb4 kb4Var = n4e.a;
                if (i == 0) {
                    w50Var = w50.a;
                } else {
                    w50Var = w50.b;
                }
                kb4Var.b(w50Var);
                ((k50) g6aVar.c).g(1);
                return;
            case 1:
                eq3 eq3Var = (eq3) obj;
                if (i == 0) {
                    qs7 messagesStorage = eq3Var.getMessagesStorage();
                    messagesStorage.a.b(new jq7(messagesStorage, 1, (byte) 2));
                    return;
                } else if (i != 1 || eq3Var.i0 == null) {
                    return;
                } else {
                    while (true) {
                        dq3[] dq3VarArr = eq3Var.i0;
                        if (i2 < dq3VarArr.length) {
                            dq3 dq3Var = dq3VarArr[i2];
                            if (dq3Var.s == 0 && dq3Var.getVisibility() == 0) {
                                am3 u3 = eq3.u3(eq3Var.i0[i2]);
                                aq3 aq3Var = eq3Var.i0[i2].a;
                                int i3 = aq3.F3;
                                aq3Var.L1(true, u3);
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
                break;
            case 2:
                av6 av6Var = (av6) obj;
                if (i == 0) {
                    e41.a = !e41.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", e41.a).commit();
                    b61 b0 = b61.b0(av6Var.m0);
                    if (e41.a) {
                        str = "Logs enabled.";
                    } else {
                        str = "Logs disabled.";
                    }
                    b0.Q(2131623982, 36, str).j();
                    if (e41.a) {
                        k09.r(a.s, new StringBuilder("app start time = "));
                        try {
                            rk4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            return;
                        } catch (Exception e) {
                            rk4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                ProfileActivity.J3(av6Var.m0.getParentActivity(), false);
                return;
            case 3:
                wg8 wg8Var = (wg8) obj;
                if (i == 0) {
                    wg8Var.x = "male";
                    wg8Var.c0[4].setText(uo6.M0(2131747073, null));
                    return;
                } else if (i == 1) {
                    wg8Var.x = "female";
                    wg8Var.c0[4].setText(uo6.M0(2131747134, null));
                    return;
                } else {
                    return;
                }
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                return;
            default:
                pq2 pq2Var = (pq2) obj;
                jid jidVar = (jid) pq2Var.e;
                Activity activity = (Activity) pq2Var.c;
                try {
                    if (i == 0) {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = cn.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                pq2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            return;
                        } catch (Exception e2) {
                            rk4.g(e2, true);
                            return;
                        }
                    } else if (i == 1) {
                        pq2Var.D();
                        return;
                    } else if (i == 2) {
                        jidVar.a();
                        return;
                    } else if (i == 3) {
                        jidVar.b(null, null, false);
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    rk4.g(e3, true);
                    return;
                }
        }
    }
}
