package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class cj extends fec {
    public final byte e;
    public Object f;

    public cj(Object obj, byte b) {
        super("@stickers", (osb) null);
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
                gh5 gh5Var = ((eh5) this.f).d;
                i = ((e) gh5Var).currentAccount;
                yg7.s1(i).G3("stickers", gh5Var, 1, null);
                return;
            case 2:
                ((k58) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                yg7.s1(StickersActivity.b0(stickersActivity)).G3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                mab mabVar = (mab) this.f;
                yg7.s1(mabVar.a).G3(getURL(), mabVar.B1, 1, null);
                mabVar.dismiss();
                return;
            default:
                ol.g(getURL());
                b41.b0((l51) this.f).k(false).j();
                return;
        }
    }

    public cj(Object obj, String str, byte b) {
        super(str, (osb) null);
        this.e = b;
        this.f = obj;
    }

    public cj(String str, osb osbVar) {
        super(str, osbVar);
        this.e = (byte) 5;
    }

    public cj(String str, e eVar) {
        super(str, (osb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
