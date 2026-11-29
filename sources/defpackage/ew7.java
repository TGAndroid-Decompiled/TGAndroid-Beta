package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class ew7 {
    public static final da4[] a = new da4[0];
    public static final da4 b;
    public static final da4 c;
    public static final xgd d;

    static {
        da4 da4Var = new da4("vision.barcode", 1L);
        da4 da4Var2 = new da4("vision.custom.ica", 1L);
        da4 da4Var3 = new da4("vision.face", 1L);
        da4 da4Var4 = new da4("vision.ica", 1L);
        da4 da4Var5 = new da4("vision.ocr", 1L);
        da4 da4Var6 = new da4("mlkit.langid", 1L);
        b = da4Var6;
        da4 da4Var7 = new da4("mlkit.nlclassifier", 1L);
        da4 da4Var8 = new da4("tflite_dynamite", 1L);
        da4 da4Var9 = new da4("mlkit.barcode.ui", 1L);
        da4 da4Var10 = new da4("mlkit.smartreply", 1L);
        c = new da4("mlkit.segmentation.subject", 1L);
        kq kqVar = new kq((byte) 18);
        kqVar.D("barcode", da4Var);
        kqVar.D("custom_ica", da4Var2);
        kqVar.D("face", da4Var3);
        kqVar.D("ica", da4Var4);
        kqVar.D("ocr", da4Var5);
        kqVar.D("langid", da4Var6);
        kqVar.D("nlclassifier", da4Var7);
        kqVar.D("tflite_dynamite", da4Var8);
        kqVar.D("barcode_ui", da4Var9);
        kqVar.D("smart_reply", da4Var10);
        xed xedVar = (xed) kqVar.d;
        if (xedVar == null) {
            xgd c2 = xgd.c(kqVar.b, (Object[]) kqVar.c, kqVar);
            xed xedVar2 = (xed) kqVar.d;
            if (xedVar2 == null) {
                d = c2;
                kq kqVar2 = new kq((byte) 18);
                kqVar2.D("com.google.android.gms.vision.barcode", da4Var);
                kqVar2.D("com.google.android.gms.vision.custom.ica", da4Var2);
                kqVar2.D("com.google.android.gms.vision.face", da4Var3);
                kqVar2.D("com.google.android.gms.vision.ica", da4Var4);
                kqVar2.D("com.google.android.gms.vision.ocr", da4Var5);
                kqVar2.D("com.google.android.gms.mlkit.langid", da4Var6);
                kqVar2.D("com.google.android.gms.mlkit.nlclassifier", da4Var7);
                kqVar2.D("com.google.android.gms.tflite_dynamite", da4Var8);
                kqVar2.D("com.google.android.gms.mlkit_smartreply", da4Var10);
                xed xedVar3 = (xed) kqVar2.d;
                if (xedVar3 == null) {
                    xgd.c(kqVar2.b, (Object[]) kqVar2.c, kqVar2);
                    xed xedVar4 = (xed) kqVar2.d;
                    if (xedVar4 == null) {
                        return;
                    }
                    throw xedVar4.a();
                }
                throw xedVar3.a();
            }
            throw xedVar2.a();
        }
        throw xedVar.a();
    }

    public static void a(Context context) {
        ded dedVar = ted.n;
        Object[] objArr = {"ica"};
        k7f.a(1, objArr);
        dgd dgdVar = new dgd(1, objArr);
        b25.b.getClass();
        if (u25.a(context) >= 221500000) {
            int i = dgdVar.s;
            da4[] da4VarArr = new da4[i];
            for (int i2 = 0; i2 < i; i2++) {
                da4 da4Var = (da4) d.get(dgdVar.get(i2));
                hze.h(da4Var);
                da4VarArr[i2] = da4Var;
            }
            b(context, da4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", dgdVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, da4[] da4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ddf(da4VarArr, (byte) 0));
        hze.a("APIs must not be empty.", !arrayList.isEmpty());
        z15 z15Var = new z15(context, tb4.p, xo.g, y15.c);
        fp b2 = fp.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new bj7(0, false));
        } else {
            xmb b3 = ymb.b();
            b3.c = new da4[]{amd.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new ufb(z15Var, b2, false, (byte) 10);
            e = z15Var.e(0, b3.a());
        }
        e.addOnFailureListener(new bdd((byte) 4));
    }
}
