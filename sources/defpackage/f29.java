package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tlgen.TLMethod_fragment_getCollectibleInfo;
import org.telegram.ui.ProfileActivity;
public final class f29 extends ClickableSpan {
    public final TLRPC.TL_username a;
    public final String b;
    public final n29 c;

    public f29(n29 n29Var, TLRPC.TL_username tL_username, String str) {
        this.c = n29Var;
        this.a = tL_username;
        this.b = str;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.TL_username tL_username = this.a;
        boolean z = tL_username.editable;
        ProfileActivity profileActivity = this.c.e;
        if (!z) {
            if (profileActivity.p5 != this) {
                profileActivity.J3(this);
                TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
                TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                tL_inputCollectibleUsername.username = tL_username.username;
                tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                profileActivity.getConnectionsManager().bindRequestToGuid(profileActivity.getConnectionsManager().sendRequest(tLMethod_fragment_getCollectibleInfo, new ze7(this, tL_username, (byte) 18)), profileActivity.getClassGuid());
                return;
            }
            return;
        }
        profileActivity.J3(null);
        String str = profileActivity.getMessagesController().P2 + "/" + this.b;
        TLRPC.Chat chat = profileActivity.F2;
        if (chat != null && chat.noforwards) {
            return;
        }
        bm.g(str);
        profileActivity.M.j(56, 0L, null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        textPaint.setColor(textPaint.linkColor);
    }
}
