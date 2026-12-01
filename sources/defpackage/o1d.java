package defpackage;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class o1d implements eb9 {
    public final byte a;
    public final Object b;

    public o1d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p1d p1dVar = (p1d) obj;
                String M0 = ue6.M0(2131753723, null);
                StringBuilder l = m00.l(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                l.append(ue6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(zsb.w0(null, zsb.B8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = p1dVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                p1dVar.n = strArr[i];
                p1dVar.E("", true);
                return;
            default:
                zi4 zi4Var = (zi4) obj;
                if (view instanceof uja) {
                    zi4Var.e(i, view, ((uja) view).getMessage(), 0);
                    return;
                } else if (view instanceof xja) {
                    zi4Var.e(i, view, ((xja) view).getMessage(), 0);
                    return;
                } else if (view instanceof qja) {
                    zi4Var.e(i, view, ((qja) view).getMessage(), 0);
                    return;
                } else if (view instanceof zx2) {
                    zi4Var.e(i, view, ((zx2) view).getMessageObject(), 0);
                    return;
                } else if (view instanceof tg3) {
                    zi4Var.e(i, view, ((tg3) view).getMessage(), 0);
                    return;
                } else {
                    return;
                }
        }
    }
}
