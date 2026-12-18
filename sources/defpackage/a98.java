package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class a98 {
    public static final lf4[] a = new lf4[0];
    public static final lf4 b;
    public static final lf4 c;
    public static final bzd d;

    static {
        lf4 lf4Var = new lf4("vision.barcode", 1L);
        lf4 lf4Var2 = new lf4("vision.custom.ica", 1L);
        lf4 lf4Var3 = new lf4("vision.face", 1L);
        lf4 lf4Var4 = new lf4("vision.ica", 1L);
        lf4 lf4Var5 = new lf4("vision.ocr", 1L);
        lf4 lf4Var6 = new lf4("mlkit.langid", 1L);
        b = lf4Var6;
        lf4 lf4Var7 = new lf4("mlkit.nlclassifier", 1L);
        lf4 lf4Var8 = new lf4("tflite_dynamite", 1L);
        lf4 lf4Var9 = new lf4("mlkit.barcode.ui", 1L);
        lf4 lf4Var10 = new lf4("mlkit.smartreply", 1L);
        c = new lf4("mlkit.segmentation.subject", 1L);
        lq lqVar = new lq((byte) 19);
        lqVar.C("barcode", lf4Var);
        lqVar.C("custom_ica", lf4Var2);
        lqVar.C("face", lf4Var3);
        lqVar.C("ica", lf4Var4);
        lqVar.C("ocr", lf4Var5);
        lqVar.C("langid", lf4Var6);
        lqVar.C("nlclassifier", lf4Var7);
        lqVar.C("tflite_dynamite", lf4Var8);
        lqVar.C("barcode_ui", lf4Var9);
        lqVar.C("smart_reply", lf4Var10);
        cxd cxdVar = (cxd) lqVar.d;
        if (cxdVar == null) {
            bzd c2 = bzd.c(lqVar.b, (Object[]) lqVar.c, lqVar);
            cxd cxdVar2 = (cxd) lqVar.d;
            if (cxdVar2 == null) {
                d = c2;
                lq lqVar2 = new lq((byte) 19);
                lqVar2.C("com.google.android.gms.vision.barcode", lf4Var);
                lqVar2.C("com.google.android.gms.vision.custom.ica", lf4Var2);
                lqVar2.C("com.google.android.gms.vision.face", lf4Var3);
                lqVar2.C("com.google.android.gms.vision.ica", lf4Var4);
                lqVar2.C("com.google.android.gms.vision.ocr", lf4Var5);
                lqVar2.C("com.google.android.gms.mlkit.langid", lf4Var6);
                lqVar2.C("com.google.android.gms.mlkit.nlclassifier", lf4Var7);
                lqVar2.C("com.google.android.gms.tflite_dynamite", lf4Var8);
                lqVar2.C("com.google.android.gms.mlkit_smartreply", lf4Var10);
                cxd cxdVar3 = (cxd) lqVar2.d;
                if (cxdVar3 == null) {
                    bzd.c(lqVar2.b, (Object[]) lqVar2.c, lqVar2);
                    cxd cxdVar4 = (cxd) lqVar2.d;
                    if (cxdVar4 == null) {
                        return;
                    }
                    throw cxdVar4.a();
                }
                throw cxdVar3.a();
            }
            throw cxdVar2.a();
        }
        throw cxdVar.a();
    }

    public static void a(Context context) {
        kwd kwdVar = ywd.n;
        Object[] objArr = {"ica"};
        sqf.a(1, objArr);
        iyd iydVar = new iyd(1, objArr);
        va5.b.getClass();
        if (ob5.a(context) >= 221500000) {
            int i = iydVar.s;
            lf4[] lf4VarArr = new lf4[i];
            for (int i2 = 0; i2 < i; i2++) {
                lf4 lf4Var = (lf4) d.get(iydVar.get(i2));
                mif.h(lf4Var);
                lf4VarArr[i2] = lf4Var;
            }
            b(context, lf4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", iydVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, lf4[] lf4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new evf(lf4VarArr, (byte) 0));
        mif.a("APIs must not be empty.", !arrayList.isEmpty());
        ta5 ta5Var = new ta5(context, di4.p, yo.g, sa5.c);
        gp b2 = gp.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new gt7(0, false));
        } else {
            e2c b3 = f2c.b();
            b3.c = new lf4[]{g4e.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new hsa(ta5Var, b2, (byte) 13);
            e = ta5Var.e(0, b3.a());
        }
        e.addOnFailureListener(new l2d((byte) 5));
    }
}
