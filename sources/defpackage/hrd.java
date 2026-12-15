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
public final class hrd extends i27 {
    public final byte r = 0;
    public final c4 s;

    public hrd(Context context, nee neeVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = neeVar;
        m();
    }

    @Override
    public final Object i(wv3 wv3Var, Context context) {
        IInterface yedVar;
        yed yedVar2;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (wv3.a(context, "com.google.android.gms.vision.dynamite.face") > wv3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = wv3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = fcf.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface instanceof mxe) {
                            yedVar = (mxe) queryLocalInterface;
                        } else {
                            yedVar = new yed(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    yedVar = null;
                } else {
                    IBinder b3 = wv3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = fcf.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface2 instanceof mxe) {
                            yedVar = (mxe) queryLocalInterface2;
                        } else {
                            yedVar = new yed(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    yedVar = null;
                }
                if (yedVar != null) {
                    kz7 kz7Var = new kz7(context);
                    nee neeVar = (nee) c4Var;
                    n7f.h(neeVar);
                    v7f v7fVar = (v7f) yedVar;
                    Parcel a = v7fVar.a();
                    int i3 = z2e.a;
                    a.writeStrongBinder(kz7Var);
                    z2e.a(a, neeVar);
                    Parcel S = v7fVar.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        if (queryLocalInterface3 instanceof o2f) {
                            obj = (o2f) queryLocalInterface3;
                        } else {
                            obj = new yed(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                        }
                    }
                    S.recycle();
                }
                return obj;
            default:
                IBinder b4 = wv3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    yedVar2 = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    if (queryLocalInterface4 instanceof dnf) {
                        yedVar2 = (dnf) queryLocalInterface4;
                    } else {
                        yedVar2 = new yed(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                    }
                }
                if (yedVar2 != null) {
                    kz7 kz7Var2 = new kz7(context);
                    t7f t7fVar = (t7f) c4Var;
                    n7f.h(t7fVar);
                    Parcel a2 = yedVar2.a();
                    int i4 = z2e.a;
                    a2.writeStrongBinder(kz7Var2);
                    z2e.a(a2, t7fVar);
                    Parcel S2 = yedVar2.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        if (queryLocalInterface5 instanceof tkf) {
                            obj = (tkf) queryLocalInterface5;
                        } else {
                            obj = new yed(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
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
                o2f o2fVar = (o2f) m();
                n7f.h(o2fVar);
                o2fVar.U(o2fVar.a());
                return;
            default:
                if (k()) {
                    tkf tkfVar = (tkf) m();
                    n7f.h(tkfVar);
                    tkfVar.U(tkfVar.a());
                    return;
                }
                return;
        }
    }

    public final gb4[] n(ByteBuffer byteBuffer, psf psfVar) {
        r56[] r56VarArr;
        ytf[] ytfVarArr;
        if (!k()) {
            return new gb4[0];
        }
        try {
            kz7 kz7Var = new kz7(byteBuffer);
            o2f o2fVar = (o2f) m();
            n7f.h(o2fVar);
            Parcel a = o2fVar.a();
            int i = z2e.a;
            a.writeStrongBinder(kz7Var);
            z2e.a(a, psfVar);
            Parcel S = o2fVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            gb4[] gb4VarArr = new gb4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    r56VarArr = new r56[0];
                } else {
                    r56[] r56VarArr2 = new r56[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        r56VarArr2[i4] = new r56(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    r56VarArr = r56VarArr2;
                }
                rkd[] rkdVarArr = faceParcel.E;
                if (rkdVarArr == null) {
                    ytfVarArr = new ytf[0];
                } else {
                    ytf[] ytfVarArr2 = new ytf[rkdVarArr.length];
                    for (int i5 = 0; i5 < rkdVarArr.length; i5++) {
                        PointF[] pointFArr = rkdVarArr[i5].a;
                        ytfVarArr2[i5] = new ytf((byte) 15);
                    }
                    ytfVarArr = ytfVarArr2;
                }
                gb4VarArr[i2] = new gb4(i3, r56VarArr, ytfVarArr);
            }
            return gb4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new gb4[0];
        }
    }

    public hrd(Context context, t7f t7fVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = t7fVar;
        m();
    }
}
