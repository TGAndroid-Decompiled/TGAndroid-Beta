package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class bv4 extends t99 {
    public boolean d;
    public String f;
    public String h;
    public TLRPC.User n;
    public boolean r;
    public final cv4 x;
    public final ArrayList c = new ArrayList();
    public int e = -1;
    public final ColorDrawable s = new ColorDrawable(285212671);
    public final qi4 w = new qi4(this, (byte) 12);

    public bv4(cv4 cv4Var) {
        this.x = cv4Var;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    public final void E() {
        int i = this.x.a;
        if (!this.d) {
            this.d = true;
            F(true);
            ye7 t1 = ye7.t1(i);
            String str = t1.q3;
            if (this.n == null) {
                TLObject d2 = t1.d2(str);
                if (d2 instanceof TLRPC.User) {
                    this.n = (TLRPC.User) d2;
                }
            }
            if (this.n == null) {
                if (!this.r) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str;
                    this.e = ConnectionsManager.getInstance(i).sendRequest(tL_contacts_resolveUsername, new sx3(this, t1, (byte) 7));
                    return;
                }
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            tL_messages_getInlineBotResults.bot = t1.r1(this.n);
            String str2 = this.f;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            tL_messages_getInlineBotResults.query = str2;
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            String str4 = this.h;
            if (str4 != null) {
                str3 = str4;
            }
            tL_messages_getInlineBotResults.offset = str3;
            this.e = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, new t91((byte) 4, this, TextUtils.isEmpty(str3)));
        }
    }

    public abstract void F(boolean z);

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        df0 df0Var = (df0) xa9Var.a;
        TLObject tLObject = (TLObject) this.c.get(i);
        boolean z = tLObject instanceof TLRPC.Document;
        ColorDrawable colorDrawable = this.s;
        if (z) {
            df0Var.n(ep5.b((TLRPC.Document) tLObject), "200_200", colorDrawable, null);
        } else if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            df0Var.n(ep5.i(ad4.w(photo.sizes, 320, false, null, false), photo), "200_200", colorDrawable, null);
        } else if (tLObject instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) tLObject;
            TLRPC.WebDocument webDocument = botInlineResult.thumb;
            if (webDocument != null) {
                df0Var.n(ep5.g(webDocument.url), "200_200", colorDrawable, botInlineResult);
            } else {
                df0Var.b();
            }
        } else {
            df0Var.b();
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        return new xa9(new av4(this.x.getContext(), (byte) 0));
    }
}
