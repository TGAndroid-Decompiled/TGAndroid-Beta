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
public final class b30 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;

    public b30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        o30 o30Var;
        String str;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                au9 au9Var = (au9) obj;
                au9Var.getClass();
                r54 r54Var = hnd.c;
                if (i == 0) {
                    o30Var = o30.a;
                } else {
                    o30Var = o30.b;
                }
                r54Var.b(o30Var);
                ((c30) au9Var.c).g(2);
                return;
            case 1:
                yk3 yk3Var = (yk3) obj;
                if (i == 0) {
                    ui7 messagesStorage = yk3Var.getMessagesStorage();
                    messagesStorage.a.c(new mg7(messagesStorage, 1, (byte) 2));
                    return;
                } else if (i != 1 || yk3Var.f0 == null) {
                    return;
                } else {
                    while (true) {
                        xk3[] xk3VarArr = yk3Var.f0;
                        if (i2 < xk3VarArr.length) {
                            xk3 xk3Var = xk3VarArr[i2];
                            if (xk3Var.s == 0 && xk3Var.getVisibility() == 0) {
                                tg3 m3 = yk3.m3(yk3Var.f0[i2]);
                                uk3 uk3Var = yk3Var.f0[i2].a;
                                int i3 = uk3.C3;
                                uk3Var.I1(true, m3);
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
                break;
            case 2:
                wk6 wk6Var = (wk6) obj;
                if (i == 0) {
                    r11.a = !r11.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", r11.a).commit();
                    p31 b0 = p31.b0(wk6Var.h0);
                    if (r11.a) {
                        str = "Logs enabled.";
                    } else {
                        str = "Logs disabled.";
                    }
                    b0.Q(2131623982, 36, str).j();
                    if (r11.a) {
                        vo8.q(a.s, new StringBuilder("app start time = "));
                        try {
                            zd4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            return;
                        } catch (Exception e) {
                            zd4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                ProfileActivity.l3(wk6Var.h0.getParentActivity(), false);
                return;
            case 3:
                h58 h58Var = (h58) obj;
                if (i == 0) {
                    h58Var.x = "male";
                    h58Var.Z[4].setText(ue6.M0(2131747227, null));
                    return;
                } else if (i == 1) {
                    h58Var.x = "female";
                    h58Var.Z[4].setText(ue6.M0(2131747288, null));
                    return;
                } else {
                    return;
                }
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                return;
            default:
                dn2 dn2Var = (dn2) obj;
                d1d d1dVar = (d1d) dn2Var.e;
                Activity activity = (Activity) dn2Var.c;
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
                                dn2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            return;
                        } catch (Exception e2) {
                            zd4.g(e2, true);
                            return;
                        }
                    } else if (i == 1) {
                        dn2Var.C();
                        return;
                    } else if (i == 2) {
                        d1dVar.a();
                        return;
                    } else if (i == 3) {
                        d1dVar.b(null, null, false);
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    zd4.g(e3, true);
                    return;
                }
        }
    }
}
