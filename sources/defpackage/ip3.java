package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ip3 {
    public static final hp3 c = new hp3(null, 0, null, true);
    public final int a;
    public int b = -1;

    public ip3(int i) {
        this.a = i;
        try {
            mk7.w1(i).U1().b();
        } catch (Exception unused) {
        }
    }

    public final void a(hp3 hp3Var, String str, gp3 gp3Var) {
        b();
        boolean z = hp3Var.d;
        srb srbVar = hp3Var.c;
        if (!z && srbVar == null && hp3Var.e == null) {
            nm.h3(new fd3(gp3Var, (byte) 20));
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ?? tLMethod = new TLMethod();
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        tLMethod.text = tL_textWithEntities;
        String str2 = hp3Var.e;
        if (str2 != null) {
            tLMethod.translate_to_lang = str2;
        } else if (hp3Var.d) {
            ?? tLObject = new TLObject();
            tLObject.tone = "voice";
            tLMethod.tone = tLObject;
        } else {
            tLMethod.tone = e3i.b(srbVar);
        }
        boolean[] zArr = new boolean[1];
        nm.i3(new ex2(this, zArr, gp3Var, (byte) 9), 25000L);
        this.b = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new lc((byte) 0), new fp3(this, zArr, currentTimeMillis, gp3Var));
    }

    public final void b() {
        if (this.b >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.b, true);
            this.b = -1;
        }
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = mk7.w1(this.a).U1().b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            srb srbVar = (srb) obj;
            if (srbVar != null && !TextUtils.isEmpty(srbVar.title)) {
                arrayList.add(new hp3(srbVar.title, srbVar.emoji_id, srbVar, false));
            }
        }
        return arrayList;
    }
}
