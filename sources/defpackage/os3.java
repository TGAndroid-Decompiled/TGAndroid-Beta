package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tlgen.TLMethod_messages_composeMessageWithAI;
public final class os3 {
    public static final ns3 c = new ns3(null, 0, null, true);
    public final int a;
    public int b = -1;

    public os3(int i) {
        this.a = i;
        try {
            pq7.v1(i).T1().b();
        } catch (Exception unused) {
        }
    }

    public final void a(ns3 ns3Var, String str, ms3 ms3Var) {
        b();
        boolean z = ns3Var.d;
        TL_aicompose.AiComposeTone aiComposeTone = ns3Var.c;
        if (!z && aiComposeTone == null && ns3Var.e == null) {
            cn.g3(new kg3(ms3Var, (byte) 19));
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        TLMethod_messages_composeMessageWithAI tLMethod_messages_composeMessageWithAI = new TLMethod_messages_composeMessageWithAI();
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        tLMethod_messages_composeMessageWithAI.text = tL_textWithEntities;
        String str2 = ns3Var.e;
        if (str2 != null) {
            tLMethod_messages_composeMessageWithAI.translate_to_lang = str2;
        } else if (ns3Var.d) {
            tLMethod_messages_composeMessageWithAI.tone = TL_aicompose.InputAiComposeTone.fromDefault("voice");
        } else {
            tLMethod_messages_composeMessageWithAI.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
        }
        boolean[] zArr = new boolean[1];
        cn.h3(new x33(this, zArr, ms3Var, (byte) 8), 25000L);
        this.b = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod_messages_composeMessageWithAI, new oc((byte) 0), new ls3(this, zArr, currentTimeMillis, ms3Var));
    }

    public final void b() {
        if (this.b >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.b, true);
            this.b = -1;
        }
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = pq7.v1(this.a).T1().b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj;
            if (aiComposeTone != null && !TextUtils.isEmpty(aiComposeTone.title)) {
                arrayList.add(new ns3(aiComposeTone.title, aiComposeTone.emoji_id, aiComposeTone, false));
            }
        }
        return arrayList;
    }
}
