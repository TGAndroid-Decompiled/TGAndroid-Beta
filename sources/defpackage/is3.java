package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
public final class is3 {
    public static final hs3 c = new hs3(null, 0, null, true);
    public final int a;
    public int b = -1;

    public is3(int i) {
        this.a = i;
        try {
            kq7.w1(i).U1().b();
        } catch (Exception unused) {
        }
    }

    public final void a(hs3 hs3Var, String str, gs3 gs3Var) {
        b();
        boolean z = hs3Var.d;
        TL_aicompose.AiComposeTone aiComposeTone = hs3Var.c;
        if (!z && aiComposeTone == null && hs3Var.e == null) {
            an.h3(new bg3(gs3Var, (byte) 18));
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ?? tLMethod = new TLMethod();
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        tLMethod.text = tL_textWithEntities;
        String str2 = hs3Var.e;
        if (str2 != null) {
            tLMethod.translate_to_lang = str2;
        } else if (hs3Var.d) {
            tLMethod.tone = TL_aicompose.InputAiComposeTone.fromDefault("voice");
        } else {
            tLMethod.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
        }
        boolean[] zArr = new boolean[1];
        an.i3(new p33(this, zArr, gs3Var, (byte) 8), 25000L);
        this.b = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new oc((byte) 0), new fs3(this, zArr, currentTimeMillis, gs3Var));
    }

    public final void b() {
        if (this.b >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.b, true);
            this.b = -1;
        }
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = kq7.w1(this.a).U1().b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj;
            if (aiComposeTone != null && !TextUtils.isEmpty(aiComposeTone.title)) {
                arrayList.add(new hs3(aiComposeTone.title, aiComposeTone.emoji_id, aiComposeTone, false));
            }
        }
        return arrayList;
    }
}
