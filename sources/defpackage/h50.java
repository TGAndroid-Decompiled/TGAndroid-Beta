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
public final class h50 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;

    public h50(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        u50 u50Var;
        String str;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                z6a z6aVar = (z6a) obj;
                gb4 gb4Var = dpf.a;
                if (i == 0) {
                    u50Var = u50.a;
                } else {
                    u50Var = u50.b;
                }
                gb4Var.b(u50Var);
                ((i50) z6aVar.c).g(1);
                return;
            case 1:
                zp3 zp3Var = (zp3) obj;
                if (i == 0) {
                    at7 messagesStorage = zp3Var.getMessagesStorage();
                    messagesStorage.a.b(new rq7(messagesStorage, 1, (byte) 2));
                    return;
                } else if (i != 1 || zp3Var.i0 == null) {
                    return;
                } else {
                    while (true) {
                        yp3[] yp3VarArr = zp3Var.i0;
                        if (i2 < yp3VarArr.length) {
                            yp3 yp3Var = yp3VarArr[i2];
                            if (yp3Var.s == 0 && yp3Var.getVisibility() == 0) {
                                vl3 u3 = zp3.u3(zp3Var.i0[i2]);
                                vp3 vp3Var = zp3Var.i0[i2].a;
                                int i3 = vp3.F3;
                                vp3Var.L1(true, u3);
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
                break;
            case 2:
                wu6 wu6Var = (wu6) obj;
                if (i == 0) {
                    a41.a = !a41.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", a41.a).commit();
                    x51 b0 = x51.b0(wu6Var.m0);
                    if (a41.a) {
                        str = "Logs enabled.";
                    } else {
                        str = "Logs disabled.";
                    }
                    b0.Q(2131623982, 36, str).j();
                    if (a41.a) {
                        g19.r(a.s, new StringBuilder("app start time = "));
                        try {
                            mk4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            return;
                        } catch (Exception e) {
                            mk4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                ProfileActivity.J3(wu6Var.m0.getParentActivity(), false);
                return;
            case 3:
                rh8 rh8Var = (rh8) obj;
                if (i == 0) {
                    rh8Var.x = "male";
                    rh8Var.c0[4].setText(qo6.M0(2131747073, null));
                    return;
                } else if (i == 1) {
                    rh8Var.x = "female";
                    rh8Var.c0[4].setText(qo6.M0(2131747134, null));
                    return;
                } else {
                    return;
                }
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                return;
            default:
                jq2 jq2Var = (jq2) obj;
                z2f z2fVar = (z2f) jq2Var.e;
                Activity activity = (Activity) jq2Var.c;
                try {
                    if (i == 0) {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = an.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                jq2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            return;
                        } catch (Exception e2) {
                            mk4.g(e2, true);
                            return;
                        }
                    } else if (i == 1) {
                        jq2Var.B();
                        return;
                    } else if (i == 2) {
                        z2fVar.a();
                        return;
                    } else if (i == 3) {
                        z2fVar.b(null, null, false);
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    mk4.g(e3, true);
                    return;
                }
        }
    }
}
