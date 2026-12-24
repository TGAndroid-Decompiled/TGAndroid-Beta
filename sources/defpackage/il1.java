package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class il1 extends RadialProgressView {
    public final byte R;
    public final Object S;

    public il1(l06 l06Var, Context context, byte b) {
        super(context, null);
        this.R = b;
        this.S = l06Var;
    }

    @Override
    public final void invalidate() {
        switch (this.R) {
            case 3:
                super.invalidate();
                yt8 yt8Var = ((PhotoViewer) this.S).i0;
                if (yt8Var != null) {
                    yt8Var.invalidate();
                    return;
                }
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void setAlpha(float f) {
        byte b = this.R;
        Object obj = this.S;
        switch (b) {
            case 0:
                super.setAlpha(f);
                ((ll1) obj).f.invalidate();
                return;
            case 1:
                super.setAlpha(f);
                ((jp5) obj).e.invalidate();
                return;
            case 2:
                super.setAlpha(f);
                ((qt6) obj).h.invalidate();
                return;
            default:
                super.setAlpha(f);
                yt8 yt8Var = ((PhotoViewer) obj).i0;
                if (yt8Var != null) {
                    yt8Var.invalidate();
                    return;
                }
                return;
        }
    }

    public il1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, h8c h8cVar) {
        super(contextThemeWrapper, h8cVar);
        this.R = (byte) 3;
        this.S = photoViewer;
    }
}
