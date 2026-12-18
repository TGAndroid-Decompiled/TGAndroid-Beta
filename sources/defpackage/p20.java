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
public final class p20 implements View.OnClickListener {
    public final byte a;

    public p20(byte b) {
        this.a = b;
    }

    @Override
    public final void onClick(View view) {
        int i;
        gk2 gk2Var;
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
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.presentFragment(new PremiumPreviewFragment(0, "contact"));
                    return;
                }
                return;
            case 3:
                y65.b1(false, null);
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
                b0d b0dVar = x.I0;
                if (b0dVar != null) {
                    b0dVar.r0(false);
                }
                x.l0();
                x.h();
                ug7 ug7Var = x.y0;
                if (ug7Var != null) {
                    v18 f = v18.f(ug7Var.K1);
                    ug7 ug7Var2 = x.y0;
                    if (ug7Var2 != null) {
                        i = ug7Var2.f1();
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
                String str = LaunchActivity.G1;
                return;
            case 10:
                view.setVisibility(8);
                return;
            case 11:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new vbd());
                    return;
                }
                return;
            case 12:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new vbd());
                    return;
                }
                return;
            case 13:
                PhotoViewer.q0().b(1.0f, 0.0f, 0.0f, false);
                return;
            case 14:
                RectF rectF = ProfileActivity.v7;
                try {
                    view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://fragment.com")));
                    return;
                } catch (ActivityNotFoundException e) {
                    pj4.g(e, true);
                    return;
                }
            case 15:
            case 16:
                return;
            case 17:
                ((gk2) view).c(!gk2Var.b(), true);
                return;
            default:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.hangUp();
                    return;
                } else {
                    a6d.b();
                    return;
                }
        }
    }

    public p20(Object obj, byte b) {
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
