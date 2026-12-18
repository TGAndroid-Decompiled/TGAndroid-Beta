package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.PopupNotificationActivity;
public final class j38 implements Runnable {
    public final byte a;
    public final t38 b;
    public final ArrayList c;

    public j38(t38 t38Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = t38Var;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                t38 t38Var = this.b;
                t38Var.x = this.c;
                Intent intent = new Intent(a.b, PopupNotificationActivity.class);
                intent.putExtra("force", true);
                intent.putExtra("currentAccount", t38Var.currentAccount);
                intent.setFlags(268763140);
                a.b.startActivity(intent);
                a.b.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
                return;
            case 1:
                t38 t38Var2 = this.b;
                ArrayList arrayList = this.c;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    t38Var2.w.remove(arrayList.get(i));
                }
                v18.e().k(260, new Object[0]);
                return;
            case 2:
                t38 t38Var3 = this.b;
                ArrayList arrayList2 = this.c;
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    t38Var3.w.remove(arrayList2.get(i2));
                }
                v18.e().k(260, new Object[0]);
                return;
            case 3:
                t38 t38Var4 = this.b;
                ArrayList arrayList3 = this.c;
                int size3 = arrayList3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    t38Var4.w.remove(arrayList3.get(i3));
                }
                v18.e().k(260, new Object[0]);
                return;
            default:
                t38 t38Var5 = this.b;
                ArrayList arrayList4 = this.c;
                int size4 = arrayList4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    t38Var5.w.remove(arrayList4.get(i4));
                }
                v18.e().k(260, new Object[0]);
                return;
        }
    }
}
