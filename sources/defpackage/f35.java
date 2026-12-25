package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;
public abstract class f35 extends tn9 {
    public boolean d;
    public String f;
    public String h;
    public TLRPC.User n;
    public boolean r;
    public final g35 x;
    public final ArrayList c = new ArrayList();
    public int e = -1;
    public final ColorDrawable s = new ColorDrawable(285212671);
    public final yo4 w = new yo4(this, (byte) 19);

    public f35(g35 g35Var) {
        this.x = g35Var;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    public final void E() {
        int i = this.x.a;
        if (!this.d) {
            this.d = true;
            F(true);
            cq7 w1 = cq7.w1(i);
            String str = w1.v3;
            if (this.n == null) {
                TLObject g2 = w1.g2(str);
                if (g2 instanceof TLRPC.User) {
                    this.n = (TLRPC.User) g2;
                }
            }
            if (this.n == null) {
                if (!this.r) {
                    TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                    tLMethod_contacts_resolveUsername.username = str;
                    this.e = ConnectionsManager.getInstance(i).sendRequest(tLMethod_contacts_resolveUsername, new o34(this, w1, (byte) 8));
                    return;
                }
                return;
            }
            TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
            tLMethod_messages_getInlineBotResults.bot = w1.u1(this.n);
            String str2 = this.f;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            tLMethod_messages_getInlineBotResults.query = str2;
            tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            String str4 = this.h;
            if (str4 != null) {
                str3 = str4;
            }
            tLMethod_messages_getInlineBotResults.offset = str3;
            this.e = ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getInlineBotResults, new tb1((byte) 4, this, TextUtils.isEmpty(str3)));
        }
    }

    public abstract void F(boolean z);

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        yg0 yg0Var = (yg0) vo9Var.a;
        TLObject tLObject = (TLObject) this.c.get(i);
        boolean z = tLObject instanceof TLRPC.Document;
        ColorDrawable colorDrawable = this.s;
        if (z) {
            yg0Var.m(tz5.b((TLRPC.Document) tLObject), "200_200", colorDrawable, null);
        } else if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            yg0Var.m(tz5.i(mk4.y(photo.sizes, 320, false, null, false), photo), "200_200", colorDrawable, null);
        } else if (tLObject instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) tLObject;
            TLRPC.WebDocument webDocument = botInlineResult.thumb;
            if (webDocument != null) {
                yg0Var.m(tz5.g(webDocument.url), "200_200", colorDrawable, botInlineResult);
            } else {
                yg0Var.c();
            }
        } else {
            yg0Var.c();
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        return new vo9(new e35(this.x.getContext(), (byte) 0));
    }
}
