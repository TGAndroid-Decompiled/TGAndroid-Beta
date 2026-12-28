package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class jj extends h3f {
    public final byte e;
    public Object f;

    public jj(Object obj, byte b) {
        super("@stickers", (she) null);
        this.e = b;
        this.f = obj;
    }

    @Override
    public final void onClick(View view) {
        int i;
        switch (this.e) {
            case 0:
                ((AlertDialog$Builder) this.f).a.M0.run();
                super.onClick(view);
                return;
            case 1:
                ((e) this.f).dismissCurrentDialog();
                super.onClick(view);
                return;
            case 2:
                ck5 ck5Var = ((ak5) this.f).d;
                i = ((e) ck5Var).currentAccount;
                gj7.w1(i).O3("stickers", ck5Var, 1, null);
                return;
            case 3:
                ((g98) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 4:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                gj7.w1(StickersActivity.j0(stickersActivity)).O3("stickers", stickersActivity, 3, null);
                return;
            case 5:
                tcb tcbVar = (tcb) this.f;
                gj7.w1(tcbVar.a).O3(getURL(), tcbVar.E1, 1, null);
                tcbVar.dismiss();
                return;
            default:
                nm.g(getURL());
                u41.b0((e61) this.f).k(false).j();
                return;
        }
    }

    public jj(Object obj, String str, byte b) {
        super(str, (she) null);
        this.e = b;
        this.f = obj;
    }

    public jj(String str, she sheVar) {
        super(str, sheVar);
        this.e = (byte) 6;
    }

    public jj(String str, Object obj, byte b) {
        super(str, (she) null);
        this.e = b;
        this.f = obj;
    }
}
