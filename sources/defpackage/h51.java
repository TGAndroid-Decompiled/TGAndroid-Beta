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
public final class h51 implements s87, vdg {
    public static final o31 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public h51(defpackage.lw7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h51.<init>(lw7):void");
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
    public final void b(vta vtaVar, r7 r7Var) {
        boolean z;
        if (vtaVar != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        LinearLayout linearLayout = (LinearLayout) this.b;
        rectF.set(0.0f, 0.0f, linearLayout.getWidth(), linearLayout.getHeight());
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final ArrayList e(zw5 zw5Var) {
        Bitmap createBitmap;
        if (((hpg) this.e) == null) {
            zzb();
        }
        if (((hpg) this.e) != null) {
            Bitmap bitmap = zw5Var.a;
            dvh.h(bitmap);
            int i = zw5Var.d;
            int i2 = zw5Var.b;
            int i3 = zw5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                hpg hpgVar = (hpg) this.e;
                dvh.h(hpgVar);
                oz7 oz7Var = new oz7(createBitmap);
                Parcel R = hpgVar.R();
                int i4 = bjg.a;
                R.writeStrongBinder(oz7Var);
                R.writeInt(1);
                int r = wwh.r(R, 20293);
                wwh.q(R, 2, 4);
                R.writeInt(-1);
                wwh.s(R, r);
                Parcel T = hpgVar.T(R, 1);
                eeh[] eehVarArr = (eeh[]) T.createTypedArray(eeh.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (eeh eehVar : eehVarArr) {
                    arrayList.add(new ys5(eehVar.c, eehVar.d, eehVar.b, eehVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new zm7("Failed to run legacy image labeler.", e);
            }
        }
        throw new zm7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
    }

    @Override
    public final boolean f() {
        return false;
    }

    @Override
    public final boolean g(r7 r7Var) {
        return false;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        nn0 nn0Var = (nn0) ((l25) this.d).b;
        return nn0Var.a(nn0Var.e);
    }

    @Override
    public final an0 getButtonsGlassColorProvider() {
        return (l25) this.d;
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
    public final an0 getMenuGlassColorProvider() {
        return (l25) this.d;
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
    public final wie getMenuResourcesProvider() {
        return ((m25) this.e).d;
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
    public final vta getOpenMenuOverlay() {
        if (this.a) {
            return (vta) this.c;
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
        ss6.a(this, rectF);
        return 0.0f;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l(r7 r7Var) {
        return true;
    }

    @Override
    public final in0 m(vta vtaVar) {
        in0 c = ((m25) this.e).c.e.c(vtaVar, null, false);
        c.q((l25) this.d);
        vs8.s(c, nm.M(14.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f2) {
        a75 a75Var = ((m25) this.e).c.f;
        if (a75Var != null) {
            a75Var.k(f2);
        }
        ((l25) this.d).a = f2;
    }

    @Override
    public final void zzb() {
        IInterface o1gVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((hpg) this.e) == null) {
            try {
                IBinder b = kw3.c(context, kw3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = s0h.b;
                if (b == null) {
                    o1gVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof c8h) {
                        o1gVar = (c8h) queryLocalInterface;
                    } else {
                        o1gVar = new o1g(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                hpg Z = ((kvg) o1gVar).Z(new oz7(context), (roh) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    u28.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new zm7("Failed to create legacy image labeler.", e);
            } catch (hw3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        u28.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new zm7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        hpg hpgVar = (hpg) this.e;
        if (hpgVar != null) {
            try {
                hpgVar.V(hpgVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public h51(Context context, bt5 bt5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new roh(1, -1, bt5Var.a, 1);
        v75.b.getClass();
        this.d = o85.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public h51(wb4 wb4Var, dt4 dt4Var, aoe aoeVar, egi egiVar, boolean z) {
        this.b = wb4Var;
        this.c = dt4Var;
        this.d = aoeVar;
        this.e = egiVar;
        this.a = z;
    }

    public h51(m25 m25Var, LinearLayout linearLayout, vta vtaVar) {
        this.e = m25Var;
        this.d = new l25(ksg.m(m25Var.d));
        this.b = linearLayout;
        this.c = vtaVar;
    }
}
