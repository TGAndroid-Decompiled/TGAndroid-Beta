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
public final class knf extends e97 {
    public final byte r = 0;
    public final c4 s;

    public knf(Context context, oag oagVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = oagVar;
        m();
    }

    @Override
    public final Object i(lz3 lz3Var, Context context) {
        IInterface ebfVar;
        ebf ebfVar2;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (lz3.a(context, "com.google.android.gms.vision.dynamite.face") > lz3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = lz3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = f8h.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface instanceof mtg) {
                            ebfVar = (mtg) queryLocalInterface;
                        } else {
                            ebfVar = new ebf(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    ebfVar = null;
                } else {
                    IBinder b3 = lz3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = f8h.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface2 instanceof mtg) {
                            ebfVar = (mtg) queryLocalInterface2;
                        } else {
                            ebfVar = new ebf(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    ebfVar = null;
                }
                if (ebfVar != null) {
                    v68 v68Var = new v68(context);
                    oag oagVar = (oag) c4Var;
                    g4h.h(oagVar);
                    v3h v3hVar = (v3h) ebfVar;
                    Parcel a = v3hVar.a();
                    int i3 = bzf.a;
                    a.writeStrongBinder(v68Var);
                    bzf.a(a, oagVar);
                    Parcel S = v3hVar.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        if (queryLocalInterface3 instanceof oyg) {
                            obj = (oyg) queryLocalInterface3;
                        } else {
                            obj = new ebf(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                        }
                    }
                    S.recycle();
                }
                return obj;
            default:
                IBinder b4 = lz3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    ebfVar2 = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    if (queryLocalInterface4 instanceof cjh) {
                        ebfVar2 = (cjh) queryLocalInterface4;
                    } else {
                        ebfVar2 = new ebf(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                    }
                }
                if (ebfVar2 != null) {
                    v68 v68Var2 = new v68(context);
                    t3h t3hVar = (t3h) c4Var;
                    g4h.h(t3hVar);
                    Parcel a2 = ebfVar2.a();
                    int i4 = bzf.a;
                    a2.writeStrongBinder(v68Var2);
                    bzf.a(a2, t3hVar);
                    Parcel S2 = ebfVar2.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        if (queryLocalInterface5 instanceof tgh) {
                            obj = (tgh) queryLocalInterface5;
                        } else {
                            obj = new ebf(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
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
                oyg oygVar = (oyg) m();
                g4h.h(oygVar);
                oygVar.U(oygVar.a());
                return;
            default:
                if (k()) {
                    tgh tghVar = (tgh) m();
                    g4h.h(tghVar);
                    tghVar.U(tghVar.a());
                    return;
                }
                return;
        }
    }

    public final qf4[] n(ByteBuffer byteBuffer, noh nohVar) {
        wb6[] wb6VarArr;
        ju7[] ju7VarArr;
        if (!k()) {
            return new qf4[0];
        }
        try {
            v68 v68Var = new v68(byteBuffer);
            oyg oygVar = (oyg) m();
            g4h.h(oygVar);
            Parcel a = oygVar.a();
            int i = bzf.a;
            a.writeStrongBinder(v68Var);
            bzf.a(a, nohVar);
            Parcel S = oygVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            qf4[] qf4VarArr = new qf4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    wb6VarArr = new wb6[0];
                } else {
                    wb6[] wb6VarArr2 = new wb6[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        wb6VarArr2[i4] = new wb6(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    wb6VarArr = wb6VarArr2;
                }
                ahf[] ahfVarArr = faceParcel.H;
                if (ahfVarArr == null) {
                    ju7VarArr = new ju7[0];
                } else {
                    ju7[] ju7VarArr2 = new ju7[ahfVarArr.length];
                    for (int i5 = 0; i5 < ahfVarArr.length; i5++) {
                        PointF[] pointFArr = ahfVarArr[i5].a;
                        ju7VarArr2[i5] = new Object();
                    }
                    ju7VarArr = ju7VarArr2;
                }
                qf4VarArr[i2] = new qf4(i3, wb6VarArr, ju7VarArr);
            }
            return qf4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new qf4[0];
        }
    }

    public knf(Context context, t3h t3hVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = t3hVar;
        m();
    }
}
