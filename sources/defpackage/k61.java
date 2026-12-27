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
public final class k61 implements qf7, nnf {
    public static final q41 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public k61(defpackage.r38 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k61.<init>(r38):void");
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
    public final void b(w4b w4bVar, t7 t7Var) {
        boolean z;
        if (w4bVar != null) {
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
    public final ArrayList e(p26 p26Var) {
        Bitmap createBitmap;
        if (((azf) this.e) == null) {
            zzb();
        }
        if (((azf) this.e) != null) {
            Bitmap bitmap = p26Var.a;
            g4h.h(bitmap);
            int i = p26Var.d;
            int i2 = p26Var.b;
            int i3 = p26Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                azf azfVar = (azf) this.e;
                g4h.h(azfVar);
                v68 v68Var = new v68(createBitmap);
                Parcel R = azfVar.R();
                int i4 = tsf.a;
                R.writeStrongBinder(v68Var);
                R.writeInt(1);
                int r = g6h.r(R, 20293);
                g6h.q(R, 2, 4);
                R.writeInt(-1);
                g6h.s(R, r);
                Parcel T = azfVar.T(R, 1);
                xng[] xngVarArr = (xng[]) T.createTypedArray(xng.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (xng xngVar : xngVarArr) {
                    arrayList.add(new ny5(xngVar.c, xngVar.d, xngVar.b, xngVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new cu7("Failed to run legacy image labeler.", e);
            }
        }
        throw new cu7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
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
        jo0 jo0Var = (jo0) ((m65) this.d).b;
        return jo0Var.a(jo0Var.e);
    }

    @Override
    public final wn0 getButtonsGlassColorProvider() {
        return (m65) this.d;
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
    public final wn0 getMenuGlassColorProvider() {
        return (m65) this.d;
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
    public final krd getMenuResourcesProvider() {
        return ((n65) this.e).d;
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
    public final w4b getOpenMenuOverlay() {
        if (this.a) {
            return (w4b) this.c;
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
        qz6.a(this, rectF);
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
    public final eo0 m(w4b w4bVar) {
        eo0 c = ((n65) this.e).c.e.c(w4bVar, null, false);
        c.q((m65) this.d);
        g19.s(c, an.M(14.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f2) {
        cb5 cb5Var = ((n65) this.e).c.f;
        if (cb5Var != null) {
            cb5Var.l(f2);
        }
        ((m65) this.d).a = f2;
    }

    @Override
    public final void zzb() {
        IInterface ebfVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((azf) this.e) == null) {
            try {
                IBinder b = lz3.c(context, lz3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = kag.b;
                if (b == null) {
                    ebfVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof uhg) {
                        ebfVar = (uhg) queryLocalInterface;
                    } else {
                        ebfVar = new ebf(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                azf Z = ((d5g) ebfVar).Z(new v68(context), (kyg) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    la8.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new cu7("Failed to create legacy image labeler.", e);
            } catch (iz3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        la8.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new cu7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        azf azfVar = (azf) this.e;
        if (azfVar != null) {
            try {
                azfVar.V(azfVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public k61(Context context, qy5 qy5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new kyg(1, -1, qy5Var.a, 1);
        xb5.b.getClass();
        this.d = rc5.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public k61(mf4 mf4Var, cx4 cx4Var, ywd ywdVar, ceh cehVar, boolean z) {
        this.b = mf4Var;
        this.c = cx4Var;
        this.d = ywdVar;
        this.e = cehVar;
        this.a = z;
    }

    public k61(n65 n65Var, LinearLayout linearLayout, w4b w4bVar) {
        this.e = n65Var;
        this.d = new m65(r1g.m(n65Var.d));
        this.b = linearLayout;
        this.c = w4bVar;
    }
}
