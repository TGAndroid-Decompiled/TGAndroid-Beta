package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class t89 extends ClickableSpan {
    public final cgc a;
    public final String b;
    public final b99 c;

    public t89(b99 b99Var, cgc cgcVar, String str) {
        this.c = b99Var;
        this.a = cgcVar;
        this.b = str;
    }

    @Override
    public final void onClick(View view) {
        cgc cgcVar = this.a;
        boolean z = cgcVar.editable;
        ProfileActivity profileActivity = this.c.e;
        if (!z) {
            if (profileActivity.x5 != this) {
                profileActivity.T3(this);
                ?? tLMethod = new TLMethod();
                ?? tLObject = new TLObject();
                tLObject.username = cgcVar.username;
                tLMethod.collectible = tLObject;
                profileActivity.getConnectionsManager().bindRequestToGuid(profileActivity.getConnectionsManager().sendRequest(tLMethod, new pk7(this, cgcVar, (byte) 18)), profileActivity.getClassGuid());
                return;
            }
            return;
        }
        profileActivity.T3(null);
        String str = profileActivity.getMessagesController().S2 + "/" + this.b;
        TLRPC.Chat chat = profileActivity.I2;
        if (chat != null && chat.noforwards) {
            return;
        }
        an.g(str);
        profileActivity.P.j(56, 0L, null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        textPaint.setColor(textPaint.linkColor);
    }
}
