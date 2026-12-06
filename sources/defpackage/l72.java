package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class l72 extends tc0 {
    public final m72 F;

    public l72(m72 m72Var, Context context) {
        super(context);
        this.F = m72Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.F.x;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(chatAttachAlertPhotoLayout.W0, 1073741824), View.MeasureSpec.makeMeasureSpec(chatAttachAlertPhotoLayout.W0, 1073741824));
    }
}
