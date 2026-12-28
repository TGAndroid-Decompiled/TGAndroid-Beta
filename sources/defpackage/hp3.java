package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hp3 {
    public static final gp3 c = new gp3(null, 0, null, true);
    public final int a;
    public int b = -1;

    public hp3(int i) {
        this.a = i;
        try {
            gj7.w1(i).U1().b();
        } catch (Exception unused) {
        }
    }

    public final void a(gp3 gp3Var, String str, fp3 fp3Var) {
        b();
        boolean z = gp3Var.d;
        lpb lpbVar = gp3Var.c;
        if (!z && lpbVar == null && gp3Var.e == null) {
            nm.h3(new ed3(fp3Var, (byte) 20));
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ?? tLMethod = new TLMethod();
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        tLMethod.text = tL_textWithEntities;
        String str2 = gp3Var.e;
        if (str2 != null) {
            tLMethod.translate_to_lang = str2;
        } else if (gp3Var.d) {
            ?? tLObject = new TLObject();
            tLObject.tone = "voice";
            tLMethod.tone = tLObject;
        } else {
            tLMethod.tone = ozh.b(lpbVar);
        }
        boolean[] zArr = new boolean[1];
        nm.i3(new u03(this, zArr, fp3Var, (byte) 8), 25000L);
        this.b = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new lc((byte) 0), new ep3(this, zArr, currentTimeMillis, fp3Var));
    }

    public final void b() {
        if (this.b >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.b, true);
            this.b = -1;
        }
    }

    public final ArrayList c() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = gj7.w1(this.a).U1().b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            lpb lpbVar = (lpb) obj;
            if (lpbVar != null && !TextUtils.isEmpty(lpbVar.title)) {
                arrayList.add(new gp3(lpbVar.title, lpbVar.emoji_id, lpbVar, false));
            }
        }
        return arrayList;
    }
}
