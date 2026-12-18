package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.ui.ProfileActivity;
public final class k79 extends ClickableSpan {
    public final TLRPC.TL_username a;
    public final String b;
    public final s79 c;

    public k79(s79 s79Var, TLRPC.TL_username tL_username, String str) {
        this.c = s79Var;
        this.a = tL_username;
        this.b = str;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.TL_username tL_username = this.a;
        boolean z = tL_username.editable;
        ProfileActivity profileActivity = this.c.f;
        if (!z) {
            if (profileActivity.r5 != this) {
                profileActivity.O3(this);
                TL_fragment.TL_getCollectibleInfo tL_getCollectibleInfo = new TL_fragment.TL_getCollectibleInfo();
                TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                tL_inputCollectibleUsername.username = tL_username.username;
                tL_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                profileActivity.getConnectionsManager().bindRequestToGuid(profileActivity.getConnectionsManager().sendRequest(tL_getCollectibleInfo, new ym7(this, tL_username, (byte) 16)), profileActivity.getClassGuid());
                return;
            }
            return;
        }
        profileActivity.O3(null);
        String str = profileActivity.getMessagesController().S2 + "/" + this.b;
        TLRPC.Chat chat = profileActivity.I2;
        if (chat != null && chat.noforwards) {
            return;
        }
        cm.g(str);
        profileActivity.P.j(56, 0L, null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        textPaint.setColor(textPaint.linkColor);
    }
}
