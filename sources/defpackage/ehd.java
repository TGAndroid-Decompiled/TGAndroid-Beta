package defpackage;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class ehd implements pm9 {
    public final byte a;
    public final Object b;

    public ehd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((WallpapersListActivity) obj).L0(i);
                return;
            default:
                ohd ohdVar = (ohd) obj;
                String M0 = on6.M0(2131753724, null);
                StringBuilder l = y40.l(M0, " ");
                String[] strArr = WallpapersListActivity.n0;
                l.append(on6.M0(WallpapersListActivity.o0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(l.toString());
                spannableString.setSpan(new ForegroundColorSpan(j6c.v0(null, j6c.v8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = ohdVar.I;
                wallpapersListActivity.N.setSearchFieldCaption(spannableString);
                wallpapersListActivity.N.setSearchFieldHint(null);
                wallpapersListActivity.N.P("", true);
                ohdVar.n = strArr[i];
                ohdVar.E("", true);
                return;
        }
    }
}
