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
public final class u30 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;

    public u30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        h40 h40Var;
        String str;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                mw9 mw9Var = (mw9) obj;
                mw9Var.getClass();
                q64 q64Var = eqd.b;
                if (i == 0) {
                    h40Var = h40.a;
                } else {
                    h40Var = h40.b;
                }
                q64Var.b(h40Var);
                ((v30) mw9Var.c).g(2);
                return;
            case 1:
                xl3 xl3Var = (xl3) obj;
                if (i == 0) {
                    gk7 messagesStorage = xl3Var.getMessagesStorage();
                    messagesStorage.a.b(new vh7(messagesStorage, 1, (byte) 3));
                    return;
                } else if (i != 1 || xl3Var.f0 == null) {
                    return;
                } else {
                    while (true) {
                        wl3[] wl3VarArr = xl3Var.f0;
                        if (i2 < wl3VarArr.length) {
                            wl3 wl3Var = wl3VarArr[i2];
                            if (wl3Var.s == 0 && wl3Var.getVisibility() == 0) {
                                sh3 m3 = xl3.m3(xl3Var.f0[i2]);
                                tl3 tl3Var = xl3Var.f0[i2].a;
                                int i3 = tl3.D3;
                                tl3Var.J1(true, m3);
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
                break;
            case 2:
                hm6 hm6Var = (hm6) obj;
                if (i == 0) {
                    j21.a = !j21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", j21.a).commit();
                    h41 b0 = h41.b0(hm6Var.h0);
                    if (j21.a) {
                        str = "Logs enabled.";
                    } else {
                        str = "Logs disabled.";
                    }
                    b0.Q(2131623982, 36, str).j();
                    if (j21.a) {
                        er8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            if4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            return;
                        } catch (Exception e) {
                            if4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                ProfileActivity.w3(hm6Var.h0.getParentActivity(), false);
                return;
            case 3:
                r78 r78Var = (r78) obj;
                if (i == 0) {
                    r78Var.x = "male";
                    r78Var.Z[4].setText(fg6.M0(2131747183, null));
                    return;
                } else if (i == 1) {
                    r78Var.x = "female";
                    r78Var.Z[4].setText(fg6.M0(2131747244, null));
                    return;
                } else {
                    return;
                }
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                return;
            default:
                vn2 vn2Var = (vn2) obj;
                d4d d4dVar = (d4d) vn2Var.e;
                Activity activity = (Activity) vn2Var.c;
                try {
                    if (i == 0) {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = ul.r0(null, false);
                            if (r0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", r0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(r0));
                                }
                                vn2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            return;
                        } catch (Exception e2) {
                            if4.g(e2, true);
                            return;
                        }
                    } else if (i == 1) {
                        vn2Var.C();
                        return;
                    } else if (i == 2) {
                        d4dVar.a();
                        return;
                    } else if (i == 3) {
                        d4dVar.b(null, null, false);
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    if4.g(e3, true);
                    return;
                }
        }
    }
}
