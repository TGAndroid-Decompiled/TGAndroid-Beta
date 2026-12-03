package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class db8 implements View.OnClickListener {
    public final byte a;
    public final ib8 b;

    public db8(ib8 ib8Var, byte b) {
        this.a = b;
        this.b = ib8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ib8 ib8Var = this.b;
        switch (b) {
            case 0:
                ob8 ob8Var = ib8Var.x;
                wbb wbbVar = ob8Var.I1.b;
                if (wbbVar != null) {
                    wbbVar.a();
                    ob8Var.j1();
                }
                ib8 ib8Var2 = ob8Var.n1;
                if (ib8Var2 != null) {
                    ib8Var2.a();
                    return;
                }
                return;
            case 1:
                ob8 ob8Var2 = ib8Var.x;
                ob8Var2.w0();
                ib8 ib8Var3 = ob8Var2.n1;
                if (ib8Var3 != null) {
                    ib8Var3.a();
                    return;
                }
                return;
            case 2:
                ib8Var.x.x3.b();
                return;
            case 3:
                ob8 ob8Var3 = ib8Var.x;
                iw6.d0(ob8Var3.w2).R1(ob8Var3.v1);
                ob8Var3.M1.l0(ob8Var3.v1, true, false);
                ib8 ib8Var4 = ob8Var3.n1;
                if (ib8Var4 != null) {
                    ib8Var4.a();
                    return;
                }
                return;
            case 4:
                ob8 ob8Var4 = ib8Var.x;
                ob8Var4.c1(ob8Var4.v1);
                ib8 ib8Var5 = ob8Var4.n1;
                if (ib8Var5 != null) {
                    ib8Var5.a();
                    return;
                }
                return;
            case 5:
                ob8 ob8Var5 = ib8Var.x;
                ob8Var5.c1(ob8Var5.v1);
                ib8 ib8Var6 = ob8Var5.n1;
                if (ib8Var6 != null) {
                    ib8Var6.a();
                    return;
                }
                return;
            case 6:
                ob8 ob8Var6 = ib8Var.x;
                ob8Var6.O0();
                ib8 ib8Var7 = ob8Var6.n1;
                if (ib8Var7 != null) {
                    ib8Var7.a();
                    return;
                }
                return;
            case 7:
                ob8 ob8Var7 = ib8Var.x;
                pl.g(ob8Var7.I1.b());
                ob8Var7.K0();
                ib8 ib8Var8 = ob8Var7.n1;
                if (ib8Var8 != null) {
                    ib8Var8.a();
                    return;
                }
                return;
            case 8:
                ob8 ob8Var8 = ib8Var.x;
                ob8Var8.V0(false);
                ib8 ib8Var9 = ob8Var8.n1;
                if (ib8Var9 != null) {
                    ib8Var9.a();
                    return;
                }
                return;
            case 9:
                ob8 ob8Var9 = ib8Var.x;
                nb8 nb8Var = ob8Var9.I1;
                nb8Var.a.translated = false;
                icb icbVar = ah7.s1(ob8Var9.w2).O1().k;
                TL_stories.StoryItem storyItem = nb8Var.a;
                icbVar.k(storyItem.dialogId, storyItem);
                ob8Var9.h0();
                ob8Var9.e1(false);
                ib8 ib8Var10 = ob8Var9.n1;
                if (ib8Var10 != null) {
                    ib8Var10.a();
                    return;
                }
                return;
            case 10:
                ob8 ob8Var10 = ib8Var.x;
                nb8 nb8Var2 = ob8Var10.I1;
                nb8Var2.a.translated = true;
                ob8Var10.h0();
                jb8 jb8Var = ob8Var10.K1;
                if (jb8Var != null) {
                    hib hibVar = ((yhb) jb8Var).d;
                    hibVar.Z0 = true;
                    hibVar.U();
                }
                icb icbVar2 = ah7.s1(ob8Var10.w2).O1().k;
                TL_stories.StoryItem storyItem2 = nb8Var2.a;
                icbVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                ya8 ya8Var = new ya8(ib8Var, (byte) 0);
                zac zacVar = ah7.s1(ob8Var10.w2).l4;
                TL_stories.StoryItem storyItem3 = nb8Var2.a;
                wt wtVar = new wt(ya8Var, currentTimeMillis, (byte) 24);
                HashSet hashSet = zacVar.K;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String B0 = p9c.B0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, B0)) {
                        wtVar.run();
                    } else if (hashSet.contains(obj)) {
                        wtVar.run();
                    } else {
                        hashSet.add(obj);
                        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                        tL_messages_translateText.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        tL_messages_translateText.text.add(tL_textWithEntities);
                        tL_messages_translateText.to_lang = zac.D(B0);
                        zacVar.getConnectionsManager().sendRequest(tL_messages_translateText, new ko0(zacVar, storyItem3, B0, obj, wtVar, tL_textWithEntities, (byte) 6));
                    }
                }
                ob8Var10.e1(false);
                ob8Var10.b3 = true;
                ob8Var10.E0.E(true);
                ib8 ib8Var11 = ob8Var10.n1;
                if (ib8Var11 != null) {
                    ib8Var11.a();
                    return;
                }
                return;
            case 11:
                ob8 ob8Var11 = ib8Var.x;
                ob8Var11.O0();
                ib8 ib8Var12 = ob8Var11.n1;
                if (ib8Var12 != null) {
                    ib8Var12.a();
                    return;
                }
                return;
            case 12:
                ob8 ob8Var12 = ib8Var.x;
                pl.g(ob8Var12.I1.b());
                ob8Var12.K0();
                ib8 ib8Var13 = ob8Var12.n1;
                if (ib8Var13 != null) {
                    ib8Var13.a();
                    return;
                }
                return;
            case 13:
                ob8 ob8Var13 = ib8Var.x;
                ob8Var13.V0(false);
                ib8 ib8Var14 = ob8Var13.n1;
                if (ib8Var14 != null) {
                    ib8Var14.a();
                    return;
                }
                return;
            case 14:
                yd6 yd6Var = yd6.N;
                if (yd6Var != null) {
                    yd6Var.H();
                }
                ib8 ib8Var15 = ib8Var.x.n1;
                if (ib8Var15 != null) {
                    ib8Var15.a();
                    return;
                }
                return;
            default:
                ib8Var.x.y3.b();
                return;
        }
    }
}
