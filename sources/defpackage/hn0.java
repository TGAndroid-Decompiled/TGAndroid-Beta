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
public final class hn0 implements cqc {
    public final byte a;

    public hn0(fj1 fj1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final void a(Object obj) {
        fc7 messageObject;
        fc7 messageObject2;
        int i;
        switch (this.a) {
            case 0:
                View view = (View) obj;
                if (view instanceof fb) {
                    ((fb) view).setChecked(false);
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
                fj1.g1((View) obj);
                return;
            case 4:
                View view2 = (View) obj;
                if ((view2 instanceof yd2) && (messageObject = ((yd2) view2).getMessageObject()) != null) {
                    messageObject.M1 = true;
                    messageObject.H = true;
                    return;
                }
                return;
            case 5:
                View view3 = (View) obj;
                if ((view3 instanceof yd2) && (messageObject2 = ((yd2) view3).getMessageObject()) != null) {
                    messageObject2.M1 = true;
                    return;
                }
                return;
            case 6:
                View view4 = (View) obj;
                if (view4 instanceof wb9) {
                    ((wb9) view4).c.invalidate();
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
                ((jj3) ((View) obj)).invalidate();
                return;
            case 10:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                return;
            case 11:
                View view6 = (View) obj;
                if (view6 instanceof ly0) {
                    ((ly0) view6).getTextView().invalidate();
                    return;
                } else {
                    view6.invalidate();
                    return;
                }
            case 12:
                ((View) obj).invalidate();
                return;
            case 13:
                ((bc5) obj).a();
                return;
            case 14:
                ((bc5) obj).b();
                return;
            case 15:
                ((Boolean) obj).getClass();
                return;
            case 16:
                Integer num = (Integer) obj;
                return;
            case 17:
                View view7 = (View) obj;
                if (view7 instanceof q87) {
                    q87 q87Var = (q87) view7;
                    q87Var.b.invalidate();
                    q87Var.c.invalidate();
                    return;
                } else if (view7 instanceof wb9) {
                    ((wb9) view7).c.invalidate();
                    return;
                } else {
                    view7.invalidate();
                    return;
                }
            case 18:
                Long l = (Long) obj;
                if (l != null && l.longValue() != Long.MAX_VALUE) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(ProfileActivity.d3(l.longValue()));
                        return;
                    }
                    return;
                }
                bm.g3(new ft6((byte) 6));
                return;
            case 19:
                SurfaceTexture surfaceTexture2 = (SurfaceTexture) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                return;
            case 20:
                SurfaceTexture surfaceTexture3 = (SurfaceTexture) obj;
                Drawable[] drawableArr2 = PhotoViewer.f9;
                if (surfaceTexture3 != null) {
                    surfaceTexture3.release();
                    return;
                }
                return;
            case 21:
                Boolean bool2 = (Boolean) obj;
                RectF rectF = ProfileActivity.g7;
                return;
            case 22:
                View view8 = (View) obj;
                if (view8 instanceof wb9) {
                    ((wb9) view8).d.a(false, true);
                    return;
                }
                return;
            case 23:
                HashSet hashSet = (HashSet) obj;
                String str = wi6.D0().B.f;
                hashSet.addAll(yo9.c0());
                SharedPreferences.Editor edit = pk7.e1().edit();
                if (hashSet.size() == 1 && TextUtils.equals((CharSequence) hashSet.iterator().next(), str)) {
                    edit.remove("translate_button_restricted_languages");
                } else {
                    edit.putStringSet("translate_button_restricted_languages", hashSet);
                }
                edit.putInt("translate_button_restricted_languages_version", 2).apply();
                yo9.s = false;
                for (int i2 = 0; i2 < 4; i2++) {
                    try {
                        pk7.u1(i2).l4.g();
                    } catch (Exception unused) {
                    }
                }
                return;
            case 24:
                xw7 e = xw7.e();
                if (((Boolean) obj).booleanValue()) {
                    i = 101;
                } else {
                    i = 102;
                }
                e.k(i, 4);
                return;
            case 25:
                View view9 = (View) obj;
                view9.setScaleX(1.0f);
                view9.setScaleY(1.0f);
                return;
            case 26:
                String str2 = (String) obj;
                return;
            case 27:
                View view10 = (View) obj;
                if (view10 instanceof reb) {
                    ((reb) view10).a(true);
                    return;
                }
                return;
            default:
                View view11 = (View) obj;
                if (view11 instanceof reb) {
                    ((reb) view11).c(true);
                    return;
                }
                return;
        }
    }

    public hn0(byte b) {
        this.a = b;
    }
}
