package defpackage;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Locale;
public final class q61 implements zf7, g4e {
    public static final w41 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public q61(defpackage.w38 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q61.<init>(w38):void");
    }

    public static void n(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(e5b e5bVar, t7 t7Var) {
        boolean z;
        if (e5bVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        LinearLayout linearLayout = (LinearLayout) this.b;
        rectF.set(0.0f, 0.0f, linearLayout.getWidth(), linearLayout.getHeight());
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final ArrayList e(x26 x26Var) {
        Bitmap createBitmap;
        if (((ufe) this.e) == null) {
            zzb();
        }
        if (((ufe) this.e) != null) {
            Bitmap bitmap = x26Var.a;
            zkf.h(bitmap);
            int i = x26Var.d;
            int i2 = x26Var.b;
            int i3 = x26Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                ufe ufeVar = (ufe) this.e;
                zkf.h(ufeVar);
                a78 a78Var = new a78(createBitmap);
                Parcel R = ufeVar.R();
                int i4 = m9e.a;
                R.writeStrongBinder(a78Var);
                R.writeInt(1);
                int r = umf.r(R, 20293);
                umf.q(R, 2, 4);
                R.writeInt(-1);
                umf.s(R, r);
                Parcel T = ufeVar.T(R, 1);
                r4f[] r4fVarArr = (r4f[]) T.createTypedArray(r4f.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (r4f r4fVar : r4fVarArr) {
                    arrayList.add(new wy5(r4fVar.c, r4fVar.d, r4fVar.b, r4fVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new gu7("Failed to run legacy image labeler.", e);
            }
        }
        throw new gu7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final boolean g(t7 t7Var) {
        return false;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        no0 no0Var = (no0) ((s65) this.d).b;
        return no0Var.a(no0Var.e);
    }

    @Override
    public final ao0 getButtonsGlassColorProvider() {
        return (s65) this.d;
    }

    @Override
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override
    public final ao0 getMenuGlassColorProvider() {
        return (s65) this.d;
    }

    @Override
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final h8c getMenuResourcesProvider() {
        return ((t65) this.e).d;
    }

    @Override
    public final int getMenuRise() {
        return 0;
    }

    @Override
    public final int getMenuShiftX() {
        return 0;
    }

    @Override
    public final int getMenuShiftY() {
        return 0;
    }

    @Override
    public final View getMenuView() {
        return null;
    }

    @Override
    public final e5b getOpenMenuOverlay() {
        if (this.a) {
            return (e5b) this.c;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean k(t7 t7Var) {
        return true;
    }

    @Override
    public final io0 l(e5b e5bVar) {
        io0 c = ((t65) this.e).c.e.c(e5bVar, null, false);
        c.q((s65) this.d);
        j19.s(c, cn.M(14.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f2) {
        ib5 ib5Var = ((t65) this.e).c.f;
        if (ib5Var != null) {
            ib5Var.l(f2);
        }
        ((s65) this.d).a = f2;
    }

    @Override
    public final void zzb() {
        IInterface yrdVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((ufe) this.e) == null) {
            try {
                IBinder b = rz3.c(context, rz3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = ere.b;
                if (b == null) {
                    yrdVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof oye) {
                        yrdVar = (oye) queryLocalInterface;
                    } else {
                        yrdVar = new yrd(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                ufe Z = ((xle) yrdVar).Z(new a78(context), (eff) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    pa8.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new gu7("Failed to create legacy image labeler.", e);
            } catch (oz3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        pa8.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new gu7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        ufe ufeVar = (ufe) this.e;
        if (ufeVar != null) {
            try {
                ufeVar.V(ufeVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public q61(Context context, zy5 zy5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new eff(1, -1, zy5Var.a, 1);
        dc5.b.getClass();
        this.d = xc5.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public q61(tf4 tf4Var, ix4 ix4Var, udc udcVar, wuf wufVar, boolean z) {
        this.b = tf4Var;
        this.c = ix4Var;
        this.d = udcVar;
        this.e = wufVar;
        this.a = z;
    }

    public q61(t65 t65Var, LinearLayout linearLayout, e5b e5bVar) {
        this.e = t65Var;
        this.d = new s65(fie.m(t65Var.d));
        this.b = linearLayout;
        this.c = e5bVar;
    }
}
