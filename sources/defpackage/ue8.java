package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ue8 implements View.OnClickListener {
    public final byte a;
    public final ze8 b;

    public ue8(ze8 ze8Var, byte b) {
        this.a = b;
        this.b = ze8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ze8 ze8Var = this.b;
        switch (b) {
            case 0:
                ef8 ef8Var = ze8Var.x;
                agb agbVar = ef8Var.p1.b;
                if (agbVar != null) {
                    agbVar.a();
                    ef8Var.b1();
                }
                ze8 ze8Var2 = ef8Var.U0;
                if (ze8Var2 != null) {
                    ze8Var2.a();
                    return;
                }
                return;
            case 1:
                ef8 ef8Var2 = ze8Var.x;
                ef8Var2.o0();
                ze8 ze8Var3 = ef8Var2.U0;
                if (ze8Var3 != null) {
                    ze8Var3.a();
                    return;
                }
                return;
            case 2:
                ze8Var.x.e3.b();
                return;
            case 3:
                ef8 ef8Var3 = ze8Var.x;
                py6.d0(ef8Var3.d2).R1(ef8Var3.c1);
                ef8Var3.t1.l0(ef8Var3.c1, true, false);
                ze8 ze8Var4 = ef8Var3.U0;
                if (ze8Var4 != null) {
                    ze8Var4.a();
                    return;
                }
                return;
            case 4:
                ef8 ef8Var4 = ze8Var.x;
                ef8Var4.U0(ef8Var4.c1);
                ze8 ze8Var5 = ef8Var4.U0;
                if (ze8Var5 != null) {
                    ze8Var5.a();
                    return;
                }
                return;
            case 5:
                ef8 ef8Var5 = ze8Var.x;
                ef8Var5.U0(ef8Var5.c1);
                ze8 ze8Var6 = ef8Var5.U0;
                if (ze8Var6 != null) {
                    ze8Var6.a();
                    return;
                }
                return;
            case 6:
                ef8 ef8Var6 = ze8Var.x;
                ef8Var6.G0();
                ze8 ze8Var7 = ef8Var6.U0;
                if (ze8Var7 != null) {
                    ze8Var7.a();
                    return;
                }
                return;
            case 7:
                ef8 ef8Var7 = ze8Var.x;
                bm.g(ef8Var7.p1.b());
                ef8Var7.C0();
                ze8 ze8Var8 = ef8Var7.U0;
                if (ze8Var8 != null) {
                    ze8Var8.a();
                    return;
                }
                return;
            case 8:
                ef8 ef8Var8 = ze8Var.x;
                ef8Var8.N0(false);
                ze8 ze8Var9 = ef8Var8.U0;
                if (ze8Var9 != null) {
                    ze8Var9.a();
                    return;
                }
                return;
            case 9:
                ef8 ef8Var9 = ze8Var.x;
                df8 df8Var = ef8Var9.p1;
                df8Var.a.translated = false;
                mgb mgbVar = lj7.s1(ef8Var9.d2).O1().k;
                TL_stories.StoryItem storyItem = df8Var.a;
                mgbVar.k(storyItem.dialogId, storyItem);
                ef8Var9.Z();
                ef8Var9.W0(false);
                ze8 ze8Var10 = ef8Var9.U0;
                if (ze8Var10 != null) {
                    ze8Var10.a();
                    return;
                }
                return;
            case 10:
                ef8 ef8Var10 = ze8Var.x;
                df8 df8Var2 = ef8Var10.p1;
                df8Var2.a.translated = true;
                ef8Var10.Z();
                af8 af8Var = ef8Var10.r1;
                if (af8Var != null) {
                    nmb nmbVar = ((emb) af8Var).d;
                    nmbVar.Z0 = true;
                    nmbVar.U();
                }
                mgb mgbVar2 = lj7.s1(ef8Var10.d2).O1().k;
                TL_stories.StoryItem storyItem2 = df8Var2.a;
                mgbVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                qe8 qe8Var = new qe8(ze8Var, (byte) 0);
                hfc hfcVar = lj7.s1(ef8Var10.d2).l4;
                TL_stories.StoryItem storyItem3 = df8Var2.a;
                hu huVar = new hu(qe8Var, currentTimeMillis, (byte) 24);
                HashSet hashSet = hfcVar.L;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String C0 = xdc.C0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, C0)) {
                        huVar.run();
                    } else if (hashSet.contains(obj)) {
                        huVar.run();
                    } else {
                        hashSet.add(obj);
                        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                        tL_messages_translateText.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        tL_messages_translateText.text.add(tL_textWithEntities);
                        tL_messages_translateText.to_lang = hfc.E(C0);
                        hfcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new vo0(hfcVar, storyItem3, C0, obj, huVar, tL_textWithEntities, (byte) 6));
                    }
                }
                ef8Var10.W0(false);
                ef8Var10.I2 = true;
                ef8Var10.l0.E(true);
                ze8 ze8Var11 = ef8Var10.U0;
                if (ze8Var11 != null) {
                    ze8Var11.a();
                    return;
                }
                return;
            case 11:
                ef8 ef8Var11 = ze8Var.x;
                ef8Var11.G0();
                ze8 ze8Var12 = ef8Var11.U0;
                if (ze8Var12 != null) {
                    ze8Var12.a();
                    return;
                }
                return;
            case 12:
                ef8 ef8Var12 = ze8Var.x;
                bm.g(ef8Var12.p1.b());
                ef8Var12.C0();
                ze8 ze8Var13 = ef8Var12.U0;
                if (ze8Var13 != null) {
                    ze8Var13.a();
                    return;
                }
                return;
            case 13:
                ef8 ef8Var13 = ze8Var.x;
                ef8Var13.N0(false);
                ze8 ze8Var14 = ef8Var13.U0;
                if (ze8Var14 != null) {
                    ze8Var14.a();
                    return;
                }
                return;
            case 14:
                pg6 pg6Var = pg6.N;
                if (pg6Var != null) {
                    pg6Var.H();
                }
                ze8 ze8Var15 = ze8Var.x.U0;
                if (ze8Var15 != null) {
                    ze8Var15.a();
                    return;
                }
                return;
            default:
                ze8Var.x.f3.b();
                return;
        }
    }
}
