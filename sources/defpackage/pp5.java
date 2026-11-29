package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
import org.telegram.ui.g0;
public final class pp5 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public pp5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onClick(DialogInterface dialogInterface, int i) {
        e eVar;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        int i2 = 1;
        switch (b) {
            case 0:
                up5 up5Var = (up5) obj3;
                Runnable runnable = (Runnable) obj;
                int intValue = ((Integer) ((ArrayList) obj2).get(i)).intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue != 2) {
                            if (intValue != 3) {
                                if (intValue == 4 && (eVar = up5Var.a) != null && eVar.getParentActivity() != null) {
                                    try {
                                        if (up5Var.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                            up5Var.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                                            return;
                                        }
                                        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                                        File s0 = hm.s0(false);
                                        if (s0 != null) {
                                            if (Build.VERSION.SDK_INT >= 24) {
                                                Activity parentActivity = up5Var.a.getParentActivity();
                                                a.d();
                                                intent.putExtra("output", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", s0));
                                                intent.addFlags(2);
                                                intent.addFlags(1);
                                            } else {
                                                intent.putExtra("output", Uri.fromFile(s0));
                                            }
                                            intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
                                            intent.putExtra("android.intent.extras.LENS_FACING_FRONT", 1);
                                            intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
                                            intent.putExtra("android.intent.extra.durationLimit", 10);
                                            up5Var.f = s0.getAbsolutePath();
                                        }
                                        up5Var.a.startActivityForResult(intent, 15);
                                        return;
                                    } catch (Exception e) {
                                        fd4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            }
                            runnable.run();
                            return;
                        }
                        up5Var.q();
                        return;
                    }
                    up5Var.m();
                    return;
                }
                up5Var.l();
                return;
            default:
                f0 f0Var = (f0) obj3;
                zqb zqbVar = (zqb) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (i == 1) {
                            i2 = 2;
                        }
                        jk.T(themeActivity, i2, zqbVar.b, zqbVar);
                        return;
                    } else if (i == 1) {
                        if (zqbVar.r == null) {
                            themeActivity.getMessagesController().K4(zqbVar.b, zqbVar);
                            op7.e().k(273, zqbVar.b, zqbVar);
                            return;
                        }
                        String str = "https://" + themeActivity.getMessagesController().N2 + "/addtheme/" + zqbVar.r.slug;
                        themeActivity.showDialog(new dha(themeActivity.getParentActivity(), null, str, false, str, false, null));
                        return;
                    } else if (i == 2) {
                        themeActivity.presentFragment(new aub(zqbVar.b, zqbVar, false));
                        return;
                    } else if (i == 3 && themeActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = nd6.M0(2131751417, "DeleteThemeTitle");
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        ieVar.U = nd6.M0(2131751418, "DeleteThemeAlert");
                        alertDialog$Builder.j(nd6.M0(2131751531, "Delete"), new w68(f0Var, g0Var, zqbVar, (byte) 17));
                        alertDialog$Builder.g(nd6.M0(2131752538, "Cancel"), null);
                        themeActivity.showDialog(ieVar);
                        TextView textView = (TextView) ieVar.c(-1);
                        if (textView != null) {
                            asb.X(textView, brb.q7, null);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
