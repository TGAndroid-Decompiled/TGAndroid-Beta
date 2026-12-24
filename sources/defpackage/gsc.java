package defpackage;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.WallpapersListActivity;
public final class gsc implements io9 {
    public final byte a;
    public final Object b;

    public gsc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((TwoStepVerificationActivity) obj).r0(i);
                return;
            case 1:
                ((WallpapersListActivity) obj).L0(i);
                return;
            default:
                ckd ckdVar = (ckd) obj;
                String M0 = xo6.M0(2131753692, null);
                StringBuilder l = y50.l(M0, " ");
                String[] strArr = WallpapersListActivity.n0;
                l.append(xo6.M0(WallpapersListActivity.o0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(l8c.v0(null, l8c.v8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = ckdVar.I;
                wallpapersListActivity.N.setSearchFieldCaption(spannableString);
                wallpapersListActivity.N.setSearchFieldHint(null);
                wallpapersListActivity.N.P("", true);
                ckdVar.n = strArr[i];
                ckdVar.E("", true);
                return;
        }
    }
}
