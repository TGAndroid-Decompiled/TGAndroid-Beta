package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class bv4 extends qa9 {
    public boolean d;
    public String f;
    public String h;
    public TLRPC.User n;
    public boolean r;
    public final cv4 x;
    public final ArrayList c = new ArrayList();
    public int e = -1;
    public final ColorDrawable s = new ColorDrawable(285212671);
    public final qm4 w = new qm4(this, (byte) 9);

    public bv4(cv4 cv4Var) {
        this.x = cv4Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    public final void E() {
        int i = this.x.a;
        if (!this.d) {
            this.d = true;
            F(true);
            ef7 s1 = ef7.s1(i);
            String str = s1.q3;
            if (this.n == null) {
                TLObject c2 = s1.c2(str);
                if (c2 instanceof TLRPC.User) {
                    this.n = (TLRPC.User) c2;
                }
            }
            if (this.n == null) {
                if (!this.r) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str;
                    this.e = ConnectionsManager.getInstance(i).sendRequest(tL_contacts_resolveUsername, new yw3(this, s1, (byte) 7));
                    return;
                }
                return;
            }
            TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
            tL_messages_getInlineBotResults.bot = s1.q1(this.n);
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
            this.e = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getInlineBotResults, new s81((byte) 4, this, TextUtils.isEmpty(str3)));
        }
    }

    public abstract void F(boolean z);

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        de0 de0Var = (de0) ub9Var.a;
        TLObject tLObject = (TLObject) this.c.get(i);
        boolean z = tLObject instanceof TLRPC.Document;
        ColorDrawable colorDrawable = this.s;
        if (z) {
            de0Var.n(mp5.b((TLRPC.Document) tLObject), "200_200", colorDrawable, null);
        } else if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            de0Var.n(mp5.i(zc4.x(photo.sizes, 320, false, null, false), photo), "200_200", colorDrawable, null);
        } else if (tLObject instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) tLObject;
            TLRPC.WebDocument webDocument = botInlineResult.thumb;
            if (webDocument != null) {
                de0Var.n(mp5.g(webDocument.url), "200_200", colorDrawable, botInlineResult);
            } else {
                de0Var.b();
            }
        } else {
            de0Var.b();
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        return new ub9(new av4(this.x.getContext(), (byte) 0));
    }
}
