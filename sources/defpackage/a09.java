package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;
public final class a09 extends ClickableSpan {
    public final g1d a;
    public final String b;
    public final i09 c;

    public a09(i09 i09Var, g1d g1dVar, String str) {
        this.c = i09Var;
        this.a = g1dVar;
        this.b = str;
    }

    @Override
    public final void onClick(View view) {
        g1d g1dVar = this.a;
        boolean z = g1dVar.editable;
        ProfileActivity profileActivity = this.c.e;
        if (!z) {
            if (profileActivity.x5 != this) {
                profileActivity.T3(this);
                ?? tLMethod = new TLMethod();
                ?? tLObject = new TLObject();
                tLObject.username = g1dVar.username;
                tLMethod.collectible = tLObject;
                profileActivity.getConnectionsManager().bindRequestToGuid(profileActivity.getConnectionsManager().sendRequest(tLMethod, new eh7(this, g1dVar, (byte) 17)), profileActivity.getClassGuid());
                return;
            }
            return;
        }
        profileActivity.T3(null);
        String str = profileActivity.getMessagesController().S2 + "/" + this.b;
        tub tubVar = profileActivity.I2;
        if (tubVar != null && tubVar.noforwards) {
            return;
        }
        nm.g(str);
        profileActivity.P.j(56, 0L, null);
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
        textPaint.setColor(textPaint.linkColor);
    }
}
