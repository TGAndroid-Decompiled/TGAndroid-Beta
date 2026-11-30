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
public final class r20 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;

    public r20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        e30 e30Var;
        String str;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                bt9 bt9Var = (bt9) obj;
                bt9Var.getClass();
                w44 w44Var = gmd.c;
                if (i == 0) {
                    e30Var = e30.a;
                } else {
                    e30Var = e30.b;
                }
                w44Var.b(e30Var);
                ((s20) bt9Var.c).g(2);
                return;
            case 1:
                gk3 gk3Var = (gk3) obj;
                if (i == 0) {
                    uh7 messagesStorage = gk3Var.getMessagesStorage();
                    messagesStorage.a.c(new lf7(messagesStorage, 1, (byte) 2));
                    return;
                } else if (i != 1 || gk3Var.f0 == null) {
                    return;
                } else {
                    while (true) {
                        fk3[] fk3VarArr = gk3Var.f0;
                        if (i2 < fk3VarArr.length) {
                            fk3 fk3Var = fk3VarArr[i2];
                            if (fk3Var.s == 0 && fk3Var.getVisibility() == 0) {
                                ag3 m3 = gk3.m3(gk3Var.f0[i2]);
                                ck3 ck3Var = gk3Var.f0[i2].a;
                                int i3 = ck3.C3;
                                ck3Var.F1(true, m3);
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
                break;
            case 2:
                zj6 zj6Var = (zj6) obj;
                if (i == 0) {
                    g11.a = !g11.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", g11.a).commit();
                    e31 b0 = e31.b0(zj6Var.h0);
                    if (g11.a) {
                        str = "Logs enabled.";
                    } else {
                        str = "Logs disabled.";
                    }
                    b0.Q(2131623982, 36, str).j();
                    if (g11.a) {
                        tn8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            ed4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            return;
                        } catch (Exception e) {
                            ed4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                ProfileActivity.l3(zj6Var.h0.getParentActivity(), false);
                return;
            case 3:
                g48 g48Var = (g48) obj;
                if (i == 0) {
                    g48Var.x = "male";
                    g48Var.Z[4].setText(xd6.M0(2131747227, null));
                    return;
                } else if (i == 1) {
                    g48Var.x = "female";
                    g48Var.Z[4].setText(xd6.M0(2131747288, null));
                    return;
                } else {
                    return;
                }
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                return;
            default:
                km2 km2Var = (km2) obj;
                d0d d0dVar = (d0d) km2Var.e;
                Activity activity = (Activity) km2Var.c;
                try {
                    if (i == 0) {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = hl.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                km2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            return;
                        } catch (Exception e2) {
                            ed4.g(e2, true);
                            return;
                        }
                    } else if (i == 1) {
                        km2Var.C();
                        return;
                    } else if (i == 2) {
                        d0dVar.a();
                        return;
                    } else if (i == 3) {
                        d0dVar.b(null, null, false);
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    ed4.g(e3, true);
                    return;
                }
        }
    }
}
