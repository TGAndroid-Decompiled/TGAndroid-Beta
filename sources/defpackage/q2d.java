package defpackage;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class q2d implements zb9 {
    public final byte a;
    public final Object b;

    public q2d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                r2d r2dVar = (r2d) obj;
                String M0 = of6.M0(2131753723, null);
                StringBuilder l = z00.l(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                l.append(of6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(wtb.w0(null, wtb.B8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = r2dVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                r2dVar.n = strArr[i];
                r2dVar.E("", true);
                return;
            default:
                tj4 tj4Var = (tj4) obj;
                if (view instanceof nka) {
                    tj4Var.e(i, view, ((nka) view).getMessage(), 0);
                    return;
                } else if (view instanceof qka) {
                    tj4Var.e(i, view, ((qka) view).getMessage(), 0);
                    return;
                } else if (view instanceof jka) {
                    tj4Var.e(i, view, ((jka) view).getMessage(), 0);
                    return;
                } else if (view instanceof sy2) {
                    tj4Var.e(i, view, ((sy2) view).getMessageObject(), 0);
                    return;
                } else if (view instanceof mh3) {
                    tj4Var.e(i, view, ((mh3) view).getMessage(), 0);
                    return;
                } else {
                    return;
                }
        }
    }
}
