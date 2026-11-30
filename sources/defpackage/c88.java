package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class c88 implements View.OnClickListener {
    public final byte a;
    public final h88 b;

    public c88(h88 h88Var, byte b) {
        this.a = b;
        this.b = h88Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        h88 h88Var = this.b;
        switch (b) {
            case 0:
                m88 m88Var = h88Var.x;
                r8b r8bVar = m88Var.y1.b;
                if (r8bVar != null) {
                    r8bVar.a();
                    m88Var.h1();
                }
                h88 h88Var2 = m88Var.d1;
                if (h88Var2 != null) {
                    h88Var2.a();
                    return;
                }
                return;
            case 1:
                m88 m88Var2 = h88Var.x;
                m88Var2.u0();
                h88 h88Var3 = m88Var2.d1;
                if (h88Var3 != null) {
                    h88Var3.a();
                    return;
                }
                return;
            case 2:
                h88Var.x.n3.b();
                return;
            case 3:
                m88 m88Var3 = h88Var.x;
                ot6.d0(m88Var3.m2).R1(m88Var3.l1);
                m88Var3.C1.l0(m88Var3.l1, true, false);
                h88 h88Var4 = m88Var3.d1;
                if (h88Var4 != null) {
                    h88Var4.a();
                    return;
                }
                return;
            case 4:
                m88 m88Var4 = h88Var.x;
                m88Var4.a1(m88Var4.l1);
                h88 h88Var5 = m88Var4.d1;
                if (h88Var5 != null) {
                    h88Var5.a();
                    return;
                }
                return;
            case 5:
                m88 m88Var5 = h88Var.x;
                m88Var5.a1(m88Var5.l1);
                h88 h88Var6 = m88Var5.d1;
                if (h88Var6 != null) {
                    h88Var6.a();
                    return;
                }
                return;
            case 6:
                m88 m88Var6 = h88Var.x;
                m88Var6.M0();
                h88 h88Var7 = m88Var6.d1;
                if (h88Var7 != null) {
                    h88Var7.a();
                    return;
                }
                return;
            case 7:
                m88 m88Var7 = h88Var.x;
                gl.g(m88Var7.y1.b());
                m88Var7.I0();
                h88 h88Var8 = m88Var7.d1;
                if (h88Var8 != null) {
                    h88Var8.a();
                    return;
                }
                return;
            case 8:
                m88 m88Var8 = h88Var.x;
                m88Var8.T0(false);
                h88 h88Var9 = m88Var8.d1;
                if (h88Var9 != null) {
                    h88Var9.a();
                    return;
                }
                return;
            case 9:
                m88 m88Var9 = h88Var.x;
                l88 l88Var = m88Var9.y1;
                l88Var.a.translated = false;
                d9b d9bVar = ce7.s1(m88Var9.m2).O1().k;
                TL_stories.StoryItem storyItem = l88Var.a;
                d9bVar.k(storyItem.dialogId, storyItem);
                m88Var9.f0();
                m88Var9.c1(false);
                h88 h88Var10 = m88Var9.d1;
                if (h88Var10 != null) {
                    h88Var10.a();
                    return;
                }
                return;
            case 10:
                m88 m88Var10 = h88Var.x;
                l88 l88Var2 = m88Var10.y1;
                l88Var2.a.translated = true;
                m88Var10.f0();
                i88 i88Var = m88Var10.A1;
                if (i88Var != null) {
                    cfb cfbVar = ((teb) i88Var).d;
                    cfbVar.Z0 = true;
                    cfbVar.U();
                }
                d9b d9bVar2 = ce7.s1(m88Var10.m2).O1().k;
                TL_stories.StoryItem storyItem2 = l88Var2.a;
                d9bVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                x78 x78Var = new x78(h88Var, (byte) 0);
                r7c r7cVar = ce7.s1(m88Var10.m2).j4;
                TL_stories.StoryItem storyItem3 = l88Var2.a;
                jt jtVar = new jt(x78Var, currentTimeMillis, (byte) 24);
                HashSet hashSet = r7cVar.K;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String H0 = i6c.H0();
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
                        tL_messages_translateText.to_lang = r7c.D(H0);
                        r7cVar.getConnectionsManager().sendRequest(tL_messages_translateText, new mn0(r7cVar, storyItem3, H0, obj, jtVar, tL_textWithEntities, (byte) 6));
                    }
                }
                m88Var10.c1(false);
                m88Var10.R2 = true;
                m88Var10.u0.E(true);
                h88 h88Var11 = m88Var10.d1;
                if (h88Var11 != null) {
                    h88Var11.a();
                    return;
                }
                return;
            case 11:
                m88 m88Var11 = h88Var.x;
                m88Var11.M0();
                h88 h88Var12 = m88Var11.d1;
                if (h88Var12 != null) {
                    h88Var12.a();
                    return;
                }
                return;
            case 12:
                m88 m88Var12 = h88Var.x;
                gl.g(m88Var12.y1.b());
                m88Var12.I0();
                h88 h88Var13 = m88Var12.d1;
                if (h88Var13 != null) {
                    h88Var13.a();
                    return;
                }
                return;
            case 13:
                m88 m88Var13 = h88Var.x;
                m88Var13.T0(false);
                h88 h88Var14 = m88Var13.d1;
                if (h88Var14 != null) {
                    h88Var14.a();
                    return;
                }
                return;
            case 14:
                ab6 ab6Var = ab6.N;
                if (ab6Var != null) {
                    ab6Var.H();
                }
                h88 h88Var15 = h88Var.x.d1;
                if (h88Var15 != null) {
                    h88Var15.a();
                    return;
                }
                return;
            default:
                h88Var.x.o3.b();
                return;
        }
    }
}
