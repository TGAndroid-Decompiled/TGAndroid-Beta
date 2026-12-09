package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class pj extends wgc {
    public final byte e;
    public Object f;

    public pj(Object obj, byte b) {
        super("@stickers", (fvb) null);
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
                aj5 aj5Var = ((yi5) this.f).d;
                i = ((e) aj5Var).currentAccount;
                xi7.s1(i).I3("stickers", aj5Var, 1, null);
                return;
            case 2:
                ((h88) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                xi7.s1(StickersActivity.b0(stickersActivity)).I3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                fdb fdbVar = (fdb) this.f;
                xi7.s1(fdbVar.a).I3(getURL(), fdbVar.B1, 1, null);
                fdbVar.dismiss();
                return;
            default:
                bm.g(getURL());
                m41.b0((w51) this.f).k(false).j();
                return;
        }
    }

    public pj(Object obj, String str, byte b) {
        super(str, (fvb) null);
        this.e = b;
        this.f = obj;
    }

    public pj(String str, fvb fvbVar) {
        super(str, fvbVar);
        this.e = (byte) 5;
    }

    public pj(String str, e eVar) {
        super(str, (fvb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
