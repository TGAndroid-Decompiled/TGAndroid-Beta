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
public final class sdg extends g27 {
    public final byte r = 1;
    public final c4 s;

    public sdg(Context context, w0h w0hVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = w0hVar;
        m();
    }

    @Override
    public final Object i(kw3 kw3Var, Context context) {
        IInterface o1gVar;
        o1g o1gVar2;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (kw3.a(context, "com.google.android.gms.vision.dynamite.face") > kw3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = kw3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = myh.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface instanceof tjh) {
                            o1gVar = (tjh) queryLocalInterface;
                        } else {
                            o1gVar = new o1g(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    o1gVar = null;
                } else {
                    IBinder b3 = kw3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = myh.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface2 instanceof tjh) {
                            o1gVar = (tjh) queryLocalInterface2;
                        } else {
                            o1gVar = new o1g(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    o1gVar = null;
                }
                if (o1gVar != null) {
                    oz7 oz7Var = new oz7(context);
                    w0h w0hVar = (w0h) c4Var;
                    dvh.h(w0hVar);
                    cuh cuhVar = (cuh) o1gVar;
                    Parcel a = cuhVar.a();
                    int i3 = ipg.a;
                    a.writeStrongBinder(oz7Var);
                    ipg.a(a, w0hVar);
                    Parcel S = cuhVar.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        if (queryLocalInterface3 instanceof voh) {
                            obj = (voh) queryLocalInterface3;
                        } else {
                            obj = new o1g(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                        }
                    }
                    S.recycle();
                }
                return obj;
            default:
                IBinder b4 = kw3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    o1gVar2 = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    if (queryLocalInterface4 instanceof k9i) {
                        o1gVar2 = (k9i) queryLocalInterface4;
                    } else {
                        o1gVar2 = new o1g(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                    }
                }
                if (o1gVar2 != null) {
                    oz7 oz7Var2 = new oz7(context);
                    auh auhVar = (auh) c4Var;
                    dvh.h(auhVar);
                    Parcel a2 = o1gVar2.a();
                    int i4 = ipg.a;
                    a2.writeStrongBinder(oz7Var2);
                    ipg.a(a2, auhVar);
                    Parcel S2 = o1gVar2.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        if (queryLocalInterface5 instanceof b7i) {
                            obj = (b7i) queryLocalInterface5;
                        } else {
                            obj = new o1g(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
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
                voh vohVar = (voh) m();
                dvh.h(vohVar);
                vohVar.U(vohVar.a());
                return;
            default:
                if (k()) {
                    b7i b7iVar = (b7i) m();
                    dvh.h(b7iVar);
                    b7iVar.U(b7iVar.a());
                    return;
                }
                return;
        }
    }

    public final ac4[] n(ByteBuffer byteBuffer, vei veiVar) {
        y56[] y56VarArr;
        k1i[] k1iVarArr;
        if (!k()) {
            return new ac4[0];
        }
        try {
            oz7 oz7Var = new oz7(byteBuffer);
            voh vohVar = (voh) m();
            dvh.h(vohVar);
            Parcel a = vohVar.a();
            int i = ipg.a;
            a.writeStrongBinder(oz7Var);
            ipg.a(a, veiVar);
            Parcel S = vohVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            ac4[] ac4VarArr = new ac4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    y56VarArr = new y56[0];
                } else {
                    y56[] y56VarArr2 = new y56[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        y56VarArr2[i4] = new y56(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    y56VarArr = y56VarArr2;
                }
                g7g[] g7gVarArr = faceParcel.H;
                if (g7gVarArr == null) {
                    k1iVarArr = new k1i[0];
                } else {
                    k1i[] k1iVarArr2 = new k1i[g7gVarArr.length];
                    for (int i5 = 0; i5 < g7gVarArr.length; i5++) {
                        PointF[] pointFArr = g7gVarArr[i5].a;
                        k1iVarArr2[i5] = new k1i((byte) 16);
                    }
                    k1iVarArr = k1iVarArr2;
                }
                ac4VarArr[i2] = new ac4(i3, y56VarArr, k1iVarArr);
            }
            return ac4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new ac4[0];
        }
    }

    public sdg(Context context, auh auhVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = auhVar;
        m();
    }
}
