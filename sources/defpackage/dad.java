package defpackage;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import org.telegram.ui.WallpapersListActivity;
public final class dad implements ph9 {
    public final byte a;
    public final Object b;

    public dad(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void e(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((WallpapersListActivity) obj).E0(i);
                return;
            default:
                nad nadVar = (nad) obj;
                String M0 = wi6.M0(2131753724, null);
                StringBuilder m = o40.m(M0, " ");
                String[] strArr = WallpapersListActivity.k0;
                m.append(wi6.M0(WallpapersListActivity.l0[i], strArr[i]));
                SpannableString spannableString = new SpannableString(m.toString());
                spannableString.setSpan(new ForegroundColorSpan(p0c.v0(null, p0c.v8, false)), M0.length(), spannableString.length(), 33);
                WallpapersListActivity wallpapersListActivity = nadVar.F;
                wallpapersListActivity.K.setSearchFieldCaption(spannableString);
                wallpapersListActivity.K.setSearchFieldHint(null);
                wallpapersListActivity.K.P("", true);
                nadVar.n = strArr[i];
                nadVar.E("", true);
                return;
        }
    }
}
