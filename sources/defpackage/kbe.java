package defpackage;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.WallpapersListActivity;
public final class kbe implements co9 {
    public final byte a;
    public final Object b;

    public kbe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void e(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((TwoStepVerificationActivity) obj).s0(i);
                return;
            case 1:
                ((WallpapersListActivity) obj).L0(i);
                return;
            default:
                j3f j3fVar = (j3f) obj;
                String M0 = qo6.M0(2131753692, null);
                StringBuilder l = w50.l(M0, " ");
                String[] strArr = WallpapersListActivity.n0;
                l.append(qo6.M0(WallpapersListActivity.o0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(ord.v0(null, ord.v8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = j3fVar.I;
                wallpapersListActivity.N.setSearchFieldCaption(spannableString);
                wallpapersListActivity.N.setSearchFieldHint(null);
                wallpapersListActivity.N.P("", true);
                j3fVar.n = strArr[i];
                j3fVar.E("", true);
                return;
        }
    }
}
