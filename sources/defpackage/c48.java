package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class c48 {
    public static final vb4[] a = new vb4[0];
    public static final vb4 b;
    public static final vb4 c;
    public static final asd d;

    static {
        vb4 vb4Var = new vb4("vision.barcode", 1L);
        vb4 vb4Var2 = new vb4("vision.custom.ica", 1L);
        vb4 vb4Var3 = new vb4("vision.face", 1L);
        vb4 vb4Var4 = new vb4("vision.ica", 1L);
        vb4 vb4Var5 = new vb4("vision.ocr", 1L);
        vb4 vb4Var6 = new vb4("mlkit.langid", 1L);
        b = vb4Var6;
        vb4 vb4Var7 = new vb4("mlkit.nlclassifier", 1L);
        vb4 vb4Var8 = new vb4("tflite_dynamite", 1L);
        vb4 vb4Var9 = new vb4("mlkit.barcode.ui", 1L);
        vb4 vb4Var10 = new vb4("mlkit.smartreply", 1L);
        c = new vb4("mlkit.segmentation.subject", 1L);
        kq kqVar = new kq((byte) 19);
        kqVar.C("barcode", vb4Var);
        kqVar.C("custom_ica", vb4Var2);
        kqVar.C("face", vb4Var3);
        kqVar.C("ica", vb4Var4);
        kqVar.C("ocr", vb4Var5);
        kqVar.C("langid", vb4Var6);
        kqVar.C("nlclassifier", vb4Var7);
        kqVar.C("tflite_dynamite", vb4Var8);
        kqVar.C("barcode_ui", vb4Var9);
        kqVar.C("smart_reply", vb4Var10);
        aqd aqdVar = (aqd) kqVar.d;
        if (aqdVar == null) {
            asd c2 = asd.c(kqVar.b, (Object[]) kqVar.c, kqVar);
            aqd aqdVar2 = (aqd) kqVar.d;
            if (aqdVar2 == null) {
                d = c2;
                kq kqVar2 = new kq((byte) 19);
                kqVar2.C("com.google.android.gms.vision.barcode", vb4Var);
                kqVar2.C("com.google.android.gms.vision.custom.ica", vb4Var2);
                kqVar2.C("com.google.android.gms.vision.face", vb4Var3);
                kqVar2.C("com.google.android.gms.vision.ica", vb4Var4);
                kqVar2.C("com.google.android.gms.vision.ocr", vb4Var5);
                kqVar2.C("com.google.android.gms.mlkit.langid", vb4Var6);
                kqVar2.C("com.google.android.gms.mlkit.nlclassifier", vb4Var7);
                kqVar2.C("com.google.android.gms.tflite_dynamite", vb4Var8);
                kqVar2.C("com.google.android.gms.mlkit_smartreply", vb4Var10);
                aqd aqdVar3 = (aqd) kqVar2.d;
                if (aqdVar3 == null) {
                    asd.c(kqVar2.b, (Object[]) kqVar2.c, kqVar2);
                    aqd aqdVar4 = (aqd) kqVar2.d;
                    if (aqdVar4 == null) {
                        return;
                    }
                    throw aqdVar4.a();
                }
                throw aqdVar3.a();
            }
            throw aqdVar2.a();
        }
        throw aqdVar.a();
    }

    public static void a(Context context) {
        gpd gpdVar = wpd.n;
        Object[] objArr = {"ica"};
        uif.a(1, objArr);
        grd grdVar = new grd(1, objArr);
        p65.b.getClass();
        if (i75.a(context) >= 221500000) {
            int i = grdVar.s;
            vb4[] vb4VarArr = new vb4[i];
            for (int i2 = 0; i2 < i; i2++) {
                vb4 vb4Var = (vb4) d.get(grdVar.get(i2));
                saf.h(vb4Var);
                vb4VarArr[i2] = vb4Var;
            }
            b(context, vb4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", grdVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, vb4[] vb4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gof(vb4VarArr, (byte) 0));
        saf.a("APIs must not be empty.", !arrayList.isEmpty());
        n65 n65Var = new n65(context, ne4.p, xo.g, m65.c);
        fp b2 = fp.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new ro7(0, false));
        } else {
            kwb b3 = lwb.b();
            b3.c = new vb4[]{fxd.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new awb(n65Var, b2, false, (byte) 8);
            e = n65Var.e(0, b3.a());
        }
        e.addOnFailureListener(new eod((byte) 4));
    }
}
