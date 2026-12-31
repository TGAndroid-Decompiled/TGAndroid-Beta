package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ProfileActivity;
public final class cm extends ClickableSpan {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public cm(bf[] bfVarArr, Context context, String str) {
        this.a = (byte) 2;
        this.b = bfVarArr;
        this.d = context;
        this.c = str;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                qj0 qj0Var = (qj0) this.b;
                if (qj0Var != null) {
                    qj0Var.run();
                }
                j4h.u(a.b, (String) this.c);
                return;
            case 1:
                ((gm5) this.b).a((iy) this.c, (ose) this.d);
                return;
            case 2:
                bf bfVar = ((bf[]) this.b)[0];
                if (bfVar != null) {
                    bfVar.dismiss();
                }
                j4h.u((Context) this.d, "https://t.me/" + ((String) this.c));
                return;
            default:
                sad sadVar = (sad) this.b;
                boolean z = sadVar.editable;
                ProfileActivity profileActivity = ((ww8) this.d).e;
                if (!z) {
                    if (profileActivity.x5 != this) {
                        profileActivity.T3(this);
                        ?? tLMethod = new TLMethod();
                        ?? tLObject = new TLObject();
                        tLObject.username = sadVar.username;
                        tLMethod.collectible = tLObject;
                        profileActivity.getConnectionsManager().bindRequestToGuid(profileActivity.getConnectionsManager().sendRequest(tLMethod, new pa7(this, sadVar, (byte) 18)), profileActivity.getClassGuid());
                        return;
                    }
                    return;
                }
                profileActivity.T3(null);
                String str = profileActivity.getMessagesController().S2 + "/" + ((String) this.c);
                iqb iqbVar = profileActivity.I2;
                if (iqbVar == null || !iqbVar.noforwards) {
                    pm.g(str);
                    profileActivity.P.j(56, 0L, null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.a) {
            case 0:
                textPaint.setColor(ave.u0(ave.Rc, (wue) this.d));
                textPaint.setUnderlineText(false);
                return;
            case 1:
            default:
                super.updateDrawState(textPaint);
                return;
            case 2:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 3:
                textPaint.setUnderlineText(false);
                textPaint.setColor(textPaint.linkColor);
                return;
        }
    }

    public cm(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public cm(ww8 ww8Var, sad sadVar, String str) {
        this.a = (byte) 3;
        this.d = ww8Var;
        this.b = sadVar;
        this.c = str;
    }
}
