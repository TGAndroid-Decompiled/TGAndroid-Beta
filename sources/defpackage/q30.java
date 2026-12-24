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
public final class q30 implements View.OnClickListener {
    public final byte a;

    public q30(byte b) {
        this.a = b;
    }

    @Override
    public final void onClick(View view) {
        int i;
        jl2 jl2Var;
        switch (this.a) {
            case 0:
                if (!MediaController.x().E0) {
                    if (MediaController.x().G()) {
                        MediaController.x().Q(MediaController.x().y0);
                        return;
                    } else {
                        MediaController.x().P(MediaController.x().y0, true);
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
                g85.c1(false, null);
                return;
            case 4:
                ArrayList arrayList = ExternalActionActivity.y;
                return;
            case 5:
            case 6:
                return;
            case 7:
                float[] fArr = FragmentContextView.Z0;
                MediaController x = MediaController.x();
                m2d m2dVar = x.I0;
                if (m2dVar != null) {
                    m2dVar.r0(false);
                }
                x.l0();
                x.h();
                fi7 fi7Var = x.y0;
                if (fi7Var != null) {
                    j38 f = j38.f(fi7Var.K1);
                    fi7 fi7Var2 = x.y0;
                    if (fi7Var2 != null) {
                        i = fi7Var2.i1();
                    } else {
                        i = 0;
                    }
                    f.k(153, Integer.valueOf(i));
                    return;
                }
                return;
            case 8:
                PhotoViewer.r0().b(1.0f, 0.0f, 0.0f, false);
                return;
            case 9:
                String str = LaunchActivity.J1;
                return;
            case 10:
                view.setVisibility(8);
                return;
            case 11:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new ied());
                    return;
                }
                return;
            case 12:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(new ied());
                    return;
                }
                return;
            case 13:
                PhotoViewer.r0().b(1.0f, 0.0f, 0.0f, false);
                return;
            case 14:
                RectF rectF = ProfileActivity.o7;
                try {
                    view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://fragment.com")));
                    return;
                } catch (ActivityNotFoundException e) {
                    tk4.g(e, true);
                    return;
                }
            case 15:
            case 16:
                return;
            case 17:
                ((jl2) view).c(!jl2Var.b(), true);
                return;
            default:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.hangUp();
                    return;
                } else {
                    k8d.b();
                    return;
                }
        }
    }

    public q30(Object obj, byte b) {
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
