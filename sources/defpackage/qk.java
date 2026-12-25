package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class qk extends csc {
    public final byte e;
    public Object f;

    public qk(Object obj, byte b) {
        super("@stickers", (v5c) null);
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
                up5 up5Var = ((sp5) this.f).d;
                i = ((e) up5Var).currentAccount;
                cq7.w1(i).N3("stickers", up5Var, 1, null);
                return;
            case 2:
                ((hg8) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                cq7.w1(StickersActivity.i0(stickersActivity)).N3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                jnb jnbVar = (jnb) this.f;
                cq7.w1(jnbVar.a).N3(getURL(), jnbVar.E1, 1, null);
                jnbVar.dismiss();
                return;
            default:
                cn.g(getURL());
                b61.b0((l71) this.f).k(false).j();
                return;
        }
    }

    public qk(byte b, Object obj, String str) {
        super(str, (v5c) null);
        this.e = b;
        this.f = obj;
    }

    public qk(String str, v5c v5cVar) {
        super(str, v5cVar);
        this.e = (byte) 5;
    }

    public qk(String str, e eVar) {
        super(str, (v5c) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
