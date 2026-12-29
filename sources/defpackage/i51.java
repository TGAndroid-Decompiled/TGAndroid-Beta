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
public final class i51 implements y97, phg {
    public static final p31 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public i51(defpackage.rx7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i51.<init>(rx7):void");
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
    public final void b(pva pvaVar, r7 r7Var) {
        boolean z;
        if (pvaVar != null) {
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
    public final ArrayList e(bx5 bx5Var) {
        Bitmap createBitmap;
        if (((btg) this.e) == null) {
            zzb();
        }
        if (((btg) this.e) != null) {
            Bitmap bitmap = bx5Var.a;
            ryh.h(bitmap);
            int i = bx5Var.d;
            int i2 = bx5Var.b;
            int i3 = bx5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                btg btgVar = (btg) this.e;
                ryh.h(btgVar);
                u08 u08Var = new u08(createBitmap);
                Parcel R = btgVar.R();
                int i4 = vmg.a;
                R.writeStrongBinder(u08Var);
                R.writeInt(1);
                int r = n0i.r(R, 20293);
                n0i.q(R, 2, 4);
                R.writeInt(-1);
                n0i.s(R, r);
                Parcel T = btgVar.T(R, 1);
                yhh[] yhhVarArr = (yhh[]) T.createTypedArray(yhh.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (yhh yhhVar : yhhVarArr) {
                    arrayList.add(new at5(yhhVar.c, yhhVar.d, yhhVar.b, yhhVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new eo7("Failed to run legacy image labeler.", e);
            }
        }
        throw new eo7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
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
        nn0 nn0Var = (nn0) ((m25) this.d).b;
        return nn0Var.a(nn0Var.e);
    }

    @Override
    public final an0 getButtonsGlassColorProvider() {
        return (m25) this.d;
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
        return (m25) this.d;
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
    public final ule getMenuResourcesProvider() {
        return ((n25) this.e).d;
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
    public final pva getOpenMenuOverlay() {
        if (this.a) {
            return (pva) this.c;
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
        zt6.a(this, rectF);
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
    public final in0 m(pva pvaVar) {
        in0 c = ((n25) this.e).c.e.c(pvaVar, null, false);
        c.q((m25) this.d);
        nu8.s(c, nm.M(14.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean n() {
        return false;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f2) {
        b75 b75Var = ((n25) this.e).c.f;
        if (b75Var != null) {
            b75Var.k(f2);
        }
        ((m25) this.d).a = f2;
    }

    @Override
    public final void zzb() {
        IInterface i5gVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((btg) this.e) == null) {
            try {
                IBinder b = lw3.c(context, lw3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = m4h.b;
                if (b == null) {
                    i5gVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof wbh) {
                        i5gVar = (wbh) queryLocalInterface;
                    } else {
                        i5gVar = new i5g(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                btg Z = ((fzg) i5gVar).Z(new u08(context), (lsh) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    l48.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new eo7("Failed to create legacy image labeler.", e);
            } catch (iw3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        l48.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new eo7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        btg btgVar = (btg) this.e;
        if (btgVar != null) {
            try {
                btgVar.V(btgVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public i51(Context context, dt5 dt5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new lsh(1, -1, dt5Var.a, 1);
        w75.b.getClass();
        this.d = p85.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public i51(xb4 xb4Var, et4 et4Var, bre breVar, yji yjiVar, boolean z) {
        this.b = xb4Var;
        this.c = et4Var;
        this.d = breVar;
        this.e = yjiVar;
        this.a = z;
    }

    public i51(n25 n25Var, LinearLayout linearLayout, pva pvaVar) {
        this.e = n25Var;
        this.d = new m25(awg.m(n25Var.d));
        this.b = linearLayout;
        this.c = pvaVar;
    }
}
