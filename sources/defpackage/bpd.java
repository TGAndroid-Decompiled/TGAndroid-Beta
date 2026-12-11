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
public final class bpd extends i17 {
    public final byte r = 0;
    public final c4 s;

    public bpd(Context context, hce hceVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = hceVar;
        m();
    }

    @Override
    public final Object i(fv3 fv3Var, Context context) {
        IInterface tcdVar;
        tcd tcdVar2;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (fv3.a(context, "com.google.android.gms.vision.dynamite.face") > fv3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = fv3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = y9f.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface instanceof fve) {
                            tcdVar = (fve) queryLocalInterface;
                        } else {
                            tcdVar = new tcd(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    tcdVar = null;
                } else {
                    IBinder b3 = fv3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = y9f.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface2 instanceof fve) {
                            tcdVar = (fve) queryLocalInterface2;
                        } else {
                            tcdVar = new tcd(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    tcdVar = null;
                }
                if (tcdVar != null) {
                    hy7 hy7Var = new hy7(context);
                    hce hceVar = (hce) c4Var;
                    f5f.h(hceVar);
                    o5f o5fVar = (o5f) tcdVar;
                    Parcel a = o5fVar.a();
                    int i3 = t0e.a;
                    a.writeStrongBinder(hy7Var);
                    t0e.a(a, hceVar);
                    Parcel S = o5fVar.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        if (queryLocalInterface3 instanceof h0f) {
                            obj = (h0f) queryLocalInterface3;
                        } else {
                            obj = new tcd(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                        }
                    }
                    S.recycle();
                }
                return obj;
            default:
                IBinder b4 = fv3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    tcdVar2 = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    if (queryLocalInterface4 instanceof xkf) {
                        tcdVar2 = (xkf) queryLocalInterface4;
                    } else {
                        tcdVar2 = new tcd(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                    }
                }
                if (tcdVar2 != null) {
                    hy7 hy7Var2 = new hy7(context);
                    m5f m5fVar = (m5f) c4Var;
                    f5f.h(m5fVar);
                    Parcel a2 = tcdVar2.a();
                    int i4 = t0e.a;
                    a2.writeStrongBinder(hy7Var2);
                    t0e.a(a2, m5fVar);
                    Parcel S2 = tcdVar2.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        if (queryLocalInterface5 instanceof nif) {
                            obj = (nif) queryLocalInterface5;
                        } else {
                            obj = new tcd(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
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
                h0f h0fVar = (h0f) m();
                f5f.h(h0fVar);
                h0fVar.U(h0fVar.a());
                return;
            default:
                if (k()) {
                    nif nifVar = (nif) m();
                    f5f.h(nifVar);
                    nifVar.U(nifVar.a());
                    return;
                }
                return;
        }
    }

    public final pa4[] n(ByteBuffer byteBuffer, iqf iqfVar) {
        q46[] q46VarArr;
        rrf[] rrfVarArr;
        if (!k()) {
            return new pa4[0];
        }
        try {
            hy7 hy7Var = new hy7(byteBuffer);
            h0f h0fVar = (h0f) m();
            f5f.h(h0fVar);
            Parcel a = h0fVar.a();
            int i = t0e.a;
            a.writeStrongBinder(hy7Var);
            t0e.a(a, iqfVar);
            Parcel S = h0fVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            pa4[] pa4VarArr = new pa4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    q46VarArr = new q46[0];
                } else {
                    q46[] q46VarArr2 = new q46[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        q46VarArr2[i4] = new q46(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    q46VarArr = q46VarArr2;
                }
                kid[] kidVarArr = faceParcel.E;
                if (kidVarArr == null) {
                    rrfVarArr = new rrf[0];
                } else {
                    rrf[] rrfVarArr2 = new rrf[kidVarArr.length];
                    for (int i5 = 0; i5 < kidVarArr.length; i5++) {
                        PointF[] pointFArr = kidVarArr[i5].a;
                        rrfVarArr2[i5] = new rrf((byte) 15);
                    }
                    rrfVarArr = rrfVarArr2;
                }
                pa4VarArr[i2] = new pa4(i3, q46VarArr, rrfVarArr);
            }
            return pa4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new pa4[0];
        }
    }

    public bpd(Context context, m5f m5fVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = m5fVar;
        m();
    }
}
