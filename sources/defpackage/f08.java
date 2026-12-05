package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class f08 {
    public static final ab4[] a = new ab4[0];
    public static final ab4 b;
    public static final ab4 c;
    public static final vld d;

    static {
        ab4 ab4Var = new ab4("vision.barcode", 1L);
        ab4 ab4Var2 = new ab4("vision.custom.ica", 1L);
        ab4 ab4Var3 = new ab4("vision.face", 1L);
        ab4 ab4Var4 = new ab4("vision.ica", 1L);
        ab4 ab4Var5 = new ab4("vision.ocr", 1L);
        ab4 ab4Var6 = new ab4("mlkit.langid", 1L);
        b = ab4Var6;
        ab4 ab4Var7 = new ab4("mlkit.nlclassifier", 1L);
        ab4 ab4Var8 = new ab4("tflite_dynamite", 1L);
        ab4 ab4Var9 = new ab4("mlkit.barcode.ui", 1L);
        ab4 ab4Var10 = new ab4("mlkit.smartreply", 1L);
        c = new ab4("mlkit.segmentation.subject", 1L);
        xp xpVar = new xp((byte) 17);
        xpVar.C("barcode", ab4Var);
        xpVar.C("custom_ica", ab4Var2);
        xpVar.C("face", ab4Var3);
        xpVar.C("ica", ab4Var4);
        xpVar.C("ocr", ab4Var5);
        xpVar.C("langid", ab4Var6);
        xpVar.C("nlclassifier", ab4Var7);
        xpVar.C("tflite_dynamite", ab4Var8);
        xpVar.C("barcode_ui", ab4Var9);
        xpVar.C("smart_reply", ab4Var10);
        ujd ujdVar = (ujd) xpVar.d;
        if (ujdVar == null) {
            vld c2 = vld.c(xpVar.b, (Object[]) xpVar.c, xpVar);
            ujd ujdVar2 = (ujd) xpVar.d;
            if (ujdVar2 == null) {
                d = c2;
                xp xpVar2 = new xp((byte) 17);
                xpVar2.C("com.google.android.gms.vision.barcode", ab4Var);
                xpVar2.C("com.google.android.gms.vision.custom.ica", ab4Var2);
                xpVar2.C("com.google.android.gms.vision.face", ab4Var3);
                xpVar2.C("com.google.android.gms.vision.ica", ab4Var4);
                xpVar2.C("com.google.android.gms.vision.ocr", ab4Var5);
                xpVar2.C("com.google.android.gms.mlkit.langid", ab4Var6);
                xpVar2.C("com.google.android.gms.mlkit.nlclassifier", ab4Var7);
                xpVar2.C("com.google.android.gms.tflite_dynamite", ab4Var8);
                xpVar2.C("com.google.android.gms.mlkit_smartreply", ab4Var10);
                ujd ujdVar3 = (ujd) xpVar2.d;
                if (ujdVar3 == null) {
                    vld.c(xpVar2.b, (Object[]) xpVar2.c, xpVar2);
                    ujd ujdVar4 = (ujd) xpVar2.d;
                    if (ujdVar4 == null) {
                        return;
                    }
                    throw ujdVar4.a();
                }
                throw ujdVar3.a();
            }
            throw ujdVar2.a();
        }
        throw ujdVar.a();
    }

    public static void a(Context context) {
        ajd ajdVar = qjd.n;
        Object[] objArr = {"ica"};
        ocf.a(1, objArr);
        bld bldVar = new bld(1, objArr);
        c45.b.getClass();
        if (v45.a(context) >= 221500000) {
            int i = bldVar.s;
            ab4[] ab4VarArr = new ab4[i];
            for (int i2 = 0; i2 < i; i2++) {
                ab4 ab4Var = (ab4) d.get(bldVar.get(i2));
                n4f.h(ab4Var);
                ab4VarArr[i2] = ab4Var;
            }
            b(context, ab4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", bldVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, ab4[] ab4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new aif(ab4VarArr, (byte) 0));
        n4f.a("APIs must not be empty.", !arrayList.isEmpty());
        a45 a45Var = new a45(context, sd4.p, ko.g, z35.c);
        so b2 = so.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new nl7(0, false));
        } else {
            grb b3 = hrb.b();
            b3.c = new ab4[]{brd.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new wqb(a45Var, b2, false, (byte) 8);
            e = a45Var.e(0, b3.a());
        }
        e.addOnFailureListener(new yhd((byte) 4));
    }
}
