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
public final class uld extends fz6 {
    public final byte r = 0;
    public final c4 s;

    public uld(Context context, b9e b9eVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = b9eVar;
        m();
    }

    @Override
    public final Object i(eu3 eu3Var, Context context) {
        IInterface n9dVar;
        n9d n9dVar2;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (eu3.a(context, "com.google.android.gms.vision.dynamite.face") > eu3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = eu3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = t6f.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface instanceof ase) {
                            n9dVar = (ase) queryLocalInterface;
                        } else {
                            n9dVar = new n9d(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    n9dVar = null;
                } else {
                    IBinder b3 = eu3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = t6f.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface2 instanceof ase) {
                            n9dVar = (ase) queryLocalInterface2;
                        } else {
                            n9dVar = new n9d(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    n9dVar = null;
                }
                if (n9dVar != null) {
                    iv7 iv7Var = new iv7(context);
                    b9e b9eVar = (b9e) c4Var;
                    w1f.h(b9eVar);
                    k2f k2fVar = (k2f) n9dVar;
                    Parcel a = k2fVar.a();
                    int i3 = nxd.a;
                    a.writeStrongBinder(iv7Var);
                    nxd.a(a, b9eVar);
                    Parcel S = k2fVar.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        if (queryLocalInterface3 instanceof dxe) {
                            obj = (dxe) queryLocalInterface3;
                        } else {
                            obj = new n9d(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                        }
                    }
                    S.recycle();
                }
                return obj;
            default:
                IBinder b4 = eu3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    n9dVar2 = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    if (queryLocalInterface4 instanceof rhf) {
                        n9dVar2 = (rhf) queryLocalInterface4;
                    } else {
                        n9dVar2 = new n9d(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                    }
                }
                if (n9dVar2 != null) {
                    iv7 iv7Var2 = new iv7(context);
                    i2f i2fVar = (i2f) c4Var;
                    w1f.h(i2fVar);
                    Parcel a2 = n9dVar2.a();
                    int i4 = nxd.a;
                    a2.writeStrongBinder(iv7Var2);
                    nxd.a(a2, i2fVar);
                    Parcel S2 = n9dVar2.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        if (queryLocalInterface5 instanceof hff) {
                            obj = (hff) queryLocalInterface5;
                        } else {
                            obj = new n9d(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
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
                dxe dxeVar = (dxe) m();
                w1f.h(dxeVar);
                dxeVar.U(dxeVar.a());
                return;
            default:
                if (k()) {
                    hff hffVar = (hff) m();
                    w1f.h(hffVar);
                    hffVar.U(hffVar.a());
                    return;
                }
                return;
        }
    }

    public final p94[] n(ByteBuffer byteBuffer, cnf cnfVar) {
        e26[] e26VarArr;
        lof[] lofVarArr;
        if (!k()) {
            return new p94[0];
        }
        try {
            iv7 iv7Var = new iv7(byteBuffer);
            dxe dxeVar = (dxe) m();
            w1f.h(dxeVar);
            Parcel a = dxeVar.a();
            int i = nxd.a;
            a.writeStrongBinder(iv7Var);
            nxd.a(a, cnfVar);
            Parcel S = dxeVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            p94[] p94VarArr = new p94[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    e26VarArr = new e26[0];
                } else {
                    e26[] e26VarArr2 = new e26[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        e26VarArr2[i4] = new e26(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    e26VarArr = e26VarArr2;
                }
                ffd[] ffdVarArr = faceParcel.E;
                if (ffdVarArr == null) {
                    lofVarArr = new lof[0];
                } else {
                    lof[] lofVarArr2 = new lof[ffdVarArr.length];
                    for (int i5 = 0; i5 < ffdVarArr.length; i5++) {
                        PointF[] pointFArr = ffdVarArr[i5].a;
                        lofVarArr2[i5] = new lof((byte) 15);
                    }
                    lofVarArr = lofVarArr2;
                }
                p94VarArr[i2] = new p94(i3, e26VarArr, lofVarArr);
            }
            return p94VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new p94[0];
        }
    }

    public uld(Context context, i2f i2fVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = i2fVar;
        m();
    }
}
