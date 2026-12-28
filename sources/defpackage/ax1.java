package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Wallet.c;
public final class ax1 implements Runnable {
    public final byte a = 2;
    public final long b;
    public final boolean c;
    public final int d;
    public final int e;
    public final Object f;
    public final Object h;

    public ax1(xl7 xl7Var, long j, ArrayList arrayList, boolean z, int i, int i2) {
        this.f = xl7Var;
        this.b = j;
        this.h = arrayList;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = null;
        Object obj = this.h;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj2;
                CharSequence charSequence = (CharSequence) obj;
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.j0 = null;
                chatActivityEnterView.U0(true);
                uy1 uy1Var = chatActivityEnterView.I0;
                if (uy1Var != null) {
                    uy1Var.setText("");
                }
                yz1 yz1Var = chatActivityEnterView.R3;
                if (yz1Var != null) {
                    yz1Var.o(charSequence, this.c, this.d, this.e, this.b);
                    return;
                }
                return;
            case 1:
                ((xl7) obj2).U0(this.d, this.e, this.b, (ArrayList) obj, this.c);
                return;
            default:
                TLObject tLObject = (TLObject) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof jgd;
                int i = this.d;
                if (z) {
                    jgd jgdVar = (jgd) tLObject;
                    gj7.w1(i).q4(jgdVar.users, false);
                    gj7.w1(i).j4(jgdVar.chats, false);
                    TL_stars.StarGift starGift = jgdVar.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                    }
                }
                boolean z2 = this.c;
                long j = this.b;
                if (tL_starGiftUnique == null || d28.p(tL_starGiftUnique) != z2 || (z2 && j != 0 && tL_starGiftUnique.getResellAmount(vk.b).b != j)) {
                    int i2 = this.e + 1;
                    int[] iArr = d28.b;
                    if (i2 < iArr.length) {
                        nm.i3(new zw1(i, i2, j, str, z2), iArr[i2]);
                        return;
                    }
                }
                if (tL_starGiftUnique != null) {
                    c.F(i).D().j(tL_starGiftUnique);
                    o5b.v(i, false).b0(tL_starGiftUnique);
                    ol9.v0(i, tL_starGiftUnique);
                    return;
                }
                return;
        }
    }

    public ax1(TLObject tLObject, int i, boolean z, long j, int i2, String str) {
        this.f = tLObject;
        this.d = i;
        this.c = z;
        this.b = j;
        this.e = i2;
        this.h = str;
    }

    public ax1(ChatActivityEnterView chatActivityEnterView, CharSequence charSequence, boolean z, int i, int i2, long j) {
        this.f = chatActivityEnterView;
        this.h = charSequence;
        this.c = z;
        this.d = i;
        this.e = i2;
        this.b = j;
    }
}
