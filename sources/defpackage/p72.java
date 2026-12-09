package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class p72 extends yc0 {
    public final q72 F;

    public p72(q72 q72Var, Context context) {
        super(context);
        this.F = q72Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.F.x;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(chatAttachAlertPhotoLayout.W0, 1073741824), View.MeasureSpec.makeMeasureSpec(chatAttachAlertPhotoLayout.W0, 1073741824));
    }
}
