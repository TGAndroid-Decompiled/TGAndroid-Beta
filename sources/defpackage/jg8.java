package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class jg8 implements View.OnClickListener {
    public final byte a;
    public final og8 b;

    public jg8(og8 og8Var, byte b) {
        this.a = b;
        this.b = og8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        og8 og8Var = this.b;
        switch (b) {
            case 0:
                tg8 tg8Var = og8Var.x;
                wfb wfbVar = tg8Var.s1.b;
                if (wfbVar != null) {
                    wfbVar.a();
                    tg8Var.b1();
                }
                og8 og8Var2 = tg8Var.X0;
                if (og8Var2 != null) {
                    og8Var2.a();
                    return;
                }
                return;
            case 1:
                tg8 tg8Var2 = og8Var.x;
                tg8Var2.o0();
                og8 og8Var3 = tg8Var2.X0;
                if (og8Var3 != null) {
                    og8Var3.a();
                    return;
                }
                return;
            case 2:
                og8Var.x.h3.b();
                return;
            case 3:
                tg8 tg8Var3 = og8Var.x;
                zz6.e0(tg8Var3.g2).S1(tg8Var3.f1);
                tg8Var3.w1.l0(tg8Var3.f1, true, false);
                og8 og8Var4 = tg8Var3.X0;
                if (og8Var4 != null) {
                    og8Var4.a();
                    return;
                }
                return;
            case 4:
                tg8 tg8Var4 = og8Var.x;
                tg8Var4.U0(tg8Var4.f1);
                og8 og8Var5 = tg8Var4.X0;
                if (og8Var5 != null) {
                    og8Var5.a();
                    return;
                }
                return;
            case 5:
                tg8 tg8Var5 = og8Var.x;
                tg8Var5.U0(tg8Var5.f1);
                og8 og8Var6 = tg8Var5.X0;
                if (og8Var6 != null) {
                    og8Var6.a();
                    return;
                }
                return;
            case 6:
                tg8 tg8Var6 = og8Var.x;
                tg8Var6.G0();
                og8 og8Var7 = tg8Var6.X0;
                if (og8Var7 != null) {
                    og8Var7.a();
                    return;
                }
                return;
            case 7:
                tg8 tg8Var7 = og8Var.x;
                nm.g(tg8Var7.s1.b());
                tg8Var7.C0();
                og8 og8Var8 = tg8Var7.X0;
                if (og8Var8 != null) {
                    og8Var8.a();
                    return;
                }
                return;
            case 8:
                tg8 tg8Var8 = og8Var.x;
                tg8Var8.N0(false);
                og8 og8Var9 = tg8Var8.X0;
                if (og8Var9 != null) {
                    og8Var9.a();
                    return;
                }
                return;
            case 9:
                tg8 tg8Var9 = og8Var.x;
                sg8 sg8Var = tg8Var9.s1;
                sg8Var.a.translated = false;
                igb igbVar = mk7.w1(tg8Var9.g2).S1().k;
                TL_stories.StoryItem storyItem = sg8Var.a;
                igbVar.k(storyItem.dialogId, storyItem);
                tg8Var9.Z();
                tg8Var9.W0(false);
                og8 og8Var10 = tg8Var9.X0;
                if (og8Var10 != null) {
                    og8Var10.a();
                    return;
                }
                return;
            case 10:
                tg8 tg8Var10 = og8Var.x;
                sg8 sg8Var2 = tg8Var10.s1;
                sg8Var2.a.translated = true;
                tg8Var10.Z();
                pg8 pg8Var = tg8Var10.u1;
                if (pg8Var != null) {
                    lmb lmbVar = ((cmb) pg8Var).d;
                    lmbVar.c1 = true;
                    lmbVar.U();
                }
                igb igbVar2 = mk7.w1(tg8Var10.g2).S1().k;
                TL_stories.StoryItem storyItem2 = sg8Var2.a;
                igbVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                fg8 fg8Var = new fg8(og8Var, (byte) 0);
                x3f x3fVar = mk7.w1(tg8Var10.g2).o4;
                TL_stories.StoryItem storyItem3 = sg8Var2.a;
                tu tuVar = new tu(fg8Var, currentTimeMillis, (byte) 25);
                HashSet hashSet = x3fVar.T;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String E0 = h2f.E0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, E0)) {
                        tuVar.run();
                    } else if (hashSet.contains(obj)) {
                        tuVar.run();
                    } else {
                        hashSet.add(obj);
                        z6e z6eVar = new z6e();
                        z6eVar.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        z6eVar.text.add(tL_textWithEntities);
                        z6eVar.to_lang = x3f.J(E0);
                        x3fVar.getConnectionsManager().sendRequest(z6eVar, new ip0(x3fVar, storyItem3, E0, obj, tuVar, tL_textWithEntities, (byte) 7));
                    }
                }
                tg8Var10.W0(false);
                tg8Var10.L2 = true;
                tg8Var10.o0.E(true);
                og8 og8Var11 = tg8Var10.X0;
                if (og8Var11 != null) {
                    og8Var11.a();
                    return;
                }
                return;
            case 11:
                tg8 tg8Var11 = og8Var.x;
                tg8Var11.G0();
                og8 og8Var12 = tg8Var11.X0;
                if (og8Var12 != null) {
                    og8Var12.a();
                    return;
                }
                return;
            case 12:
                tg8 tg8Var12 = og8Var.x;
                nm.g(tg8Var12.s1.b());
                tg8Var12.C0();
                og8 og8Var13 = tg8Var12.X0;
                if (og8Var13 != null) {
                    og8Var13.a();
                    return;
                }
                return;
            case 13:
                tg8 tg8Var13 = og8Var.x;
                tg8Var13.N0(false);
                og8 og8Var14 = tg8Var13.X0;
                if (og8Var14 != null) {
                    og8Var14.a();
                    return;
                }
                return;
            case 14:
                wg6 wg6Var = wg6.Q;
                if (wg6Var != null) {
                    wg6Var.H();
                }
                og8 og8Var15 = og8Var.x.X0;
                if (og8Var15 != null) {
                    og8Var15.a();
                    return;
                }
                return;
            default:
                og8Var.x.i3.b();
                return;
        }
    }
}
