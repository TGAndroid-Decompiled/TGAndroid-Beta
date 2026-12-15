package defpackage;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class bda extends ica {
    public final smb O;
    public final hda P;

    public bda(hda hdaVar, smb smbVar, Context context) {
        super(context);
        this.P = hdaVar;
        this.O = smbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new gca(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, hp2.o(-16777216, 160)});
    }

    @Override
    public final void b(int i) {
        omb ombVar;
        hda hdaVar = this.P;
        cda cdaVar = hdaVar.F;
        if (!hdaVar.x) {
            if (cdaVar.getCurrentItem() != i) {
                try {
                    cdaVar.x(i, false);
                } catch (Throwable th) {
                    cg4.g(th, true);
                    cdaVar.getAdapter().g();
                    cdaVar.x(i, false);
                }
            }
            smb smbVar = this.O;
            if (smbVar.O0 != null && (ombVar = smbVar.u0) != null) {
                if (i < 10) {
                    ombVar.i(false);
                } else if (i >= this.F.size() - 10) {
                    smbVar.u0.i(true);
                }
            }
        }
    }
}
