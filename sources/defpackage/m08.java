package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class m08 {
    public static final eb4[] a = new eb4[0];
    public static final eb4 b;
    public static final eb4 c;
    public static final amd d;

    static {
        eb4 eb4Var = new eb4("vision.barcode", 1L);
        eb4 eb4Var2 = new eb4("vision.custom.ica", 1L);
        eb4 eb4Var3 = new eb4("vision.face", 1L);
        eb4 eb4Var4 = new eb4("vision.ica", 1L);
        eb4 eb4Var5 = new eb4("vision.ocr", 1L);
        eb4 eb4Var6 = new eb4("mlkit.langid", 1L);
        b = eb4Var6;
        eb4 eb4Var7 = new eb4("mlkit.nlclassifier", 1L);
        eb4 eb4Var8 = new eb4("tflite_dynamite", 1L);
        eb4 eb4Var9 = new eb4("mlkit.barcode.ui", 1L);
        eb4 eb4Var10 = new eb4("mlkit.smartreply", 1L);
        c = new eb4("mlkit.segmentation.subject", 1L);
        cq cqVar = new cq((byte) 17);
        cqVar.D("barcode", eb4Var);
        cqVar.D("custom_ica", eb4Var2);
        cqVar.D("face", eb4Var3);
        cqVar.D("ica", eb4Var4);
        cqVar.D("ocr", eb4Var5);
        cqVar.D("langid", eb4Var6);
        cqVar.D("nlclassifier", eb4Var7);
        cqVar.D("tflite_dynamite", eb4Var8);
        cqVar.D("barcode_ui", eb4Var9);
        cqVar.D("smart_reply", eb4Var10);
        akd akdVar = (akd) cqVar.d;
        if (akdVar == null) {
            amd c2 = amd.c(cqVar.b, (Object[]) cqVar.c, cqVar);
            akd akdVar2 = (akd) cqVar.d;
            if (akdVar2 == null) {
                d = c2;
                cq cqVar2 = new cq((byte) 17);
                cqVar2.D("com.google.android.gms.vision.barcode", eb4Var);
                cqVar2.D("com.google.android.gms.vision.custom.ica", eb4Var2);
                cqVar2.D("com.google.android.gms.vision.face", eb4Var3);
                cqVar2.D("com.google.android.gms.vision.ica", eb4Var4);
                cqVar2.D("com.google.android.gms.vision.ocr", eb4Var5);
                cqVar2.D("com.google.android.gms.mlkit.langid", eb4Var6);
                cqVar2.D("com.google.android.gms.mlkit.nlclassifier", eb4Var7);
                cqVar2.D("com.google.android.gms.tflite_dynamite", eb4Var8);
                cqVar2.D("com.google.android.gms.mlkit_smartreply", eb4Var10);
                akd akdVar3 = (akd) cqVar2.d;
                if (akdVar3 == null) {
                    amd.c(cqVar2.b, (Object[]) cqVar2.c, cqVar2);
                    akd akdVar4 = (akd) cqVar2.d;
                    if (akdVar4 == null) {
                        return;
                    }
                    throw akdVar4.a();
                }
                throw akdVar3.a();
            }
            throw akdVar2.a();
        }
        throw akdVar.a();
    }

    public static void a(Context context) {
        gjd gjdVar = wjd.n;
        Object[] objArr = {"ica"};
        ucf.a(1, objArr);
        gld gldVar = new gld(1, objArr);
        i45.b.getClass();
        if (b55.a(context) >= 221500000) {
            int i = gldVar.s;
            eb4[] eb4VarArr = new eb4[i];
            for (int i2 = 0; i2 < i; i2++) {
                eb4 eb4Var = (eb4) d.get(gldVar.get(i2));
                r4f.h(eb4Var);
                eb4VarArr[i2] = eb4Var;
            }
            b(context, eb4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", gldVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, eb4[] eb4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gif(eb4VarArr, (byte) 0));
        r4f.a("APIs must not be empty.", !arrayList.isEmpty());
        g45 g45Var = new g45(context, wd4.p, po.g, f45.c);
        xo b2 = xo.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new tl7(0, false));
        } else {
            nrb b3 = orb.b();
            b3.c = new eb4[]{grd.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new cxa(g45Var, b2, (byte) 11);
            e = g45Var.e(0, b3.a());
        }
        e.addOnFailureListener(new eid((byte) 4));
    }
}
