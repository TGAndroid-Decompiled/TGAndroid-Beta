package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class cj extends gec {
    public final byte e;
    public Object f;

    public cj(Object obj, byte b) {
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
                hh5 hh5Var = ((fh5) this.f).d;
                i = ((e) hh5Var).currentAccount;
                zg7.s1(i).G3("stickers", hh5Var, 1, null);
                return;
            case 2:
                ((l58) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                zg7.s1(StickersActivity.b0(stickersActivity)).G3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                nab nabVar = (nab) this.f;
                zg7.s1(nabVar.a).G3(getURL(), nabVar.B1, 1, null);
                nabVar.dismiss();
                return;
            default:
                ol.g(getURL());
                b41.b0((l51) this.f).k(false).j();
                return;
        }
    }

    public cj(Object obj, String str, byte b) {
        super(str, (psb) null);
        this.e = b;
        this.f = obj;
    }

    public cj(String str, psb psbVar) {
        super(str, psbVar);
        this.e = (byte) 5;
    }

    public cj(String str, e eVar) {
        super(str, (psb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
