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
public final class o30 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;

    public o30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        b40 b40Var;
        String str;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                tu9 tu9Var = (tu9) obj;
                tu9Var.getClass();
                m64 m64Var = kod.c;
                if (i == 0) {
                    b40Var = b40.a;
                } else {
                    b40Var = b40.b;
                }
                m64Var.b(b40Var);
                ((p30) tu9Var.c).g(2);
                return;
            case 1:
                rl3 rl3Var = (rl3) obj;
                if (i == 0) {
                    oj7 messagesStorage = rl3Var.getMessagesStorage();
                    messagesStorage.a.c(new dh7(messagesStorage, 1, (byte) 3));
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
                                nl3Var.J1(true, n3);
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
                break;
            case 2:
                ql6 ql6Var = (ql6) obj;
                if (i == 0) {
                    d21.a = !d21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", d21.a).commit();
                    b41 b0 = b41.b0(ql6Var.h0);
                    if (d21.a) {
                        str = "Logs enabled.";
                    } else {
                        str = "Logs disabled.";
                    }
                    b0.Q(2131623982, 36, str).j();
                    if (d21.a) {
                        np8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            ue4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            return;
                        } catch (Exception e) {
                            ue4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                ProfileActivity.m3(ql6Var.h0.getParentActivity(), false);
                return;
            case 3:
                a68 a68Var = (a68) obj;
                if (i == 0) {
                    a68Var.x = "male";
                    a68Var.Z[4].setText(of6.M0(2131747222, null));
                    return;
                } else if (i == 1) {
                    a68Var.x = "female";
                    a68Var.Z[4].setText(of6.M0(2131747283, null));
                    return;
                } else {
                    return;
                }
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                return;
            default:
                rn2 rn2Var = (rn2) obj;
                f2d f2dVar = (f2d) rn2Var.e;
                Activity activity = (Activity) rn2Var.c;
                try {
                    if (i == 0) {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = ol.r0(null, false);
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
                            ue4.g(e2, true);
                            return;
                        }
                    } else if (i == 1) {
                        rn2Var.B();
                        return;
                    } else if (i == 2) {
                        f2dVar.a();
                        return;
                    } else if (i == 3) {
                        f2dVar.b(null, null, false);
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    ue4.g(e3, true);
                    return;
                }
        }
    }
}
