package defpackage;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class n4d implements qd9 {
    public final byte a;
    public final Object b;

    public n4d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o4d o4dVar = (o4d) obj;
                String M0 = fg6.M0(2131753723, null);
                StringBuilder l = f10.l(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                l.append(fg6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(svb.x0(null, svb.B8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = o4dVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                o4dVar.n = strArr[i];
                o4dVar.E("", true);
                return;
            default:
                gk4 gk4Var = (gk4) obj;
                if (view instanceof hma) {
                    gk4Var.e(i, view, ((hma) view).getMessage(), 0);
                    return;
                } else if (view instanceof kma) {
                    gk4Var.e(i, view, ((kma) view).getMessage(), 0);
                    return;
                } else if (view instanceof cma) {
                    gk4Var.e(i, view, ((cma) view).getMessage(), 0);
                    return;
                } else if (view instanceof xy2) {
                    gk4Var.e(i, view, ((xy2) view).getMessageObject(), 0);
                    return;
                } else if (view instanceof sh3) {
                    gk4Var.e(i, view, ((sh3) view).getMessage(), 0);
                    return;
                } else {
                    return;
                }
        }
    }
}
