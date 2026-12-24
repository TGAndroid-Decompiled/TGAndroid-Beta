package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_translateText;
public final class lg8 implements View.OnClickListener {
    public final byte a;
    public final qg8 b;

    public lg8(qg8 qg8Var, byte b) {
        this.a = b;
        this.b = qg8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        qg8 qg8Var = this.b;
        switch (b) {
            case 0:
                vg8 vg8Var = qg8Var.x;
                xhb xhbVar = vg8Var.p1.b;
                if (xhbVar != null) {
                    xhbVar.a();
                    vg8Var.b1();
                }
                qg8 qg8Var2 = vg8Var.U0;
                if (qg8Var2 != null) {
                    qg8Var2.a();
                    return;
                }
                return;
            case 1:
                vg8 vg8Var2 = qg8Var.x;
                vg8Var2.o0();
                qg8 qg8Var3 = vg8Var2.U0;
                if (qg8Var3 != null) {
                    qg8Var3.a();
                    return;
                }
                return;
            case 2:
                qg8Var.x.e3.b();
                return;
            case 3:
                vg8 vg8Var3 = qg8Var.x;
                uz6.e0(vg8Var3.d2).S1(vg8Var3.c1);
                vg8Var3.t1.l0(vg8Var3.c1, true, false);
                qg8 qg8Var4 = vg8Var3.U0;
                if (qg8Var4 != null) {
                    qg8Var4.a();
                    return;
                }
                return;
            case 4:
                vg8 vg8Var4 = qg8Var.x;
                vg8Var4.U0(vg8Var4.c1);
                qg8 qg8Var5 = vg8Var4.U0;
                if (qg8Var5 != null) {
                    qg8Var5.a();
                    return;
                }
                return;
            case 5:
                vg8 vg8Var5 = qg8Var.x;
                vg8Var5.U0(vg8Var5.c1);
                qg8 qg8Var6 = vg8Var5.U0;
                if (qg8Var6 != null) {
                    qg8Var6.a();
                    return;
                }
                return;
            case 6:
                vg8 vg8Var6 = qg8Var.x;
                vg8Var6.G0();
                qg8 qg8Var7 = vg8Var6.U0;
                if (qg8Var7 != null) {
                    qg8Var7.a();
                    return;
                }
                return;
            case 7:
                vg8 vg8Var7 = qg8Var.x;
                bm.g(vg8Var7.p1.b());
                vg8Var7.C0();
                qg8 qg8Var8 = vg8Var7.U0;
                if (qg8Var8 != null) {
                    qg8Var8.a();
                    return;
                }
                return;
            case 8:
                vg8 vg8Var8 = qg8Var.x;
                vg8Var8.N0(false);
                qg8 qg8Var9 = vg8Var8.U0;
                if (qg8Var9 != null) {
                    qg8Var9.a();
                    return;
                }
                return;
            case 9:
                vg8 vg8Var9 = qg8Var.x;
                ug8 ug8Var = vg8Var9.p1;
                ug8Var.a.translated = false;
                jib jibVar = pk7.u1(vg8Var9.d2).Q1().k;
                TL_stories.StoryItem storyItem = ug8Var.a;
                jibVar.k(storyItem.dialogId, storyItem);
                vg8Var9.Z();
                vg8Var9.W0(false);
                qg8 qg8Var10 = vg8Var9.U0;
                if (qg8Var10 != null) {
                    qg8Var10.a();
                    return;
                }
                return;
            case 10:
                vg8 vg8Var10 = qg8Var.x;
                ug8 ug8Var2 = vg8Var10.p1;
                ug8Var2.a.translated = true;
                vg8Var10.Z();
                rg8 rg8Var = vg8Var10.r1;
                if (rg8Var != null) {
                    qob qobVar = ((hob) rg8Var).d;
                    qobVar.Z0 = true;
                    qobVar.U();
                }
                jib jibVar2 = pk7.u1(vg8Var10.d2).Q1().k;
                TL_stories.StoryItem storyItem2 = ug8Var2.a;
                jibVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                hg8 hg8Var = new hg8(qg8Var, (byte) 0);
                bic bicVar = pk7.u1(vg8Var10.d2).l4;
                TL_stories.StoryItem storyItem3 = ug8Var2.a;
                hu huVar = new hu(hg8Var, currentTimeMillis, (byte) 26);
                HashSet hashSet = bicVar.L;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String D0 = qgc.D0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, D0)) {
                        huVar.run();
                    } else if (hashSet.contains(obj)) {
                        huVar.run();
                    } else {
                        hashSet.add(obj);
                        TLMethod_messages_translateText tLMethod_messages_translateText = new TLMethod_messages_translateText();
                        tLMethod_messages_translateText.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        tLMethod_messages_translateText.text.add(tL_textWithEntities);
                        tLMethod_messages_translateText.to_lang = bic.E(D0);
                        bicVar.getConnectionsManager().sendRequest(tLMethod_messages_translateText, new to0(bicVar, storyItem3, D0, obj, huVar, tL_textWithEntities, (byte) 7));
                    }
                }
                vg8Var10.W0(false);
                vg8Var10.I2 = true;
                vg8Var10.l0.E(true);
                qg8 qg8Var11 = vg8Var10.U0;
                if (qg8Var11 != null) {
                    qg8Var11.a();
                    return;
                }
                return;
            case 11:
                vg8 vg8Var11 = qg8Var.x;
                vg8Var11.G0();
                qg8 qg8Var12 = vg8Var11.U0;
                if (qg8Var12 != null) {
                    qg8Var12.a();
                    return;
                }
                return;
            case 12:
                vg8 vg8Var12 = qg8Var.x;
                bm.g(vg8Var12.p1.b());
                vg8Var12.C0();
                qg8 qg8Var13 = vg8Var12.U0;
                if (qg8Var13 != null) {
                    qg8Var13.a();
                    return;
                }
                return;
            case 13:
                vg8 vg8Var13 = qg8Var.x;
                vg8Var13.N0(false);
                qg8 qg8Var14 = vg8Var13.U0;
                if (qg8Var14 != null) {
                    qg8Var14.a();
                    return;
                }
                return;
            case 14:
                eh6 eh6Var = eh6.N;
                if (eh6Var != null) {
                    eh6Var.H();
                }
                qg8 qg8Var15 = qg8Var.x.U0;
                if (qg8Var15 != null) {
                    qg8Var15.a();
                    return;
                }
                return;
            default:
                qg8Var.x.f3.b();
                return;
        }
    }
}
