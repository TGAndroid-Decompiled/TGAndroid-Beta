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
public final class i40 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;

    public i40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        w40 w40Var;
        String str;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                s5a s5aVar = (s5a) obj;
                fa4 fa4Var = d3e.a;
                if (i == 0) {
                    w40Var = w40.a;
                } else {
                    w40Var = w40.b;
                }
                fa4Var.b(w40Var);
                ((j40) s5aVar.c).g(1);
                return;
            case 1:
                bp3 bp3Var = (bp3) obj;
                if (i == 0) {
                    sr7 messagesStorage = bp3Var.getMessagesStorage();
                    messagesStorage.a.b(new lp7(messagesStorage, 1, (byte) 2));
                    return;
                } else if (i != 1 || bp3Var.i0 == null) {
                    return;
                } else {
                    while (true) {
                        ap3[] ap3VarArr = bp3Var.i0;
                        if (i2 < ap3VarArr.length) {
                            ap3 ap3Var = ap3VarArr[i2];
                            if (ap3Var.s == 0 && ap3Var.getVisibility() == 0) {
                                yk3 u3 = bp3.u3(bp3Var.i0[i2]);
                                xo3 xo3Var = bp3Var.i0[i2].a;
                                int i3 = xo3.G3;
                                xo3Var.J1(true, u3);
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
                break;
            case 2:
                tt6 tt6Var = (tt6) obj;
                if (i == 0) {
                    g31.a = !g31.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", g31.a).commit();
                    d51 b0 = d51.b0(tt6Var.k0);
                    if (g31.a) {
                        str = "Logs enabled.";
                    } else {
                        str = "Logs disabled.";
                    }
                    b0.Q(2131623982, 36, str).j();
                    if (g31.a) {
                        wz8.r(a.s, new StringBuilder("app start time = "));
                        try {
                            pj4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            return;
                        } catch (Exception e) {
                            pj4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                ProfileActivity.E3(tt6Var.k0.getParentActivity(), false);
                return;
            case 3:
                lg8 lg8Var = (lg8) obj;
                if (i == 0) {
                    lg8Var.x = "male";
                    lg8Var.c0[4].setText(on6.M0(2131747114, null));
                    return;
                } else if (i == 1) {
                    lg8Var.x = "female";
                    lg8Var.c0[4].setText(on6.M0(2131747175, null));
                    return;
                } else {
                    return;
                }
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                return;
            default:
                pp2 pp2Var = (pp2) obj;
                dhd dhdVar = (dhd) pp2Var.e;
                Activity activity = (Activity) pp2Var.c;
                try {
                    if (i == 0) {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = cm.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                pp2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            return;
                        } catch (Exception e2) {
                            pj4.g(e2, true);
                            return;
                        }
                    } else if (i == 1) {
                        pp2Var.D();
                        return;
                    } else if (i == 2) {
                        dhdVar.a();
                        return;
                    } else if (i == 3) {
                        dhdVar.b(null, null, false);
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    pj4.g(e3, true);
                    return;
                }
        }
    }
}
