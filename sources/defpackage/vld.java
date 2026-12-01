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
public final class vld extends ez6 {
    public final byte r = 0;
    public final c4 s;

    public vld(Context context, c9e c9eVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = c9eVar;
        m();
    }

    @Override
    public final Object i(du3 du3Var, Context context) {
        IInterface o9dVar;
        o9d o9dVar2;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (du3.a(context, "com.google.android.gms.vision.dynamite.face") > du3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = du3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = u6f.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface instanceof bse) {
                            o9dVar = (bse) queryLocalInterface;
                        } else {
                            o9dVar = new o9d(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    o9dVar = null;
                } else {
                    IBinder b3 = du3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = u6f.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface2 instanceof bse) {
                            o9dVar = (bse) queryLocalInterface2;
                        } else {
                            o9dVar = new o9d(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    o9dVar = null;
                }
                if (o9dVar != null) {
                    jv7 jv7Var = new jv7(context);
                    c9e c9eVar = (c9e) c4Var;
                    x1f.h(c9eVar);
                    l2f l2fVar = (l2f) o9dVar;
                    Parcel a = l2fVar.a();
                    int i3 = oxd.a;
                    a.writeStrongBinder(jv7Var);
                    oxd.a(a, c9eVar);
                    Parcel S = l2fVar.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        if (queryLocalInterface3 instanceof exe) {
                            obj = (exe) queryLocalInterface3;
                        } else {
                            obj = new o9d(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                        }
                    }
                    S.recycle();
                }
                return obj;
            default:
                IBinder b4 = du3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    o9dVar2 = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    if (queryLocalInterface4 instanceof shf) {
                        o9dVar2 = (shf) queryLocalInterface4;
                    } else {
                        o9dVar2 = new o9d(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                    }
                }
                if (o9dVar2 != null) {
                    jv7 jv7Var2 = new jv7(context);
                    j2f j2fVar = (j2f) c4Var;
                    x1f.h(j2fVar);
                    Parcel a2 = o9dVar2.a();
                    int i4 = oxd.a;
                    a2.writeStrongBinder(jv7Var2);
                    oxd.a(a2, j2fVar);
                    Parcel S2 = o9dVar2.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        if (queryLocalInterface5 instanceof iff) {
                            obj = (iff) queryLocalInterface5;
                        } else {
                            obj = new o9d(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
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
                exe exeVar = (exe) m();
                x1f.h(exeVar);
                exeVar.U(exeVar.a());
                return;
            default:
                if (k()) {
                    iff iffVar = (iff) m();
                    x1f.h(iffVar);
                    iffVar.U(iffVar.a());
                    return;
                }
                return;
        }
    }

    public final o94[] n(ByteBuffer byteBuffer, dnf dnfVar) {
        d26[] d26VarArr;
        mof[] mofVarArr;
        if (!k()) {
            return new o94[0];
        }
        try {
            jv7 jv7Var = new jv7(byteBuffer);
            exe exeVar = (exe) m();
            x1f.h(exeVar);
            Parcel a = exeVar.a();
            int i = oxd.a;
            a.writeStrongBinder(jv7Var);
            oxd.a(a, dnfVar);
            Parcel S = exeVar.S(a, 1);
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
                gfd[] gfdVarArr = faceParcel.E;
                if (gfdVarArr == null) {
                    mofVarArr = new mof[0];
                } else {
                    mof[] mofVarArr2 = new mof[gfdVarArr.length];
                    for (int i5 = 0; i5 < gfdVarArr.length; i5++) {
                        PointF[] pointFArr = gfdVarArr[i5].a;
                        mofVarArr2[i5] = new mof((byte) 15);
                    }
                    mofVarArr = mofVarArr2;
                }
                o94VarArr[i2] = new o94(i3, d26VarArr, mofVarArr);
            }
            return o94VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new o94[0];
        }
    }

    public vld(Context context, j2f j2fVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = j2fVar;
        m();
    }
}
