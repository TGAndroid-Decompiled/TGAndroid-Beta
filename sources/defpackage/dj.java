package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class dj extends gec {
    public final byte e;
    public Object f;

    public dj(Object obj, byte b) {
        super("@stickers", (psb) null);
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
                ih5 ih5Var = ((gh5) this.f).d;
                i = ((e) ih5Var).currentAccount;
                ah7.s1(i).I3("stickers", ih5Var, 1, null);
                return;
            case 2:
                ((l58) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                ah7.s1(StickersActivity.b0(stickersActivity)).I3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                nab nabVar = (nab) this.f;
                ah7.s1(nabVar.a).I3(getURL(), nabVar.B1, 1, null);
                nabVar.dismiss();
                return;
            default:
                pl.g(getURL());
                c41.b0((m51) this.f).k(false).j();
                return;
        }
    }

    public dj(Object obj, String str, byte b) {
        super(str, (psb) null);
        this.e = b;
        this.f = obj;
    }

    public dj(String str, psb psbVar) {
        super(str, psbVar);
        this.e = (byte) 5;
    }

    public dj(String str, e eVar) {
        super(str, (psb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
