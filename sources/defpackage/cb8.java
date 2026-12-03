package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class cb8 implements View.OnClickListener {
    public final byte a;
    public final hb8 b;

    public cb8(hb8 hb8Var, byte b) {
        this.a = b;
        this.b = hb8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        hb8 hb8Var = this.b;
        switch (b) {
            case 0:
                nb8 nb8Var = hb8Var.x;
                vbb vbbVar = nb8Var.I1.b;
                if (vbbVar != null) {
                    vbbVar.a();
                    nb8Var.j1();
                }
                hb8 hb8Var2 = nb8Var.n1;
                if (hb8Var2 != null) {
                    hb8Var2.a();
                    return;
                }
                return;
            case 1:
                nb8 nb8Var2 = hb8Var.x;
                nb8Var2.w0();
                hb8 hb8Var3 = nb8Var2.n1;
                if (hb8Var3 != null) {
                    hb8Var3.a();
                    return;
                }
                return;
            case 2:
                hb8Var.x.x3.b();
                return;
            case 3:
                nb8 nb8Var3 = hb8Var.x;
                gw6.d0(nb8Var3.w2).R1(nb8Var3.v1);
                nb8Var3.M1.l0(nb8Var3.v1, true, false);
                hb8 hb8Var4 = nb8Var3.n1;
                if (hb8Var4 != null) {
                    hb8Var4.a();
                    return;
                }
                return;
            case 4:
                nb8 nb8Var4 = hb8Var.x;
                nb8Var4.c1(nb8Var4.v1);
                hb8 hb8Var5 = nb8Var4.n1;
                if (hb8Var5 != null) {
                    hb8Var5.a();
                    return;
                }
                return;
            case 5:
                nb8 nb8Var5 = hb8Var.x;
                nb8Var5.c1(nb8Var5.v1);
                hb8 hb8Var6 = nb8Var5.n1;
                if (hb8Var6 != null) {
                    hb8Var6.a();
                    return;
                }
                return;
            case 6:
                nb8 nb8Var6 = hb8Var.x;
                nb8Var6.O0();
                hb8 hb8Var7 = nb8Var6.n1;
                if (hb8Var7 != null) {
                    hb8Var7.a();
                    return;
                }
                return;
            case 7:
                nb8 nb8Var7 = hb8Var.x;
                ol.g(nb8Var7.I1.b());
                nb8Var7.K0();
                hb8 hb8Var8 = nb8Var7.n1;
                if (hb8Var8 != null) {
                    hb8Var8.a();
                    return;
                }
                return;
            case 8:
                nb8 nb8Var8 = hb8Var.x;
                nb8Var8.V0(false);
                hb8 hb8Var9 = nb8Var8.n1;
                if (hb8Var9 != null) {
                    hb8Var9.a();
                    return;
                }
                return;
            case 9:
                nb8 nb8Var9 = hb8Var.x;
                mb8 mb8Var = nb8Var9.I1;
                mb8Var.a.translated = false;
                hcb hcbVar = yg7.s1(nb8Var9.w2).O1().k;
                TL_stories.StoryItem storyItem = mb8Var.a;
                hcbVar.k(storyItem.dialogId, storyItem);
                nb8Var9.h0();
                nb8Var9.e1(false);
                hb8 hb8Var10 = nb8Var9.n1;
                if (hb8Var10 != null) {
                    hb8Var10.a();
                    return;
                }
                return;
            case 10:
                nb8 nb8Var10 = hb8Var.x;
                mb8 mb8Var2 = nb8Var10.I1;
                mb8Var2.a.translated = true;
                nb8Var10.h0();
                ib8 ib8Var = nb8Var10.K1;
                if (ib8Var != null) {
                    gib gibVar = ((xhb) ib8Var).d;
                    gibVar.Z0 = true;
                    gibVar.U();
                }
                hcb hcbVar2 = yg7.s1(nb8Var10.w2).O1().k;
                TL_stories.StoryItem storyItem2 = mb8Var2.a;
                hcbVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                xa8 xa8Var = new xa8(hb8Var, (byte) 0);
                yac yacVar = yg7.s1(nb8Var10.w2).j4;
                TL_stories.StoryItem storyItem3 = mb8Var2.a;
                vt vtVar = new vt(xa8Var, currentTimeMillis, (byte) 24);
                HashSet hashSet = yacVar.K;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String B0 = o9c.B0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, B0)) {
                        vtVar.run();
                    } else if (hashSet.contains(obj)) {
                        vtVar.run();
                    } else {
                        hashSet.add(obj);
                        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                        tL_messages_translateText.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        tL_messages_translateText.text.add(tL_textWithEntities);
                        tL_messages_translateText.to_lang = yac.D(B0);
                        yacVar.getConnectionsManager().sendRequest(tL_messages_translateText, new jo0(yacVar, storyItem3, B0, obj, vtVar, tL_textWithEntities, (byte) 6));
                    }
                }
                nb8Var10.e1(false);
                nb8Var10.b3 = true;
                nb8Var10.E0.E(true);
                hb8 hb8Var11 = nb8Var10.n1;
                if (hb8Var11 != null) {
                    hb8Var11.a();
                    return;
                }
                return;
            case 11:
                nb8 nb8Var11 = hb8Var.x;
                nb8Var11.O0();
                hb8 hb8Var12 = nb8Var11.n1;
                if (hb8Var12 != null) {
                    hb8Var12.a();
                    return;
                }
                return;
            case 12:
                nb8 nb8Var12 = hb8Var.x;
                ol.g(nb8Var12.I1.b());
                nb8Var12.K0();
                hb8 hb8Var13 = nb8Var12.n1;
                if (hb8Var13 != null) {
                    hb8Var13.a();
                    return;
                }
                return;
            case 13:
                nb8 nb8Var13 = hb8Var.x;
                nb8Var13.V0(false);
                hb8 hb8Var14 = nb8Var13.n1;
                if (hb8Var14 != null) {
                    hb8Var14.a();
                    return;
                }
                return;
            case 14:
                wd6 wd6Var = wd6.N;
                if (wd6Var != null) {
                    wd6Var.H();
                }
                hb8 hb8Var15 = hb8Var.x.n1;
                if (hb8Var15 != null) {
                    hb8Var15.a();
                    return;
                }
                return;
            default:
                hb8Var.x.y3.b();
                return;
        }
    }
}
