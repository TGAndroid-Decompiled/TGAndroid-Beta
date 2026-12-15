package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class i28 {
    public static final vb4[] a = new vb4[0];
    public static final vb4 b;
    public static final vb4 c;
    public static final fod d;

    static {
        vb4 vb4Var = new vb4("vision.barcode", 1L);
        vb4 vb4Var2 = new vb4("vision.custom.ica", 1L);
        vb4 vb4Var3 = new vb4("vision.face", 1L);
        vb4 vb4Var4 = new vb4("vision.ica", 1L);
        vb4 vb4Var5 = new vb4("vision.ocr", 1L);
        vb4 vb4Var6 = new vb4("mlkit.langid", 1L);
        b = vb4Var6;
        vb4 vb4Var7 = new vb4("mlkit.nlclassifier", 1L);
        vb4 vb4Var8 = new vb4("tflite_dynamite", 1L);
        vb4 vb4Var9 = new vb4("mlkit.barcode.ui", 1L);
        vb4 vb4Var10 = new vb4("mlkit.smartreply", 1L);
        c = new vb4("mlkit.segmentation.subject", 1L);
        kq kqVar = new kq((byte) 17);
        kqVar.B("barcode", vb4Var);
        kqVar.B("custom_ica", vb4Var2);
        kqVar.B("face", vb4Var3);
        kqVar.B("ica", vb4Var4);
        kqVar.B("ocr", vb4Var5);
        kqVar.B("langid", vb4Var6);
        kqVar.B("nlclassifier", vb4Var7);
        kqVar.B("tflite_dynamite", vb4Var8);
        kqVar.B("barcode_ui", vb4Var9);
        kqVar.B("smart_reply", vb4Var10);
        fmd fmdVar = (fmd) kqVar.d;
        if (fmdVar == null) {
            fod c2 = fod.c(kqVar.b, (Object[]) kqVar.c, kqVar);
            fmd fmdVar2 = (fmd) kqVar.d;
            if (fmdVar2 == null) {
                d = c2;
                kq kqVar2 = new kq((byte) 17);
                kqVar2.B("com.google.android.gms.vision.barcode", vb4Var);
                kqVar2.B("com.google.android.gms.vision.custom.ica", vb4Var2);
                kqVar2.B("com.google.android.gms.vision.face", vb4Var3);
                kqVar2.B("com.google.android.gms.vision.ica", vb4Var4);
                kqVar2.B("com.google.android.gms.vision.ocr", vb4Var5);
                kqVar2.B("com.google.android.gms.mlkit.langid", vb4Var6);
                kqVar2.B("com.google.android.gms.mlkit.nlclassifier", vb4Var7);
                kqVar2.B("com.google.android.gms.tflite_dynamite", vb4Var8);
                kqVar2.B("com.google.android.gms.mlkit_smartreply", vb4Var10);
                fmd fmdVar3 = (fmd) kqVar2.d;
                if (fmdVar3 == null) {
                    fod.c(kqVar2.b, (Object[]) kqVar2.c, kqVar2);
                    fmd fmdVar4 = (fmd) kqVar2.d;
                    if (fmdVar4 == null) {
                        return;
                    }
                    throw fmdVar4.a();
                }
                throw fmdVar3.a();
            }
            throw fmdVar2.a();
        }
        throw fmdVar.a();
    }

    public static void a(Context context) {
        lld lldVar = bmd.n;
        Object[] objArr = {"ica"};
        zef.a(1, objArr);
        lnd lndVar = new lnd(1, objArr);
        c65.b.getClass();
        if (v65.a(context) >= 221500000) {
            int i = lndVar.s;
            vb4[] vb4VarArr = new vb4[i];
            for (int i2 = 0; i2 < i; i2++) {
                vb4 vb4Var = (vb4) d.get(lndVar.get(i2));
                z6f.h(vb4Var);
                vb4VarArr[i2] = vb4Var;
            }
            b(context, vb4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", lndVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, vb4[] vb4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jkf(vb4VarArr, (byte) 0));
        z6f.a("APIs must not be empty.", !arrayList.isEmpty());
        a65 a65Var = new a65(context, ne4.p, xo.g, z55.c);
        fp b2 = fp.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new jn7(0, false));
        } else {
            qtb b3 = rtb.b();
            b3.c = new vb4[]{jtd.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new jgc(a65Var, b2, (byte) 9);
            e = a65Var.e(0, b3.a());
        }
        e.addOnFailureListener(new jkd((byte) 4));
    }
}
