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
public final class v10 implements View.OnClickListener {
    public final byte a;

    public v10(byte b) {
        this.a = b;
    }

    @Override
    public final void onClick(View view) {
        int i;
        ii2 ii2Var;
        switch (this.a) {
            case 0:
                if (!MediaController.y().B0) {
                    if (MediaController.y().F()) {
                        MediaController.y().U(MediaController.y().v0);
                        return;
                    } else {
                        MediaController.y().T(MediaController.y().v0, true);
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
                k05.a1(false, null);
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
                mlc mlcVar = y.F0;
                if (mlcVar != null) {
                    mlcVar.r0(false);
                }
                y.o0();
                y.i();
                t87 t87Var = y.v0;
                if (t87Var != null) {
                    es7 f = es7.f(t87Var.K1);
                    t87 t87Var2 = y.v0;
                    if (t87Var2 != null) {
                        i = t87Var2.e1();
                    } else {
                        i = 0;
                    }
                    f.k(151, Integer.valueOf(i));
                    return;
                }
                return;
            case 8:
                PhotoViewer.r0().b(1.0f, 0.0f, 0.0f, false);
                return;
            case 9:
                String str = LaunchActivity.C1;
                return;
            case 10:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new ywc());
                    return;
                }
                return;
            case 11:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new ywc());
                    return;
                }
                return;
            case 12:
                PhotoViewer.r0().b(1.0f, 0.0f, 0.0f, false);
                return;
            case 13:
                RectF rectF = ProfileActivity.Z6;
                try {
                    view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://fragment.com")));
                    return;
                } catch (ActivityNotFoundException e) {
                    ve4.g(e, true);
                    return;
                }
            case 14:
            case 15:
                return;
            case 16:
                ((ii2) view).c(!ii2Var.b(), true);
                return;
            default:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.hangUp();
                    return;
                } else {
                    hrc.b();
                    return;
                }
        }
    }

    public v10(Object obj, byte b) {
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
