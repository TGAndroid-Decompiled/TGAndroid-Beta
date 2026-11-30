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
                ur9 ur9Var = (ur9) obj;
                ur9Var.getClass();
                t44 t44Var = mkd.c;
                if (i == 0) {
                    e30Var = e30.a;
                } else {
                    e30Var = e30.b;
                }
                t44Var.b(e30Var);
                ((s20) ur9Var.c).g(2);
                return;
            case 1:
                dk3 dk3Var = (dk3) obj;
                if (i == 0) {
                    rg7 messagesStorage = dk3Var.getMessagesStorage();
                    messagesStorage.a.c(new je7(messagesStorage, 1, (byte) 2));
                    return;
                } else if (i != 1 || dk3Var.f0 == null) {
                    return;
                } else {
                    while (true) {
                        ck3[] ck3VarArr = dk3Var.f0;
                        if (i2 < ck3VarArr.length) {
                            ck3 ck3Var = ck3VarArr[i2];
                            if (ck3Var.s == 0 && ck3Var.getVisibility() == 0) {
                                xf3 m3 = dk3.m3(dk3Var.f0[i2]);
                                zj3 zj3Var = dk3Var.f0[i2].a;
                                int i3 = zj3.C3;
                                zj3Var.F1(true, m3);
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
                break;
            case 2:
                ui6 ui6Var = (ui6) obj;
                if (i == 0) {
                    g11.a = !g11.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", g11.a).commit();
                    e31 b0 = e31.b0(ui6Var.h0);
                    if (g11.a) {
                        str = "Logs enabled.";
                    } else {
                        str = "Logs disabled.";
                    }
                    b0.Q(2131623982, 36, str).j();
                    if (g11.a) {
                        km8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            yc4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            return;
                        } catch (Exception e) {
                            yc4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                ProfileActivity.l3(ui6Var.h0.getParentActivity(), false);
                return;
            case 3:
                z28 z28Var = (z28) obj;
                if (i == 0) {
                    z28Var.x = "male";
                    z28Var.Z[4].setText(sc6.M0(2131747227, null));
                    return;
                } else if (i == 1) {
                    z28Var.x = "female";
                    z28Var.Z[4].setText(sc6.M0(2131747288, null));
                    return;
                } else {
                    return;
                }
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                return;
            default:
                jm2 jm2Var = (jm2) obj;
                lyc lycVar = (lyc) jm2Var.e;
                Activity activity = (Activity) jm2Var.c;
                try {
                    if (i == 0) {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = gl.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                jm2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            return;
                        } catch (Exception e2) {
                            yc4.g(e2, true);
                            return;
                        }
                    } else if (i == 1) {
                        jm2Var.C();
                        return;
                    } else if (i == 2) {
                        lycVar.a();
                        return;
                    } else if (i == 3) {
                        lycVar.b(null, null, false);
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    yc4.g(e3, true);
                    return;
                }
        }
    }
}
