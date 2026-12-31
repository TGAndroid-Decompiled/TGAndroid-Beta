package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sn3 {
    public static final rn3 c = new rn3(null, 0, null, true);
    public final int a;
    public int b = -1;

    public sn3(int i) {
        this.a = i;
        try {
            gg7.w1(i).U1().b();
        } catch (Exception unused) {
        }
    }

    public final void a(rn3 rn3Var, String str, qn3 qn3Var) {
        b();
        boolean z = rn3Var.d;
        ikb ikbVar = rn3Var.c;
        if (!z && ikbVar == null && rn3Var.e == null) {
            pm.h3(new qb3(qn3Var, (byte) 18));
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ?? tLMethod = new TLMethod();
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        tLMethod.text = tL_textWithEntities;
        String str2 = rn3Var.e;
        if (str2 != null) {
            tLMethod.translate_to_lang = str2;
        } else if (rn3Var.d) {
            ?? tLObject = new TLObject();
            tLObject.tone = "voice";
            tLMethod.tone = tLObject;
        } else {
            tLMethod.tone = kbi.b(ikbVar);
        }
        boolean[] zArr = new boolean[1];
        pm.i3(new ov2(this, zArr, qn3Var, (byte) 9), 25000L);
        this.b = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new mc((byte) 0), new pn3(this, zArr, currentTimeMillis, qn3Var));
    }

    public final void b() {
        if (this.b >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.b, true);
            this.b = -1;
        }
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = gg7.w1(this.a).U1().b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ikb ikbVar = (ikb) obj;
            if (ikbVar != null && !TextUtils.isEmpty(ikbVar.title)) {
                arrayList.add(new rn3(ikbVar.title, ikbVar.emoji_id, ikbVar, false));
            }
        }
        return arrayList;
    }
}
