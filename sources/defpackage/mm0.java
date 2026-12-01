package defpackage;

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class mm0 implements shc {
    public final byte a;

    public mm0(ki1 ki1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final void a(Object obj) {
        a87 messageObject;
        a87 messageObject2;
        int i;
        switch (this.a) {
            case 0:
                View view = (View) obj;
                if (view instanceof bb) {
                    ((bb) view).setChecked(false);
                    return;
                }
                return;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                return;
            case 2:
                Boolean bool = (Boolean) obj;
                return;
            case 3:
                ki1.e1((View) obj);
                return;
            case 4:
                View view2 = (View) obj;
                if ((view2 instanceof yc2) && (messageObject = ((yc2) view2).getMessageObject()) != null) {
                    messageObject.M1 = true;
                    return;
                }
                return;
            case 5:
                View view3 = (View) obj;
                if ((view3 instanceof yc2) && (messageObject2 = ((yc2) view3).getMessageObject()) != null) {
                    messageObject2.M1 = true;
                    messageObject2.H = true;
                    return;
                }
                return;
            case 6:
                View view4 = (View) obj;
                if (view4 instanceof m59) {
                    ((m59) view4).c.invalidate();
                    return;
                }
                return;
            case 7:
                View view5 = (View) obj;
                view5.setAlpha(1.0f);
                view5.setTranslationX(0.0f);
                view5.setTranslationY(0.0f);
                return;
            case 8:
                ((View) obj).setTranslationY(0.0f);
                return;
            case 9:
                ((th3) ((View) obj)).invalidate();
                return;
            case 10:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                return;
            case 11:
                View view6 = (View) obj;
                if (view6 instanceof sx0) {
                    ((sx0) view6).getTextView().invalidate();
                    return;
                } else {
                    view6.invalidate();
                    return;
                }
            case 12:
                ((View) obj).invalidate();
                return;
            case 13:
                ((k85) obj).a();
                return;
            case 14:
                ((k85) obj).b();
                return;
            case 15:
                ((Boolean) obj).getClass();
                return;
            case 16:
                View view7 = (View) obj;
                if (view7 instanceof bb) {
                    ((bb) view7).setChecked(false);
                    return;
                }
                return;
            case 17:
                Integer num = (Integer) obj;
                return;
            case 18:
                View view8 = (View) obj;
                if (view8 instanceof k47) {
                    k47 k47Var = (k47) view8;
                    k47Var.b.invalidate();
                    k47Var.c.invalidate();
                    return;
                } else if (view8 instanceof m59) {
                    ((m59) view8).c.invalidate();
                    return;
                } else {
                    view8.invalidate();
                    return;
                }
            case 19:
                Long l = (Long) obj;
                if (l != null && l.longValue() != Long.MAX_VALUE) {
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(ProfileActivity.P2(l.longValue()));
                        return;
                    }
                    return;
                }
                gl.d3(new xj6((byte) 7));
                return;
            case 20:
                SurfaceTexture surfaceTexture2 = (SurfaceTexture) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                return;
            case 21:
                SurfaceTexture surfaceTexture3 = (SurfaceTexture) obj;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (surfaceTexture3 != null) {
                    surfaceTexture3.release();
                    return;
                }
                return;
            case 22:
                Boolean bool2 = (Boolean) obj;
                RectF rectF = ProfileActivity.Z6;
                return;
            case 23:
                View view9 = (View) obj;
                if (view9 instanceof m59) {
                    ((m59) view9).d.a(false, true);
                    return;
                }
                return;
            case 24:
                HashSet hashSet = (HashSet) obj;
                String str = ve6.D0().B.f;
                hashSet.addAll(zi9.b0());
                SharedPreferences.Editor edit = fg7.e1().edit();
                if (hashSet.size() == 1 && TextUtils.equals((CharSequence) hashSet.iterator().next(), str)) {
                    edit.remove("translate_button_restricted_languages");
                } else {
                    edit.putStringSet("translate_button_restricted_languages", hashSet);
                }
                edit.putInt("translate_button_restricted_languages_version", 2).apply();
                zi9.s = false;
                for (int i2 = 0; i2 < 4; i2++) {
                    try {
                        fg7.s1(i2).j4.f();
                    } catch (Exception unused) {
                    }
                }
                return;
            case 25:
                nr7 e = nr7.e();
                if (((Boolean) obj).booleanValue()) {
                    i = 99;
                } else {
                    i = 100;
                }
                e.k(i, 4);
                return;
            case 26:
                View view10 = (View) obj;
                view10.setScaleX(1.0f);
                view10.setScaleY(1.0f);
                return;
            case 27:
                String str2 = (String) obj;
                return;
            case 28:
                View view11 = (View) obj;
                if (view11 instanceof x7b) {
                    ((x7b) view11).a(true);
                    return;
                }
                return;
            default:
                View view12 = (View) obj;
                if (view12 instanceof x7b) {
                    ((x7b) view12).c(true);
                    return;
                }
                return;
        }
    }

    public mm0(byte b) {
        this.a = b;
    }
}
