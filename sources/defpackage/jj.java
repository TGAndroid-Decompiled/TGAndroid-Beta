package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class jj extends z6f {
    public final byte e;
    public Object f;

    public jj(Object obj, byte b) {
        super("@stickers", (oke) null);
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
                ek5 ek5Var = ((ck5) this.f).d;
                i = ((e) ek5Var).currentAccount;
                mk7.w1(i).M3("stickers", ek5Var, 1, null);
                return;
            case 3:
                ((ya8) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 4:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                mk7.w1(StickersActivity.j0(stickersActivity)).M3("stickers", stickersActivity, 3, null);
                return;
            case 5:
                meb mebVar = (meb) this.f;
                mk7.w1(mebVar.a).M3(getURL(), mebVar.E1, 1, null);
                mebVar.dismiss();
                return;
            default:
                nm.g(getURL());
                v41.b0((f61) this.f).k(false).j();
                return;
        }
    }

    public jj(Object obj, String str, byte b) {
        super(str, (oke) null);
        this.e = b;
        this.f = obj;
    }

    public jj(String str, oke okeVar) {
        super(str, okeVar);
        this.e = (byte) 6;
    }

    public jj(String str, Object obj, byte b) {
        super(str, (oke) null);
        this.e = b;
        this.f = obj;
    }
}
