package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class j98 implements View.OnClickListener {
    public final byte a;
    public final o98 b;

    public j98(o98 o98Var, byte b) {
        this.a = b;
        this.b = o98Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        o98 o98Var = this.b;
        switch (b) {
            case 0:
                t98 t98Var = o98Var.x;
                y9b y9bVar = t98Var.E1.b;
                if (y9bVar != null) {
                    y9bVar.a();
                    t98Var.h1();
                }
                o98 o98Var2 = t98Var.j1;
                if (o98Var2 != null) {
                    o98Var2.a();
                    return;
                }
                return;
            case 1:
                t98 t98Var2 = o98Var.x;
                t98Var2.u0();
                o98 o98Var3 = t98Var2.j1;
                if (o98Var3 != null) {
                    o98Var3.a();
                    return;
                }
                return;
            case 2:
                o98Var.x.t3.b();
                return;
            case 3:
                t98 t98Var3 = o98Var.x;
                qu6.d0(t98Var3.s2).R1(t98Var3.r1);
                t98Var3.I1.l0(t98Var3.r1, true, false);
                o98 o98Var4 = t98Var3.j1;
                if (o98Var4 != null) {
                    o98Var4.a();
                    return;
                }
                return;
            case 4:
                t98 t98Var4 = o98Var.x;
                t98Var4.a1(t98Var4.r1);
                o98 o98Var5 = t98Var4.j1;
                if (o98Var5 != null) {
                    o98Var5.a();
                    return;
                }
                return;
            case 5:
                t98 t98Var5 = o98Var.x;
                t98Var5.a1(t98Var5.r1);
                o98 o98Var6 = t98Var5.j1;
                if (o98Var6 != null) {
                    o98Var6.a();
                    return;
                }
                return;
            case 6:
                t98 t98Var6 = o98Var.x;
                t98Var6.M0();
                o98 o98Var7 = t98Var6.j1;
                if (o98Var7 != null) {
                    o98Var7.a();
                    return;
                }
                return;
            case 7:
                t98 t98Var7 = o98Var.x;
                hl.g(t98Var7.E1.b());
                t98Var7.I0();
                o98 o98Var8 = t98Var7.j1;
                if (o98Var8 != null) {
                    o98Var8.a();
                    return;
                }
                return;
            case 8:
                t98 t98Var8 = o98Var.x;
                t98Var8.T0(false);
                o98 o98Var9 = t98Var8.j1;
                if (o98Var9 != null) {
                    o98Var9.a();
                    return;
                }
                return;
            case 9:
                t98 t98Var9 = o98Var.x;
                s98 s98Var = t98Var9.E1;
                s98Var.a.translated = false;
                kab kabVar = ef7.s1(t98Var9.s2).O1().k;
                TL_stories.StoryItem storyItem = s98Var.a;
                kabVar.k(storyItem.dialogId, storyItem);
                t98Var9.f0();
                t98Var9.c1(false);
                o98 o98Var10 = t98Var9.j1;
                if (o98Var10 != null) {
                    o98Var10.a();
                    return;
                }
                return;
            case 10:
                t98 t98Var10 = o98Var.x;
                s98 s98Var2 = t98Var10.E1;
                s98Var2.a.translated = true;
                t98Var10.f0();
                p98 p98Var = t98Var10.G1;
                if (p98Var != null) {
                    jgb jgbVar = ((agb) p98Var).d;
                    jgbVar.Z0 = true;
                    jgbVar.U();
                }
                kab kabVar2 = ef7.s1(t98Var10.s2).O1().k;
                TL_stories.StoryItem storyItem2 = s98Var2.a;
                kabVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                e98 e98Var = new e98(o98Var, (byte) 0);
                y8c y8cVar = ef7.s1(t98Var10.s2).j4;
                TL_stories.StoryItem storyItem3 = s98Var2.a;
                jt jtVar = new jt(e98Var, currentTimeMillis, (byte) 24);
                HashSet hashSet = y8cVar.K;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String H0 = p7c.H0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, H0)) {
                        jtVar.run();
                    } else if (hashSet.contains(obj)) {
                        jtVar.run();
                    } else {
                        hashSet.add(obj);
                        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                        tL_messages_translateText.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        tL_messages_translateText.text.add(tL_textWithEntities);
                        tL_messages_translateText.to_lang = y8c.D(H0);
                        y8cVar.getConnectionsManager().sendRequest(tL_messages_translateText, new mn0(y8cVar, storyItem3, H0, obj, jtVar, tL_textWithEntities, (byte) 6));
                    }
                }
                t98Var10.c1(false);
                t98Var10.X2 = true;
                t98Var10.A0.E(true);
                o98 o98Var11 = t98Var10.j1;
                if (o98Var11 != null) {
                    o98Var11.a();
                    return;
                }
                return;
            case 11:
                t98 t98Var11 = o98Var.x;
                t98Var11.M0();
                o98 o98Var12 = t98Var11.j1;
                if (o98Var12 != null) {
                    o98Var12.a();
                    return;
                }
                return;
            case 12:
                t98 t98Var12 = o98Var.x;
                hl.g(t98Var12.E1.b());
                t98Var12.I0();
                o98 o98Var13 = t98Var12.j1;
                if (o98Var13 != null) {
                    o98Var13.a();
                    return;
                }
                return;
            case 13:
                t98 t98Var13 = o98Var.x;
                t98Var13.T0(false);
                o98 o98Var14 = t98Var13.j1;
                if (o98Var14 != null) {
                    o98Var14.a();
                    return;
                }
                return;
            case 14:
                fc6 fc6Var = fc6.N;
                if (fc6Var != null) {
                    fc6Var.H();
                }
                o98 o98Var15 = o98Var.x.j1;
                if (o98Var15 != null) {
                    o98Var15.a();
                    return;
                }
                return;
            default:
                o98Var.x.u3.b();
                return;
        }
    }
}
