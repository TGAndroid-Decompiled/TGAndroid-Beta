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
public final class u20 implements View.OnClickListener {
    public final byte a;

    public u20(byte b) {
        this.a = b;
    }

    @Override
    public final void onClick(View view) {
        int i;
        bh2 bh2Var;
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
                i15.c1(false, null);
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
                bof bofVar = x.I0;
                if (bofVar != null) {
                    bofVar.r0(false);
                }
                x.l0();
                x.h();
                z77 z77Var = x.y0;
                if (z77Var != null) {
                    ws7 f = ws7.f(z77Var.K1);
                    z77 z77Var2 = x.y0;
                    if (z77Var2 != null) {
                        i = z77Var2.j1();
                    } else {
                        i = 0;
                    }
                    f.k(153, Integer.valueOf(i));
                    return;
                }
                return;
            case 8:
                PhotoViewer.q0().b(1.0f, 0.0f, 0.0f, false);
                return;
            case 9:
                String str = LaunchActivity.I1;
                return;
            case 10:
                view.setVisibility(8);
                return;
            case 11:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(new wzf());
                    return;
                }
                return;
            case 12:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(new wzf());
                    return;
                }
                return;
            case 13:
                PhotoViewer.q0().b(1.0f, 0.0f, 0.0f, false);
                return;
            case 14:
                RectF rectF = ProfileActivity.o7;
                try {
                    view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://fragment.com")));
                    return;
                } catch (ActivityNotFoundException e) {
                    qe4.g(e, true);
                    return;
                }
            case 15:
            case 16:
                return;
            case 17:
                ((bh2) view).c(!bh2Var.b(), true);
                return;
            default:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.hangUp();
                    return;
                } else {
                    duf.b();
                    return;
                }
        }
    }

    public u20(Object obj, byte b) {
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
