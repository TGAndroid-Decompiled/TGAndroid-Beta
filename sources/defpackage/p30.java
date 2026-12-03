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
                uu9 uu9Var = (uu9) obj;
                uu9Var.getClass();
                n64 n64Var = kod.c;
                if (i == 0) {
                    c40Var = c40.a;
                } else {
                    c40Var = c40.b;
                }
                n64Var.b(c40Var);
                ((q30) uu9Var.c).g(2);
                return;
            case 1:
                sl3 sl3Var = (sl3) obj;
                if (i == 0) {
                    pj7 messagesStorage = sl3Var.getMessagesStorage();
                    messagesStorage.a.b(new fh7(messagesStorage, 1, (byte) 3));
                    return;
                } else if (i != 1 || sl3Var.f0 == null) {
                    return;
                } else {
                    while (true) {
                        rl3[] rl3VarArr = sl3Var.f0;
                        if (i2 < rl3VarArr.length) {
                            rl3 rl3Var = rl3VarArr[i2];
                            if (rl3Var.s == 0 && rl3Var.getVisibility() == 0) {
                                nh3 n3 = sl3.n3(sl3Var.f0[i2]);
                                ol3 ol3Var = sl3Var.f0[i2].a;
                                int i3 = ol3.C3;
                                ol3Var.J1(true, n3);
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
                break;
            case 2:
                sl6 sl6Var = (sl6) obj;
                if (i == 0) {
                    e21.a = !e21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", e21.a).commit();
                    c41 b0 = c41.b0(sl6Var.h0);
                    if (e21.a) {
                        str = "Logs enabled.";
                    } else {
                        str = "Logs disabled.";
                    }
                    b0.Q(2131623982, 36, str).j();
                    if (e21.a) {
                        op8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            ve4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            return;
                        } catch (Exception e) {
                            ve4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                ProfileActivity.m3(sl6Var.h0.getParentActivity(), false);
                return;
            case 3:
                b68 b68Var = (b68) obj;
                if (i == 0) {
                    b68Var.x = "male";
                    b68Var.Z[4].setText(qf6.M0(2131747222, null));
                    return;
                } else if (i == 1) {
                    b68Var.x = "female";
                    b68Var.Z[4].setText(qf6.M0(2131747283, null));
                    return;
                } else {
                    return;
                }
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                return;
            default:
                sn2 sn2Var = (sn2) obj;
                g2d g2dVar = (g2d) sn2Var.e;
                Activity activity = (Activity) sn2Var.c;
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
                                sn2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            return;
                        } catch (Exception e2) {
                            ve4.g(e2, true);
                            return;
                        }
                    } else if (i == 1) {
                        sn2Var.B();
                        return;
                    } else if (i == 2) {
                        g2dVar.a();
                        return;
                    } else if (i == 3) {
                        g2dVar.b(null, null, false);
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    ve4.g(e3, true);
                    return;
                }
        }
    }
}
