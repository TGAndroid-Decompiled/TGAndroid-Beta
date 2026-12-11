package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class m72 extends yc0 {
    public final n72 F;

    public m72(n72 n72Var, Context context) {
        super(context);
        this.F = n72Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.F.x;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(chatAttachAlertPhotoLayout.W0, 1073741824), View.MeasureSpec.makeMeasureSpec(chatAttachAlertPhotoLayout.W0, 1073741824));
    }
}
