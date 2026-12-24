package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class pj extends clc {
    public final byte e;
    public Object f;

    public pj(Object obj, byte b) {
        super("@stickers", (gzb) null);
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
                kk5 kk5Var = ((ik5) this.f).d;
                i = ((e) kk5Var).currentAccount;
                pk7.u1(i).K3("stickers", kk5Var, 1, null);
                return;
            case 2:
                ((ua8) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                pk7.u1(StickersActivity.b0(stickersActivity)).K3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                ngb ngbVar = (ngb) this.f;
                pk7.u1(ngbVar.a).K3(getURL(), ngbVar.B1, 1, null);
                ngbVar.dismiss();
                return;
            default:
                bm.g(getURL());
                j41.b0((t51) this.f).k(false).j();
                return;
        }
    }

    public pj(Object obj, String str, byte b) {
        super(str, (gzb) null);
        this.e = b;
        this.f = obj;
    }

    public pj(String str, gzb gzbVar) {
        super(str, gzbVar);
        this.e = (byte) 5;
    }

    public pj(String str, e eVar) {
        super(str, (gzb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
