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
import org.telegram.ui.c0;
import org.telegram.ui.d0;
public final class ju5 implements DialogInterface.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ju5(Object obj, Object obj2, Object obj3, byte b) {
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
                ou5 ou5Var = (ou5) obj3;
                Runnable runnable = (Runnable) obj;
                int intValue = ((Integer) ((ArrayList) obj2).get(i)).intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue != 2) {
                            if (intValue != 3) {
                                if (intValue == 4 && (eVar = ou5Var.a) != null && eVar.getParentActivity() != null) {
                                    try {
                                        if (ou5Var.a.getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                                            ou5Var.a.getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                                            return;
                                        }
                                        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                                        File t0 = nm.t0(false);
                                        if (t0 != null) {
                                            if (Build.VERSION.SDK_INT >= 24) {
                                                Activity parentActivity = ou5Var.a.getParentActivity();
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
                                            ou5Var.f = t0.getAbsolutePath();
                                        }
                                        ou5Var.a.startActivityForResult(intent, 15);
                                        return;
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            }
                            runnable.run();
                            return;
                        }
                        ou5Var.q();
                        return;
                    }
                    ou5Var.m();
                    return;
                }
                ou5Var.l();
                return;
            default:
                c0 c0Var = (c0) obj3;
                yie yieVar = (yie) obj2;
                d0 d0Var = (d0) obj;
                ThemeActivity themeActivity = c0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (i == 1) {
                            i2 = 2;
                        }
                        qk.T(themeActivity, i2, yieVar.b, yieVar);
                        return;
                    } else if (i == 1) {
                        if (yieVar.r == null) {
                            themeActivity.getMessagesController().Q4(yieVar.b, yieVar);
                            yv7.e().k(279, yieVar.b, yieVar);
                            return;
                        }
                        String str = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + yieVar.r.slug;
                        themeActivity.showDialog(new rma(themeActivity.getParentActivity(), null, str, false, str, false, null));
                        return;
                    } else if (i == 2) {
                        themeActivity.presentFragment(new zle(yieVar.b, yieVar, false));
                        return;
                    } else if (i == 3 && themeActivity.getParentActivity() != null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        String M0 = ki6.M0(2131751407, "DeleteThemeTitle");
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = ki6.M0(2131751408, "DeleteThemeAlert");
                        alertDialog$Builder.j(ki6.M0(2131751521, "Delete"), new bd8(c0Var, d0Var, yieVar, (byte) 17));
                        alertDialog$Builder.g(ki6.M0(2131752532, "Cancel"), null);
                        themeActivity.showDialog(zeVar);
                        TextView textView = (TextView) zeVar.d(-1);
                        if (textView != null) {
                            cke.X(textView, aje.k7, null);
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
