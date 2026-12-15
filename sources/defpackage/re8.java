package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class re8 implements View.OnClickListener {
    public final byte a;
    public final we8 b;

    public re8(we8 we8Var, byte b) {
        this.a = b;
        this.b = we8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        we8 we8Var = this.b;
        switch (b) {
            case 0:
                bf8 bf8Var = we8Var.x;
                xfb xfbVar = bf8Var.p1.b;
                if (xfbVar != null) {
                    xfbVar.a();
                    bf8Var.b1();
                }
                we8 we8Var2 = bf8Var.U0;
                if (we8Var2 != null) {
                    we8Var2.a();
                    return;
                }
                return;
            case 1:
                bf8 bf8Var2 = we8Var.x;
                bf8Var2.o0();
                we8 we8Var3 = bf8Var2.U0;
                if (we8Var3 != null) {
                    we8Var3.a();
                    return;
                }
                return;
            case 2:
                we8Var.x.e3.b();
                return;
            case 3:
                bf8 bf8Var3 = we8Var.x;
                my6.d0(bf8Var3.d2).R1(bf8Var3.c1);
                bf8Var3.t1.l0(bf8Var3.c1, true, false);
                we8 we8Var4 = bf8Var3.U0;
                if (we8Var4 != null) {
                    we8Var4.a();
                    return;
                }
                return;
            case 4:
                bf8 bf8Var4 = we8Var.x;
                bf8Var4.U0(bf8Var4.c1);
                we8 we8Var5 = bf8Var4.U0;
                if (we8Var5 != null) {
                    we8Var5.a();
                    return;
                }
                return;
            case 5:
                bf8 bf8Var5 = we8Var.x;
                bf8Var5.U0(bf8Var5.c1);
                we8 we8Var6 = bf8Var5.U0;
                if (we8Var6 != null) {
                    we8Var6.a();
                    return;
                }
                return;
            case 6:
                bf8 bf8Var6 = we8Var.x;
                bf8Var6.G0();
                we8 we8Var7 = bf8Var6.U0;
                if (we8Var7 != null) {
                    we8Var7.a();
                    return;
                }
                return;
            case 7:
                bf8 bf8Var7 = we8Var.x;
                bm.g(bf8Var7.p1.b());
                bf8Var7.C0();
                we8 we8Var8 = bf8Var7.U0;
                if (we8Var8 != null) {
                    we8Var8.a();
                    return;
                }
                return;
            case 8:
                bf8 bf8Var8 = we8Var.x;
                bf8Var8.N0(false);
                we8 we8Var9 = bf8Var8.U0;
                if (we8Var9 != null) {
                    we8Var9.a();
                    return;
                }
                return;
            case 9:
                bf8 bf8Var9 = we8Var.x;
                af8 af8Var = bf8Var9.p1;
                af8Var.a.translated = false;
                jgb jgbVar = ij7.s1(bf8Var9.d2).O1().k;
                TL_stories.StoryItem storyItem = af8Var.a;
                jgbVar.k(storyItem.dialogId, storyItem);
                bf8Var9.Z();
                bf8Var9.W0(false);
                we8 we8Var10 = bf8Var9.U0;
                if (we8Var10 != null) {
                    we8Var10.a();
                    return;
                }
                return;
            case 10:
                bf8 bf8Var10 = we8Var.x;
                af8 af8Var2 = bf8Var10.p1;
                af8Var2.a.translated = true;
                bf8Var10.Z();
                xe8 xe8Var = bf8Var10.r1;
                if (xe8Var != null) {
                    gmb gmbVar = ((xlb) xe8Var).d;
                    gmbVar.Z0 = true;
                    gmbVar.U();
                }
                jgb jgbVar2 = ij7.s1(bf8Var10.d2).O1().k;
                TL_stories.StoryItem storyItem2 = af8Var2.a;
                jgbVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                ne8 ne8Var = new ne8(we8Var, (byte) 0);
                afc afcVar = ij7.s1(bf8Var10.d2).l4;
                TL_stories.StoryItem storyItem3 = af8Var2.a;
                hu huVar = new hu(ne8Var, currentTimeMillis, (byte) 24);
                HashSet hashSet = afcVar.L;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String C0 = qdc.C0();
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
                        tL_messages_translateText.to_lang = afc.E(C0);
                        afcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new vo0(afcVar, storyItem3, C0, obj, huVar, tL_textWithEntities, (byte) 6));
                    }
                }
                bf8Var10.W0(false);
                bf8Var10.I2 = true;
                bf8Var10.l0.E(true);
                we8 we8Var11 = bf8Var10.U0;
                if (we8Var11 != null) {
                    we8Var11.a();
                    return;
                }
                return;
            case 11:
                bf8 bf8Var11 = we8Var.x;
                bf8Var11.G0();
                we8 we8Var12 = bf8Var11.U0;
                if (we8Var12 != null) {
                    we8Var12.a();
                    return;
                }
                return;
            case 12:
                bf8 bf8Var12 = we8Var.x;
                bm.g(bf8Var12.p1.b());
                bf8Var12.C0();
                we8 we8Var13 = bf8Var12.U0;
                if (we8Var13 != null) {
                    we8Var13.a();
                    return;
                }
                return;
            case 13:
                bf8 bf8Var13 = we8Var.x;
                bf8Var13.N0(false);
                we8 we8Var14 = bf8Var13.U0;
                if (we8Var14 != null) {
                    we8Var14.a();
                    return;
                }
                return;
            case 14:
                ng6 ng6Var = ng6.N;
                if (ng6Var != null) {
                    ng6Var.H();
                }
                we8 we8Var15 = we8Var.x.U0;
                if (we8Var15 != null) {
                    we8Var15.a();
                    return;
                }
                return;
            default:
                we8Var.x.f3.b();
                return;
        }
    }
}
