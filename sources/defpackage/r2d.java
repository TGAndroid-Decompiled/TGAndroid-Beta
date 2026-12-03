package defpackage;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class r2d implements ac9 {
    public final byte a;
    public final Object b;

    public r2d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s2d s2dVar = (s2d) obj;
                String M0 = qf6.M0(2131753723, null);
                StringBuilder l = a10.l(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                l.append(qf6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(wtb.w0(null, wtb.B8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = s2dVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                s2dVar.n = strArr[i];
                s2dVar.E("", true);
                return;
            default:
                uj4 uj4Var = (uj4) obj;
                if (view instanceof oka) {
                    uj4Var.e(i, view, ((oka) view).getMessage(), 0);
                    return;
                } else if (view instanceof rka) {
                    uj4Var.e(i, view, ((rka) view).getMessage(), 0);
                    return;
                } else if (view instanceof kka) {
                    uj4Var.e(i, view, ((kka) view).getMessage(), 0);
                    return;
                } else if (view instanceof ty2) {
                    uj4Var.e(i, view, ((ty2) view).getMessageObject(), 0);
                    return;
                } else if (view instanceof nh3) {
                    uj4Var.e(i, view, ((nh3) view).getMessage(), 0);
                    return;
                } else {
                    return;
                }
        }
    }
}
