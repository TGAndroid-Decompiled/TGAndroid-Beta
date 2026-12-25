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
public final class o61 implements kf7, x2e {
    public static final u41 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public o61(defpackage.i38 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o61.<init>(i38):void");
    }

    public static void o(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(e4b e4bVar, t7 t7Var) {
        boolean z;
        if (e4bVar != null) {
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
    public final ArrayList e(t26 t26Var) {
        Bitmap createBitmap;
        if (((lee) this.e) == null) {
            zzb();
        }
        if (((lee) this.e) != null) {
            Bitmap bitmap = t26Var.a;
            rjf.h(bitmap);
            int i = t26Var.d;
            int i2 = t26Var.b;
            int i3 = t26Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                lee leeVar = (lee) this.e;
                rjf.h(leeVar);
                m68 m68Var = new m68(createBitmap);
                Parcel R = leeVar.R();
                int i4 = d8e.a;
                R.writeStrongBinder(m68Var);
                R.writeInt(1);
                int r = nlf.r(R, 20293);
                nlf.q(R, 2, 4);
                R.writeInt(-1);
                nlf.s(R, r);
                Parcel T = leeVar.T(R, 1);
                i3f[] i3fVarArr = (i3f[]) T.createTypedArray(i3f.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (i3f i3fVar : i3fVarArr) {
                    arrayList.add(new sy5(i3fVar.c, i3fVar.d, i3fVar.b, i3fVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new st7("Failed to run legacy image labeler.", e);
            }
        }
        throw new st7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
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
        mo0 mo0Var = (mo0) ((p65) this.d).b;
        return mo0Var.a(mo0Var.e);
    }

    @Override
    public final zn0 getButtonsGlassColorProvider() {
        return (p65) this.d;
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
    public final zn0 getMenuGlassColorProvider() {
        return (p65) this.d;
    }

    @Override
    public final View getMenuHostView() {
        return (LinearLayout) this.b;
    }

    @Override
    public final int getMenuLiftedClipTop() {
        return 0;
    }

    @Override
    public final View getMenuLiftedView() {
        return null;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final z6c getMenuResourcesProvider() {
        return ((q65) this.e).d;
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
    public final e4b getOpenMenuOverlay() {
        if (this.a) {
            return (e4b) this.c;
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
    public final float j(RectF rectF) {
        jz6.a(this, rectF);
        return 0.0f;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l(t7 t7Var) {
        return true;
    }

    @Override
    public final ho0 m(e4b e4bVar) {
        ho0 c = ((q65) this.e).c.e.c(e4bVar, null, false);
        c.q((p65) this.d);
        k09.s(c, cn.M(14.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f2) {
        gb5 gb5Var = ((q65) this.e).c.f;
        if (gb5Var != null) {
            gb5Var.l(f2);
        }
        ((p65) this.d).a = f2;
    }

    @Override
    public final void zzb() {
        IInterface pqdVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((lee) this.e) == null) {
            try {
                IBinder b = pz3.c(context, pz3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = vpe.b;
                if (b == null) {
                    pqdVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof fxe) {
                        pqdVar = (fxe) queryLocalInterface;
                    } else {
                        pqdVar = new pqd(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                lee Z = ((oke) pqdVar).Z(new m68(context), (vdf) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    s98.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new st7("Failed to create legacy image labeler.", e);
            } catch (mz3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        s98.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new st7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        lee leeVar = (lee) this.e;
        if (leeVar != null) {
            try {
                leeVar.V(leeVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public o61(Context context, vy5 vy5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new vdf(1, -1, vy5Var.a, 1);
        ac5.b.getClass();
        this.d = uc5.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public o61(rf4 rf4Var, gx4 gx4Var, kcc kccVar, ntf ntfVar, boolean z) {
        this.b = rf4Var;
        this.c = gx4Var;
        this.d = kccVar;
        this.e = ntfVar;
        this.a = z;
    }

    public o61(q65 q65Var, LinearLayout linearLayout, e4b e4bVar) {
        this.e = q65Var;
        this.d = new p65(che.m(q65Var.d));
        this.b = linearLayout;
        this.c = e4bVar;
    }
}
