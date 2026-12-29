package defpackage;

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class ao0 implements ubf {
    public final byte a;

    public ao0(kj1 kj1Var) {
        this.a = (byte) 3;
    }

    @Override
    public final void a(Object obj) {
        dc7 messageObject;
        dc7 messageObject2;
        e T;
        int i;
        switch (this.a) {
            case 0:
                View view = (View) obj;
                if (view instanceof db) {
                    ((db) view).setChecked(false);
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
                kj1.n1((View) obj);
                return;
            case 4:
                View view2 = (View) obj;
                if ((view2 instanceof pd2) && (messageObject = ((pd2) view2).getMessageObject()) != null) {
                    messageObject.M1 = true;
                    messageObject.H = true;
                    return;
                }
                return;
            case 5:
                View view3 = (View) obj;
                if ((view3 instanceof pd2) && (messageObject2 = ((pd2) view3).getMessageObject()) != null) {
                    messageObject2.M1 = true;
                    return;
                }
                return;
            case 6:
                View view4 = (View) obj;
                if (view4 instanceof eb9) {
                    ((eb9) view4).c.invalidate();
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
                ((zj3) ((View) obj)).invalidate();
                return;
            case 10:
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                return;
            case 11:
                View view6 = (View) obj;
                if (view6 instanceof xy0) {
                    ((xy0) view6).getTextView().invalidate();
                    return;
                } else {
                    view6.invalidate();
                    return;
                }
            case 12:
                ((View) obj).invalidate();
                return;
            case 13:
                ((gd5) obj).a();
                return;
            case 14:
                ((gd5) obj).b();
                return;
            case 15:
                ((Boolean) obj).getClass();
                return;
            case 16:
                Integer num = (Integer) obj;
                return;
            case 17:
                Boolean bool2 = (Boolean) obj;
                int i2 = LocalTranslate.a;
                if (!bool2.booleanValue() && (T = LaunchActivity.T()) != null) {
                    mob.w(null, 2131748393, v41.b0(T), null);
                }
                boolean booleanValue = bool2.booleanValue();
                ArrayList arrayList = LocalTranslate.i;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    hi6 hi6Var = (hi6) arrayList.get(size);
                    if (qi6.b(hi6Var.a)) {
                        arrayList.remove(size);
                        hi6Var.b.run();
                    } else if (!booleanValue && !qi6.d(hi6Var.a)) {
                        arrayList.remove(size);
                        hi6Var.c.run();
                    }
                }
                if (arrayList.isEmpty()) {
                    LocalTranslate.h.clear();
                    qi6.m.remove(LocalTranslate.k);
                    xd1 xd1Var = LocalTranslate.j;
                    if (xd1Var != null) {
                        xd1Var.b();
                        LocalTranslate.j = null;
                        return;
                    }
                    return;
                }
                return;
            case 18:
                View view7 = (View) obj;
                if (view7 instanceof s87) {
                    s87 s87Var = (s87) view7;
                    s87Var.b.invalidate();
                    s87Var.c.invalidate();
                    return;
                } else if (view7 instanceof eb9) {
                    ((eb9) view7).c.invalidate();
                    return;
                } else {
                    view7.invalidate();
                    return;
                }
            case 19:
                Long l = (Long) obj;
                if (l != null && l.longValue() != Long.MAX_VALUE) {
                    e T2 = LaunchActivity.T();
                    if (T2 != null) {
                        T2.presentFragment(ProfileActivity.m3(l.longValue()));
                        return;
                    }
                    return;
                }
                nm.h3(new ln6((byte) 9));
                return;
            case 20:
                SurfaceTexture surfaceTexture2 = (SurfaceTexture) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                return;
            case 21:
                SurfaceTexture surfaceTexture3 = (SurfaceTexture) obj;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                if (surfaceTexture3 != null) {
                    surfaceTexture3.release();
                    return;
                }
                return;
            case 22:
                Boolean bool3 = (Boolean) obj;
                RectF rectF = ProfileActivity.o7;
                return;
            case 23:
                View view8 = (View) obj;
                if (view8 instanceof eb9) {
                    ((eb9) view8).d.a(false, true);
                    return;
                }
                return;
            case 24:
                HashSet hashSet = (HashSet) obj;
                String str = fj6.D0().B.f;
                hashSet.addAll(zn9.k0());
                SharedPreferences.Editor edit = mk7.g1().edit();
                if (hashSet.size() == 1 && TextUtils.equals((CharSequence) hashSet.iterator().next(), str)) {
                    edit.remove("translate_button_restricted_languages");
                } else {
                    edit.putStringSet("translate_button_restricted_languages", hashSet);
                }
                edit.putInt("translate_button_restricted_languages_version", 2).apply();
                zn9.s = false;
                for (int i3 = 0; i3 < 4; i3++) {
                    try {
                        mk7.w1(i3).o4.i();
                    } catch (Exception unused) {
                    }
                }
                return;
            case 25:
                ex7 e = ex7.e();
                if (((Boolean) obj).booleanValue()) {
                    i = 101;
                } else {
                    i = 102;
                }
                e.k(i, 4);
                return;
            case 26:
                View view9 = (View) obj;
                view9.setScaleX(1.0f);
                view9.setScaleY(1.0f);
                return;
            case 27:
                String str2 = (String) obj;
                return;
            case 28:
                View view10 = (View) obj;
                if (view10 instanceof qcb) {
                    ((qcb) view10).a(true);
                    return;
                }
                return;
            default:
                View view11 = (View) obj;
                if (view11 instanceof qcb) {
                    ((qcb) view11).c(true);
                    return;
                }
                return;
        }
    }

    public ao0(byte b) {
        this.a = b;
    }
}
