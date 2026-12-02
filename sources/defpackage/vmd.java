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
public final class vmd extends yz6 {
    public final byte r = 0;
    public final c4 s;

    public vmd(Context context, bae baeVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = baeVar;
        m();
    }

    @Override
    public final Object i(xu3 xu3Var, Context context) {
        IInterface nadVar;
        nad nadVar2;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (xu3.a(context, "com.google.android.gms.vision.dynamite.face") > xu3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = xu3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = t7f.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface instanceof ate) {
                            nadVar = (ate) queryLocalInterface;
                        } else {
                            nadVar = new nad(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    nadVar = null;
                } else {
                    IBinder b3 = xu3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = t7f.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface2 instanceof ate) {
                            nadVar = (ate) queryLocalInterface2;
                        } else {
                            nadVar = new nad(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    nadVar = null;
                }
                if (nadVar != null) {
                    zv7 zv7Var = new zv7(context);
                    bae baeVar = (bae) c4Var;
                    v2f.h(baeVar);
                    j3f j3fVar = (j3f) nadVar;
                    Parcel a = j3fVar.a();
                    int i3 = oyd.a;
                    a.writeStrongBinder(zv7Var);
                    oyd.a(a, baeVar);
                    Parcel S = j3fVar.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        if (queryLocalInterface3 instanceof cye) {
                            obj = (cye) queryLocalInterface3;
                        } else {
                            obj = new nad(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                        }
                    }
                    S.recycle();
                }
                return obj;
            default:
                IBinder b4 = xu3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    nadVar2 = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    if (queryLocalInterface4 instanceof sif) {
                        nadVar2 = (sif) queryLocalInterface4;
                    } else {
                        nadVar2 = new nad(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                    }
                }
                if (nadVar2 != null) {
                    zv7 zv7Var2 = new zv7(context);
                    h3f h3fVar = (h3f) c4Var;
                    v2f.h(h3fVar);
                    Parcel a2 = nadVar2.a();
                    int i4 = oyd.a;
                    a2.writeStrongBinder(zv7Var2);
                    oyd.a(a2, h3fVar);
                    Parcel S2 = nadVar2.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        if (queryLocalInterface5 instanceof igf) {
                            obj = (igf) queryLocalInterface5;
                        } else {
                            obj = new nad(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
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
                cye cyeVar = (cye) m();
                v2f.h(cyeVar);
                cyeVar.U(cyeVar.a());
                return;
            default:
                if (k()) {
                    igf igfVar = (igf) m();
                    v2f.h(igfVar);
                    igfVar.U(igfVar.a());
                    return;
                }
                return;
        }
    }

    public final ja4[] n(ByteBuffer byteBuffer, dof dofVar) {
        y26[] y26VarArr;
        mpf[] mpfVarArr;
        if (!k()) {
            return new ja4[0];
        }
        try {
            zv7 zv7Var = new zv7(byteBuffer);
            cye cyeVar = (cye) m();
            v2f.h(cyeVar);
            Parcel a = cyeVar.a();
            int i = oyd.a;
            a.writeStrongBinder(zv7Var);
            oyd.a(a, dofVar);
            Parcel S = cyeVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            ja4[] ja4VarArr = new ja4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    y26VarArr = new y26[0];
                } else {
                    y26[] y26VarArr2 = new y26[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        y26VarArr2[i4] = new y26(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    y26VarArr = y26VarArr2;
                }
                fgd[] fgdVarArr = faceParcel.E;
                if (fgdVarArr == null) {
                    mpfVarArr = new mpf[0];
                } else {
                    mpf[] mpfVarArr2 = new mpf[fgdVarArr.length];
                    for (int i5 = 0; i5 < fgdVarArr.length; i5++) {
                        PointF[] pointFArr = fgdVarArr[i5].a;
                        mpfVarArr2[i5] = new mpf((byte) 15);
                    }
                    mpfVarArr = mpfVarArr2;
                }
                ja4VarArr[i2] = new ja4(i3, y26VarArr, mpfVarArr);
            }
            return ja4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new ja4[0];
        }
    }

    public vmd(Context context, h3f h3fVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = h3fVar;
        m();
    }
}
