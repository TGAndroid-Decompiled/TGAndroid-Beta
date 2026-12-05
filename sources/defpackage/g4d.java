package defpackage;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class g4d implements hd9 {
    public final byte a;
    public final Object b;

    public g4d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                h4d h4dVar = (h4d) obj;
                String M0 = ag6.M0(2131753723, null);
                StringBuilder l = a10.l(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                l.append(ag6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(lvb.w0(null, lvb.B8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = h4dVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                h4dVar.n = strArr[i];
                h4dVar.E("", true);
                return;
            default:
                ek4 ek4Var = (ek4) obj;
                if (view instanceof vla) {
                    ek4Var.e(i, view, ((vla) view).getMessage(), 0);
                    return;
                } else if (view instanceof yla) {
                    ek4Var.e(i, view, ((yla) view).getMessage(), 0);
                    return;
                } else if (view instanceof qla) {
                    ek4Var.e(i, view, ((qla) view).getMessage(), 0);
                    return;
                } else if (view instanceof sy2) {
                    ek4Var.e(i, view, ((sy2) view).getMessageObject(), 0);
                    return;
                } else if (view instanceof mh3) {
                    ek4Var.e(i, view, ((mh3) view).getMessage(), 0);
                    return;
                } else {
                    return;
                }
        }
    }
}
