package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class b35 extends no9 {
    public boolean d;
    public String f;
    public String h;
    public TLRPC.User n;
    public boolean r;
    public final c35 x;
    public final ArrayList c = new ArrayList();
    public int e = -1;
    public final ColorDrawable s = new ColorDrawable(285212671);
    public final bp4 w = new bp4(this, (byte) 17);

    public b35(c35 c35Var) {
        this.x = c35Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    public final void E() {
        int i = this.x.a;
        if (!this.d) {
            this.d = true;
            F(true);
            kq7 w1 = kq7.w1(i);
            String str = w1.v3;
            if (this.n == null) {
                TLObject g2 = w1.g2(str);
                if (g2 instanceof TLRPC.User) {
                    this.n = (TLRPC.User) g2;
                }
            }
            if (this.n == null) {
                if (!this.r) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.username = str;
                    this.e = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new l34(this, w1, (byte) 8));
                    return;
                }
                return;
            }
            ?? tLMethod2 = new TLMethod();
            tLMethod2.bot = w1.u1(this.n);
            String str2 = this.f;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            tLMethod2.query = str2;
            tLMethod2.peer = new TLRPC.TL_inputPeerEmpty();
            String str4 = this.h;
            if (str4 != null) {
                str3 = str4;
            }
            tLMethod2.offset = str3;
            this.e = ConnectionsManager.getInstance(i).sendRequest(tLMethod2, new pb1((byte) 4, this, TextUtils.isEmpty(str3)));
        }
    }

    public abstract void F(boolean z);

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        vg0 vg0Var = (vg0) pp9Var.a;
        TLObject tLObject = (TLObject) this.c.get(i);
        boolean z = tLObject instanceof TLRPC.Document;
        ColorDrawable colorDrawable = this.s;
        if (z) {
            vg0Var.m(oz5.b((TLRPC.Document) tLObject), "200_200", colorDrawable, null);
        } else if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            vg0Var.m(oz5.i(hk4.y(photo.sizes, 320, false, null, false), photo), "200_200", colorDrawable, null);
        } else if (tLObject instanceof TLRPC.BotInlineResult) {
            TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) tLObject;
            TLRPC.WebDocument webDocument = botInlineResult.thumb;
            if (webDocument != null) {
                vg0Var.m(oz5.g(webDocument.url), "200_200", colorDrawable, botInlineResult);
            } else {
                vg0Var.c();
            }
        } else {
            vg0Var.c();
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        return new pp9(new a35(this.x.getContext(), (byte) 0));
    }
}
