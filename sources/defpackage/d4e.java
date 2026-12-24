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
public final class d4e extends l97 {
    public final byte r = 0;
    public final c4 s;

    public d4e(Context context, ire ireVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = ireVar;
        m();
    }

    @Override
    public final Object i(rz3 rz3Var, Context context) {
        IInterface yrdVar;
        yrd yrdVar2;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (rz3.a(context, "com.google.android.gms.vision.dynamite.face") > rz3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = rz3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = yof.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface instanceof gaf) {
                            yrdVar = (gaf) queryLocalInterface;
                        } else {
                            yrdVar = new yrd(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    yrdVar = null;
                } else {
                    IBinder b3 = rz3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = yof.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface2 instanceof gaf) {
                            yrdVar = (gaf) queryLocalInterface2;
                        } else {
                            yrdVar = new yrd(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    yrdVar = null;
                }
                if (yrdVar != null) {
                    a78 a78Var = new a78(context);
                    ire ireVar = (ire) c4Var;
                    zkf.h(ireVar);
                    pkf pkfVar = (pkf) yrdVar;
                    Parcel a = pkfVar.a();
                    int i3 = vfe.a;
                    a.writeStrongBinder(a78Var);
                    vfe.a(a, ireVar);
                    Parcel S = pkfVar.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        if (queryLocalInterface3 instanceof iff) {
                            obj = (iff) queryLocalInterface3;
                        } else {
                            obj = new yrd(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                        }
                    }
                    S.recycle();
                }
                return obj;
            default:
                IBinder b4 = rz3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    yrdVar2 = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    if (queryLocalInterface4 instanceof wzf) {
                        yrdVar2 = (wzf) queryLocalInterface4;
                    } else {
                        yrdVar2 = new yrd(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                    }
                }
                if (yrdVar2 != null) {
                    a78 a78Var2 = new a78(context);
                    nkf nkfVar = (nkf) c4Var;
                    zkf.h(nkfVar);
                    Parcel a2 = yrdVar2.a();
                    int i4 = vfe.a;
                    a2.writeStrongBinder(a78Var2);
                    vfe.a(a2, nkfVar);
                    Parcel S2 = yrdVar2.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        if (queryLocalInterface5 instanceof nxf) {
                            obj = (nxf) queryLocalInterface5;
                        } else {
                            obj = new yrd(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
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
                iff iffVar = (iff) m();
                zkf.h(iffVar);
                iffVar.U(iffVar.a());
                return;
            default:
                if (k()) {
                    nxf nxfVar = (nxf) m();
                    zkf.h(nxfVar);
                    nxfVar.U(nxfVar.a());
                    return;
                }
                return;
        }
    }

    public final xf4[] n(ByteBuffer byteBuffer, h5g h5gVar) {
        ec6[] ec6VarArr;
        nu7[] nu7VarArr;
        if (!k()) {
            return new xf4[0];
        }
        try {
            a78 a78Var = new a78(byteBuffer);
            iff iffVar = (iff) m();
            zkf.h(iffVar);
            Parcel a = iffVar.a();
            int i = vfe.a;
            a.writeStrongBinder(a78Var);
            vfe.a(a, h5gVar);
            Parcel S = iffVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            xf4[] xf4VarArr = new xf4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    ec6VarArr = new ec6[0];
                } else {
                    ec6[] ec6VarArr2 = new ec6[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        ec6VarArr2[i4] = new ec6(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    ec6VarArr = ec6VarArr2;
                }
                txd[] txdVarArr = faceParcel.H;
                if (txdVarArr == null) {
                    nu7VarArr = new nu7[0];
                } else {
                    nu7[] nu7VarArr2 = new nu7[txdVarArr.length];
                    for (int i5 = 0; i5 < txdVarArr.length; i5++) {
                        PointF[] pointFArr = txdVarArr[i5].a;
                        nu7VarArr2[i5] = new Object();
                    }
                    nu7VarArr = nu7VarArr2;
                }
                xf4VarArr[i2] = new xf4(i3, ec6VarArr, nu7VarArr);
            }
            return xf4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new xf4[0];
        }
    }

    public d4e(Context context, nkf nkfVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = nkfVar;
        m();
    }
}
