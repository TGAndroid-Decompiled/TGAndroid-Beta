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
public final class tq5 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public tq5(Object obj, Object obj2, Object obj3, byte b) {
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
                yq5 yq5Var = (yq5) obj3;
                Runnable runnable = (Runnable) obj;
                int intValue = ((Integer) ((ArrayList) obj2).get(i)).intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue != 2) {
                            if (intValue != 3) {
                                if (intValue == 4 && (eVar = yq5Var.a) != null && eVar.getParentActivity() != null) {
                                    try {
                                        if (yq5Var.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                            yq5Var.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                                            return;
                                        }
                                        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                                        File t0 = gl.t0(false);
                                        if (t0 != null) {
                                            if (Build.VERSION.SDK_INT >= 24) {
                                                Activity parentActivity = yq5Var.a.getParentActivity();
                                                a.d();
                                                intent.putExtra("output", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", t0));
                                                intent.addFlags(2);
                                                intent.addFlags(1);
                                            } else {
                                                intent.putExtra("output", Uri.fromFile(t0));
                                            }
                                            intent.putExtra("android.intent.extras.CAMERA_FACING", 1);
                                            intent.putExtra("android.intent.extras.LENS_FACING_FRONT", 1);
                                            intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
                                            intent.putExtra("android.intent.extra.durationLimit", 10);
                                            yq5Var.f = t0.getAbsolutePath();
                                        }
                                        yq5Var.a.startActivityForResult(intent, 15);
                                        return;
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            }
                            runnable.run();
                            return;
                        }
                        yq5Var.q();
                        return;
                    }
                    yq5Var.m();
                    return;
                }
                yq5Var.l();
                return;
            default:
                f0 f0Var = (f0) obj3;
                ctb ctbVar = (ctb) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (i == 1) {
                            i2 = 2;
                        }
                        ij.T(themeActivity, i2, ctbVar.b, ctbVar);
                        return;
                    } else if (i == 1) {
                        if (ctbVar.r == null) {
                            themeActivity.getMessagesController().J4(ctbVar.b, ctbVar);
                            or7.e().k(273, ctbVar.b, ctbVar);
                            return;
                        }
                        String str = "https://" + themeActivity.getMessagesController().N2 + "/addtheme/" + ctbVar.r.slug;
                        themeActivity.showDialog(new jja(themeActivity.getParentActivity(), null, str, false, str, false, null));
                        return;
                    } else if (i == 2) {
                        themeActivity.presentFragment(new cwb(ctbVar.b, ctbVar, false));
                        return;
                    } else if (i == 3 && themeActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = ue6.M0(2131751441, "DeleteThemeTitle");
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.S = M0;
                        hdVar.U = ue6.M0(2131751442, "DeleteThemeAlert");
                        alertDialog$Builder.j(ue6.M0(2131751555, "Delete"), new y88(f0Var, g0Var, ctbVar, (byte) 17));
                        alertDialog$Builder.g(ue6.M0(2131752562, "Cancel"), null);
                        themeActivity.showDialog(hdVar);
                        TextView textView = (TextView) hdVar.c(-1);
                        if (textView != null) {
                            cub.X(textView, etb.q7, null);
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
