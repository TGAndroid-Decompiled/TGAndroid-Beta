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
public final class mhg extends n37 {
    public final byte r = 0;
    public final c4 s;

    public mhg(Context context, q4h q4hVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = q4hVar;
        m();
    }

    @Override
    public final Object i(lw3 lw3Var, Context context) {
        IInterface i5gVar;
        i5g i5gVar2;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (lw3.a(context, "com.google.android.gms.vision.dynamite.face") > lw3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = lw3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = f2i.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface instanceof nnh) {
                            i5gVar = (nnh) queryLocalInterface;
                        } else {
                            i5gVar = new i5g(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    i5gVar = null;
                } else {
                    IBinder b3 = lw3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = f2i.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface2 instanceof nnh) {
                            i5gVar = (nnh) queryLocalInterface2;
                        } else {
                            i5gVar = new i5g(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    i5gVar = null;
                }
                if (i5gVar != null) {
                    u08 u08Var = new u08(context);
                    q4h q4hVar = (q4h) c4Var;
                    ryh.h(q4hVar);
                    wxh wxhVar = (wxh) i5gVar;
                    Parcel a = wxhVar.a();
                    int i3 = ctg.a;
                    a.writeStrongBinder(u08Var);
                    ctg.a(a, q4hVar);
                    Parcel S = wxhVar.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        if (queryLocalInterface3 instanceof psh) {
                            obj = (psh) queryLocalInterface3;
                        } else {
                            obj = new i5g(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                        }
                    }
                    S.recycle();
                }
                return obj;
            default:
                IBinder b4 = lw3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    i5gVar2 = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    if (queryLocalInterface4 instanceof ddi) {
                        i5gVar2 = (ddi) queryLocalInterface4;
                    } else {
                        i5gVar2 = new i5g(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                    }
                }
                if (i5gVar2 != null) {
                    u08 u08Var2 = new u08(context);
                    uxh uxhVar = (uxh) c4Var;
                    ryh.h(uxhVar);
                    Parcel a2 = i5gVar2.a();
                    int i4 = ctg.a;
                    a2.writeStrongBinder(u08Var2);
                    ctg.a(a2, uxhVar);
                    Parcel S2 = i5gVar2.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        if (queryLocalInterface5 instanceof uai) {
                            obj = (uai) queryLocalInterface5;
                        } else {
                            obj = new i5g(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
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
                psh pshVar = (psh) m();
                ryh.h(pshVar);
                pshVar.U(pshVar.a());
                return;
            default:
                if (k()) {
                    uai uaiVar = (uai) m();
                    ryh.h(uaiVar);
                    uaiVar.U(uaiVar.a());
                    return;
                }
                return;
        }
    }

    public final bc4[] n(ByteBuffer byteBuffer, pii piiVar) {
        z56[] z56VarArr;
        d5i[] d5iVarArr;
        if (!k()) {
            return new bc4[0];
        }
        try {
            u08 u08Var = new u08(byteBuffer);
            psh pshVar = (psh) m();
            ryh.h(pshVar);
            Parcel a = pshVar.a();
            int i = ctg.a;
            a.writeStrongBinder(u08Var);
            ctg.a(a, piiVar);
            Parcel S = pshVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            bc4[] bc4VarArr = new bc4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    z56VarArr = new z56[0];
                } else {
                    z56[] z56VarArr2 = new z56[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        z56VarArr2[i4] = new z56(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    z56VarArr = z56VarArr2;
                }
                abg[] abgVarArr = faceParcel.H;
                if (abgVarArr == null) {
                    d5iVarArr = new d5i[0];
                } else {
                    d5i[] d5iVarArr2 = new d5i[abgVarArr.length];
                    for (int i5 = 0; i5 < abgVarArr.length; i5++) {
                        PointF[] pointFArr = abgVarArr[i5].a;
                        d5iVarArr2[i5] = new d5i((byte) 16);
                    }
                    d5iVarArr = d5iVarArr2;
                }
                bc4VarArr[i2] = new bc4(i3, z56VarArr, d5iVarArr);
            }
            return bc4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new bc4[0];
        }
    }

    public mhg(Context context, uxh uxhVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = uxhVar;
        m();
    }
}
