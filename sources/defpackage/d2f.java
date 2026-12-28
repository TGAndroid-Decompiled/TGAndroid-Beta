package defpackage;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.WallpapersListActivity;
public final class d2f implements ye9 {
    public final byte a;
    public final Object b;

    public d2f(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void f(int i, View view) {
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
                ttf ttfVar = (ttf) obj;
                String M0 = ki6.M0(2131753692, null);
                StringBuilder l = h50.l(M0, " ");
                String[] strArr = WallpapersListActivity.n0;
                l.append(ki6.M0(WallpapersListActivity.o0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(aje.v0(null, aje.v8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = ttfVar.I;
                wallpapersListActivity.N.setSearchFieldCaption(spannableString);
                wallpapersListActivity.N.setSearchFieldHint(null);
                wallpapersListActivity.N.P("", true);
                ttfVar.n = strArr[i];
                ttfVar.E("", true);
                return;
        }
    }
}
