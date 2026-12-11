package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class oj extends kgc {
    public final byte e;
    public Object f;

    public oj(Object obj, byte b) {
        super("@stickers", (bvb) null);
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
                zi5 zi5Var = ((xi5) this.f).d;
                i = ((e) zi5Var).currentAccount;
                li7.s1(i).I3("stickers", zi5Var, 1, null);
                return;
            case 2:
                ((x78) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                li7.s1(StickersActivity.c0(stickersActivity)).I3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                adb adbVar = (adb) this.f;
                li7.s1(adbVar.a).I3(getURL(), adbVar.B1, 1, null);
                adbVar.dismiss();
                return;
            default:
                am.g(getURL());
                m41.b0((w51) this.f).k(false).j();
                return;
        }
    }

    public oj(Object obj, String str, byte b) {
        super(str, (bvb) null);
        this.e = b;
        this.f = obj;
    }

    public oj(String str, bvb bvbVar) {
        super(str, bvbVar);
        this.e = (byte) 5;
    }

    public oj(String str, e eVar) {
        super(str, (bvb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
