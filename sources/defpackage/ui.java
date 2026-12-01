package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class ui extends ldc {
    public final byte e;
    public Object f;

    public ui(Object obj, byte b) {
        super("@stickers", (wrb) null);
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
                ((v48) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                fg7.s1(StickersActivity.b0(stickersActivity)).H3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                u9b u9bVar = (u9b) this.f;
                fg7.s1(u9bVar.a).H3(getURL(), u9bVar.B1, 1, null);
                u9bVar.dismiss();
                return;
            default:
                gl.g(getURL());
                p31.b0((z41) this.f).k(false).j();
                return;
        }
    }

    public ui(Object obj, String str, byte b) {
        super(str, (wrb) null);
        this.e = b;
        this.f = obj;
    }

    public ui(String str, wrb wrbVar) {
        super(str, wrbVar);
        this.e = (byte) 5;
    }

    public ui(String str, e eVar) {
        super(str, (wrb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
