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
public final class qu5 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public qu5(Object obj, Object obj2, Object obj3, byte b) {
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
                vu5 vu5Var = (vu5) obj3;
                Runnable runnable = (Runnable) obj;
                int intValue = ((Integer) ((ArrayList) obj2).get(i)).intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue != 2) {
                            if (intValue != 3) {
                                if (intValue == 4 && (eVar = vu5Var.a) != null && eVar.getParentActivity() != null) {
                                    try {
                                        if (vu5Var.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                            vu5Var.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                                            return;
                                        }
                                        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                                        File t0 = bm.t0(false);
                                        if (t0 != null) {
                                            if (Build.VERSION.SDK_INT >= 24) {
                                                Activity parentActivity = vu5Var.a.getParentActivity();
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
                                            vu5Var.f = t0.getAbsolutePath();
                                        }
                                        vu5Var.a.startActivityForResult(intent, 15);
                                        return;
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            }
                            runnable.run();
                            return;
                        }
                        vu5Var.q();
                        return;
                    }
                    vu5Var.m();
                    return;
                }
                vu5Var.l();
                return;
            default:
                f0 f0Var = (f0) obj3;
                n0c n0cVar = (n0c) obj2;
                g0 g0Var = (g0) obj;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (i == 1) {
                            i2 = 2;
                        }
                        dk.T(themeActivity, i2, n0cVar.b, n0cVar);
                        return;
                    } else if (i == 1) {
                        if (n0cVar.r == null) {
                            themeActivity.getMessagesController().M4(n0cVar.b, n0cVar);
                            xw7.e().k(278, n0cVar.b, n0cVar);
                            return;
                        }
                        String str = "https://" + themeActivity.getMessagesController().P2 + "/addtheme/" + n0cVar.r.slug;
                        themeActivity.showDialog(new tpa(themeActivity.getParentActivity(), null, str, false, str, false, null));
                        return;
                    } else if (i == 2) {
                        themeActivity.presentFragment(new t3c(n0cVar.b, n0cVar, false));
                        return;
                    } else if (i == 3 && themeActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = wi6.M0(2131751440, "DeleteThemeTitle");
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = wi6.M0(2131751441, "DeleteThemeAlert");
                        alertDialog$Builder.j(wi6.M0(2131751554, "Delete"), new ve8(f0Var, g0Var, n0cVar, (byte) 17));
                        alertDialog$Builder.g(wi6.M0(2131752564, "Cancel"), null);
                        themeActivity.showDialog(deVar);
                        TextView textView = (TextView) deVar.d(-1);
                        if (textView != null) {
                            r1c.X(textView, p0c.k7, null);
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
