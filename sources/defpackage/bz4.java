package defpackage;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class bz4 extends jf9 {
    public boolean d;
    public String f;
    public String h;
    public qzc n;
    public boolean r;
    public final cz4 x;
    public final ArrayList c = new ArrayList();
    public int e = -1;
    public final ColorDrawable s = new ColorDrawable(285212671);
    public final zk4 w = new zk4(this, (byte) 19);

    public bz4(cz4 cz4Var) {
        this.x = cz4Var;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    public final void E() {
        int i = this.x.a;
        if (!this.d) {
            this.d = true;
            F(true);
            gj7 w1 = gj7.w1(i);
            String str = w1.v3;
            if (this.n == null) {
                TLObject g2 = w1.g2(str);
                if (g2 instanceof qzc) {
                    this.n = (qzc) g2;
                }
            }
            if (this.n == null) {
                if (!this.r) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.username = str;
                    this.e = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new i04(this, w1, (byte) 8));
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
            this.e = ConnectionsManager.getInstance(i).sendRequest(tLMethod2, new ka1(this, TextUtils.isEmpty(str3), (byte) 4));
        }
    }

    public abstract void F(boolean z);

    @Override
    public final int b() {
        return this.c.size();
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        cg0 cg0Var = (cg0) kg9Var.a;
        TLObject tLObject = (TLObject) this.c.get(i);
        boolean z = tLObject instanceof TLRPC.Document;
        ColorDrawable colorDrawable = this.s;
        if (z) {
            cg0Var.m(yt5.b((TLRPC.Document) tLObject), "200_200", colorDrawable, null);
        } else if (tLObject instanceof TLRPC.Photo) {
            TLRPC.Photo photo = (TLRPC.Photo) tLObject;
            cg0Var.m(yt5.i(og4.y(photo.sizes, 320, false, null, false), photo), "200_200", colorDrawable, null);
        } else if (tLObject instanceof frb) {
            frb frbVar = (frb) tLObject;
            f2d f2dVar = frbVar.thumb;
            if (f2dVar != null) {
                cg0Var.m(yt5.g(f2dVar.url), "200_200", colorDrawable, frbVar);
            } else {
                cg0Var.c();
            }
        } else {
            cg0Var.c();
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        return new kg9(new az4(this.x.getContext(), (byte) 0));
    }
}
