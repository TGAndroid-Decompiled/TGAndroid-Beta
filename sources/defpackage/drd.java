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
public final class drd extends f27 {
    public final byte r = 0;
    public final c4 s;

    public drd(Context context, jee jeeVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = jeeVar;
        m();
    }

    @Override
    public final Object i(vv3 vv3Var, Context context) {
        IInterface uedVar;
        ued uedVar2;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (vv3.a(context, "com.google.android.gms.vision.dynamite.face") > vv3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = vv3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = bcf.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface instanceof ixe) {
                            uedVar = (ixe) queryLocalInterface;
                        } else {
                            uedVar = new ued(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    uedVar = null;
                } else {
                    IBinder b3 = vv3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = bcf.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface2 instanceof ixe) {
                            uedVar = (ixe) queryLocalInterface2;
                        } else {
                            uedVar = new ued(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    uedVar = null;
                }
                if (uedVar != null) {
                    hz7 hz7Var = new hz7(context);
                    jee jeeVar = (jee) c4Var;
                    j7f.h(jeeVar);
                    r7f r7fVar = (r7f) uedVar;
                    Parcel a = r7fVar.a();
                    int i3 = v2e.a;
                    a.writeStrongBinder(hz7Var);
                    v2e.a(a, jeeVar);
                    Parcel S = r7fVar.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        if (queryLocalInterface3 instanceof k2f) {
                            obj = (k2f) queryLocalInterface3;
                        } else {
                            obj = new ued(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                        }
                    }
                    S.recycle();
                }
                return obj;
            default:
                IBinder b4 = vv3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    uedVar2 = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    if (queryLocalInterface4 instanceof zmf) {
                        uedVar2 = (zmf) queryLocalInterface4;
                    } else {
                        uedVar2 = new ued(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                    }
                }
                if (uedVar2 != null) {
                    hz7 hz7Var2 = new hz7(context);
                    p7f p7fVar = (p7f) c4Var;
                    j7f.h(p7fVar);
                    Parcel a2 = uedVar2.a();
                    int i4 = v2e.a;
                    a2.writeStrongBinder(hz7Var2);
                    v2e.a(a2, p7fVar);
                    Parcel S2 = uedVar2.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        if (queryLocalInterface5 instanceof pkf) {
                            obj = (pkf) queryLocalInterface5;
                        } else {
                            obj = new ued(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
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
                k2f k2fVar = (k2f) m();
                j7f.h(k2fVar);
                k2fVar.U(k2fVar.a());
                return;
            default:
                if (k()) {
                    pkf pkfVar = (pkf) m();
                    j7f.h(pkfVar);
                    pkfVar.U(pkfVar.a());
                    return;
                }
                return;
        }
    }

    public final fb4[] n(ByteBuffer byteBuffer, lsf lsfVar) {
        o56[] o56VarArr;
        utf[] utfVarArr;
        if (!k()) {
            return new fb4[0];
        }
        try {
            hz7 hz7Var = new hz7(byteBuffer);
            k2f k2fVar = (k2f) m();
            j7f.h(k2fVar);
            Parcel a = k2fVar.a();
            int i = v2e.a;
            a.writeStrongBinder(hz7Var);
            v2e.a(a, lsfVar);
            Parcel S = k2fVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            fb4[] fb4VarArr = new fb4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    o56VarArr = new o56[0];
                } else {
                    o56[] o56VarArr2 = new o56[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        o56VarArr2[i4] = new o56(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    o56VarArr = o56VarArr2;
                }
                nkd[] nkdVarArr = faceParcel.E;
                if (nkdVarArr == null) {
                    utfVarArr = new utf[0];
                } else {
                    utf[] utfVarArr2 = new utf[nkdVarArr.length];
                    for (int i5 = 0; i5 < nkdVarArr.length; i5++) {
                        PointF[] pointFArr = nkdVarArr[i5].a;
                        utfVarArr2[i5] = new utf((byte) 15);
                    }
                    utfVarArr = utfVarArr2;
                }
                fb4VarArr[i2] = new fb4(i3, o56VarArr, utfVarArr);
            }
            return fb4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new fb4[0];
        }
    }

    public drd(Context context, p7f p7fVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = p7fVar;
        m();
    }
}
