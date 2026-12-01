package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class ui extends jdc {
    public final byte e;
    public Object f;

    public ui(Object obj, byte b) {
        super("@stickers", (urb) null);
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
                ng5 ng5Var = ((lg5) this.f).d;
                i = ((e) ng5Var).currentAccount;
                fg7.s1(i).H3("stickers", ng5Var, 1, null);
                return;
            case 2:
                ((u48) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                fg7.s1(StickersActivity.a0(stickersActivity)).H3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                t9b t9bVar = (t9b) this.f;
                fg7.s1(t9bVar.a).H3(getURL(), t9bVar.B1, 1, null);
                t9bVar.dismiss();
                return;
            default:
                gl.g(getURL());
                p31.b0((z41) this.f).k(false).j();
                return;
        }
    }

    public ui(Object obj, String str, byte b) {
        super(str, (urb) null);
        this.e = b;
        this.f = obj;
    }

    public ui(String str, urb urbVar) {
        super(str, urbVar);
        this.e = (byte) 5;
    }

    public ui(String str, e eVar) {
        super(str, (urb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
