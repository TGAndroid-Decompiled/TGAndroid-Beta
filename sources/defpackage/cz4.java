package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class cz4 extends bh9 {
    public boolean d;
    public String f;
    public String h;
    public k2d n;
    public boolean r;
    public final dz4 x;
    public final ArrayList c = new ArrayList();
    public int e = -1;
    public final ColorDrawable s = new ColorDrawable(285212671);
    public final al4 w = new al4(this, (byte) 19);

    public cz4(dz4 dz4Var) {
        this.x = dz4Var;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    public final void E() {
        int i = this.x.a;
        if (!this.d) {
            this.d = true;
            F(true);
            mk7 w1 = mk7.w1(i);
            String str = w1.v3;
            if (this.n == null) {
                TLObject g2 = w1.g2(str);
                if (g2 instanceof k2d) {
                    this.n = (k2d) g2;
                }
            }
            if (this.n == null) {
                if (!this.r) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.username = str;
                    this.e = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new j04(this, w1, (byte) 8));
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
            this.e = ConnectionsManager.getInstance(i).sendRequest(tLMethod2, new la1(this, TextUtils.isEmpty(str3), (byte) 4));
        }
    }

    public abstract void F(boolean z);

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        cg0 cg0Var = (cg0) ci9Var.a;
        TLObject tLObject = (TLObject) this.c.get(i);
        boolean z = tLObject instanceof TLRPC.Document;
        ColorDrawable colorDrawable = this.s;
        if (z) {
            cg0Var.m(au5.b((TLRPC.Document) tLObject), "200_200", colorDrawable, null);
        } else if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            cg0Var.m(au5.i(pg4.y(photo.sizes, 320, false, null, false), photo), "200_200", colorDrawable, null);
        } else if (tLObject instanceof ntb) {
            ntb ntbVar = (ntb) tLObject;
            z4d z4dVar = ntbVar.thumb;
            if (z4dVar != null) {
                cg0Var.m(au5.g(z4dVar.url), "200_200", colorDrawable, ntbVar);
            } else {
                cg0Var.c();
            }
        } else {
            cg0Var.c();
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        return new ci9(new bz4(this.x.getContext(), (byte) 0));
    }
}
