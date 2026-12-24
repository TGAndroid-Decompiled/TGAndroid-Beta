package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class f20 implements View.OnClickListener {
    public final byte a;

    public f20(byte b) {
        this.a = b;
    }

    @Override
    public final void onClick(View view) {
        int i;
        dj2 dj2Var;
        switch (this.a) {
            case 0:
                if (!MediaController.y().B0) {
                    if (MediaController.y().G()) {
                        MediaController.y().Q(MediaController.y().v0);
                        return;
                    } else {
                        MediaController.y().P(MediaController.y().v0, true);
                        return;
                    }
                }
                return;
            case 1:
                return;
            case 2:
                e R = LaunchActivity.R();
                if (R != null) {
                    R.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    return;
                }
                return;
            case 3:
                e35.c1(false, null);
                return;
            case 4:
                ArrayList arrayList = ExternalActionActivity.y;
                return;
            case 5:
            case 6:
                return;
            case 7:
                float[] fArr = FragmentContextView.W0;
                MediaController y = MediaController.y();
                ctc ctcVar = y.F0;
                if (ctcVar != null) {
                    ctcVar.r0(false);
                }
                y.l0();
                y.h();
                fc7 fc7Var = y.v0;
                if (fc7Var != null) {
                    xw7 f = xw7.f(fc7Var.K1);
                    fc7 fc7Var2 = y.v0;
                    if (fc7Var2 != null) {
                        i = fc7Var2.i1();
                    } else {
                        i = 0;
                    }
                    f.k(153, Integer.valueOf(i));
                    return;
                }
                return;
            case 8:
                PhotoViewer.s0().b(1.0f, 0.0f, 0.0f, false);
                return;
            case 9:
                String str = LaunchActivity.G1;
                return;
            case 10:
                view.setVisibility(8);
                return;
            case 11:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new s4d());
                    return;
                }
                return;
            case 12:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(new s4d());
                    return;
                }
                return;
            case 13:
                PhotoViewer.s0().b(1.0f, 0.0f, 0.0f, false);
                return;
            case 14:
                RectF rectF = ProfileActivity.g7;
                try {
                    view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://fragment.com")));
                    return;
                } catch (ActivityNotFoundException e) {
                    zf4.g(e, true);
                    return;
                }
            case 15:
            case 16:
                return;
            case 17:
                ((dj2) view).c(!dj2Var.b(), true);
                return;
            default:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.hangUp();
                    return;
                } else {
                    yyc.b();
                    return;
                }
        }
    }

    public f20(Object obj, byte b) {
        this.a = b;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }

    private final void e(View view) {
    }
}
