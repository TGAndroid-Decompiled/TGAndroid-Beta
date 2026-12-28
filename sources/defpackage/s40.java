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
                px9 px9Var = (px9) obj;
                q74 q74Var = kfg.a;
                if (i == 0) {
                    f50Var = f50.a;
                } else {
                    f50Var = f50.b;
                }
                q74Var.b(f50Var);
                ((t40) px9Var.c).g(1);
                return;
            case 1:
                zm3 zm3Var = (zm3) obj;
                if (i == 0) {
                    xl7 messagesStorage = zm3Var.getMessagesStorage();
                    messagesStorage.a.b(new nj7(messagesStorage, 1, (byte) 2));
                    return;
                } else if (i != 1 || zm3Var.i0 == null) {
                    return;
                } else {
                    while (true) {
                        ym3[] ym3VarArr = zm3Var.i0;
                        if (i2 < ym3VarArr.length) {
                            ym3 ym3Var = ym3VarArr[i2];
                            if (ym3Var.s == 0 && ym3Var.getVisibility() == 0) {
                                xi3 u3 = zm3.u3(zm3Var.i0[i2]);
                                vm3 vm3Var = zm3Var.i0[i2].a;
                                int i3 = vm3.F3;
                                vm3Var.L1(true, u3);
                            }
                            i2++;
                        } else {
                            return;
                        }
                    }
                }
                break;
            case 2:
                oo6 oo6Var = (oo6) obj;
                if (i == 0) {
                    y21.a = !y21.a;
                    a.b.getSharedPreferences("systemConfig", 0).edit().putBoolean("logsEnabled", y21.a).commit();
                    u41 b0 = u41.b0(oo6Var.m0);
                    if (y21.a) {
                        str = "Logs enabled.";
                    } else {
                        str = "Logs disabled.";
                    }
                    b0.Q(2131623982, 36, str).j();
                    if (y21.a) {
                        vs8.r(a.s, new StringBuilder("app start time = "));
                        try {
                            tg4.b("buildVersion = " + a.b.getPackageManager().getPackageInfo(a.b.getPackageName(), 0).versionCode);
                            return;
                        } catch (Exception e) {
                            tg4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                ProfileActivity.J3(oo6Var.m0.getParentActivity(), false);
                return;
            case 3:
                u98 u98Var = (u98) obj;
                if (i == 0) {
                    u98Var.x = "male";
                    u98Var.c0[4].setText(ki6.M0(2131747073, null));
                    return;
                } else if (i == 1) {
                    u98Var.x = "female";
                    u98Var.c0[4].setText(ki6.M0(2131747134, null));
                    return;
                } else {
                    return;
                }
            case 4:
                ((VoIPService) obj).lambda$toggleSpeakerphoneOrShowRouteSheet$90(dialogInterface, i);
                return;
            default:
                un2 un2Var = (un2) obj;
                ktf ktfVar = (ktf) un2Var.e;
                Activity activity = (Activity) un2Var.c;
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
                                un2Var.b = r0.getAbsolutePath();
                            }
                            activity.startActivityForResult(intent, 10);
                            return;
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                            return;
                        }
                    } else if (i == 1) {
                        un2Var.F();
                        return;
                    } else if (i == 2) {
                        ktfVar.a();
                        return;
                    } else if (i == 3) {
                        ktfVar.b(null, null, false);
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    tg4.g(e3, true);
                    return;
                }
        }
    }
}
