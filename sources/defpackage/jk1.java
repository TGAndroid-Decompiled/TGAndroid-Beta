package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class jk1 extends RadialProgressView {
    public final byte R;
    public final Object S;

    public jk1(ez5 ez5Var, Context context, byte b) {
        super(context, null);
        this.R = b;
        this.S = ez5Var;
    }

    @Override
    public final void invalidate() {
        switch (this.R) {
            case 3:
                super.invalidate();
                ls8 ls8Var = ((PhotoViewer) this.S).i0;
                if (ls8Var != null) {
                    ls8Var.invalidate();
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
                ((mk1) obj).f.invalidate();
                return;
            case 1:
                super.setAlpha(f);
                ((co5) obj).e.invalidate();
                return;
            case 2:
                super.setAlpha(f);
                ((fs6) obj).h.invalidate();
                return;
            default:
                super.setAlpha(f);
                ls8 ls8Var = ((PhotoViewer) obj).i0;
                if (ls8Var != null) {
                    ls8Var.invalidate();
                    return;
                }
                return;
        }
    }

    public jk1(PhotoViewer photoViewer, ContextThemeWrapper contextThemeWrapper, f6c f6cVar) {
        super(contextThemeWrapper, f6cVar);
        this.R = (byte) 3;
        this.S = photoViewer;
    }
}
