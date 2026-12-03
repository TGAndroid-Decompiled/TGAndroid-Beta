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
public final class umd extends xz6 {
    public final byte r = 0;
    public final c4 s;

    public umd(Context context, aae aaeVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = aaeVar;
        m();
    }

    @Override
    public final Object i(xu3 xu3Var, Context context) {
        IInterface madVar;
        mad madVar2;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (xu3.a(context, "com.google.android.gms.vision.dynamite.face") > xu3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = xu3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = s7f.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface instanceof zse) {
                            madVar = (zse) queryLocalInterface;
                        } else {
                            madVar = new mad(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    madVar = null;
                } else {
                    IBinder b3 = xu3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = s7f.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface2 instanceof zse) {
                            madVar = (zse) queryLocalInterface2;
                        } else {
                            madVar = new mad(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    madVar = null;
                }
                if (madVar != null) {
                    yv7 yv7Var = new yv7(context);
                    aae aaeVar = (aae) c4Var;
                    u2f.h(aaeVar);
                    i3f i3fVar = (i3f) madVar;
                    Parcel a = i3fVar.a();
                    int i3 = nyd.a;
                    a.writeStrongBinder(yv7Var);
                    nyd.a(a, aaeVar);
                    Parcel S = i3fVar.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        if (queryLocalInterface3 instanceof bye) {
                            obj = (bye) queryLocalInterface3;
                        } else {
                            obj = new mad(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                        }
                    }
                    S.recycle();
                }
                return obj;
            default:
                IBinder b4 = xu3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    madVar2 = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    if (queryLocalInterface4 instanceof rif) {
                        madVar2 = (rif) queryLocalInterface4;
                    } else {
                        madVar2 = new mad(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                    }
                }
                if (madVar2 != null) {
                    yv7 yv7Var2 = new yv7(context);
                    g3f g3fVar = (g3f) c4Var;
                    u2f.h(g3fVar);
                    Parcel a2 = madVar2.a();
                    int i4 = nyd.a;
                    a2.writeStrongBinder(yv7Var2);
                    nyd.a(a2, g3fVar);
                    Parcel S2 = madVar2.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        if (queryLocalInterface5 instanceof hgf) {
                            obj = (hgf) queryLocalInterface5;
                        } else {
                            obj = new mad(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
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
                bye byeVar = (bye) m();
                u2f.h(byeVar);
                byeVar.U(byeVar.a());
                return;
            default:
                if (k()) {
                    hgf hgfVar = (hgf) m();
                    u2f.h(hgfVar);
                    hgfVar.U(hgfVar.a());
                    return;
                }
                return;
        }
    }

    public final ia4[] n(ByteBuffer byteBuffer, cof cofVar) {
        x26[] x26VarArr;
        lpf[] lpfVarArr;
        if (!k()) {
            return new ia4[0];
        }
        try {
            yv7 yv7Var = new yv7(byteBuffer);
            bye byeVar = (bye) m();
            u2f.h(byeVar);
            Parcel a = byeVar.a();
            int i = nyd.a;
            a.writeStrongBinder(yv7Var);
            nyd.a(a, cofVar);
            Parcel S = byeVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            ia4[] ia4VarArr = new ia4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    x26VarArr = new x26[0];
                } else {
                    x26[] x26VarArr2 = new x26[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        x26VarArr2[i4] = new x26(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    x26VarArr = x26VarArr2;
                }
                egd[] egdVarArr = faceParcel.E;
                if (egdVarArr == null) {
                    lpfVarArr = new lpf[0];
                } else {
                    lpf[] lpfVarArr2 = new lpf[egdVarArr.length];
                    for (int i5 = 0; i5 < egdVarArr.length; i5++) {
                        PointF[] pointFArr = egdVarArr[i5].a;
                        lpfVarArr2[i5] = new lpf((byte) 15);
                    }
                    lpfVarArr = lpfVarArr2;
                }
                ia4VarArr[i2] = new ia4(i3, x26VarArr, lpfVarArr);
            }
            return ia4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new ia4[0];
        }
    }

    public umd(Context context, g3f g3fVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = g3fVar;
        m();
    }
}
