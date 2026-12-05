package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class mc8 implements View.OnClickListener {
    public final byte a;
    public final rc8 b;

    public mc8(rc8 rc8Var, byte b) {
        this.a = b;
        this.b = rc8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        rc8 rc8Var = this.b;
        switch (b) {
            case 0:
                wc8 wc8Var = rc8Var.x;
                ldb ldbVar = wc8Var.I1.b;
                if (ldbVar != null) {
                    ldbVar.a();
                    wc8Var.j1();
                }
                rc8 rc8Var2 = wc8Var.n1;
                if (rc8Var2 != null) {
                    rc8Var2.a();
                    return;
                }
                return;
            case 1:
                wc8 wc8Var2 = rc8Var.x;
                wc8Var2.w0();
                rc8 rc8Var3 = wc8Var2.n1;
                if (rc8Var3 != null) {
                    rc8Var3.a();
                    return;
                }
                return;
            case 2:
                rc8Var.x.x3.b();
                return;
            case 3:
                wc8 wc8Var3 = rc8Var.x;
                sw6.d0(wc8Var3.w2).R1(wc8Var3.v1);
                wc8Var3.M1.l0(wc8Var3.v1, true, false);
                rc8 rc8Var4 = wc8Var3.n1;
                if (rc8Var4 != null) {
                    rc8Var4.a();
                    return;
                }
                return;
            case 4:
                wc8 wc8Var4 = rc8Var.x;
                wc8Var4.c1(wc8Var4.v1);
                rc8 rc8Var5 = wc8Var4.n1;
                if (rc8Var5 != null) {
                    rc8Var5.a();
                    return;
                }
                return;
            case 5:
                wc8 wc8Var5 = rc8Var.x;
                wc8Var5.c1(wc8Var5.v1);
                rc8 rc8Var6 = wc8Var5.n1;
                if (rc8Var6 != null) {
                    rc8Var6.a();
                    return;
                }
                return;
            case 6:
                wc8 wc8Var6 = rc8Var.x;
                wc8Var6.O0();
                rc8 rc8Var7 = wc8Var6.n1;
                if (rc8Var7 != null) {
                    rc8Var7.a();
                    return;
                }
                return;
            case 7:
                wc8 wc8Var7 = rc8Var.x;
                pl.g(wc8Var7.I1.b());
                wc8Var7.K0();
                rc8 rc8Var8 = wc8Var7.n1;
                if (rc8Var8 != null) {
                    rc8Var8.a();
                    return;
                }
                return;
            case 8:
                wc8 wc8Var8 = rc8Var.x;
                wc8Var8.V0(false);
                rc8 rc8Var9 = wc8Var8.n1;
                if (rc8Var9 != null) {
                    rc8Var9.a();
                    return;
                }
                return;
            case 9:
                wc8 wc8Var9 = rc8Var.x;
                vc8 vc8Var = wc8Var9.I1;
                vc8Var.a.translated = false;
                ydb ydbVar = kh7.s1(wc8Var9.w2).O1().k;
                TL_stories.StoryItem storyItem = vc8Var.a;
                ydbVar.k(storyItem.dialogId, storyItem);
                wc8Var9.h0();
                wc8Var9.e1(false);
                rc8 rc8Var10 = wc8Var9.n1;
                if (rc8Var10 != null) {
                    rc8Var10.a();
                    return;
                }
                return;
            case 10:
                wc8 wc8Var10 = rc8Var.x;
                vc8 vc8Var2 = wc8Var10.I1;
                vc8Var2.a.translated = true;
                wc8Var10.h0();
                sc8 sc8Var = wc8Var10.K1;
                if (sc8Var != null) {
                    ujb ujbVar = ((ljb) sc8Var).d;
                    ujbVar.Z0 = true;
                    ujbVar.U();
                }
                ydb ydbVar2 = kh7.s1(wc8Var10.w2).O1().k;
                TL_stories.StoryItem storyItem2 = vc8Var2.a;
                ydbVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                ic8 ic8Var = new ic8(rc8Var, (byte) 0);
                ncc nccVar = kh7.s1(wc8Var10.w2).l4;
                TL_stories.StoryItem storyItem3 = vc8Var2.a;
                wt wtVar = new wt(ic8Var, currentTimeMillis, (byte) 24);
                HashSet hashSet = nccVar.L;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String C0 = dbc.C0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, C0)) {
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
                        tL_messages_translateText.to_lang = ncc.E(C0);
                        nccVar.getConnectionsManager().sendRequest(tL_messages_translateText, new ko0(nccVar, storyItem3, C0, obj, wtVar, tL_textWithEntities, (byte) 6));
                    }
                }
                wc8Var10.e1(false);
                wc8Var10.b3 = true;
                wc8Var10.E0.E(true);
                rc8 rc8Var11 = wc8Var10.n1;
                if (rc8Var11 != null) {
                    rc8Var11.a();
                    return;
                }
                return;
            case 11:
                wc8 wc8Var11 = rc8Var.x;
                wc8Var11.O0();
                rc8 rc8Var12 = wc8Var11.n1;
                if (rc8Var12 != null) {
                    rc8Var12.a();
                    return;
                }
                return;
            case 12:
                wc8 wc8Var12 = rc8Var.x;
                pl.g(wc8Var12.I1.b());
                wc8Var12.K0();
                rc8 rc8Var13 = wc8Var12.n1;
                if (rc8Var13 != null) {
                    rc8Var13.a();
                    return;
                }
                return;
            case 13:
                wc8 wc8Var13 = rc8Var.x;
                wc8Var13.V0(false);
                rc8 rc8Var14 = wc8Var13.n1;
                if (rc8Var14 != null) {
                    rc8Var14.a();
                    return;
                }
                return;
            case 14:
                ie6 ie6Var = ie6.N;
                if (ie6Var != null) {
                    ie6Var.H();
                }
                rc8 rc8Var15 = rc8Var.x.n1;
                if (rc8Var15 != null) {
                    rc8Var15.a();
                    return;
                }
                return;
            default:
                rc8Var.x.y3.b();
                return;
        }
    }
}
