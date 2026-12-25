package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tlgen.TLMethod_messages_composeMessageWithAI;
public final class ms3 {
    public static final ls3 c = new ls3(null, 0, null, true);
    public final int a;
    public int b = -1;

    public ms3(int i) {
        this.a = i;
        try {
            cq7.w1(i).U1().b();
        } catch (Exception unused) {
        }
    }

    public final void a(ls3 ls3Var, String str, ks3 ks3Var) {
        b();
        boolean z = ls3Var.d;
        TL_aicompose.AiComposeTone aiComposeTone = ls3Var.c;
        if (!z && aiComposeTone == null && ls3Var.e == null) {
            cn.g3(new hg3(ks3Var, (byte) 20));
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        TLMethod_messages_composeMessageWithAI tLMethod_messages_composeMessageWithAI = new TLMethod_messages_composeMessageWithAI();
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        tLMethod_messages_composeMessageWithAI.text = tL_textWithEntities;
        String str2 = ls3Var.e;
        if (str2 != null) {
            tLMethod_messages_composeMessageWithAI.translate_to_lang = str2;
        } else if (ls3Var.d) {
            tLMethod_messages_composeMessageWithAI.tone = TL_aicompose.InputAiComposeTone.fromDefault("voice");
        } else {
            tLMethod_messages_composeMessageWithAI.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
        }
        boolean[] zArr = new boolean[1];
        cn.h3(new v33(this, zArr, ks3Var, (byte) 8), 25000L);
        this.b = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_messages_composeMessageWithAI, new oc((byte) 0), new js3(this, zArr, currentTimeMillis, ks3Var));
    }

    public final void b() {
        if (this.b >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.b, true);
            this.b = -1;
        }
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = cq7.w1(this.a).U1().b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj;
            if (aiComposeTone != null && !TextUtils.isEmpty(aiComposeTone.title)) {
                arrayList.add(new ls3(aiComposeTone.title, aiComposeTone.emoji_id, aiComposeTone, false));
            }
        }
        return arrayList;
    }
}
