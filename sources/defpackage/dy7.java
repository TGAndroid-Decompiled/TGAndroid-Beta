package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class dy7 {
    public static final ga4[] a = new ga4[0];
    public static final ga4 b;
    public static final ga4 c;
    public static final djd d;

    static {
        ga4 ga4Var = new ga4("vision.barcode", 1L);
        ga4 ga4Var2 = new ga4("vision.custom.ica", 1L);
        ga4 ga4Var3 = new ga4("vision.face", 1L);
        ga4 ga4Var4 = new ga4("vision.ica", 1L);
        ga4 ga4Var5 = new ga4("vision.ocr", 1L);
        ga4 ga4Var6 = new ga4("mlkit.langid", 1L);
        b = ga4Var6;
        ga4 ga4Var7 = new ga4("mlkit.nlclassifier", 1L);
        ga4 ga4Var8 = new ga4("tflite_dynamite", 1L);
        ga4 ga4Var9 = new ga4("mlkit.barcode.ui", 1L);
        ga4 ga4Var10 = new ga4("mlkit.smartreply", 1L);
        c = new ga4("mlkit.segmentation.subject", 1L);
        jp jpVar = new jp((byte) 18);
        jpVar.C("barcode", ga4Var);
        jpVar.C("custom_ica", ga4Var2);
        jpVar.C("face", ga4Var3);
        jpVar.C("ica", ga4Var4);
        jpVar.C("ocr", ga4Var5);
        jpVar.C("langid", ga4Var6);
        jpVar.C("nlclassifier", ga4Var7);
        jpVar.C("tflite_dynamite", ga4Var8);
        jpVar.C("barcode_ui", ga4Var9);
        jpVar.C("smart_reply", ga4Var10);
        dhd dhdVar = (dhd) jpVar.d;
        if (dhdVar == null) {
            djd c2 = djd.c(jpVar.b, (Object[]) jpVar.c, jpVar);
            dhd dhdVar2 = (dhd) jpVar.d;
            if (dhdVar2 == null) {
                d = c2;
                jp jpVar2 = new jp((byte) 18);
                jpVar2.C("com.google.android.gms.vision.barcode", ga4Var);
                jpVar2.C("com.google.android.gms.vision.custom.ica", ga4Var2);
                jpVar2.C("com.google.android.gms.vision.face", ga4Var3);
                jpVar2.C("com.google.android.gms.vision.ica", ga4Var4);
                jpVar2.C("com.google.android.gms.vision.ocr", ga4Var5);
                jpVar2.C("com.google.android.gms.mlkit.langid", ga4Var6);
                jpVar2.C("com.google.android.gms.mlkit.nlclassifier", ga4Var7);
                jpVar2.C("com.google.android.gms.tflite_dynamite", ga4Var8);
                jpVar2.C("com.google.android.gms.mlkit_smartreply", ga4Var10);
                dhd dhdVar3 = (dhd) jpVar2.d;
                if (dhdVar3 == null) {
                    djd.c(jpVar2.b, (Object[]) jpVar2.c, jpVar2);
                    dhd dhdVar4 = (dhd) jpVar2.d;
                    if (dhdVar4 == null) {
                        return;
                    }
                    throw dhdVar4.a();
                }
                throw dhdVar3.a();
            }
            throw dhdVar2.a();
        }
        throw dhdVar.a();
    }

    public static void a(Context context) {
        jgd jgdVar = zgd.n;
        Object[] objArr = {"ica"};
        t9f.a(1, objArr);
        jid jidVar = new jid(1, objArr);
        y25.b.getClass();
        if (r35.a(context) >= 221500000) {
            int i = jidVar.s;
            ga4[] ga4VarArr = new ga4[i];
            for (int i2 = 0; i2 < i; i2++) {
                ga4 ga4Var = (ga4) d.get(jidVar.get(i2));
                t1f.h(ga4Var);
                ga4VarArr[i2] = ga4Var;
            }
            b(context, ga4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", jidVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, ga4[] ga4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new iff(ga4VarArr, (byte) 0));
        t1f.a("APIs must not be empty.", !arrayList.isEmpty());
        w25 w25Var = new w25(context, nc4.p, vn.g, v25.c);
        eo b2 = eo.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new ik7(0, false));
        } else {
            wob b3 = xob.b();
            b3.c = new ga4[]{iod.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new thb(w25Var, b2, false, (byte) 10);
            e = w25Var.e(0, b3.a());
        }
        e.addOnFailureListener(new hfd((byte) 4));
    }
}
