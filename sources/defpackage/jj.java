package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class jj extends cgc {
    public final byte e;
    public Object f;

    public jj(Object obj, byte b) {
        super("@stickers", (jub) null);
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
                wh5 wh5Var = ((th5) this.f).d;
                i = ((e) wh5Var).currentAccount;
                qh7.s1(i).I3("stickers", wh5Var, 1, null);
                return;
            case 2:
                ((c78) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                qh7.s1(StickersActivity.b0(stickersActivity)).I3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                icb icbVar = (icb) this.f;
                qh7.s1(icbVar.a).I3(getURL(), icbVar.B1, 1, null);
                icbVar.dismiss();
                return;
            default:
                ul.g(getURL());
                h41.b0((r51) this.f).k(false).j();
                return;
        }
    }

    public jj(Object obj, String str, byte b) {
        super(str, (jub) null);
        this.e = b;
        this.f = obj;
    }

    public jj(String str, jub jubVar) {
        super(str, jubVar);
        this.e = (byte) 5;
    }

    public jj(String str, e eVar) {
        super(str, (jub) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
