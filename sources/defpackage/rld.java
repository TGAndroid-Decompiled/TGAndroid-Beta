package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.vision.face.internal.client.FaceParcel;
import com.google.android.gms.vision.face.internal.client.LandmarkParcel;
import java.nio.ByteBuffer;
public final class rld extends ez6 {
    public final byte r = 1;
    public final c4 s;

    public rld(Context context, y8e y8eVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = y8eVar;
        m();
    }

    @Override
    public final Object i(du3 du3Var, Context context) {
        IInterface k9dVar;
        k9d k9dVar2;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (du3.a(context, "com.google.android.gms.vision.dynamite.face") > du3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = du3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = q6f.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface instanceof xre) {
                            k9dVar = (xre) queryLocalInterface;
                        } else {
                            k9dVar = new k9d(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    k9dVar = null;
                } else {
                    IBinder b3 = du3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = q6f.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface2 instanceof xre) {
                            k9dVar = (xre) queryLocalInterface2;
                        } else {
                            k9dVar = new k9d(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    k9dVar = null;
                }
                if (k9dVar != null) {
                    fv7 fv7Var = new fv7(context);
                    y8e y8eVar = (y8e) c4Var;
                    t1f.h(y8eVar);
                    h2f h2fVar = (h2f) k9dVar;
                    Parcel a = h2fVar.a();
                    int i3 = kxd.a;
                    a.writeStrongBinder(fv7Var);
                    kxd.a(a, y8eVar);
                    Parcel S = h2fVar.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        if (queryLocalInterface3 instanceof axe) {
                            obj = (axe) queryLocalInterface3;
                        } else {
                            obj = new k9d(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                        }
                    }
                    S.recycle();
                }
                return obj;
            default:
                IBinder b4 = du3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    k9dVar2 = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    if (queryLocalInterface4 instanceof ohf) {
                        k9dVar2 = (ohf) queryLocalInterface4;
                    } else {
                        k9dVar2 = new k9d(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                    }
                }
                if (k9dVar2 != null) {
                    fv7 fv7Var2 = new fv7(context);
                    f2f f2fVar = (f2f) c4Var;
                    t1f.h(f2fVar);
                    Parcel a2 = k9dVar2.a();
                    int i4 = kxd.a;
                    a2.writeStrongBinder(fv7Var2);
                    kxd.a(a2, f2fVar);
                    Parcel S2 = k9dVar2.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        if (queryLocalInterface5 instanceof eff) {
                            obj = (eff) queryLocalInterface5;
                        } else {
                            obj = new k9d(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
                        }
                    }
                    S2.recycle();
                }
                return obj;
        }
    }

    @Override
    public final void j() {
        switch (this.r) {
            case 0:
                axe axeVar = (axe) m();
                t1f.h(axeVar);
                axeVar.U(axeVar.a());
                return;
            default:
                if (k()) {
                    eff effVar = (eff) m();
                    t1f.h(effVar);
                    effVar.U(effVar.a());
                    return;
                }
                return;
        }
    }

    public final o94[] n(ByteBuffer byteBuffer, zmf zmfVar) {
        d26[] d26VarArr;
        iof[] iofVarArr;
        if (!k()) {
            return new o94[0];
        }
        try {
            fv7 fv7Var = new fv7(byteBuffer);
            axe axeVar = (axe) m();
            t1f.h(axeVar);
            Parcel a = axeVar.a();
            int i = kxd.a;
            a.writeStrongBinder(fv7Var);
            kxd.a(a, zmfVar);
            Parcel S = axeVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            o94[] o94VarArr = new o94[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    d26VarArr = new d26[0];
                } else {
                    d26[] d26VarArr2 = new d26[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        d26VarArr2[i4] = new d26(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    d26VarArr = d26VarArr2;
                }
                cfd[] cfdVarArr = faceParcel.E;
                if (cfdVarArr == null) {
                    iofVarArr = new iof[0];
                } else {
                    iof[] iofVarArr2 = new iof[cfdVarArr.length];
                    for (int i5 = 0; i5 < cfdVarArr.length; i5++) {
                        PointF[] pointFArr = cfdVarArr[i5].a;
                        iofVarArr2[i5] = new iof((byte) 15);
                    }
                    iofVarArr = iofVarArr2;
                }
                o94VarArr[i2] = new o94(i3, d26VarArr, iofVarArr);
            }
            return o94VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new o94[0];
        }
    }

    public rld(Context context, f2f f2fVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = f2fVar;
        m();
    }
}
