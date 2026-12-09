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
public final class ipd extends u17 {
    public final byte r = 0;
    public final c4 s;

    public ipd(Context context, oce oceVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = oceVar;
        m();
    }

    @Override
    public final Object i(hv3 hv3Var, Context context) {
        IInterface addVar;
        add addVar2;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (hv3.a(context, "com.google.android.gms.vision.dynamite.face") > hv3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = hv3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = haf.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface instanceof nve) {
                            addVar = (nve) queryLocalInterface;
                        } else {
                            addVar = new add(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    addVar = null;
                } else {
                    IBinder b3 = hv3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = haf.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface2 instanceof nve) {
                            addVar = (nve) queryLocalInterface2;
                        } else {
                            addVar = new add(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    addVar = null;
                }
                if (addVar != null) {
                    uy7 uy7Var = new uy7(context);
                    oce oceVar = (oce) c4Var;
                    o5f.h(oceVar);
                    x5f x5fVar = (x5f) addVar;
                    Parcel a = x5fVar.a();
                    int i3 = a1e.a;
                    a.writeStrongBinder(uy7Var);
                    a1e.a(a, oceVar);
                    Parcel S = x5fVar.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        if (queryLocalInterface3 instanceof q0f) {
                            obj = (q0f) queryLocalInterface3;
                        } else {
                            obj = new add(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                        }
                    }
                    S.recycle();
                }
                return obj;
            default:
                IBinder b4 = hv3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    addVar2 = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    if (queryLocalInterface4 instanceof flf) {
                        addVar2 = (flf) queryLocalInterface4;
                    } else {
                        addVar2 = new add(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                    }
                }
                if (addVar2 != null) {
                    uy7 uy7Var2 = new uy7(context);
                    v5f v5fVar = (v5f) c4Var;
                    o5f.h(v5fVar);
                    Parcel a2 = addVar2.a();
                    int i4 = a1e.a;
                    a2.writeStrongBinder(uy7Var2);
                    a1e.a(a2, v5fVar);
                    Parcel S2 = addVar2.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        if (queryLocalInterface5 instanceof vif) {
                            obj = (vif) queryLocalInterface5;
                        } else {
                            obj = new add(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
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
                q0f q0fVar = (q0f) m();
                o5f.h(q0fVar);
                q0fVar.U(q0fVar.a());
                return;
            default:
                if (k()) {
                    vif vifVar = (vif) m();
                    o5f.h(vifVar);
                    vifVar.U(vifVar.a());
                    return;
                }
                return;
        }
    }

    public final qa4[] n(ByteBuffer byteBuffer, qqf qqfVar) {
        t46[] t46VarArr;
        zrf[] zrfVarArr;
        if (!k()) {
            return new qa4[0];
        }
        try {
            uy7 uy7Var = new uy7(byteBuffer);
            q0f q0fVar = (q0f) m();
            o5f.h(q0fVar);
            Parcel a = q0fVar.a();
            int i = a1e.a;
            a.writeStrongBinder(uy7Var);
            a1e.a(a, qqfVar);
            Parcel S = q0fVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            qa4[] qa4VarArr = new qa4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    t46VarArr = new t46[0];
                } else {
                    t46[] t46VarArr2 = new t46[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        t46VarArr2[i4] = new t46(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    t46VarArr = t46VarArr2;
                }
                sid[] sidVarArr = faceParcel.E;
                if (sidVarArr == null) {
                    zrfVarArr = new zrf[0];
                } else {
                    zrf[] zrfVarArr2 = new zrf[sidVarArr.length];
                    for (int i5 = 0; i5 < sidVarArr.length; i5++) {
                        PointF[] pointFArr = sidVarArr[i5].a;
                        zrfVarArr2[i5] = new zrf((byte) 15);
                    }
                    zrfVarArr = zrfVarArr2;
                }
                qa4VarArr[i2] = new qa4(i3, t46VarArr, zrfVarArr);
            }
            return qa4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new qa4[0];
        }
    }

    public ipd(Context context, v5f v5fVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = v5fVar;
        m();
    }
}
