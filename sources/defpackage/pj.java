package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class pj extends kic {
    public final byte e;
    public Object f;

    public pj(Object obj, byte b) {
        super("@stickers", (vwb) null);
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
                wj5 wj5Var = ((uj5) this.f).d;
                i = ((e) wj5Var).currentAccount;
                lj7.s1(i).I3("stickers", wj5Var, 1, null);
                return;
            case 2:
                ((c98) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                lj7.s1(StickersActivity.c0(stickersActivity)).I3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                peb pebVar = (peb) this.f;
                lj7.s1(pebVar.a).I3(getURL(), pebVar.B1, 1, null);
                pebVar.dismiss();
                return;
            default:
                bm.g(getURL());
                m41.b0((w51) this.f).k(false).j();
                return;
        }
    }

    public pj(Object obj, String str, byte b) {
        super(str, (vwb) null);
        this.e = b;
        this.f = obj;
    }

    public pj(String str, vwb vwbVar) {
        super(str, vwbVar);
        this.e = (byte) 5;
    }

    public pj(String str, e eVar) {
        super(str, (vwb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
