package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class qk extends ltc {
    public final byte e;
    public Object f;

    public qk(Object obj, byte b) {
        super("@stickers", (c7c) null);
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
                yp5 yp5Var = ((wp5) this.f).d;
                i = ((e) yp5Var).currentAccount;
                pq7.v1(i).M3("stickers", yp5Var, 1, null);
                return;
            case 2:
                ((hh8) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                pq7.v1(StickersActivity.i0(stickersActivity)).M3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                iob iobVar = (iob) this.f;
                pq7.v1(iobVar.a).M3(getURL(), iobVar.E1, 1, null);
                iobVar.dismiss();
                return;
            default:
                cn.g(getURL());
                d61.b0((n71) this.f).k(false).j();
                return;
        }
    }

    public qk(byte b, Object obj, String str) {
        super(str, (c7c) null);
        this.e = b;
        this.f = obj;
    }

    public qk(String str, c7c c7cVar) {
        super(str, c7cVar);
        this.e = (byte) 5;
    }

    public qk(String str, e eVar) {
        super(str, (c7c) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
