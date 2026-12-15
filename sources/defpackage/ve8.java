package defpackage;

import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class ve8 implements View.OnClickListener {
    public final byte a;
    public final af8 b;

    public ve8(af8 af8Var, byte b) {
        this.a = b;
        this.b = af8Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        af8 af8Var = this.b;
        switch (b) {
            case 0:
                ff8 ff8Var = af8Var.x;
                bgb bgbVar = ff8Var.p1.b;
                if (bgbVar != null) {
                    bgbVar.a();
                    ff8Var.b1();
                }
                af8 af8Var2 = ff8Var.U0;
                if (af8Var2 != null) {
                    af8Var2.a();
                    return;
                }
                return;
            case 1:
                ff8 ff8Var2 = af8Var.x;
                ff8Var2.o0();
                af8 af8Var3 = ff8Var2.U0;
                if (af8Var3 != null) {
                    af8Var3.a();
                    return;
                }
                return;
            case 2:
                af8Var.x.e3.b();
                return;
            case 3:
                ff8 ff8Var3 = af8Var.x;
                qy6.d0(ff8Var3.d2).R1(ff8Var3.c1);
                ff8Var3.t1.l0(ff8Var3.c1, true, false);
                af8 af8Var4 = ff8Var3.U0;
                if (af8Var4 != null) {
                    af8Var4.a();
                    return;
                }
                return;
            case 4:
                ff8 ff8Var4 = af8Var.x;
                ff8Var4.U0(ff8Var4.c1);
                af8 af8Var5 = ff8Var4.U0;
                if (af8Var5 != null) {
                    af8Var5.a();
                    return;
                }
                return;
            case 5:
                ff8 ff8Var5 = af8Var.x;
                ff8Var5.U0(ff8Var5.c1);
                af8 af8Var6 = ff8Var5.U0;
                if (af8Var6 != null) {
                    af8Var6.a();
                    return;
                }
                return;
            case 6:
                ff8 ff8Var6 = af8Var.x;
                ff8Var6.G0();
                af8 af8Var7 = ff8Var6.U0;
                if (af8Var7 != null) {
                    af8Var7.a();
                    return;
                }
                return;
            case 7:
                ff8 ff8Var7 = af8Var.x;
                bm.g(ff8Var7.p1.b());
                ff8Var7.C0();
                af8 af8Var8 = ff8Var7.U0;
                if (af8Var8 != null) {
                    af8Var8.a();
                    return;
                }
                return;
            case 8:
                ff8 ff8Var8 = af8Var.x;
                ff8Var8.N0(false);
                af8 af8Var9 = ff8Var8.U0;
                if (af8Var9 != null) {
                    af8Var9.a();
                    return;
                }
                return;
            case 9:
                ff8 ff8Var9 = af8Var.x;
                ef8 ef8Var = ff8Var9.p1;
                ef8Var.a.translated = false;
                ngb ngbVar = mj7.s1(ff8Var9.d2).O1().k;
                TL_stories.StoryItem storyItem = ef8Var.a;
                ngbVar.k(storyItem.dialogId, storyItem);
                ff8Var9.Z();
                ff8Var9.W0(false);
                af8 af8Var10 = ff8Var9.U0;
                if (af8Var10 != null) {
                    af8Var10.a();
                    return;
                }
                return;
            case 10:
                ff8 ff8Var10 = af8Var.x;
                ef8 ef8Var2 = ff8Var10.p1;
                ef8Var2.a.translated = true;
                ff8Var10.Z();
                bf8 bf8Var = ff8Var10.r1;
                if (bf8Var != null) {
                    qmb qmbVar = ((hmb) bf8Var).d;
                    qmbVar.Z0 = true;
                    qmbVar.U();
                }
                ngb ngbVar2 = mj7.s1(ff8Var10.d2).O1().k;
                TL_stories.StoryItem storyItem2 = ef8Var2.a;
                ngbVar2.k(storyItem2.dialogId, storyItem2);
                long currentTimeMillis = System.currentTimeMillis();
                re8 re8Var = new re8(af8Var, (byte) 0);
                jfc jfcVar = mj7.s1(ff8Var10.d2).l4;
                TL_stories.StoryItem storyItem3 = ef8Var2.a;
                hu huVar = new hu(re8Var, currentTimeMillis, (byte) 24);
                HashSet hashSet = jfcVar.L;
                if (storyItem3 != null) {
                    Object obj = new Object();
                    String C0 = zdc.C0();
                    if (storyItem3.translatedText != null && TextUtils.equals(storyItem3.translatedLng, C0)) {
                        huVar.run();
                    } else if (hashSet.contains(obj)) {
                        huVar.run();
                    } else {
                        hashSet.add(obj);
                        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                        tL_messages_translateText.flags |= 2;
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        tL_textWithEntities.text = storyItem3.caption;
                        tL_textWithEntities.entities = storyItem3.entities;
                        tL_messages_translateText.text.add(tL_textWithEntities);
                        tL_messages_translateText.to_lang = jfc.E(C0);
                        jfcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new vo0(jfcVar, storyItem3, C0, obj, huVar, tL_textWithEntities, (byte) 6));
                    }
                }
                ff8Var10.W0(false);
                ff8Var10.I2 = true;
                ff8Var10.l0.E(true);
                af8 af8Var11 = ff8Var10.U0;
                if (af8Var11 != null) {
                    af8Var11.a();
                    return;
                }
                return;
            case 11:
                ff8 ff8Var11 = af8Var.x;
                ff8Var11.G0();
                af8 af8Var12 = ff8Var11.U0;
                if (af8Var12 != null) {
                    af8Var12.a();
                    return;
                }
                return;
            case 12:
                ff8 ff8Var12 = af8Var.x;
                bm.g(ff8Var12.p1.b());
                ff8Var12.C0();
                af8 af8Var13 = ff8Var12.U0;
                if (af8Var13 != null) {
                    af8Var13.a();
                    return;
                }
                return;
            case 13:
                ff8 ff8Var13 = af8Var.x;
                ff8Var13.N0(false);
                af8 af8Var14 = ff8Var13.U0;
                if (af8Var14 != null) {
                    af8Var14.a();
                    return;
                }
                return;
            case 14:
                qg6 qg6Var = qg6.N;
                if (qg6Var != null) {
                    qg6Var.H();
                }
                af8 af8Var15 = af8Var.x.U0;
                if (af8Var15 != null) {
                    af8Var15.a();
                    return;
                }
                return;
            default:
                af8Var.x.f3.b();
                return;
        }
    }
}
