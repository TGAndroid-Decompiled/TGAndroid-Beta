package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class ui extends gdc {
    public final byte e;
    public Object f;

    public ui(Object obj, byte b) {
        super("@stickers", (rrb) null);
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
                mg5 mg5Var = ((kg5) this.f).d;
                i = ((e) mg5Var).currentAccount;
                fg7.s1(i).H3("stickers", mg5Var, 1, null);
                return;
            case 2:
                ((r48) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                fg7.s1(StickersActivity.a0(stickersActivity)).H3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                q9b q9bVar = (q9b) this.f;
                fg7.s1(q9bVar.a).H3(getURL(), q9bVar.B1, 1, null);
                q9bVar.dismiss();
                return;
            default:
                gl.g(getURL());
                p31.b0((z41) this.f).k(false).j();
                return;
        }
    }

    public ui(Object obj, String str, byte b) {
        super(str, (rrb) null);
        this.e = b;
        this.f = obj;
    }

    public ui(String str, rrb rrbVar) {
        super(str, rrbVar);
        this.e = (byte) 5;
    }

    public ui(String str, e eVar) {
        super(str, (rrb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
