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
public final class q51 implements me7, s1e {
    public static final w31 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public q51(defpackage.i28 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q51.<init>(i28):void");
    }

    public static void m(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override
    public final boolean a() {
        return true;
    }

    @Override
    public final void b(i3b i3bVar, t7 t7Var) {
        boolean z;
        if (i3bVar != null) {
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
    public final ArrayList d(q16 q16Var) {
        Bitmap createBitmap;
        if (((dde) this.e) == null) {
            zzb();
        }
        if (((dde) this.e) != null) {
            Bitmap bitmap = q16Var.a;
            mif.h(bitmap);
            int i = q16Var.d;
            int i2 = q16Var.b;
            int i3 = q16Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                dde ddeVar = (dde) this.e;
                mif.h(ddeVar);
                l58 l58Var = new l58(createBitmap);
                Parcel R = ddeVar.R();
                int i4 = x6e.a;
                R.writeStrongBinder(l58Var);
                R.writeInt(1);
                int r = hkf.r(R, 20293);
                hkf.q(R, 2, 4);
                R.writeInt(-1);
                hkf.s(R, r);
                Parcel T = ddeVar.T(R, 1);
                d2f[] d2fVarArr = (d2f[]) T.createTypedArray(d2f.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (d2f d2fVar : d2fVarArr) {
                    arrayList.add(new px5(d2fVar.c, d2fVar.d, d2fVar.b, d2fVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new us7("Failed to run legacy image labeler.", e);
            }
        }
        throw new us7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final boolean f(t7 t7Var) {
        return false;
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        nn0 nn0Var = (nn0) ((l55) this.d).b;
        return nn0Var.a(nn0Var.e);
    }

    @Override
    public final zm0 getButtonsGlassColorProvider() {
        return (l55) this.d;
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
    public final zm0 getMenuGlassColorProvider() {
        return (l55) this.d;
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
    public final f6c getMenuResourcesProvider() {
        return ((m55) this.e).d;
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
    public final i3b getOpenMenuOverlay() {
        if (this.a) {
            return (i3b) this.c;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean i() {
        return false;
    }

    @Override
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override
    public final hn0 k(i3b i3bVar) {
        hn0 c = ((m55) this.e).c.e.c(i3bVar, null, false);
        c.q((l55) this.d);
        wz8.s(c, cm.M(14.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f2) {
        z95 z95Var = ((m55) this.e).c.f;
        if (z95Var != null) {
            z95Var.j(f2);
        }
        ((l55) this.d).a = f2;
    }

    @Override
    public final void zzb() {
        IInterface kpdVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((dde) this.e) == null) {
            try {
                IBinder b = jy3.c(context, jy3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = poe.b;
                if (b == null) {
                    kpdVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof awe) {
                        kpdVar = (awe) queryLocalInterface;
                    } else {
                        kpdVar = new kpd(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                dde Z = ((hje) kpdVar).Z(new l58(context), (rcf) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    a98.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new us7("Failed to create legacy image labeler.", e);
            } catch (gy3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        a98.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new us7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        dde ddeVar = (dde) this.e;
        if (ddeVar != null) {
            try {
                ddeVar.V(ddeVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public q51(Context context, sx5 sx5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new rcf(1, -1, sx5Var.a, 1);
        va5.b.getClass();
        this.d = ob5.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public q51(pe4 pe4Var, ew4 ew4Var, pbc pbcVar, jsf jsfVar, boolean z) {
        this.b = pe4Var;
        this.c = ew4Var;
        this.d = pbcVar;
        this.e = jsfVar;
        this.a = z;
    }

    public q51(m55 m55Var, LinearLayout linearLayout, i3b i3bVar) {
        this.e = m55Var;
        this.d = new l55(pfe.l(m55Var.d));
        this.b = linearLayout;
        this.c = i3bVar;
    }
}
