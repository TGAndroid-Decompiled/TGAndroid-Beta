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
public final class p1e extends a87 {
    public final byte r = 1;
    public final c4 s;

    public p1e(Context context, toe toeVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = toeVar;
        m();
    }

    @Override
    public final Object i(jy3 jy3Var, Context context) {
        IInterface kpdVar;
        kpd kpdVar2;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (jy3.a(context, "com.google.android.gms.vision.dynamite.face") > jy3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = jy3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = lmf.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface instanceof t7f) {
                            kpdVar = (t7f) queryLocalInterface;
                        } else {
                            kpdVar = new kpd(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    kpdVar = null;
                } else {
                    IBinder b3 = jy3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = lmf.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface2 instanceof t7f) {
                            kpdVar = (t7f) queryLocalInterface2;
                        } else {
                            kpdVar = new kpd(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    kpdVar = null;
                }
                if (kpdVar != null) {
                    l58 l58Var = new l58(context);
                    toe toeVar = (toe) c4Var;
                    mif.h(toeVar);
                    cif cifVar = (cif) kpdVar;
                    Parcel a = cifVar.a();
                    int i3 = ede.a;
                    a.writeStrongBinder(l58Var);
                    ede.a(a, toeVar);
                    Parcel S = cifVar.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        if (queryLocalInterface3 instanceof vcf) {
                            obj = (vcf) queryLocalInterface3;
                        } else {
                            obj = new kpd(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                        }
                    }
                    S.recycle();
                }
                return obj;
            default:
                IBinder b4 = jy3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    kpdVar2 = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    if (queryLocalInterface4 instanceof jxf) {
                        kpdVar2 = (jxf) queryLocalInterface4;
                    } else {
                        kpdVar2 = new kpd(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                    }
                }
                if (kpdVar2 != null) {
                    l58 l58Var2 = new l58(context);
                    aif aifVar = (aif) c4Var;
                    mif.h(aifVar);
                    Parcel a2 = kpdVar2.a();
                    int i4 = ede.a;
                    a2.writeStrongBinder(l58Var2);
                    ede.a(a2, aifVar);
                    Parcel S2 = kpdVar2.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        if (queryLocalInterface5 instanceof avf) {
                            obj = (avf) queryLocalInterface5;
                        } else {
                            obj = new kpd(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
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
                vcf vcfVar = (vcf) m();
                mif.h(vcfVar);
                vcfVar.U(vcfVar.a());
                return;
            default:
                if (k()) {
                    avf avfVar = (avf) m();
                    mif.h(avfVar);
                    avfVar.U(avfVar.a());
                    return;
                }
                return;
        }
    }

    public final te4[] n(ByteBuffer byteBuffer, v2g v2gVar) {
        wa6[] wa6VarArr;
        bt7[] bt7VarArr;
        if (!k()) {
            return new te4[0];
        }
        try {
            l58 l58Var = new l58(byteBuffer);
            vcf vcfVar = (vcf) m();
            mif.h(vcfVar);
            Parcel a = vcfVar.a();
            int i = ede.a;
            a.writeStrongBinder(l58Var);
            ede.a(a, v2gVar);
            Parcel S = vcfVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            te4[] te4VarArr = new te4[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    wa6VarArr = new wa6[0];
                } else {
                    wa6[] wa6VarArr2 = new wa6[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        wa6VarArr2[i4] = new wa6(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    wa6VarArr = wa6VarArr2;
                }
                fvd[] fvdVarArr = faceParcel.H;
                if (fvdVarArr == null) {
                    bt7VarArr = new bt7[0];
                } else {
                    bt7[] bt7VarArr2 = new bt7[fvdVarArr.length];
                    for (int i5 = 0; i5 < fvdVarArr.length; i5++) {
                        PointF[] pointFArr = fvdVarArr[i5].a;
                        bt7VarArr2[i5] = new Object();
                    }
                    bt7VarArr = bt7VarArr2;
                }
                te4VarArr[i2] = new te4(i3, wa6VarArr, bt7VarArr);
            }
            return te4VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new te4[0];
        }
    }

    public p1e(Context context, aif aifVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = aifVar;
        m();
    }
}
