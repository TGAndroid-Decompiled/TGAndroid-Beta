package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class la8 {
    public static final ig4[] a = new ig4[0];
    public static final ig4 b;
    public static final ig4 c;
    public static final wkf d;

    static {
        ig4 ig4Var = new ig4("vision.barcode", 1L);
        ig4 ig4Var2 = new ig4("vision.custom.ica", 1L);
        ig4 ig4Var3 = new ig4("vision.face", 1L);
        ig4 ig4Var4 = new ig4("vision.ica", 1L);
        ig4 ig4Var5 = new ig4("vision.ocr", 1L);
        ig4 ig4Var6 = new ig4("mlkit.langid", 1L);
        b = ig4Var6;
        ig4 ig4Var7 = new ig4("mlkit.nlclassifier", 1L);
        ig4 ig4Var8 = new ig4("tflite_dynamite", 1L);
        ig4 ig4Var9 = new ig4("mlkit.barcode.ui", 1L);
        ig4 ig4Var10 = new ig4("mlkit.smartreply", 1L);
        c = new ig4("mlkit.segmentation.subject", 1L);
        jr jrVar = new jr((byte) 19);
        jrVar.D("barcode", ig4Var);
        jrVar.D("custom_ica", ig4Var2);
        jrVar.D("face", ig4Var3);
        jrVar.D("ica", ig4Var4);
        jrVar.D("ocr", ig4Var5);
        jrVar.D("langid", ig4Var6);
        jrVar.D("nlclassifier", ig4Var7);
        jrVar.D("tflite_dynamite", ig4Var8);
        jrVar.D("barcode_ui", ig4Var9);
        jrVar.D("smart_reply", ig4Var10);
        xif xifVar = (xif) jrVar.d;
        if (xifVar == null) {
            wkf c2 = wkf.c(jrVar.b, (Object[]) jrVar.c, jrVar);
            xif xifVar2 = (xif) jrVar.d;
            if (xifVar2 == null) {
                d = c2;
                jr jrVar2 = new jr((byte) 19);
                jrVar2.D("com.google.android.gms.vision.barcode", ig4Var);
                jrVar2.D("com.google.android.gms.vision.custom.ica", ig4Var2);
                jrVar2.D("com.google.android.gms.vision.face", ig4Var3);
                jrVar2.D("com.google.android.gms.vision.ica", ig4Var4);
                jrVar2.D("com.google.android.gms.vision.ocr", ig4Var5);
                jrVar2.D("com.google.android.gms.mlkit.langid", ig4Var6);
                jrVar2.D("com.google.android.gms.mlkit.nlclassifier", ig4Var7);
                jrVar2.D("com.google.android.gms.tflite_dynamite", ig4Var8);
                jrVar2.D("com.google.android.gms.mlkit_smartreply", ig4Var10);
                xif xifVar3 = (xif) jrVar2.d;
                if (xifVar3 == null) {
                    wkf.c(jrVar2.b, (Object[]) jrVar2.c, jrVar2);
                    xif xifVar4 = (xif) jrVar2.d;
                    if (xifVar4 == null) {
                        return;
                    }
                    throw xifVar4.a();
                }
                throw xifVar3.a();
            }
            throw xifVar2.a();
        }
        throw xifVar.a();
    }

    public static void a(Context context) {
        fif fifVar = tif.n;
        Object[] objArr = {"ica"};
        pch.a(1, objArr);
        dkf dkfVar = new dkf(1, objArr);
        xb5.b.getClass();
        if (rc5.a(context) >= 221500000) {
            int i = dkfVar.s;
            ig4[] ig4VarArr = new ig4[i];
            for (int i2 = 0; i2 < i; i2++) {
                ig4 ig4Var = (ig4) d.get(dkfVar.get(i2));
                g4h.h(ig4Var);
                ig4VarArr[i2] = ig4Var;
            }
            b(context, ig4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", dkfVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, ig4[] ig4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xgh(ig4VarArr, (byte) 0));
        g4h.a("APIs must not be empty.", !arrayList.isEmpty());
        vb5 vb5Var = new vb5(context, aj4.p, wp.g, ub5.c);
        eq b2 = eq.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new ou7(0, false));
        } else {
            knd b3 = lnd.b();
            b3.c = new ig4[]{dqf.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new x5b(vb5Var, b2, (byte) 12);
            e = vb5Var.e(0, b3.a());
        }
        e.addOnFailureListener(new boe((byte) 5));
    }
}
