package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class mw4 extends qb9 {
    public boolean d;
    public String f;
    public String h;
    public s8d n;
    public boolean r;
    public final nw4 x;
    public final ArrayList c = new ArrayList();
    public int e = -1;
    public final ColorDrawable s = new ColorDrawable(285212671);
    public final lj4 w = new lj4(this, (byte) 16);

    public mw4(nw4 nw4Var) {
        this.x = nw4Var;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    public final void E() {
        int i = this.x.a;
        if (!this.d) {
            this.d = true;
            F(true);
            gg7 w1 = gg7.w1(i);
            String str = w1.v3;
            if (this.n == null) {
                TLObject g2 = w1.g2(str);
                if (g2 instanceof s8d) {
                    this.n = (s8d) g2;
                }
            }
            if (this.n == null) {
                if (!this.r) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.username = str;
                    this.e = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new sy3(this, w1, (byte) 8));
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
            tLMethod2.peer = new TLObject();
            String str4 = this.h;
            if (str4 != null) {
                str3 = str4;
            }
            tLMethod2.offset = str3;
            this.e = ConnectionsManager.getInstance(i).sendRequest(tLMethod2, new x91(this, TextUtils.isEmpty(str3), (byte) 4));
        }
    }

    public abstract void F(boolean z);

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        wf0 wf0Var = (wf0) rc9Var.a;
        TLObject tLObject = (TLObject) this.c.get(i);
        boolean z = tLObject instanceof TLRPC.Document;
        ColorDrawable colorDrawable = this.s;
        if (z) {
            wf0Var.n(tq5.c((TLRPC.Document) tLObject), "200_200", colorDrawable, null);
        } else if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            wf0Var.n(tq5.j(le4.y(photo.sizes, 320, false, null, false), photo), "200_200", colorDrawable, null);
        } else if (tLObject instanceof pmb) {
            pmb pmbVar = (pmb) tLObject;
            ocd ocdVar = pmbVar.thumb;
            if (ocdVar != null) {
                wf0Var.n(tq5.g(ocdVar.url), "200_200", colorDrawable, pmbVar);
            } else {
                wf0Var.c();
            }
        } else {
            wf0Var.c();
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        return new rc9(new lw4(this.x.getContext(), (byte) 0));
    }
}
