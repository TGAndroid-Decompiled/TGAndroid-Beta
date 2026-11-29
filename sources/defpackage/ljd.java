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
public final class ljd extends zx6 {
    public final byte r = 0;
    public final c4 s;

    public ljd(Context context, s6e s6eVar) {
        super(context, "FaceNativeHandle", "face");
        this.s = s6eVar;
        m();
    }

    @Override
    public final Object i(eu3 eu3Var, Context context) {
        IInterface e7dVar;
        e7d e7dVar2;
        byte b = this.r;
        c4 c4Var = this.s;
        Object obj = null;
        switch (b) {
            case 0:
                if (eu3.a(context, "com.google.android.gms.vision.dynamite.face") > eu3.d(context, "com.google.android.gms.vision.dynamite", false)) {
                    IBinder b2 = eu3Var.b("com.google.android.gms.vision.face.NativeFaceDetectorV2Creator");
                    int i = l4f.a;
                    if (b2 != null) {
                        IInterface queryLocalInterface = b2.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface instanceof spe) {
                            e7dVar = (spe) queryLocalInterface;
                        } else {
                            e7dVar = new e7d(b2, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    e7dVar = null;
                } else {
                    IBinder b3 = eu3Var.b("com.google.android.gms.vision.face.ChimeraNativeFaceDetectorCreator");
                    int i2 = l4f.a;
                    if (b3 != null) {
                        IInterface queryLocalInterface2 = b3.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator");
                        if (queryLocalInterface2 instanceof spe) {
                            e7dVar = (spe) queryLocalInterface2;
                        } else {
                            e7dVar = new e7d(b3, "com.google.android.gms.vision.face.internal.client.INativeFaceDetectorCreator", (byte) 11);
                        }
                    }
                    e7dVar = null;
                }
                if (e7dVar != null) {
                    gt7 gt7Var = new gt7(context);
                    s6e s6eVar = (s6e) c4Var;
                    hze.h(s6eVar);
                    b0f b0fVar = (b0f) e7dVar;
                    Parcel a = b0fVar.a();
                    int i3 = evd.a;
                    a.writeStrongBinder(gt7Var);
                    evd.a(a, s6eVar);
                    Parcel S = b0fVar.S(a, 1);
                    IBinder readStrongBinder = S.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface3 = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.face.internal.client.INativeFaceDetector");
                        if (queryLocalInterface3 instanceof uue) {
                            obj = (uue) queryLocalInterface3;
                        } else {
                            obj = new e7d(readStrongBinder, "com.google.android.gms.vision.face.internal.client.INativeFaceDetector", (byte) 11);
                        }
                    }
                    S.recycle();
                }
                return obj;
            default:
                IBinder b4 = eu3Var.b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
                if (b4 == null) {
                    e7dVar2 = null;
                } else {
                    IInterface queryLocalInterface4 = b4.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                    if (queryLocalInterface4 instanceof jff) {
                        e7dVar2 = (jff) queryLocalInterface4;
                    } else {
                        e7dVar2 = new e7d(b4, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", (byte) 11);
                    }
                }
                if (e7dVar2 != null) {
                    gt7 gt7Var2 = new gt7(context);
                    zze zzeVar = (zze) c4Var;
                    hze.h(zzeVar);
                    Parcel a2 = e7dVar2.a();
                    int i4 = evd.a;
                    a2.writeStrongBinder(gt7Var2);
                    evd.a(a2, zzeVar);
                    Parcel S2 = e7dVar2.S(a2, 1);
                    IBinder readStrongBinder2 = S2.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder2.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
                        if (queryLocalInterface5 instanceof zcf) {
                            obj = (zcf) queryLocalInterface5;
                        } else {
                            obj = new e7d(readStrongBinder2, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", (byte) 11);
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
                uue uueVar = (uue) m();
                hze.h(uueVar);
                uueVar.U(uueVar.a());
                return;
            default:
                if (k()) {
                    zcf zcfVar = (zcf) m();
                    hze.h(zcfVar);
                    zcfVar.U(zcfVar.a());
                    return;
                }
                return;
        }
    }

    public final l94[] n(ByteBuffer byteBuffer, ukf ukfVar) {
        y06[] y06VarArr;
        dmf[] dmfVarArr;
        if (!k()) {
            return new l94[0];
        }
        try {
            gt7 gt7Var = new gt7(byteBuffer);
            uue uueVar = (uue) m();
            hze.h(uueVar);
            Parcel a = uueVar.a();
            int i = evd.a;
            a.writeStrongBinder(gt7Var);
            evd.a(a, ukfVar);
            Parcel S = uueVar.S(a, 1);
            FaceParcel[] faceParcelArr = (FaceParcel[]) S.createTypedArray(FaceParcel.CREATOR);
            S.recycle();
            l94[] l94VarArr = new l94[faceParcelArr.length];
            for (int i2 = 0; i2 < faceParcelArr.length; i2++) {
                FaceParcel faceParcel = faceParcelArr[i2];
                int i3 = faceParcel.b;
                new PointF(faceParcel.c, faceParcel.d);
                LandmarkParcel[] landmarkParcelArr = faceParcel.s;
                if (landmarkParcelArr == null) {
                    y06VarArr = new y06[0];
                } else {
                    y06[] y06VarArr2 = new y06[landmarkParcelArr.length];
                    for (int i4 = 0; i4 < landmarkParcelArr.length; i4++) {
                        LandmarkParcel landmarkParcel = landmarkParcelArr[i4];
                        y06VarArr2[i4] = new y06(new PointF(landmarkParcel.b, landmarkParcel.c), landmarkParcel.d);
                    }
                    y06VarArr = y06VarArr2;
                }
                wcd[] wcdVarArr = faceParcel.E;
                if (wcdVarArr == null) {
                    dmfVarArr = new dmf[0];
                } else {
                    dmf[] dmfVarArr2 = new dmf[wcdVarArr.length];
                    for (int i5 = 0; i5 < wcdVarArr.length; i5++) {
                        PointF[] pointFArr = wcdVarArr[i5].a;
                        dmfVarArr2[i5] = new dmf((byte) 15);
                    }
                    dmfVarArr = dmfVarArr2;
                }
                l94VarArr[i2] = new l94(i3, y06VarArr, dmfVarArr);
            }
            return l94VarArr;
        } catch (RemoteException e) {
            Log.e("FaceNativeHandle", "Could not call native face detector", e);
            return new l94[0];
        }
    }

    public ljd(Context context, zze zzeVar) {
        super(context, "BarcodeNativeHandle", "barcode");
        this.s = zzeVar;
        m();
    }
}
