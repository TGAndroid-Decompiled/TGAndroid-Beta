package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class br9 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final kr9 e;

    public br9(kr9 kr9Var, int i, int i2, int i3, int i4) {
        this.e = kr9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final TL_iv.RichMessage a() {
        int i;
        TL_iv.PageBlock R4;
        kr9 kr9Var = this.e;
        ArrayList arrayList = kr9Var.u3;
        int i2 = this.a;
        wl0 wl0Var = (wl0) arrayList.get(i2);
        ArrayList arrayList2 = kr9Var.u3;
        int i3 = this.b;
        wl0 wl0Var2 = (wl0) arrayList2.get(i3);
        TL_iv.PageBlock pageBlock = wl0Var.b;
        TL_iv.PageBlock pageBlock2 = wl0Var2.b;
        int i4 = this.d;
        if (i2 == i3) {
            i = i4;
        } else {
            i = -1;
        }
        TL_iv.PageBlock R42 = kr9Var.R4(wl0Var, this.c, i);
        if (i2 == i3) {
            R4 = null;
        } else {
            R4 = kr9Var.R4(wl0Var2, 0, i4);
        }
        if (R42 != null) {
            wl0Var.b = R42;
        }
        if (R4 != null) {
            wl0Var2.b = R4;
        }
        try {
            ArrayList<TL_iv.PageBlock> b3 = kr9Var.b3(i2, i3 + 1, 0, false);
            ArrayList<TLRPC.Photo> D2 = kr9Var.D2(i2, i3);
            ArrayList<TLRPC.Document> C2 = kr9Var.C2(i2, i3);
            wl0Var.b = pageBlock;
            wl0Var2.b = pageBlock2;
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = b3;
            richMessage.photos = D2;
            richMessage.documents = C2;
            return richMessage;
        } catch (Throwable th) {
            wl0Var.b = pageBlock;
            wl0Var2.b = pageBlock2;
            throw th;
        }
    }
}
