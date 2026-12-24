package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class p56 extends ClickableSpan {
    public final i01[] a;
    public final TLRPC.TL_chatInviteImporter b;

    public p56(i01[] i01VarArr, TLRPC.TL_chatInviteImporter tL_chatInviteImporter) {
        this.a = i01VarArr;
        this.b = tL_chatInviteImporter;
    }

    @Override
    public final void onClick(View view) {
        this.a[0].dismiss();
        e T = LaunchActivity.T();
        if (T != null) {
            T.presentFragment(ProfileActivity.m3(this.b.user_id));
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
