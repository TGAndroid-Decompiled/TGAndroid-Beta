package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class na8 implements View.OnClickListener {
    public final byte a;
    public final sa8 b;

    public na8(sa8 sa8Var, byte b) {
        this.a = b;
        this.b = sa8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        sa8 sa8Var = this.b;
        switch (b) {
            case 0:
                ya8 ya8Var = sa8Var.x;
                dbb dbbVar = ya8Var.E1.b;
                if (dbbVar != null) {
                    dbbVar.a();
                    ya8Var.h1();
                }
                sa8 sa8Var2 = ya8Var.j1;
                if (sa8Var2 != null) {
                    sa8Var2.a();
                    return;
                }
                return;
            case 1:
                ya8 ya8Var2 = sa8Var.x;
                ya8Var2.u0();
                sa8 sa8Var3 = ya8Var2.j1;
                if (sa8Var3 != null) {
                    sa8Var3.a();
                    return;
                }
                return;
            case 2:
                sa8Var.x.t3.b();
                return;
            case 3:
                ya8 ya8Var3 = sa8Var.x;
                nv6.d0(ya8Var3.s2).R1(ya8Var3.r1);
                ya8Var3.I1.l0(ya8Var3.r1, true, false);
                sa8 sa8Var4 = ya8Var3.j1;
                if (sa8Var4 != null) {
                    sa8Var4.a();
                    return;
                }
                return;
            case 4:
                ya8 ya8Var4 = sa8Var.x;
                ya8Var4.a1(ya8Var4.r1);
                sa8 sa8Var5 = ya8Var4.j1;
                if (sa8Var5 != null) {
                    sa8Var5.a();
                    return;
                }
                return;
            case 5:
                ya8 ya8Var5 = sa8Var.x;
                ya8Var5.a1(ya8Var5.r1);
                sa8 sa8Var6 = ya8Var5.j1;
                if (sa8Var6 != null) {
                    sa8Var6.a();
                    return;
                }
                return;
            case 6:
                ya8 ya8Var6 = sa8Var.x;
                ya8Var6.M0();
                sa8 sa8Var7 = ya8Var6.j1;
                if (sa8Var7 != null) {
                    sa8Var7.a();
                    return;
                }
                return;
            case 7:
                ya8 ya8Var7 = sa8Var.x;
                gl.g(ya8Var7.E1.b());
                ya8Var7.I0();
                sa8 sa8Var8 = ya8Var7.j1;
                if (sa8Var8 != null) {
                    sa8Var8.a();
                    return;
                }
                return;
            case 8:
                ya8 ya8Var8 = sa8Var.x;
                ya8Var8.T0(false);
                sa8 sa8Var9 = ya8Var8.j1;
                if (sa8Var9 != null) {
                    sa8Var9.a();
                    return;
                }
                return;
            case 9:
                ya8 ya8Var9 = sa8Var.x;
                xa8 xa8Var = ya8Var9.E1;
                xa8Var.a.translated = false;
                qbb qbbVar = fg7.s1(ya8Var9.s2).O1().k;
                TL_stories.StoryItem storyItem = xa8Var.a;
                qbbVar.k(storyItem.dialogId, storyItem);
                ya8Var9.f0();
                ya8Var9.c1(false);
                sa8 sa8Var10 = ya8Var9.j1;
                if (sa8Var10 != null) {
                    sa8Var10.a();
                    return;
                }
                return;
            case 10:
                ya8 ya8Var10 = sa8Var.x;
                xa8 xa8Var2 = ya8Var10.E1;
                xa8Var2.a.translated = true;
                ya8Var10.f0();
                ta8 ta8Var = ya8Var10.G1;
                if (ta8Var != null) {
                    ohb ohbVar = ((fhb) ta8Var).d;
                    ohbVar.Z0 = true;
                    ohbVar.U();
                }
                qbb qbbVar2 = fg7.s1(ya8Var10.s2).O1().k;
                TL_stories.StoryItem storyItem2 = xa8Var2.a;
                qbbVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                ia8 ia8Var = new ia8(sa8Var, (byte) 0);
                gac gacVar = fg7.s1(ya8Var10.s2).j4;
                TL_stories.StoryItem storyItem3 = xa8Var2.a;
                ht htVar = new ht(ia8Var, currentTimeMillis, (byte) 24);
                HashSet hashSet = gacVar.K;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String B0 = w8c.B0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, B0)) {
                        htVar.run();
                    } else if (hashSet.contains(obj)) {
                        htVar.run();
                    } else {
                        hashSet.add(obj);
                        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                        tL_messages_translateText.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        tL_messages_translateText.text.add(tL_textWithEntities);
                        tL_messages_translateText.to_lang = gac.D(B0);
                        gacVar.getConnectionsManager().sendRequest(tL_messages_translateText, new xn0(gacVar, storyItem3, B0, obj, htVar, tL_textWithEntities, (byte) 6));
                    }
                }
                ya8Var10.c1(false);
                ya8Var10.X2 = true;
                ya8Var10.A0.E(true);
                sa8 sa8Var11 = ya8Var10.j1;
                if (sa8Var11 != null) {
                    sa8Var11.a();
                    return;
                }
                return;
            case 11:
                ya8 ya8Var11 = sa8Var.x;
                ya8Var11.M0();
                sa8 sa8Var12 = ya8Var11.j1;
                if (sa8Var12 != null) {
                    sa8Var12.a();
                    return;
                }
                return;
            case 12:
                ya8 ya8Var12 = sa8Var.x;
                gl.g(ya8Var12.E1.b());
                ya8Var12.I0();
                sa8 sa8Var13 = ya8Var12.j1;
                if (sa8Var13 != null) {
                    sa8Var13.a();
                    return;
                }
                return;
            case 13:
                ya8 ya8Var13 = sa8Var.x;
                ya8Var13.T0(false);
                sa8 sa8Var14 = ya8Var13.j1;
                if (sa8Var14 != null) {
                    sa8Var14.a();
                    return;
                }
                return;
            case 14:
                cd6 cd6Var = cd6.N;
                if (cd6Var != null) {
                    cd6Var.H();
                }
                sa8 sa8Var15 = sa8Var.x.j1;
                if (sa8Var15 != null) {
                    sa8Var15.a();
                    return;
                }
                return;
            default:
                sa8Var.x.u3.b();
                return;
        }
    }
}
