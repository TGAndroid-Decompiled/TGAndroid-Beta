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
                g7a g7aVar = (g7a) obj;
                mb4 mb4Var = s5e.a;
                if (i == 0) {
                    w50Var = w50.a;
                } else {
                    w50Var = w50.b;
                }
                mb4Var.b(w50Var);
                ((k50) g7aVar.c).g(1);
                return;
            case 1:
                gq3 gq3Var = (gq3) obj;
                if (i == 0) {
                    et7 messagesStorage = gq3Var.getMessagesStorage();
                    messagesStorage.a.b(new wq7(messagesStorage, 1, (byte) 2));
                    return;
                } else if (i != 1 || gq3Var.i0 == null) {
                    return;
                } else {
                    while (true) {
                        fq3[] fq3VarArr = gq3Var.i0;
                        if (i2 < fq3VarArr.length) {
                            fq3 fq3Var = fq3VarArr[i2];
                            if (fq3Var.s == 0 && fq3Var.getVisibility() == 0) {
                                cm3 u3 = gq3.u3(gq3Var.i0[i2]);
                                cq3 cq3Var = gq3Var.i0[i2].a;
                                int i3 = cq3.F3;
                                cq3Var.K1(true, u3);
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
                break;
            case 2:
                dv6 dv6Var = (dv6) obj;
                if (i == 0) {
                    g41.a = !g41.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", g41.a).commit();
                    d61 b0 = d61.b0(dv6Var.m0);
                    if (g41.a) {
                        str = "Logs enabled.";
                    } else {
                        str = "Logs disabled.";
                    }
                    b0.Q(2131623982, 36, str).j();
                    if (g41.a) {
                        j19.r(a.s, new StringBuilder("app start time = "));
                        try {
                            tk4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            return;
                        } catch (Exception e) {
                            tk4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                ProfileActivity.J3(dv6Var.m0.getParentActivity(), false);
                return;
            case 3:
                wh8 wh8Var = (wh8) obj;
                if (i == 0) {
                    wh8Var.x = "male";
                    wh8Var.c0[4].setText(xo6.M0(2131747070, null));
                    return;
                } else if (i == 1) {
                    wh8Var.x = "female";
                    wh8Var.c0[4].setText(xo6.M0(2131747131, null));
                    return;
                } else {
                    return;
                }
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                return;
            default:
                rq2 rq2Var = (rq2) obj;
                sjd sjdVar = (sjd) rq2Var.e;
                Activity activity = (Activity) rq2Var.c;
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
                                rq2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            return;
                        } catch (Exception e2) {
                            tk4.g(e2, true);
                            return;
                        }
                    } else if (i == 1) {
                        rq2Var.D();
                        return;
                    } else if (i == 2) {
                        sjdVar.a();
                        return;
                    } else if (i == 3) {
                        sjdVar.b(null, null, false);
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    tk4.g(e3, true);
                    return;
                }
        }
    }
}
