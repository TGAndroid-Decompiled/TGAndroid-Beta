package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class u28 {
    public static final sc4[] a = new sc4[0];
    public static final sc4 b;
    public static final sc4 c;
    public static final dbg d;

    static {
        sc4 sc4Var = new sc4("vision.barcode", 1L);
        sc4 sc4Var2 = new sc4("vision.custom.ica", 1L);
        sc4 sc4Var3 = new sc4("vision.face", 1L);
        sc4 sc4Var4 = new sc4("vision.ica", 1L);
        sc4 sc4Var5 = new sc4("vision.ocr", 1L);
        sc4 sc4Var6 = new sc4("mlkit.langid", 1L);
        b = sc4Var6;
        sc4 sc4Var7 = new sc4("mlkit.nlclassifier", 1L);
        sc4 sc4Var8 = new sc4("tflite_dynamite", 1L);
        sc4 sc4Var9 = new sc4("mlkit.barcode.ui", 1L);
        sc4 sc4Var10 = new sc4("mlkit.smartreply", 1L);
        c = new sc4("mlkit.segmentation.subject", 1L);
        wq wqVar = new wq((byte) 19);
        wqVar.C("barcode", sc4Var);
        wqVar.C("custom_ica", sc4Var2);
        wqVar.C("face", sc4Var3);
        wqVar.C("ica", sc4Var4);
        wqVar.C("ocr", sc4Var5);
        wqVar.C("langid", sc4Var6);
        wqVar.C("nlclassifier", sc4Var7);
        wqVar.C("tflite_dynamite", sc4Var8);
        wqVar.C("barcode_ui", sc4Var9);
        wqVar.C("smart_reply", sc4Var10);
        e9g e9gVar = (e9g) wqVar.d;
        if (e9gVar == null) {
            dbg c2 = dbg.c(wqVar.b, (Object[]) wqVar.c, wqVar);
            e9g e9gVar2 = (e9g) wqVar.d;
            if (e9gVar2 == null) {
                d = c2;
                wq wqVar2 = new wq((byte) 19);
                wqVar2.C("com.google.android.gms.vision.barcode", sc4Var);
                wqVar2.C("com.google.android.gms.vision.custom.ica", sc4Var2);
                wqVar2.C("com.google.android.gms.vision.face", sc4Var3);
                wqVar2.C("com.google.android.gms.vision.ica", sc4Var4);
                wqVar2.C("com.google.android.gms.vision.ocr", sc4Var5);
                wqVar2.C("com.google.android.gms.mlkit.langid", sc4Var6);
                wqVar2.C("com.google.android.gms.mlkit.nlclassifier", sc4Var7);
                wqVar2.C("com.google.android.gms.tflite_dynamite", sc4Var8);
                wqVar2.C("com.google.android.gms.mlkit_smartreply", sc4Var10);
                e9g e9gVar3 = (e9g) wqVar2.d;
                if (e9gVar3 == null) {
                    dbg.c(wqVar2.b, (Object[]) wqVar2.c, wqVar2);
                    e9g e9gVar4 = (e9g) wqVar2.d;
                    if (e9gVar4 == null) {
                        return;
                    }
                    throw e9gVar4.a();
                }
                throw e9gVar3.a();
            }
            throw e9gVar2.a();
        }
        throw e9gVar.a();
    }

    public static void a(Context context) {
        m8g m8gVar = a9g.n;
        Object[] objArr = {"ica"};
        l3i.a(1, objArr);
        kag kagVar = new kag(1, objArr);
        v75.b.getClass();
        if (o85.a(context) >= 221500000) {
            int i = kagVar.s;
            sc4[] sc4VarArr = new sc4[i];
            for (int i2 = 0; i2 < i; i2++) {
                sc4 sc4Var = (sc4) d.get(kagVar.get(i2));
                dvh.h(sc4Var);
                sc4VarArr[i2] = sc4Var;
            }
            b(context, sc4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", kagVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, sc4[] sc4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new f7i(sc4VarArr, (byte) 0));
        dvh.a("APIs must not be empty.", !arrayList.isEmpty());
        t75 t75Var = new t75(context, hf4.p, jp.g, s75.c);
        rp b2 = rp.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new ln7(0, false));
        } else {
            xee b3 = yee.b();
            b3.c = new sc4[]{mgg.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new ck9(t75Var, b2, false, (byte) 18);
            e = t75Var.e(0, b3.a());
        }
        e.addOnFailureListener(new pef((byte) 5));
    }
}
