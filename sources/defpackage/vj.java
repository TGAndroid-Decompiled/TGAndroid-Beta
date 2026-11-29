package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class vj extends ibc {
    public final byte e;
    public Object f;

    public vj(Object obj, byte b) {
        super("@stickers", (spb) null);
        this.e = b;
        this.f = obj;
    }

    @Override
    public final void onClick(View view) {
        int i;
        switch (this.e) {
            case 0:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                return;
            case 1:
                gf5 gf5Var = ((ef5) this.f).d;
                i = ((e) gf5Var).currentAccount;
                ye7.t1(i).I3("stickers", gf5Var, 1, null);
                return;
            case 2:
                ((u28) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                ye7.t1(StickersActivity.b0(stickersActivity)).I3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                p7b p7bVar = (p7b) this.f;
                ye7.t1(p7bVar.a).I3(getURL(), p7bVar.F1, 1, null);
                p7bVar.dismiss();
                return;
            default:
                hm.g(getURL());
                d41.b0((n51) this.f).k(false).j();
                return;
        }
    }

    public vj(byte b, Object obj, String str) {
        super(str, (spb) null);
        this.e = b;
        this.f = obj;
    }

    public vj(String str, spb spbVar) {
        super(str, spbVar);
        this.e = (byte) 5;
    }

    public vj(String str, e eVar) {
        super(str, (spb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
