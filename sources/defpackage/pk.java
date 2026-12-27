package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class pk extends pce {
    public final byte e;
    public Object f;

    public pk(Object obj, byte b) {
        super("@stickers", (gqd) null);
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
                pp5 pp5Var = ((np5) this.f).d;
                i = ((e) pp5Var).currentAccount;
                kq7.w1(i).O3("stickers", pp5Var, 1, null);
                return;
            case 2:
                ((ch8) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                kq7.w1(StickersActivity.j0(stickersActivity)).O3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                bob bobVar = (bob) this.f;
                kq7.w1(bobVar.a).O3(getURL(), bobVar.E1, 1, null);
                bobVar.dismiss();
                return;
            default:
                an.g(getURL());
                x51.b0((h71) this.f).k(false).j();
                return;
        }
    }

    public pk(byte b, Object obj, String str) {
        super(str, (gqd) null);
        this.e = b;
        this.f = obj;
    }

    public pk(String str, gqd gqdVar) {
        super(str, gqdVar);
        this.e = (byte) 5;
    }

    public pk(String str, e eVar) {
        super(str, (gqd) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
