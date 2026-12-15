package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class m28 {
    public static final xb4[] a = new xb4[0];
    public static final xb4 b;
    public static final xb4 c;
    public static final ood d;

    static {
        xb4 xb4Var = new xb4("vision.barcode", 1L);
        xb4 xb4Var2 = new xb4("vision.custom.ica", 1L);
        xb4 xb4Var3 = new xb4("vision.face", 1L);
        xb4 xb4Var4 = new xb4("vision.ica", 1L);
        xb4 xb4Var5 = new xb4("vision.ocr", 1L);
        xb4 xb4Var6 = new xb4("mlkit.langid", 1L);
        b = xb4Var6;
        xb4 xb4Var7 = new xb4("mlkit.nlclassifier", 1L);
        xb4 xb4Var8 = new xb4("tflite_dynamite", 1L);
        xb4 xb4Var9 = new xb4("mlkit.barcode.ui", 1L);
        xb4 xb4Var10 = new xb4("mlkit.smartreply", 1L);
        c = new xb4("mlkit.segmentation.subject", 1L);
        kq kqVar = new kq((byte) 17);
        kqVar.B("barcode", xb4Var);
        kqVar.B("custom_ica", xb4Var2);
        kqVar.B("face", xb4Var3);
        kqVar.B("ica", xb4Var4);
        kqVar.B("ocr", xb4Var5);
        kqVar.B("langid", xb4Var6);
        kqVar.B("nlclassifier", xb4Var7);
        kqVar.B("tflite_dynamite", xb4Var8);
        kqVar.B("barcode_ui", xb4Var9);
        kqVar.B("smart_reply", xb4Var10);
        omd omdVar = (omd) kqVar.d;
        if (omdVar == null) {
            ood c2 = ood.c(kqVar.b, (Object[]) kqVar.c, kqVar);
            omd omdVar2 = (omd) kqVar.d;
            if (omdVar2 == null) {
                d = c2;
                kq kqVar2 = new kq((byte) 17);
                kqVar2.B("com.google.android.gms.vision.barcode", xb4Var);
                kqVar2.B("com.google.android.gms.vision.custom.ica", xb4Var2);
                kqVar2.B("com.google.android.gms.vision.face", xb4Var3);
                kqVar2.B("com.google.android.gms.vision.ica", xb4Var4);
                kqVar2.B("com.google.android.gms.vision.ocr", xb4Var5);
                kqVar2.B("com.google.android.gms.mlkit.langid", xb4Var6);
                kqVar2.B("com.google.android.gms.mlkit.nlclassifier", xb4Var7);
                kqVar2.B("com.google.android.gms.tflite_dynamite", xb4Var8);
                kqVar2.B("com.google.android.gms.mlkit_smartreply", xb4Var10);
                omd omdVar3 = (omd) kqVar2.d;
                if (omdVar3 == null) {
                    ood.c(kqVar2.b, (Object[]) kqVar2.c, kqVar2);
                    omd omdVar4 = (omd) kqVar2.d;
                    if (omdVar4 == null) {
                        return;
                    }
                    throw omdVar4.a();
                }
                throw omdVar3.a();
            }
            throw omdVar2.a();
        }
        throw omdVar.a();
    }

    public static void a(Context context) {
        uld uldVar = kmd.n;
        Object[] objArr = {"ica"};
        jff.a(1, objArr);
        und undVar = new und(1, objArr);
        e65.b.getClass();
        if (x65.a(context) >= 221500000) {
            int i = undVar.s;
            xb4[] xb4VarArr = new xb4[i];
            for (int i2 = 0; i2 < i; i2++) {
                xb4 xb4Var = (xb4) d.get(undVar.get(i2));
                j7f.h(xb4Var);
                xb4VarArr[i2] = xb4Var;
            }
            b(context, xb4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", undVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, xb4[] xb4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new tkf(xb4VarArr, (byte) 0));
        j7f.a("APIs must not be empty.", !arrayList.isEmpty());
        c65 c65Var = new c65(context, pe4.p, xo.g, b65.c);
        fp b2 = fp.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new mn7(0, false));
        } else {
            xtb b3 = ytb.b();
            b3.c = new xb4[]{ttd.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new eza(c65Var, b2, (byte) 11);
            e = c65Var.e(0, b3.a());
        }
        e.addOnFailureListener(new skd((byte) 4));
    }
}
