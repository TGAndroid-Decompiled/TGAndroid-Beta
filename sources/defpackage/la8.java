package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class la8 implements View.OnClickListener {
    public final byte a;
    public final ra8 b;

    public la8(ra8 ra8Var, byte b) {
        this.a = b;
        this.b = ra8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ra8 ra8Var = this.b;
        switch (b) {
            case 0:
                xa8 xa8Var = ra8Var.x;
                cbb cbbVar = xa8Var.E1.b;
                if (cbbVar != null) {
                    cbbVar.a();
                    xa8Var.h1();
                }
                ra8 ra8Var2 = xa8Var.j1;
                if (ra8Var2 != null) {
                    ra8Var2.a();
                    return;
                }
                return;
            case 1:
                xa8 xa8Var2 = ra8Var.x;
                xa8Var2.u0();
                ra8 ra8Var3 = xa8Var2.j1;
                if (ra8Var3 != null) {
                    ra8Var3.a();
                    return;
                }
                return;
            case 2:
                ra8Var.x.t3.b();
                return;
            case 3:
                xa8 xa8Var3 = ra8Var.x;
                ov6.d0(xa8Var3.s2).R1(xa8Var3.r1);
                xa8Var3.I1.l0(xa8Var3.r1, true, false);
                ra8 ra8Var4 = xa8Var3.j1;
                if (ra8Var4 != null) {
                    ra8Var4.a();
                    return;
                }
                return;
            case 4:
                xa8 xa8Var4 = ra8Var.x;
                xa8Var4.a1(xa8Var4.r1);
                ra8 ra8Var5 = xa8Var4.j1;
                if (ra8Var5 != null) {
                    ra8Var5.a();
                    return;
                }
                return;
            case 5:
                xa8 xa8Var5 = ra8Var.x;
                xa8Var5.a1(xa8Var5.r1);
                ra8 ra8Var6 = xa8Var5.j1;
                if (ra8Var6 != null) {
                    ra8Var6.a();
                    return;
                }
                return;
            case 6:
                xa8 xa8Var6 = ra8Var.x;
                xa8Var6.M0();
                ra8 ra8Var7 = xa8Var6.j1;
                if (ra8Var7 != null) {
                    ra8Var7.a();
                    return;
                }
                return;
            case 7:
                xa8 xa8Var7 = ra8Var.x;
                gl.g(xa8Var7.E1.b());
                xa8Var7.I0();
                ra8 ra8Var8 = xa8Var7.j1;
                if (ra8Var8 != null) {
                    ra8Var8.a();
                    return;
                }
                return;
            case 8:
                xa8 xa8Var8 = ra8Var.x;
                xa8Var8.T0(false);
                ra8 ra8Var9 = xa8Var8.j1;
                if (ra8Var9 != null) {
                    ra8Var9.a();
                    return;
                }
                return;
            case 9:
                xa8 xa8Var9 = ra8Var.x;
                wa8 wa8Var = xa8Var9.E1;
                wa8Var.a.translated = false;
                obb obbVar = fg7.s1(xa8Var9.s2).O1().k;
                TL_stories.StoryItem storyItem = wa8Var.a;
                obbVar.k(storyItem.dialogId, storyItem);
                xa8Var9.f0();
                xa8Var9.c1(false);
                ra8 ra8Var10 = xa8Var9.j1;
                if (ra8Var10 != null) {
                    ra8Var10.a();
                    return;
                }
                return;
            case 10:
                xa8 xa8Var10 = ra8Var.x;
                wa8 wa8Var2 = xa8Var10.E1;
                wa8Var2.a.translated = true;
                xa8Var10.f0();
                sa8 sa8Var = xa8Var10.G1;
                if (sa8Var != null) {
                    nhb nhbVar = ((ehb) sa8Var).d;
                    nhbVar.Z0 = true;
                    nhbVar.U();
                }
                obb obbVar2 = fg7.s1(xa8Var10.s2).O1().k;
                TL_stories.StoryItem storyItem2 = wa8Var2.a;
                obbVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                ha8 ha8Var = new ha8(ra8Var, (byte) 0);
                dac dacVar = fg7.s1(xa8Var10.s2).j4;
                TL_stories.StoryItem storyItem3 = wa8Var2.a;
                ht htVar = new ht(ha8Var, currentTimeMillis, (byte) 24);
                HashSet hashSet = dacVar.K;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String B0 = u8c.B0();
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
                        tL_messages_translateText.to_lang = dac.D(B0);
                        dacVar.getConnectionsManager().sendRequest(tL_messages_translateText, new xn0(dacVar, storyItem3, B0, obj, htVar, tL_textWithEntities, (byte) 6));
                    }
                }
                xa8Var10.c1(false);
                xa8Var10.X2 = true;
                xa8Var10.A0.E(true);
                ra8 ra8Var11 = xa8Var10.j1;
                if (ra8Var11 != null) {
                    ra8Var11.a();
                    return;
                }
                return;
            case 11:
                xa8 xa8Var11 = ra8Var.x;
                xa8Var11.M0();
                ra8 ra8Var12 = xa8Var11.j1;
                if (ra8Var12 != null) {
                    ra8Var12.a();
                    return;
                }
                return;
            case 12:
                xa8 xa8Var12 = ra8Var.x;
                gl.g(xa8Var12.E1.b());
                xa8Var12.I0();
                ra8 ra8Var13 = xa8Var12.j1;
                if (ra8Var13 != null) {
                    ra8Var13.a();
                    return;
                }
                return;
            case 13:
                xa8 xa8Var13 = ra8Var.x;
                xa8Var13.T0(false);
                ra8 ra8Var14 = xa8Var13.j1;
                if (ra8Var14 != null) {
                    ra8Var14.a();
                    return;
                }
                return;
            case 14:
                dd6 dd6Var = dd6.N;
                if (dd6Var != null) {
                    dd6Var.H();
                }
                ra8 ra8Var15 = ra8Var.x.j1;
                if (ra8Var15 != null) {
                    ra8Var15.a();
                    return;
                }
                return;
            default:
                ra8Var.x.u3.b();
                return;
        }
    }
}
