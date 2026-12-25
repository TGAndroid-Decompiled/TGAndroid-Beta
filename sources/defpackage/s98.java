package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class s98 {
    public static final ng4[] a = new ng4[0];
    public static final ng4 b;
    public static final ng4 c;
    public static final g0e d;

    static {
        ng4 ng4Var = new ng4("vision.barcode", 1L);
        ng4 ng4Var2 = new ng4("vision.custom.ica", 1L);
        ng4 ng4Var3 = new ng4("vision.face", 1L);
        ng4 ng4Var4 = new ng4("vision.ica", 1L);
        ng4 ng4Var5 = new ng4("vision.ocr", 1L);
        ng4 ng4Var6 = new ng4("mlkit.langid", 1L);
        b = ng4Var6;
        ng4 ng4Var7 = new ng4("mlkit.nlclassifier", 1L);
        ng4 ng4Var8 = new ng4("tflite_dynamite", 1L);
        ng4 ng4Var9 = new ng4("mlkit.barcode.ui", 1L);
        ng4 ng4Var10 = new ng4("mlkit.smartreply", 1L);
        c = new ng4("mlkit.segmentation.subject", 1L);
        lr lrVar = new lr((byte) 19);
        lrVar.C("barcode", ng4Var);
        lrVar.C("custom_ica", ng4Var2);
        lrVar.C("face", ng4Var3);
        lrVar.C("ica", ng4Var4);
        lrVar.C("ocr", ng4Var5);
        lrVar.C("langid", ng4Var6);
        lrVar.C("nlclassifier", ng4Var7);
        lrVar.C("tflite_dynamite", ng4Var8);
        lrVar.C("barcode_ui", ng4Var9);
        lrVar.C("smart_reply", ng4Var10);
        hyd hydVar = (hyd) lrVar.d;
        if (hydVar == null) {
            g0e c2 = g0e.c(lrVar.b, (Object[]) lrVar.c, lrVar);
            hyd hydVar2 = (hyd) lrVar.d;
            if (hydVar2 == null) {
                d = c2;
                lr lrVar2 = new lr((byte) 19);
                lrVar2.C("com.google.android.gms.vision.barcode", ng4Var);
                lrVar2.C("com.google.android.gms.vision.custom.ica", ng4Var2);
                lrVar2.C("com.google.android.gms.vision.face", ng4Var3);
                lrVar2.C("com.google.android.gms.vision.ica", ng4Var4);
                lrVar2.C("com.google.android.gms.vision.ocr", ng4Var5);
                lrVar2.C("com.google.android.gms.mlkit.langid", ng4Var6);
                lrVar2.C("com.google.android.gms.mlkit.nlclassifier", ng4Var7);
                lrVar2.C("com.google.android.gms.tflite_dynamite", ng4Var8);
                lrVar2.C("com.google.android.gms.mlkit_smartreply", ng4Var10);
                hyd hydVar3 = (hyd) lrVar2.d;
                if (hydVar3 == null) {
                    g0e.c(lrVar2.b, (Object[]) lrVar2.c, lrVar2);
                    hyd hydVar4 = (hyd) lrVar2.d;
                    if (hydVar4 == null) {
                        return;
                    }
                    throw hydVar4.a();
                }
                throw hydVar3.a();
            }
            throw hydVar2.a();
        }
        throw hydVar.a();
    }

    public static void a(Context context) {
        pxd pxdVar = dyd.n;
        Object[] objArr = {"ica"};
        xrf.a(1, objArr);
        nzd nzdVar = new nzd(1, objArr);
        ac5.b.getClass();
        if (uc5.a(context) >= 221500000) {
            int i = nzdVar.s;
            ng4[] ng4VarArr = new ng4[i];
            for (int i2 = 0; i2 < i; i2++) {
                ng4 ng4Var = (ng4) d.get(nzdVar.get(i2));
                rjf.h(ng4Var);
                ng4VarArr[i2] = ng4Var;
            }
            b(context, ng4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", nzdVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, ng4[] ng4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new iwf(ng4VarArr, (byte) 0));
        rjf.a("APIs must not be empty.", !arrayList.isEmpty());
        yb5 yb5Var = new yb5(context, fj4.p, yp.g, xb5.c);
        gq b2 = gq.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new eu7(0, false));
        } else {
            z2c b3 = a3c.b();
            b3.c = new ng4[]{n5e.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new f5b(yb5Var, b2, (byte) 12);
            e = yb5Var.e(0, b3.a());
        }
        e.addOnFailureListener(new k3d((byte) 5));
    }
}
