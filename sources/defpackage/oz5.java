package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class oz5 extends ClickableSpan {
    public final ry0[] a;
    public final TLRPC.TL_chatInviteImporter b;

    public oz5(ry0[] ry0VarArr, TLRPC.TL_chatInviteImporter tL_chatInviteImporter) {
        this.a = ry0VarArr;
        this.b = tL_chatInviteImporter;
    }

    @Override
    public final void onClick(View view) {
        this.a[0].dismiss();
        e T = LaunchActivity.T();
        if (T != null) {
            T.presentFragment(ProfileActivity.d3(this.b.user_id));
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
