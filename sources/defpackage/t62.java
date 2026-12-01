package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class t62 extends ac0 {
    public final u62 F;

    public t62(u62 u62Var, Context context) {
        super(context);
        this.F = u62Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.F.x;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(chatAttachAlertPhotoLayout.W0, 1073741824), View.MeasureSpec.makeMeasureSpec(chatAttachAlertPhotoLayout.W0, 1073741824));
    }
}
