package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import org.telegram.ui.ActionBar.e;
public final class ar7 implements Runnable {
    public final byte a;
    public final sca b;
    public final String c;

    public ar7(sca scaVar, String str, byte b) {
        this.a = b;
        this.b = scaVar;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.C(new e3g(this.c));
                return;
            case 1:
                sca scaVar = this.b;
                String str = this.c;
                String str2 = (String) scaVar.j().r4.Y1.g;
                if (TextUtils.isEmpty(str2)) {
                    str2 = "https://tonviewer.com/";
                } else if (!str2.endsWith("/")) {
                    str2 = str2.concat("/");
                }
                Context context = ((e) scaVar.b).getContext();
                j4h.w(context, str2 + Uri.encode(str), false);
                return;
            case 2:
                sca scaVar2 = this.b;
                String str3 = this.c;
                scaVar2.d();
                j4h.u(((e) scaVar2.b).getContext(), "https://fragment.com/username/".concat(str3));
                return;
            case 3:
                j4h.u(((e) this.b.b).getContext(), "tel:".concat(this.c));
                return;
            case 4:
                sca scaVar3 = this.b;
                pm.g(this.c);
                scaVar3.h().i(rf6.M0(2131746827, null)).j();
                return;
            case 5:
                j4h.u(((e) this.b.b).getContext(), "tel:".concat(this.c));
                return;
            default:
                sca scaVar4 = this.b;
                pm.g(this.c);
                scaVar4.h().i(rf6.M0(2131746827, null)).j();
                return;
        }
    }
}
