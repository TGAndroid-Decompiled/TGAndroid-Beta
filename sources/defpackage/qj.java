package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class qj extends drc {
    public final byte e;
    public Object f;

    public qj(Object obj, byte b) {
        super("@stickers", (a5c) null);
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
                ro5 ro5Var = ((po5) this.f).d;
                i = ((e) ro5Var).currentAccount;
                ep7.s1(i).I3("stickers", ro5Var, 1, null);
                return;
            case 2:
                ((vf8) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                ep7.s1(StickersActivity.i0(stickersActivity)).I3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                lmb lmbVar = (lmb) this.f;
                ep7.s1(lmbVar.a).I3(getURL(), lmbVar.E1, 1, null);
                lmbVar.dismiss();
                return;
            default:
                cm.g(getURL());
                d51.b0((n61) this.f).k(false).j();
                return;
        }
    }

    public qj(byte b, Object obj, String str) {
        super(str, (a5c) null);
        this.e = b;
        this.f = obj;
    }

    public qj(String str, a5c a5cVar) {
        super(str, a5cVar);
        this.e = (byte) 5;
    }

    public qj(String str, e eVar) {
        super(str, (a5c) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
