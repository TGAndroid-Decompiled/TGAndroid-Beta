package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ia8 implements View.OnClickListener {
    public final byte a;
    public final oa8 b;

    public ia8(oa8 oa8Var, byte b) {
        this.a = b;
        this.b = oa8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        oa8 oa8Var = this.b;
        switch (b) {
            case 0:
                ua8 ua8Var = oa8Var.x;
                zab zabVar = ua8Var.E1.b;
                if (zabVar != null) {
                    zabVar.a();
                    ua8Var.h1();
                }
                oa8 oa8Var2 = ua8Var.j1;
                if (oa8Var2 != null) {
                    oa8Var2.a();
                    return;
                }
                return;
            case 1:
                ua8 ua8Var2 = oa8Var.x;
                ua8Var2.u0();
                oa8 oa8Var3 = ua8Var2.j1;
                if (oa8Var3 != null) {
                    oa8Var3.a();
                    return;
                }
                return;
            case 2:
                oa8Var.x.t3.b();
                return;
            case 3:
                ua8 ua8Var3 = oa8Var.x;
                nv6.d0(ua8Var3.s2).R1(ua8Var3.r1);
                ua8Var3.I1.l0(ua8Var3.r1, true, false);
                oa8 oa8Var4 = ua8Var3.j1;
                if (oa8Var4 != null) {
                    oa8Var4.a();
                    return;
                }
                return;
            case 4:
                ua8 ua8Var4 = oa8Var.x;
                ua8Var4.a1(ua8Var4.r1);
                oa8 oa8Var5 = ua8Var4.j1;
                if (oa8Var5 != null) {
                    oa8Var5.a();
                    return;
                }
                return;
            case 5:
                ua8 ua8Var5 = oa8Var.x;
                ua8Var5.a1(ua8Var5.r1);
                oa8 oa8Var6 = ua8Var5.j1;
                if (oa8Var6 != null) {
                    oa8Var6.a();
                    return;
                }
                return;
            case 6:
                ua8 ua8Var6 = oa8Var.x;
                ua8Var6.M0();
                oa8 oa8Var7 = ua8Var6.j1;
                if (oa8Var7 != null) {
                    oa8Var7.a();
                    return;
                }
                return;
            case 7:
                ua8 ua8Var7 = oa8Var.x;
                gl.g(ua8Var7.E1.b());
                ua8Var7.I0();
                oa8 oa8Var8 = ua8Var7.j1;
                if (oa8Var8 != null) {
                    oa8Var8.a();
                    return;
                }
                return;
            case 8:
                ua8 ua8Var8 = oa8Var.x;
                ua8Var8.T0(false);
                oa8 oa8Var9 = ua8Var8.j1;
                if (oa8Var9 != null) {
                    oa8Var9.a();
                    return;
                }
                return;
            case 9:
                ua8 ua8Var9 = oa8Var.x;
                ta8 ta8Var = ua8Var9.E1;
                ta8Var.a.translated = false;
                mbb mbbVar = fg7.s1(ua8Var9.s2).O1().k;
                TL_stories.StoryItem storyItem = ta8Var.a;
                mbbVar.k(storyItem.dialogId, storyItem);
                ua8Var9.f0();
                ua8Var9.c1(false);
                oa8 oa8Var10 = ua8Var9.j1;
                if (oa8Var10 != null) {
                    oa8Var10.a();
                    return;
                }
                return;
            case 10:
                ua8 ua8Var10 = oa8Var.x;
                ta8 ta8Var2 = ua8Var10.E1;
                ta8Var2.a.translated = true;
                ua8Var10.f0();
                pa8 pa8Var = ua8Var10.G1;
                if (pa8Var != null) {
                    khb khbVar = ((bhb) pa8Var).d;
                    khbVar.Z0 = true;
                    khbVar.U();
                }
                mbb mbbVar2 = fg7.s1(ua8Var10.s2).O1().k;
                TL_stories.StoryItem storyItem2 = ta8Var2.a;
                mbbVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                ea8 ea8Var = new ea8(oa8Var, (byte) 0);
                aac aacVar = fg7.s1(ua8Var10.s2).j4;
                TL_stories.StoryItem storyItem3 = ta8Var2.a;
                ht htVar = new ht(ea8Var, currentTimeMillis, (byte) 24);
                HashSet hashSet = aacVar.K;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String B0 = r8c.B0();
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
                        tL_messages_translateText.to_lang = aac.D(B0);
                        aacVar.getConnectionsManager().sendRequest(tL_messages_translateText, new xn0(aacVar, storyItem3, B0, obj, htVar, tL_textWithEntities, (byte) 6));
                    }
                }
                ua8Var10.c1(false);
                ua8Var10.X2 = true;
                ua8Var10.A0.E(true);
                oa8 oa8Var11 = ua8Var10.j1;
                if (oa8Var11 != null) {
                    oa8Var11.a();
                    return;
                }
                return;
            case 11:
                ua8 ua8Var11 = oa8Var.x;
                ua8Var11.M0();
                oa8 oa8Var12 = ua8Var11.j1;
                if (oa8Var12 != null) {
                    oa8Var12.a();
                    return;
                }
                return;
            case 12:
                ua8 ua8Var12 = oa8Var.x;
                gl.g(ua8Var12.E1.b());
                ua8Var12.I0();
                oa8 oa8Var13 = ua8Var12.j1;
                if (oa8Var13 != null) {
                    oa8Var13.a();
                    return;
                }
                return;
            case 13:
                ua8 ua8Var13 = oa8Var.x;
                ua8Var13.T0(false);
                oa8 oa8Var14 = ua8Var13.j1;
                if (oa8Var14 != null) {
                    oa8Var14.a();
                    return;
                }
                return;
            case 14:
                cd6 cd6Var = cd6.N;
                if (cd6Var != null) {
                    cd6Var.H();
                }
                oa8 oa8Var15 = oa8Var.x.j1;
                if (oa8Var15 != null) {
                    oa8Var15.a();
                    return;
                }
                return;
            default:
                oa8Var.x.u3.b();
                return;
        }
    }
}
