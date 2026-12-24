package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class pa8 {
    public static final pg4[] a = new pg4[0];
    public static final pg4 b;
    public static final pg4 c;
    public static final p1e d;

    static {
        pg4 pg4Var = new pg4("vision.barcode", 1L);
        pg4 pg4Var2 = new pg4("vision.custom.ica", 1L);
        pg4 pg4Var3 = new pg4("vision.face", 1L);
        pg4 pg4Var4 = new pg4("vision.ica", 1L);
        pg4 pg4Var5 = new pg4("vision.ocr", 1L);
        pg4 pg4Var6 = new pg4("mlkit.langid", 1L);
        b = pg4Var6;
        pg4 pg4Var7 = new pg4("mlkit.nlclassifier", 1L);
        pg4 pg4Var8 = new pg4("tflite_dynamite", 1L);
        pg4 pg4Var9 = new pg4("mlkit.barcode.ui", 1L);
        pg4 pg4Var10 = new pg4("mlkit.smartreply", 1L);
        c = new pg4("mlkit.segmentation.subject", 1L);
        lr lrVar = new lr((byte) 19);
        lrVar.C("barcode", pg4Var);
        lrVar.C("custom_ica", pg4Var2);
        lrVar.C("face", pg4Var3);
        lrVar.C("ica", pg4Var4);
        lrVar.C("ocr", pg4Var5);
        lrVar.C("langid", pg4Var6);
        lrVar.C("nlclassifier", pg4Var7);
        lrVar.C("tflite_dynamite", pg4Var8);
        lrVar.C("barcode_ui", pg4Var9);
        lrVar.C("smart_reply", pg4Var10);
        qzd qzdVar = (qzd) lrVar.d;
        if (qzdVar == null) {
            p1e c2 = p1e.c(lrVar.b, (Object[]) lrVar.c, lrVar);
            qzd qzdVar2 = (qzd) lrVar.d;
            if (qzdVar2 == null) {
                d = c2;
                lr lrVar2 = new lr((byte) 19);
                lrVar2.C("com.google.android.gms.vision.barcode", pg4Var);
                lrVar2.C("com.google.android.gms.vision.custom.ica", pg4Var2);
                lrVar2.C("com.google.android.gms.vision.face", pg4Var3);
                lrVar2.C("com.google.android.gms.vision.ica", pg4Var4);
                lrVar2.C("com.google.android.gms.vision.ocr", pg4Var5);
                lrVar2.C("com.google.android.gms.mlkit.langid", pg4Var6);
                lrVar2.C("com.google.android.gms.mlkit.nlclassifier", pg4Var7);
                lrVar2.C("com.google.android.gms.tflite_dynamite", pg4Var8);
                lrVar2.C("com.google.android.gms.mlkit_smartreply", pg4Var10);
                qzd qzdVar3 = (qzd) lrVar2.d;
                if (qzdVar3 == null) {
                    p1e.c(lrVar2.b, (Object[]) lrVar2.c, lrVar2);
                    qzd qzdVar4 = (qzd) lrVar2.d;
                    if (qzdVar4 == null) {
                        return;
                    }
                    throw qzdVar4.a();
                }
                throw qzdVar3.a();
            }
            throw qzdVar2.a();
        }
        throw qzdVar.a();
    }

    public static void a(Context context) {
        yyd yydVar = mzd.n;
        Object[] objArr = {"ica"};
        ftf.a(1, objArr);
        w0e w0eVar = new w0e(1, objArr);
        dc5.b.getClass();
        if (xc5.a(context) >= 221500000) {
            int i = w0eVar.s;
            pg4[] pg4VarArr = new pg4[i];
            for (int i2 = 0; i2 < i; i2++) {
                pg4 pg4Var = (pg4) d.get(w0eVar.get(i2));
                zkf.h(pg4Var);
                pg4VarArr[i2] = pg4Var;
            }
            b(context, pg4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", w0eVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, pg4[] pg4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new rxf(pg4VarArr, (byte) 0));
        zkf.a("APIs must not be empty.", !arrayList.isEmpty());
        bc5 bc5Var = new bc5(context, hj4.p, yp.g, ac5.c);
        gq b2 = gq.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new su7(0, false));
        } else {
            f4c b3 = g4c.b();
            b3.c = new pg4[]{v6e.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new e6b(bc5Var, b2, (byte) 12);
            e = bc5Var.e(0, b3.a());
        }
        e.addOnFailureListener(new v4d((byte) 5));
    }
}
