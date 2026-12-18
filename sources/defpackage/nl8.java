package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class nl8 implements View.OnClickListener {
    public final byte a;
    public final sl8 b;

    public nl8(sl8 sl8Var, byte b) {
        this.a = b;
        this.b = sl8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sl8 sl8Var = this.b;
        switch (b) {
            case 0:
                xl8 xl8Var = sl8Var.x;
                unb unbVar = xl8Var.s1.b;
                if (unbVar != null) {
                    unbVar.a();
                    xl8Var.b1();
                }
                sl8 sl8Var2 = xl8Var.X0;
                if (sl8Var2 != null) {
                    sl8Var2.a();
                    return;
                }
                return;
            case 1:
                xl8 xl8Var2 = sl8Var.x;
                xl8Var2.o0();
                sl8 sl8Var3 = xl8Var2.X0;
                if (sl8Var3 != null) {
                    sl8Var3.a();
                    return;
                }
                return;
            case 2:
                sl8Var.x.h3.b();
                return;
            case 3:
                xl8 xl8Var3 = sl8Var.x;
                l47.d0(xl8Var3.g2).R1(xl8Var3.f1);
                xl8Var3.w1.l0(xl8Var3.f1, true, false);
                sl8 sl8Var4 = xl8Var3.X0;
                if (sl8Var4 != null) {
                    sl8Var4.a();
                    return;
                }
                return;
            case 4:
                xl8 xl8Var4 = sl8Var.x;
                xl8Var4.U0(xl8Var4.f1);
                sl8 sl8Var5 = xl8Var4.X0;
                if (sl8Var5 != null) {
                    sl8Var5.a();
                    return;
                }
                return;
            case 5:
                xl8 xl8Var5 = sl8Var.x;
                xl8Var5.U0(xl8Var5.f1);
                sl8 sl8Var6 = xl8Var5.X0;
                if (sl8Var6 != null) {
                    sl8Var6.a();
                    return;
                }
                return;
            case 6:
                xl8 xl8Var6 = sl8Var.x;
                xl8Var6.G0();
                sl8 sl8Var7 = xl8Var6.X0;
                if (sl8Var7 != null) {
                    sl8Var7.a();
                    return;
                }
                return;
            case 7:
                xl8 xl8Var7 = sl8Var.x;
                cm.g(xl8Var7.s1.b());
                xl8Var7.C0();
                sl8 sl8Var8 = xl8Var7.X0;
                if (sl8Var8 != null) {
                    sl8Var8.a();
                    return;
                }
                return;
            case 8:
                xl8 xl8Var8 = sl8Var.x;
                xl8Var8.N0(false);
                sl8 sl8Var9 = xl8Var8.X0;
                if (sl8Var9 != null) {
                    sl8Var9.a();
                    return;
                }
                return;
            case 9:
                xl8 xl8Var9 = sl8Var.x;
                wl8 wl8Var = xl8Var9.s1;
                wl8Var.a.translated = false;
                gob gobVar = ep7.s1(xl8Var9.g2).O1().k;
                TL_stories.StoryItem storyItem = wl8Var.a;
                gobVar.k(storyItem.dialogId, storyItem);
                xl8Var9.Z();
                xl8Var9.W0(false);
                sl8 sl8Var10 = xl8Var9.X0;
                if (sl8Var10 != null) {
                    sl8Var10.a();
                    return;
                }
                return;
            case 10:
                xl8 xl8Var10 = sl8Var.x;
                wl8 wl8Var2 = xl8Var10.s1;
                wl8Var2.a.translated = true;
                xl8Var10.Z();
                tl8 tl8Var = xl8Var10.u1;
                if (tl8Var != null) {
                    kub kubVar = ((bub) tl8Var).d;
                    kubVar.c1 = true;
                    kubVar.U();
                }
                gob gobVar2 = ep7.s1(xl8Var10.g2).O1().k;
                TL_stories.StoryItem storyItem2 = wl8Var2.a;
                gobVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                jl8 jl8Var = new jl8(sl8Var, (byte) 0);
                boc bocVar = ep7.s1(xl8Var10.g2).o4;
                TL_stories.StoryItem storyItem3 = wl8Var2.a;
                ju juVar = new ju(jl8Var, currentTimeMillis, (byte) 26);
                HashSet hashSet = bocVar.O;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String C0 = rmc.C0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, C0)) {
                        juVar.run();
                    } else if (hashSet.contains(obj)) {
                        juVar.run();
                    } else {
                        hashSet.add(obj);
                        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                        tL_messages_translateText.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        tL_messages_translateText.text.add(tL_textWithEntities);
                        tL_messages_translateText.to_lang = boc.E(C0);
                        bocVar.getConnectionsManager().sendRequest(tL_messages_translateText, new lp0(bocVar, storyItem3, C0, obj, juVar, tL_textWithEntities, (byte) 6));
                    }
                }
                xl8Var10.W0(false);
                xl8Var10.L2 = true;
                xl8Var10.o0.E(true);
                sl8 sl8Var11 = xl8Var10.X0;
                if (sl8Var11 != null) {
                    sl8Var11.a();
                    return;
                }
                return;
            case 11:
                xl8 xl8Var11 = sl8Var.x;
                xl8Var11.G0();
                sl8 sl8Var12 = xl8Var11.X0;
                if (sl8Var12 != null) {
                    sl8Var12.a();
                    return;
                }
                return;
            case 12:
                xl8 xl8Var12 = sl8Var.x;
                cm.g(xl8Var12.s1.b());
                xl8Var12.C0();
                sl8 sl8Var13 = xl8Var12.X0;
                if (sl8Var13 != null) {
                    sl8Var13.a();
                    return;
                }
                return;
            case 13:
                xl8 xl8Var13 = sl8Var.x;
                xl8Var13.N0(false);
                sl8 sl8Var14 = xl8Var13.X0;
                if (sl8Var14 != null) {
                    sl8Var14.a();
                    return;
                }
                return;
            case 14:
                wl6 wl6Var = wl6.Q;
                if (wl6Var != null) {
                    wl6Var.H();
                }
                sl8 sl8Var15 = sl8Var.x.X0;
                if (sl8Var15 != null) {
                    sl8Var15.a();
                    return;
                }
                return;
            default:
                sl8Var.x.i3.b();
                return;
        }
    }
}
