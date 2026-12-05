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
public final class p30 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;

    public p30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        c40 c40Var;
        String str;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                bw9 bw9Var = (bw9) obj;
                bw9Var.getClass();
                m64 m64Var = aqd.c;
                if (i == 0) {
                    c40Var = c40.a;
                } else {
                    c40Var = c40.b;
                }
                m64Var.b(c40Var);
                ((q30) bw9Var.c).g(2);
                return;
            case 1:
                rl3 rl3Var = (rl3) obj;
                if (i == 0) {
                    ak7 messagesStorage = rl3Var.getMessagesStorage();
                    messagesStorage.a.b(new ph7(messagesStorage, 1, (byte) 3));
                    return;
                } else if (i != 1 || rl3Var.f0 == null) {
                    return;
                } else {
                    while (true) {
                        ql3[] ql3VarArr = rl3Var.f0;
                        if (i2 < ql3VarArr.length) {
                            ql3 ql3Var = ql3VarArr[i2];
                            if (ql3Var.s == 0 && ql3Var.getVisibility() == 0) {
                                mh3 n3 = rl3.n3(rl3Var.f0[i2]);
                                nl3 nl3Var = rl3Var.f0[i2].a;
                                int i3 = nl3.C3;
                                nl3Var.I1(true, n3);
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
                break;
            case 2:
                cm6 cm6Var = (cm6) obj;
                if (i == 0) {
                    e21.a = !e21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", e21.a).commit();
                    c41 b0 = c41.b0(cm6Var.h0);
                    if (e21.a) {
                        str = "Logs enabled.";
                    } else {
                        str = "Logs disabled.";
                    }
                    b0.Q(2131623982, 36, str).j();
                    if (e21.a) {
                        xq8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            ef4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            return;
                        } catch (Exception e) {
                            ef4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                ProfileActivity.m3(cm6Var.h0.getParentActivity(), false);
                return;
            case 3:
                k78 k78Var = (k78) obj;
                if (i == 0) {
                    k78Var.x = "male";
                    k78Var.Z[4].setText(ag6.M0(2131747182, null));
                    return;
                } else if (i == 1) {
                    k78Var.x = "female";
                    k78Var.Z[4].setText(ag6.M0(2131747243, null));
                    return;
                } else {
                    return;
                }
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                return;
            default:
                rn2 rn2Var = (rn2) obj;
                w3d w3dVar = (w3d) rn2Var.e;
                Activity activity = (Activity) rn2Var.c;
                try {
                    if (i == 0) {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = pl.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                rn2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            return;
                        } catch (Exception e2) {
                            ef4.g(e2, true);
                            return;
                        }
                    } else if (i == 1) {
                        rn2Var.C();
                        return;
                    } else if (i == 2) {
                        w3dVar.a();
                        return;
                    } else if (i == 3) {
                        w3dVar.b(null, null, false);
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    ef4.g(e3, true);
                    return;
                }
        }
    }
}
