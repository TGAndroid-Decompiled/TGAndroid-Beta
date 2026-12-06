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
public final class b20 implements View.OnClickListener {
    public final byte a;

    public b20(byte b) {
        this.a = b;
    }

    @Override
    public final void onClick(View view) {
        int i;
        ni2 ni2Var;
        switch (this.a) {
            case 0:
                if (!MediaController.z().B0) {
                    if (MediaController.z().G()) {
                        MediaController.z().V(MediaController.z().v0);
                        return;
                    } else {
                        MediaController.z().U(MediaController.z().v0, true);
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
                z05.a1(false, null);
                return;
            case 4:
                ArrayList arrayList = ExternalActionActivity.y;
                return;
            case 5:
            case 6:
                return;
            case 7:
                float[] fArr = FragmentContextView.W0;
                MediaController z = MediaController.z();
                inc incVar = z.F0;
                if (incVar != null) {
                    incVar.r0(false);
                }
                z.p0();
                z.i();
                k97 k97Var = z.v0;
                if (k97Var != null) {
                    yt7 f = yt7.f(k97Var.K1);
                    k97 k97Var2 = z.v0;
                    if (k97Var2 != null) {
                        i = k97Var2.f1();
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
                String str = LaunchActivity.C1;
                return;
            case 10:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new wyc());
                    return;
                }
                return;
            case 11:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new wyc());
                    return;
                }
                return;
            case 12:
                PhotoViewer.r0().b(1.0f, 0.0f, 0.0f, false);
                return;
            case 13:
                RectF rectF = ProfileActivity.s7;
                try {
                    view.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://fragment.com")));
                    return;
                } catch (ActivityNotFoundException e) {
                    if4.g(e, true);
                    return;
                }
            case 14:
            case 15:
                return;
            case 16:
                ((ni2) view).c(!ni2Var.b(), true);
                return;
            default:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    sharedInstance.hangUp();
                    return;
                } else {
                    dtc.b();
                    return;
                }
        }
    }

    public b20(Object obj, byte b) {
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
