package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class pj extends mic {
    public final byte e;
    public Object f;

    public pj(Object obj, byte b) {
        super("@stickers", (xwb) null);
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
                xj5 xj5Var = ((vj5) this.f).d;
                i = ((e) xj5Var).currentAccount;
                mj7.s1(i).I3("stickers", xj5Var, 1, null);
                return;
            case 2:
                ((d98) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                mj7.s1(StickersActivity.c0(stickersActivity)).I3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                qeb qebVar = (qeb) this.f;
                mj7.s1(qebVar.a).I3(getURL(), qebVar.B1, 1, null);
                qebVar.dismiss();
                return;
            default:
                bm.g(getURL());
                m41.b0((w51) this.f).k(false).j();
                return;
        }
    }

    public pj(Object obj, String str, byte b) {
        super(str, (xwb) null);
        this.e = b;
        this.f = obj;
    }

    public pj(String str, xwb xwbVar) {
        super(str, xwbVar);
        this.e = (byte) 5;
    }

    public pj(String str, e eVar) {
        super(str, (xwb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
