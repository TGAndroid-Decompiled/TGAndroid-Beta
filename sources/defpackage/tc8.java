package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class tc8 implements View.OnClickListener {
    public final byte a;
    public final yc8 b;

    public tc8(yc8 yc8Var, byte b) {
        this.a = b;
        this.b = yc8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        yc8 yc8Var = this.b;
        switch (b) {
            case 0:
                dd8 dd8Var = yc8Var.x;
                udb udbVar = dd8Var.o1.b;
                if (udbVar != null) {
                    udbVar.a();
                    dd8Var.b1();
                }
                yc8 yc8Var2 = dd8Var.T0;
                if (yc8Var2 != null) {
                    yc8Var2.a();
                    return;
                }
                return;
            case 1:
                dd8 dd8Var2 = yc8Var.x;
                dd8Var2.o0();
                yc8 yc8Var3 = dd8Var2.T0;
                if (yc8Var3 != null) {
                    yc8Var3.a();
                    return;
                }
                return;
            case 2:
                yc8Var.x.d3.b();
                return;
            case 3:
                dd8 dd8Var3 = yc8Var.x;
                yw6.d0(dd8Var3.c2).R1(dd8Var3.b1);
                dd8Var3.s1.l0(dd8Var3.b1, true, false);
                yc8 yc8Var4 = dd8Var3.T0;
                if (yc8Var4 != null) {
                    yc8Var4.a();
                    return;
                }
                return;
            case 4:
                dd8 dd8Var4 = yc8Var.x;
                dd8Var4.U0(dd8Var4.b1);
                yc8 yc8Var5 = dd8Var4.T0;
                if (yc8Var5 != null) {
                    yc8Var5.a();
                    return;
                }
                return;
            case 5:
                dd8 dd8Var5 = yc8Var.x;
                dd8Var5.U0(dd8Var5.b1);
                yc8 yc8Var6 = dd8Var5.T0;
                if (yc8Var6 != null) {
                    yc8Var6.a();
                    return;
                }
                return;
            case 6:
                dd8 dd8Var6 = yc8Var.x;
                dd8Var6.G0();
                yc8 yc8Var7 = dd8Var6.T0;
                if (yc8Var7 != null) {
                    yc8Var7.a();
                    return;
                }
                return;
            case 7:
                dd8 dd8Var7 = yc8Var.x;
                ul.g(dd8Var7.o1.b());
                dd8Var7.C0();
                yc8 yc8Var8 = dd8Var7.T0;
                if (yc8Var8 != null) {
                    yc8Var8.a();
                    return;
                }
                return;
            case 8:
                dd8 dd8Var8 = yc8Var.x;
                dd8Var8.N0(false);
                yc8 yc8Var9 = dd8Var8.T0;
                if (yc8Var9 != null) {
                    yc8Var9.a();
                    return;
                }
                return;
            case 9:
                dd8 dd8Var9 = yc8Var.x;
                cd8 cd8Var = dd8Var9.o1;
                cd8Var.a.translated = false;
                heb hebVar = qh7.s1(dd8Var9.c2).O1().k;
                TL_stories.StoryItem storyItem = cd8Var.a;
                hebVar.k(storyItem.dialogId, storyItem);
                dd8Var9.Z();
                dd8Var9.W0(false);
                yc8 yc8Var10 = dd8Var9.T0;
                if (yc8Var10 != null) {
                    yc8Var10.a();
                    return;
                }
                return;
            case 10:
                dd8 dd8Var10 = yc8Var.x;
                cd8 cd8Var2 = dd8Var10.o1;
                cd8Var2.a.translated = true;
                dd8Var10.Z();
                zc8 zc8Var = dd8Var10.q1;
                if (zc8Var != null) {
                    dkb dkbVar = ((ujb) zc8Var).d;
                    dkbVar.Z0 = true;
                    dkbVar.U();
                }
                heb hebVar2 = qh7.s1(dd8Var10.c2).O1().k;
                TL_stories.StoryItem storyItem2 = cd8Var2.a;
                hebVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                pc8 pc8Var = new pc8(yc8Var, (byte) 0);
                tcc tccVar = qh7.s1(dd8Var10.c2).l4;
                TL_stories.StoryItem storyItem3 = cd8Var2.a;
                bu buVar = new bu(pc8Var, currentTimeMillis, (byte) 24);
                HashSet hashSet = tccVar.L;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String C0 = jbc.C0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, C0)) {
                        buVar.run();
                    } else if (hashSet.contains(obj)) {
                        buVar.run();
                    } else {
                        hashSet.add(obj);
                        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                        tL_messages_translateText.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        tL_messages_translateText.text.add(tL_textWithEntities);
                        tL_messages_translateText.to_lang = tcc.E(C0);
                        tccVar.getConnectionsManager().sendRequest(tL_messages_translateText, new po0(tccVar, storyItem3, C0, obj, buVar, tL_textWithEntities, (byte) 6));
                    }
                }
                dd8Var10.W0(false);
                dd8Var10.H2 = true;
                dd8Var10.k0.E(true);
                yc8 yc8Var11 = dd8Var10.T0;
                if (yc8Var11 != null) {
                    yc8Var11.a();
                    return;
                }
                return;
            case 11:
                dd8 dd8Var11 = yc8Var.x;
                dd8Var11.G0();
                yc8 yc8Var12 = dd8Var11.T0;
                if (yc8Var12 != null) {
                    yc8Var12.a();
                    return;
                }
                return;
            case 12:
                dd8 dd8Var12 = yc8Var.x;
                ul.g(dd8Var12.o1.b());
                dd8Var12.C0();
                yc8 yc8Var13 = dd8Var12.T0;
                if (yc8Var13 != null) {
                    yc8Var13.a();
                    return;
                }
                return;
            case 13:
                dd8 dd8Var13 = yc8Var.x;
                dd8Var13.N0(false);
                yc8 yc8Var14 = dd8Var13.T0;
                if (yc8Var14 != null) {
                    yc8Var14.a();
                    return;
                }
                return;
            case 14:
                ne6 ne6Var = ne6.N;
                if (ne6Var != null) {
                    ne6Var.H();
                }
                yc8 yc8Var15 = yc8Var.x.T0;
                if (yc8Var15 != null) {
                    yc8Var15.a();
                    return;
                }
                return;
            default:
                yc8Var.x.e3.b();
                return;
        }
    }
}
