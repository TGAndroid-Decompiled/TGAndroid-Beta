package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class vm8 implements View.OnClickListener {
    public final byte a;
    public final an8 b;

    public vm8(an8 an8Var, byte b) {
        this.a = b;
        this.b = an8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        an8 an8Var = this.b;
        switch (b) {
            case 0:
                fn8 fn8Var = an8Var.x;
                mpb mpbVar = fn8Var.s1.b;
                if (mpbVar != null) {
                    mpbVar.a();
                    fn8Var.b1();
                }
                an8 an8Var2 = fn8Var.X0;
                if (an8Var2 != null) {
                    an8Var2.a();
                    return;
                }
                return;
            case 1:
                fn8 fn8Var2 = an8Var.x;
                fn8Var2.o0();
                an8 an8Var3 = fn8Var2.X0;
                if (an8Var3 != null) {
                    an8Var3.a();
                    return;
                }
                return;
            case 2:
                an8Var.x.h3.b();
                return;
            case 3:
                fn8 fn8Var3 = an8Var.x;
                q57.e0(fn8Var3.g2).S1(fn8Var3.f1);
                fn8Var3.w1.l0(fn8Var3.f1, true, false);
                an8 an8Var4 = fn8Var3.X0;
                if (an8Var4 != null) {
                    an8Var4.a();
                    return;
                }
                return;
            case 4:
                fn8 fn8Var4 = an8Var.x;
                fn8Var4.U0(fn8Var4.f1);
                an8 an8Var5 = fn8Var4.X0;
                if (an8Var5 != null) {
                    an8Var5.a();
                    return;
                }
                return;
            case 5:
                fn8 fn8Var5 = an8Var.x;
                fn8Var5.U0(fn8Var5.f1);
                an8 an8Var6 = fn8Var5.X0;
                if (an8Var6 != null) {
                    an8Var6.a();
                    return;
                }
                return;
            case 6:
                fn8 fn8Var6 = an8Var.x;
                fn8Var6.G0();
                an8 an8Var7 = fn8Var6.X0;
                if (an8Var7 != null) {
                    an8Var7.a();
                    return;
                }
                return;
            case 7:
                fn8 fn8Var7 = an8Var.x;
                an.g(fn8Var7.s1.b());
                fn8Var7.C0();
                an8 an8Var8 = fn8Var7.X0;
                if (an8Var8 != null) {
                    an8Var8.a();
                    return;
                }
                return;
            case 8:
                fn8 fn8Var8 = an8Var.x;
                fn8Var8.N0(false);
                an8 an8Var9 = fn8Var8.X0;
                if (an8Var9 != null) {
                    an8Var9.a();
                    return;
                }
                return;
            case 9:
                fn8 fn8Var9 = an8Var.x;
                en8 en8Var = fn8Var9.s1;
                en8Var.a.translated = false;
                ypb ypbVar = kq7.w1(fn8Var9.g2).S1().k;
                TL_stories.StoryItem storyItem = en8Var.a;
                ypbVar.k(storyItem.dialogId, storyItem);
                fn8Var9.Z();
                fn8Var9.W0(false);
                an8 an8Var10 = fn8Var9.X0;
                if (an8Var10 != null) {
                    an8Var10.a();
                    return;
                }
                return;
            case 10:
                fn8 fn8Var10 = an8Var.x;
                en8 en8Var2 = fn8Var10.s1;
                en8Var2.a.translated = true;
                fn8Var10.Z();
                bn8 bn8Var = fn8Var10.u1;
                if (bn8Var != null) {
                    ewb ewbVar = ((vvb) bn8Var).d;
                    ewbVar.c1 = true;
                    ewbVar.U();
                }
                ypb ypbVar2 = kq7.w1(fn8Var10.g2).S1().k;
                TL_stories.StoryItem storyItem2 = en8Var2.a;
                ypbVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                rm8 rm8Var = new rm8(an8Var, (byte) 0);
                l9e l9eVar = kq7.w1(fn8Var10.g2).o4;
                TL_stories.StoryItem storyItem3 = en8Var2.a;
                hv hvVar = new hv(rm8Var, currentTimeMillis, (byte) 25);
                HashSet hashSet = l9eVar.P;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String D0 = a8e.D0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, D0)) {
                        hvVar.run();
                    } else if (hashSet.contains(obj)) {
                        hvVar.run();
                    } else {
                        hashSet.add(obj);
                        ecd ecdVar = new ecd();
                        ecdVar.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        ecdVar.text.add(tL_textWithEntities);
                        ecdVar.to_lang = l9e.F(D0);
                        l9eVar.getConnectionsManager().sendRequest(ecdVar, new hq0(l9eVar, storyItem3, D0, obj, hvVar, tL_textWithEntities, (byte) 7));
                    }
                }
                fn8Var10.W0(false);
                fn8Var10.L2 = true;
                fn8Var10.o0.E(true);
                an8 an8Var11 = fn8Var10.X0;
                if (an8Var11 != null) {
                    an8Var11.a();
                    return;
                }
                return;
            case 11:
                fn8 fn8Var11 = an8Var.x;
                fn8Var11.G0();
                an8 an8Var12 = fn8Var11.X0;
                if (an8Var12 != null) {
                    an8Var12.a();
                    return;
                }
                return;
            case 12:
                fn8 fn8Var12 = an8Var.x;
                an.g(fn8Var12.s1.b());
                fn8Var12.C0();
                an8 an8Var13 = fn8Var12.X0;
                if (an8Var13 != null) {
                    an8Var13.a();
                    return;
                }
                return;
            case 13:
                fn8 fn8Var13 = an8Var.x;
                fn8Var13.N0(false);
                an8 an8Var14 = fn8Var13.X0;
                if (an8Var14 != null) {
                    an8Var14.a();
                    return;
                }
                return;
            case 14:
                ym6 ym6Var = ym6.Q;
                if (ym6Var != null) {
                    ym6Var.H();
                }
                an8 an8Var15 = an8Var.x.X0;
                if (an8Var15 != null) {
                    an8Var15.a();
                    return;
                }
                return;
            default:
                an8Var.x.i3.b();
                return;
        }
    }
}
