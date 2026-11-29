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
public final class r30 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;

    public r30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        e40 e40Var;
        String str;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                cs9 cs9Var = (cs9) obj;
                cs9Var.getClass();
                p54 p54Var = zkd.c;
                if (i == 0) {
                    e40Var = e40.a;
                } else {
                    e40Var = e40.b;
                }
                p54Var.b(e40Var);
                ((s30) cs9Var.c).g(2);
                return;
            case 1:
                bl3 bl3Var = (bl3) obj;
                if (i == 0) {
                    nh7 messagesStorage = bl3Var.getMessagesStorage();
                    messagesStorage.a.c(new ff7(messagesStorage, 1, (byte) 2));
                    return;
                } else if (i != 1 || bl3Var.f0 == null) {
                    return;
                } else {
                    while (true) {
                        al3[] al3VarArr = bl3Var.f0;
                        if (i2 < al3VarArr.length) {
                            al3 al3Var = al3VarArr[i2];
                            if (al3Var.s == 0 && al3Var.getVisibility() == 0) {
                                xg3 n3 = bl3.n3(bl3Var.f0[i2]);
                                xk3 xk3Var = bl3Var.f0[i2].a;
                                int i3 = xk3.C3;
                                xk3Var.E1(true, n3);
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
                break;
            case 2:
                qj6 qj6Var = (qj6) obj;
                if (i == 0) {
                    f21.a = !f21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", f21.a).commit();
                    d41 b0 = d41.b0(qj6Var.h0);
                    if (f21.a) {
                        str = "Logs enabled.";
                    } else {
                        str = "Logs disabled.";
                    }
                    b0.Q(2131623982, 36, str).j();
                    if (f21.a) {
                        um8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            fd4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            return;
                        } catch (Exception e) {
                            fd4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                ProfileActivity.p3(qj6Var.h0.getParentActivity(), false);
                return;
            case 3:
                j38 j38Var = (j38) obj;
                if (i == 0) {
                    j38Var.x = "male";
                    j38Var.Z[4].setText(nd6.M0(2131747203, null));
                    return;
                } else if (i == 1) {
                    j38Var.x = "female";
                    j38Var.Z[4].setText(nd6.M0(2131747264, null));
                    return;
                } else {
                    return;
                }
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                return;
            default:
                hn2 hn2Var = (hn2) obj;
                vyc vycVar = (vyc) hn2Var.e;
                Activity activity = (Activity) hn2Var.c;
                try {
                    if (i == 0) {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File q0 = hm.q0(null, false);
                            if (q0 != null) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    a.d();
                                    intent.putExtra("output", FileProvider.c(activity, "org.telegram.messenger.beta.provider", q0));
                                    intent.addFlags(2);
                                    intent.addFlags(1);
                                } else {
                                    intent.putExtra("output", Uri.fromFile(q0));
                                }
                                hn2Var.b = q0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            return;
                        } catch (Exception e2) {
                            fd4.g(e2, true);
                            return;
                        }
                    } else if (i == 1) {
                        hn2Var.C();
                        return;
                    } else if (i == 2) {
                        vycVar.a();
                        return;
                    } else if (i == 3) {
                        vycVar.b(null, null, false);
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    fd4.g(e3, true);
                    return;
                }
        }
    }
}
