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
public final class s40 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;

    public s40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        f50 f50Var;
        String str;
        byte b = this.a;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                jz9 jz9Var = (jz9) obj;
                r74 r74Var = djg.a;
                if (i == 0) {
                    f50Var = f50.a;
                } else {
                    f50Var = f50.b;
                }
                r74Var.b(f50Var);
                ((t40) jz9Var.c).g(1);
                return;
            case 1:
                an3 an3Var = (an3) obj;
                if (i == 0) {
                    cn7 messagesStorage = an3Var.getMessagesStorage();
                    messagesStorage.a.b(new tk7(messagesStorage, 1, (byte) 2));
                    return;
                } else if (i != 1 || an3Var.i0 == null) {
                    return;
                } else {
                    while (true) {
                        zm3[] zm3VarArr = an3Var.i0;
                        if (i2 < zm3VarArr.length) {
                            zm3 zm3Var = zm3VarArr[i2];
                            if (zm3Var.s == 0 && zm3Var.getVisibility() == 0) {
                                yi3 u3 = an3.u3(an3Var.i0[i2]);
                                wm3 wm3Var = an3Var.i0[i2].a;
                                int i3 = wm3.F3;
                                wm3Var.L1(true, u3);
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
                break;
            case 2:
                jp6 jp6Var = (jp6) obj;
                if (i == 0) {
                    z21.a = !z21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", z21.a).commit();
                    v41 b0 = v41.b0(jp6Var.m0);
                    if (z21.a) {
                        str = "Logs enabled.";
                    } else {
                        str = "Logs disabled.";
                    }
                    b0.Q(2131623982, 36, str).j();
                    if (z21.a) {
                        nu8.r(a.s, new StringBuilder("app start time = "));
                        try {
                            ug4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            return;
                        } catch (Exception e) {
                            ug4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                ProfileActivity.J3(jp6Var.m0.getParentActivity(), false);
                return;
            case 3:
                mb8 mb8Var = (mb8) obj;
                if (i == 0) {
                    mb8Var.x = "male";
                    mb8Var.c0[4].setText(fj6.M0(2131747040, null));
                    return;
                } else if (i == 1) {
                    mb8Var.x = "female";
                    mb8Var.c0[4].setText(fj6.M0(2131747101, null));
                    return;
                } else {
                    return;
                }
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                return;
            default:
                vn2 vn2Var = (vn2) obj;
                fxf fxfVar = (fxf) vn2Var.e;
                Activity activity = (Activity) vn2Var.c;
                try {
                    if (i == 0) {
                        try {
                            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                            File r0 = nm.r0(null, false);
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
                            ug4.g(e2, true);
                            return;
                        }
                    } else if (i == 1) {
                        vn2Var.F();
                        return;
                    } else if (i == 2) {
                        fxfVar.a();
                        return;
                    } else if (i == 3) {
                        fxfVar.b(null, null, false);
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    ug4.g(e3, true);
                    return;
                }
        }
    }
}
