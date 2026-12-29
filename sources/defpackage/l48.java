package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class l48 {
    public static final tc4[] a = new tc4[0];
    public static final tc4 b;
    public static final tc4 c;
    public static final xeg d;

    static {
        tc4 tc4Var = new tc4("vision.barcode", 1L);
        tc4 tc4Var2 = new tc4("vision.custom.ica", 1L);
        tc4 tc4Var3 = new tc4("vision.face", 1L);
        tc4 tc4Var4 = new tc4("vision.ica", 1L);
        tc4 tc4Var5 = new tc4("vision.ocr", 1L);
        tc4 tc4Var6 = new tc4("mlkit.langid", 1L);
        b = tc4Var6;
        tc4 tc4Var7 = new tc4("mlkit.nlclassifier", 1L);
        tc4 tc4Var8 = new tc4("tflite_dynamite", 1L);
        tc4 tc4Var9 = new tc4("mlkit.barcode.ui", 1L);
        tc4 tc4Var10 = new tc4("mlkit.smartreply", 1L);
        c = new tc4("mlkit.segmentation.subject", 1L);
        wq wqVar = new wq((byte) 19);
        wqVar.C("barcode", tc4Var);
        wqVar.C("custom_ica", tc4Var2);
        wqVar.C("face", tc4Var3);
        wqVar.C("ica", tc4Var4);
        wqVar.C("ocr", tc4Var5);
        wqVar.C("langid", tc4Var6);
        wqVar.C("nlclassifier", tc4Var7);
        wqVar.C("tflite_dynamite", tc4Var8);
        wqVar.C("barcode_ui", tc4Var9);
        wqVar.C("smart_reply", tc4Var10);
        ycg ycgVar = (ycg) wqVar.d;
        if (ycgVar == null) {
            xeg c2 = xeg.c(wqVar.b, (Object[]) wqVar.c, wqVar);
            ycg ycgVar2 = (ycg) wqVar.d;
            if (ycgVar2 == null) {
                d = c2;
                wq wqVar2 = new wq((byte) 19);
                wqVar2.C("com.google.android.gms.vision.barcode", tc4Var);
                wqVar2.C("com.google.android.gms.vision.custom.ica", tc4Var2);
                wqVar2.C("com.google.android.gms.vision.face", tc4Var3);
                wqVar2.C("com.google.android.gms.vision.ica", tc4Var4);
                wqVar2.C("com.google.android.gms.vision.ocr", tc4Var5);
                wqVar2.C("com.google.android.gms.mlkit.langid", tc4Var6);
                wqVar2.C("com.google.android.gms.mlkit.nlclassifier", tc4Var7);
                wqVar2.C("com.google.android.gms.tflite_dynamite", tc4Var8);
                wqVar2.C("com.google.android.gms.mlkit_smartreply", tc4Var10);
                ycg ycgVar3 = (ycg) wqVar2.d;
                if (ycgVar3 == null) {
                    xeg.c(wqVar2.b, (Object[]) wqVar2.c, wqVar2);
                    ycg ycgVar4 = (ycg) wqVar2.d;
                    if (ycgVar4 == null) {
                        return;
                    }
                    throw ycgVar4.a();
                }
                throw ycgVar3.a();
            }
            throw ycgVar2.a();
        }
        throw ycgVar.a();
    }

    public static void a(Context context) {
        gcg gcgVar = ucg.n;
        Object[] objArr = {"ica"};
        d7i.a(1, objArr);
        eeg eegVar = new eeg(1, objArr);
        w75.b.getClass();
        if (p85.a(context) >= 221500000) {
            int i = eegVar.s;
            tc4[] tc4VarArr = new tc4[i];
            for (int i2 = 0; i2 < i; i2++) {
                tc4 tc4Var = (tc4) d.get(eegVar.get(i2));
                ryh.h(tc4Var);
                tc4VarArr[i2] = tc4Var;
            }
            b(context, tc4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", eegVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, tc4[] tc4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new yai(tc4VarArr, (byte) 0));
        ryh.a("APIs must not be empty.", !arrayList.isEmpty());
        u75 u75Var = new u75(context, if4.p, jp.g, t75.c);
        rp b2 = rp.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new qo7(0, false));
        } else {
            the b3 = uhe.b();
            b3.c = new tc4[]{ekg.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new ul9(u75Var, b2, false, (byte) 18);
            e = u75Var.e(0, b3.a());
        }
        e.addOnFailureListener(new mif((byte) 5));
    }
}
