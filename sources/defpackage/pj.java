package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class pj extends oic {
    public final byte e;
    public Object f;

    public pj(Object obj, byte b) {
        super("@stickers", (zwb) null);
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
                zj5 zj5Var = ((xj5) this.f).d;
                i = ((e) zj5Var).currentAccount;
                oj7.s1(i).I3("stickers", zj5Var, 1, null);
                return;
            case 2:
                ((f98) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                oj7.s1(StickersActivity.c0(stickersActivity)).I3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                seb sebVar = (seb) this.f;
                oj7.s1(sebVar.a).I3(getURL(), sebVar.B1, 1, null);
                sebVar.dismiss();
                return;
            default:
                bm.g(getURL());
                m41.b0((w51) this.f).k(false).j();
                return;
        }
    }

    public pj(Object obj, String str, byte b) {
        super(str, (zwb) null);
        this.e = b;
        this.f = obj;
    }

    public pj(String str, zwb zwbVar) {
        super(str, zwbVar);
        this.e = (byte) 5;
    }

    public pj(String str, e eVar) {
        super(str, (zwb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
