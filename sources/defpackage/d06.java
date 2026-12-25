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
public final class d06 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public d06(Object obj, Object obj2, Object obj3, byte b) {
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
                i06 i06Var = (i06) obj3;
                Runnable runnable = (Runnable) obj;
                int intValue = ((Integer) ((ArrayList) obj2).get(i)).intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue != 2) {
                            if (intValue != 3) {
                                if (intValue == 4 && (eVar = i06Var.a) != null && eVar.getParentActivity() != null) {
                                    try {
                                        if (i06Var.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                            i06Var.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                                            return;
                                        }
                                        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                                        File t0 = cn.t0(false);
                                        if (t0 != null) {
                                            if (Build.VERSION.SDK_INT >= 24) {
                                                Activity parentActivity = i06Var.a.getParentActivity();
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
                                            i06Var.f = t0.getAbsolutePath();
                                        }
                                        i06Var.a.startActivityForResult(intent, 15);
                                        return;
                                    } catch (Exception e) {
                                        rk4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            }
                            runnable.run();
                            return;
                        }
                        i06Var.q();
                        return;
                    }
                    i06Var.m();
                    return;
                }
                i06Var.l();
                return;
            default:
                f0 f0Var = (f0) obj3;
                b7c b7cVar = (b7c) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (i == 1) {
                            i2 = 2;
                        }
                        el.T(themeActivity, i2, b7cVar.b, b7cVar);
                        return;
                    } else if (i == 1) {
                        if (b7cVar.r == null) {
                            themeActivity.getMessagesController().P4(b7cVar.b, b7cVar);
                            v28.e().k(279, b7cVar.b, b7cVar);
                            return;
                        }
                        String str = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + b7cVar.r.slug;
                        themeActivity.showDialog(new jwa(themeActivity.getParentActivity(), null, str, false, str, false, null));
                        return;
                    } else if (i == 2) {
                        themeActivity.presentFragment(new hac(b7cVar.b, b7cVar, false));
                        return;
                    } else if (i == 3 && themeActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = uo6.M0(2131751407, "DeleteThemeTitle");
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = uo6.M0(2131751408, "DeleteThemeAlert");
                        alertDialog$Builder.j(uo6.M0(2131751521, "Delete"), new jk8(f0Var, g0Var, b7cVar, (byte) 17));
                        alertDialog$Builder.g(uo6.M0(2131752532, "Cancel"), null);
                        themeActivity.showDialog(efVar);
                        TextView textView = (TextView) efVar.d(-1);
                        if (textView != null) {
                            f8c.X(textView, d7c.k7, null);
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
