package defpackage;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class r1d implements hb9 {
    public final byte a;
    public final Object b;

    public r1d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s1d s1dVar = (s1d) obj;
                String M0 = ve6.M0(2131753723, null);
                StringBuilder l = m00.l(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                l.append(ve6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(ctb.w0(null, ctb.B8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = s1dVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                s1dVar.n = strArr[i];
                s1dVar.E("", true);
                return;
            default:
                aj4 aj4Var = (aj4) obj;
                if (view instanceof xja) {
                    aj4Var.e(i, view, ((xja) view).getMessage(), 0);
                    return;
                } else if (view instanceof aka) {
                    aj4Var.e(i, view, ((aka) view).getMessage(), 0);
                    return;
                } else if (view instanceof tja) {
                    aj4Var.e(i, view, ((tja) view).getMessage(), 0);
                    return;
                } else if (view instanceof zx2) {
                    aj4Var.e(i, view, ((zx2) view).getMessageObject(), 0);
                    return;
                } else if (view instanceof tg3) {
                    aj4Var.e(i, view, ((tg3) view).getMessage(), 0);
                    return;
                } else {
                    return;
                }
        }
    }
}
