package defpackage;

import android.view.View;
import java.util.regex.Pattern;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class lj extends eff {
    public final byte e;
    public Object f;

    public lj(Object obj, byte b) {
        super("@stickers", (qte) null);
        this.e = b;
        this.f = obj;
    }

    @Override
    public final void onClick(View view) {
        int i;
        switch (this.e) {
            case 0:
                ((AlertDialog$Builder) this.f).a.M0.run();
                super.onClick(view);
                return;
            case 1:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                return;
            case 2:
                h04 h04Var = (h04) this.f;
                l04 l04Var = h04Var.y;
                Pattern pattern = l04.O1;
                gg7 w1 = gg7.w1(l04Var.a);
                String url = getURL();
                l04 l04Var2 = h04Var.y;
                w1.M3(url, l04Var2.l1, 1, null);
                l04Var2.B0();
                l04Var2.dismiss();
                return;
            case 3:
                ch5 ch5Var = (ch5) ((st) this.f).e;
                i = ((e) ch5Var).currentAccount;
                gg7.w1(i).M3("stickers", ch5Var, 1, null);
                return;
            case 4:
                ((x68) ((uv5) this.f).b).dismissCurrentDialog();
                super.onClick(view);
                return;
            case 5:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                gg7.w1(StickersActivity.i0(stickersActivity)).M3("stickers", stickersActivity, 3, null);
                return;
            case 6:
                l7b l7bVar = (l7b) this.f;
                gg7.w1(l7bVar.a).M3(getURL(), l7bVar.E1, 1, null);
                l7bVar.dismiss();
                return;
            default:
                pm.g(getURL());
                j41.b0((t51) this.f).k(false).j();
                return;
        }
    }

    public lj(Object obj, String str, byte b) {
        super(str, (qte) null);
        this.e = b;
        this.f = obj;
    }

    public lj(String str, qte qteVar) {
        super(str, qteVar);
        this.e = (byte) 7;
    }

    public lj(String str, Object obj, byte b) {
        super(str, (qte) null);
        this.e = b;
        this.f = obj;
    }
}
