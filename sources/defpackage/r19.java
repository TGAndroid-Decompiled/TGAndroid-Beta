package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;
public final class r19 extends ClickableSpan {
    public final a4d a;
    public final String b;
    public final z19 c;

    public r19(z19 z19Var, a4d a4dVar, String str) {
        this.c = z19Var;
        this.a = a4dVar;
        this.b = str;
    }

    @Override
    public final void onClick(View view) {
        a4d a4dVar = this.a;
        boolean z = a4dVar.editable;
        ProfileActivity profileActivity = this.c.e;
        if (!z) {
            if (profileActivity.x5 != this) {
                profileActivity.T3(this);
                ?? tLMethod = new TLMethod();
                ?? tLObject = new TLObject();
                tLObject.username = a4dVar.username;
                tLMethod.collectible = tLObject;
                profileActivity.getConnectionsManager().bindRequestToGuid(profileActivity.getConnectionsManager().sendRequest(tLMethod, new se7(this, a4dVar, (byte) 18)), profileActivity.getClassGuid());
                return;
            }
            return;
        }
        profileActivity.T3(null);
        String str = profileActivity.getMessagesController().S2 + "/" + this.b;
        bxb bxbVar = profileActivity.I2;
        if (bxbVar != null && bxbVar.noforwards) {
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
