package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class dj extends vfc {
    public final byte e;
    public Object f;

    public dj(Object obj, byte b) {
        super("@stickers", (cub) null);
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
                qh5 qh5Var = ((nh5) this.f).d;
                i = ((e) qh5Var).currentAccount;
                kh7.s1(i).I3("stickers", qh5Var, 1, null);
                return;
            case 2:
                ((v68) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                kh7.s1(StickersActivity.b0(stickersActivity)).I3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                zbb zbbVar = (zbb) this.f;
                kh7.s1(zbbVar.a).I3(getURL(), zbbVar.B1, 1, null);
                zbbVar.dismiss();
                return;
            default:
                pl.g(getURL());
                c41.b0((m51) this.f).k(false).j();
                return;
        }
    }

    public dj(Object obj, String str, byte b) {
        super(str, (cub) null);
        this.e = b;
        this.f = obj;
    }

    public dj(String str, cub cubVar) {
        super(str, cubVar);
        this.e = (byte) 5;
    }

    public dj(String str, e eVar) {
        super(str, (cub) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
