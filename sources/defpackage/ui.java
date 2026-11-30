package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;
public final class ui extends xac {
    public final byte e;
    public Object f;

    public ui(Object obj, byte b) {
        super("@stickers", (hpb) null);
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
                le5 le5Var = ((je5) this.f).d;
                i = ((e) le5Var).currentAccount;
                ce7.s1(i).H3("stickers", le5Var, 1, null);
                return;
            case 2:
                ((k28) this.f).a.dismissCurrentDialog();
                super.onClick(view);
                return;
            case 3:
                StickersActivity stickersActivity = (StickersActivity) this.f;
                ce7.s1(StickersActivity.Z(stickersActivity)).H3("stickers", stickersActivity, 3, null);
                return;
            case 4:
                i7b i7bVar = (i7b) this.f;
                ce7.s1(i7bVar.a).H3(getURL(), i7bVar.F1, 1, null);
                i7bVar.dismiss();
                return;
            default:
                gl.g(getURL());
                e31.b0((o41) this.f).k(false).j();
                return;
        }
    }

    public ui(byte b, Object obj, String str) {
        super(str, (hpb) null);
        this.e = b;
        this.f = obj;
    }

    public ui(String str, hpb hpbVar) {
        super(str, hpbVar);
        this.e = (byte) 5;
    }

    public ui(String str, e eVar) {
        super(str, (hpb) null);
        this.e = (byte) 0;
        this.f = eVar;
    }
}
