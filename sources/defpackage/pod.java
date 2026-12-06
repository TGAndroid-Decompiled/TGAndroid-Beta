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
public final class pod extends p07 {
    public final byte r = 1;
    public final c4 s;

    public pod(Context context, vbe vbeVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = vbeVar;
        m();
    }

    @Override
    public final Object i(dv3 dv3Var, Context context) {
        IInterface hcdVar;
        hcd hcdVar2;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (dv3.a(context, "com.google.android.gms.vision.dynamite.face") > dv3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = dv3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = n9f.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface instanceof uue) {
                            hcdVar = (uue) queryLocalInterface;
                        } else {
                            hcdVar = new hcd(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    hcdVar = null;
                } else {
                    IBinder b3 = dv3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = n9f.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface2 instanceof uue) {
                            hcdVar = (uue) queryLocalInterface2;
                        } else {
                            hcdVar = new hcd(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    hcdVar = null;
                }
                if (hcdVar != null) {
                    px7 px7Var = new px7(context);
                    vbe vbeVar = (vbe) c4Var;
                    r4f.h(vbeVar);
                    d5f d5fVar = (d5f) hcdVar;
                    Parcel a = d5fVar.a();
                    int i3 = h0e.a;
                    a.writeStrongBinder(px7Var);
                    h0e.a(a, vbeVar);
                    Parcel S = d5fVar.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        if (queryLocalInterface3 instanceof wze) {
                            obj = (wze) queryLocalInterface3;
                        } else {
                            obj = new hcd(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                        }
                    }
                    S.recycle();
                }
                return obj;
            default:
                IBinder b4 = dv3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    hcdVar2 = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    if (queryLocalInterface4 instanceof mkf) {
                        hcdVar2 = (mkf) queryLocalInterface4;
                    } else {
                        hcdVar2 = new hcd(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                    }
                }
                if (hcdVar2 != null) {
                    px7 px7Var2 = new px7(context);
                    b5f b5fVar = (b5f) c4Var;
                    r4f.h(b5fVar);
                    Parcel a2 = hcdVar2.a();
                    int i4 = h0e.a;
                    a2.writeStrongBinder(px7Var2);
                    h0e.a(a2, b5fVar);
                    Parcel S2 = hcdVar2.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        if (queryLocalInterface5 instanceof cif) {
                            obj = (cif) queryLocalInterface5;
                        } else {
                            obj = new hcd(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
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
                wze wzeVar = (wze) m();
                r4f.h(wzeVar);
                wzeVar.U(wzeVar.a());
                return;
            default:
                if (k()) {
                    cif cifVar = (cif) m();
                    r4f.h(cifVar);
                    cifVar.U(cifVar.a());
                    return;
                }
                return;
        }
    }

    public final ma4[] n(ByteBuffer byteBuffer, xpf xpfVar) {
        n36[] n36VarArr;
        grf[] grfVarArr;
        if (!k()) {
            return new ma4[0];
        }
        try {
            px7 px7Var = new px7(byteBuffer);
            wze wzeVar = (wze) m();
            r4f.h(wzeVar);
            Parcel a = wzeVar.a();
            int i = h0e.a;
            a.writeStrongBinder(px7Var);
            h0e.a(a, xpfVar);
            Parcel S = wzeVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            ma4[] ma4VarArr = new ma4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    n36VarArr = new n36[0];
                } else {
                    n36[] n36VarArr2 = new n36[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        n36VarArr2[i4] = new n36(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    n36VarArr = n36VarArr2;
                }
                zhd[] zhdVarArr = faceParcel.E;
                if (zhdVarArr == null) {
                    grfVarArr = new grf[0];
                } else {
                    grf[] grfVarArr2 = new grf[zhdVarArr.length];
                    for (int i5 = 0; i5 < zhdVarArr.length; i5++) {
                        PointF[] pointFArr = zhdVarArr[i5].a;
                        grfVarArr2[i5] = new grf((byte) 15);
                    }
                    grfVarArr = grfVarArr2;
                }
                ma4VarArr[i2] = new ma4(i3, n36VarArr, grfVarArr);
            }
            return ma4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new ma4[0];
        }
    }

    public pod(Context context, b5f b5fVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = b5fVar;
        m();
    }
}
