package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class vi extends ecc {
    public final byte e;
    public Object f;

    public vi(Object obj, byte b) {
        super("@stickers", (pqb) null);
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
                pf5 pf5Var = ((nf5) this.f).d;
                i = ((e) pf5Var).currentAccount;
                ef7.s1(i).H3("stickers", pf5Var, 1, null);
                return;
            case 2:
                ((r38) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                ef7.s1(StickersActivity.a0(stickersActivity)).H3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                p8b p8bVar = (p8b) this.f;
                ef7.s1(p8bVar.a).H3(getURL(), p8bVar.F1, 1, null);
                p8bVar.dismiss();
                return;
            default:
                hl.g(getURL());
                e31.b0((o41) this.f).k(false).j();
                return;
        }
    }

    public vi(Object obj, String str, byte b) {
        super(str, (pqb) null);
        this.e = b;
        this.f = obj;
    }

    public vi(String str, pqb pqbVar) {
        super(str, pqbVar);
        this.e = (byte) 5;
    }

    public vi(String str, e eVar) {
        super(str, (pqb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
