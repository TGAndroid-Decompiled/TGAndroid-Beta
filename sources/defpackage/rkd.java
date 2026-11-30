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
public final class rkd extends hy6 {
    public final byte r = 1;
    public final c4 s;

    public rkd(Context context, y7e y7eVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = y7eVar;
        m();
    }

    @Override
    public final Object i(jt3 jt3Var, Context context) {
        IInterface k8dVar;
        k8d k8dVar2;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (jt3.a(context, "com.google.android.gms.vision.dynamite.face") > jt3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = jt3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = r5f.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface instanceof yqe) {
                            k8dVar = (yqe) queryLocalInterface;
                        } else {
                            k8dVar = new k8d(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    k8dVar = null;
                } else {
                    IBinder b3 = jt3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = r5f.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface2 instanceof yqe) {
                            k8dVar = (yqe) queryLocalInterface2;
                        } else {
                            k8dVar = new k8d(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    k8dVar = null;
                }
                if (k8dVar != null) {
                    eu7 eu7Var = new eu7(context);
                    y7e y7eVar = (y7e) c4Var;
                    r0f.h(y7eVar);
                    i1f i1fVar = (i1f) k8dVar;
                    Parcel a = i1fVar.a();
                    int i3 = kwd.a;
                    a.writeStrongBinder(eu7Var);
                    kwd.a(a, y7eVar);
                    Parcel S = i1fVar.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        if (queryLocalInterface3 instanceof bwe) {
                            obj = (bwe) queryLocalInterface3;
                        } else {
                            obj = new k8d(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                        }
                    }
                    S.recycle();
                }
                return obj;
            default:
                IBinder b4 = jt3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    k8dVar2 = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    if (queryLocalInterface4 instanceof pgf) {
                        k8dVar2 = (pgf) queryLocalInterface4;
                    } else {
                        k8dVar2 = new k8d(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                    }
                }
                if (k8dVar2 != null) {
                    eu7 eu7Var2 = new eu7(context);
                    g1f g1fVar = (g1f) c4Var;
                    r0f.h(g1fVar);
                    Parcel a2 = k8dVar2.a();
                    int i4 = kwd.a;
                    a2.writeStrongBinder(eu7Var2);
                    kwd.a(a2, g1fVar);
                    Parcel S2 = k8dVar2.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        if (queryLocalInterface5 instanceof fef) {
                            obj = (fef) queryLocalInterface5;
                        } else {
                            obj = new k8d(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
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
                bwe bweVar = (bwe) m();
                r0f.h(bweVar);
                bweVar.U(bweVar.a());
                return;
            default:
                if (k()) {
                    fef fefVar = (fef) m();
                    r0f.h(fefVar);
                    fefVar.U(fefVar.a());
                    return;
                }
                return;
        }
    }

    public final t84[] n(ByteBuffer byteBuffer, amf amfVar) {
        g16[] g16VarArr;
        jnf[] jnfVarArr;
        if (!k()) {
            return new t84[0];
        }
        try {
            eu7 eu7Var = new eu7(byteBuffer);
            bwe bweVar = (bwe) m();
            r0f.h(bweVar);
            Parcel a = bweVar.a();
            int i = kwd.a;
            a.writeStrongBinder(eu7Var);
            kwd.a(a, amfVar);
            Parcel S = bweVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            t84[] t84VarArr = new t84[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    g16VarArr = new g16[0];
                } else {
                    g16[] g16VarArr2 = new g16[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        g16VarArr2[i4] = new g16(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    g16VarArr = g16VarArr2;
                }
                ced[] cedVarArr = faceParcel.E;
                if (cedVarArr == null) {
                    jnfVarArr = new jnf[0];
                } else {
                    jnf[] jnfVarArr2 = new jnf[cedVarArr.length];
                    for (int i5 = 0; i5 < cedVarArr.length; i5++) {
                        PointF[] pointFArr = cedVarArr[i5].a;
                        jnfVarArr2[i5] = new jnf((byte) 15);
                    }
                    jnfVarArr = jnfVarArr2;
                }
                t84VarArr[i2] = new t84(i3, g16VarArr, jnfVarArr);
            }
            return t84VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new t84[0];
        }
    }

    public rkd(Context context, g1f g1fVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = g1fVar;
        m();
    }
}
