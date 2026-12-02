package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class g72 extends nc0 {
    public final h72 F;

    public g72(h72 h72Var, Context context) {
        super(context);
        this.F = h72Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.F.x;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(chatAttachAlertPhotoLayout.W0, 1073741824), View.MeasureSpec.makeMeasureSpec(chatAttachAlertPhotoLayout.W0, 1073741824));
    }
}
