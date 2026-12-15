package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class n28 {
    public static final yb4[] a = new yb4[0];
    public static final yb4 b;
    public static final yb4 c;
    public static final qod d;

    static {
        yb4 yb4Var = new yb4("vision.barcode", 1L);
        yb4 yb4Var2 = new yb4("vision.custom.ica", 1L);
        yb4 yb4Var3 = new yb4("vision.face", 1L);
        yb4 yb4Var4 = new yb4("vision.ica", 1L);
        yb4 yb4Var5 = new yb4("vision.ocr", 1L);
        yb4 yb4Var6 = new yb4("mlkit.langid", 1L);
        b = yb4Var6;
        yb4 yb4Var7 = new yb4("mlkit.nlclassifier", 1L);
        yb4 yb4Var8 = new yb4("tflite_dynamite", 1L);
        yb4 yb4Var9 = new yb4("mlkit.barcode.ui", 1L);
        yb4 yb4Var10 = new yb4("mlkit.smartreply", 1L);
        c = new yb4("mlkit.segmentation.subject", 1L);
        kq kqVar = new kq((byte) 18);
        kqVar.B("barcode", yb4Var);
        kqVar.B("custom_ica", yb4Var2);
        kqVar.B("face", yb4Var3);
        kqVar.B("ica", yb4Var4);
        kqVar.B("ocr", yb4Var5);
        kqVar.B("langid", yb4Var6);
        kqVar.B("nlclassifier", yb4Var7);
        kqVar.B("tflite_dynamite", yb4Var8);
        kqVar.B("barcode_ui", yb4Var9);
        kqVar.B("smart_reply", yb4Var10);
        qmd qmdVar = (qmd) kqVar.d;
        if (qmdVar == null) {
            qod c2 = qod.c(kqVar.b, (Object[]) kqVar.c, kqVar);
            qmd qmdVar2 = (qmd) kqVar.d;
            if (qmdVar2 == null) {
                d = c2;
                kq kqVar2 = new kq((byte) 18);
                kqVar2.B("com.google.android.gms.vision.barcode", yb4Var);
                kqVar2.B("com.google.android.gms.vision.custom.ica", yb4Var2);
                kqVar2.B("com.google.android.gms.vision.face", yb4Var3);
                kqVar2.B("com.google.android.gms.vision.ica", yb4Var4);
                kqVar2.B("com.google.android.gms.vision.ocr", yb4Var5);
                kqVar2.B("com.google.android.gms.mlkit.langid", yb4Var6);
                kqVar2.B("com.google.android.gms.mlkit.nlclassifier", yb4Var7);
                kqVar2.B("com.google.android.gms.tflite_dynamite", yb4Var8);
                kqVar2.B("com.google.android.gms.mlkit_smartreply", yb4Var10);
                qmd qmdVar3 = (qmd) kqVar2.d;
                if (qmdVar3 == null) {
                    qod.c(kqVar2.b, (Object[]) kqVar2.c, kqVar2);
                    qmd qmdVar4 = (qmd) kqVar2.d;
                    if (qmdVar4 == null) {
                        return;
                    }
                    throw qmdVar4.a();
                }
                throw qmdVar3.a();
            }
            throw qmdVar2.a();
        }
        throw qmdVar.a();
    }

    public static void a(Context context) {
        wld wldVar = mmd.n;
        Object[] objArr = {"ica"};
        lff.a(1, objArr);
        wnd wndVar = new wnd(1, objArr);
        f65.b.getClass();
        if (y65.a(context) >= 221500000) {
            int i = wndVar.s;
            yb4[] yb4VarArr = new yb4[i];
            for (int i2 = 0; i2 < i; i2++) {
                yb4 yb4Var = (yb4) d.get(wndVar.get(i2));
                l7f.h(yb4Var);
                yb4VarArr[i2] = yb4Var;
            }
            b(context, yb4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", wndVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, yb4[] yb4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new vkf(yb4VarArr, (byte) 0));
        l7f.a("APIs must not be empty.", !arrayList.isEmpty());
        d65 d65Var = new d65(context, qe4.p, xo.g, c65.c);
        fp b2 = fp.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new nn7(0, false));
        } else {
            aub b3 = bub.b();
            b3.c = new yb4[]{vtd.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new fza(d65Var, b2, (byte) 11);
            e = d65Var.e(0, b3.a());
        }
        e.addOnFailureListener(new ukd((byte) 4));
    }
}
