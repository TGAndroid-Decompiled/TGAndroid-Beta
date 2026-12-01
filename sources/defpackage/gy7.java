package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class gy7 {
    public static final ha4[] a = new ha4[0];
    public static final ha4 b;
    public static final ha4 c;
    public static final gjd d;

    static {
        ha4 ha4Var = new ha4("vision.barcode", 1L);
        ha4 ha4Var2 = new ha4("vision.custom.ica", 1L);
        ha4 ha4Var3 = new ha4("vision.face", 1L);
        ha4 ha4Var4 = new ha4("vision.ica", 1L);
        ha4 ha4Var5 = new ha4("vision.ocr", 1L);
        ha4 ha4Var6 = new ha4("mlkit.langid", 1L);
        b = ha4Var6;
        ha4 ha4Var7 = new ha4("mlkit.nlclassifier", 1L);
        ha4 ha4Var8 = new ha4("tflite_dynamite", 1L);
        ha4 ha4Var9 = new ha4("mlkit.barcode.ui", 1L);
        ha4 ha4Var10 = new ha4("mlkit.smartreply", 1L);
        c = new ha4("mlkit.segmentation.subject", 1L);
        jp jpVar = new jp((byte) 18);
        jpVar.C("barcode", ha4Var);
        jpVar.C("custom_ica", ha4Var2);
        jpVar.C("face", ha4Var3);
        jpVar.C("ica", ha4Var4);
        jpVar.C("ocr", ha4Var5);
        jpVar.C("langid", ha4Var6);
        jpVar.C("nlclassifier", ha4Var7);
        jpVar.C("tflite_dynamite", ha4Var8);
        jpVar.C("barcode_ui", ha4Var9);
        jpVar.C("smart_reply", ha4Var10);
        ghd ghdVar = (ghd) jpVar.d;
        if (ghdVar == null) {
            gjd c2 = gjd.c(jpVar.b, (Object[]) jpVar.c, jpVar);
            ghd ghdVar2 = (ghd) jpVar.d;
            if (ghdVar2 == null) {
                d = c2;
                jp jpVar2 = new jp((byte) 18);
                jpVar2.C("com.google.android.gms.vision.barcode", ha4Var);
                jpVar2.C("com.google.android.gms.vision.custom.ica", ha4Var2);
                jpVar2.C("com.google.android.gms.vision.face", ha4Var3);
                jpVar2.C("com.google.android.gms.vision.ica", ha4Var4);
                jpVar2.C("com.google.android.gms.vision.ocr", ha4Var5);
                jpVar2.C("com.google.android.gms.mlkit.langid", ha4Var6);
                jpVar2.C("com.google.android.gms.mlkit.nlclassifier", ha4Var7);
                jpVar2.C("com.google.android.gms.tflite_dynamite", ha4Var8);
                jpVar2.C("com.google.android.gms.mlkit_smartreply", ha4Var10);
                ghd ghdVar3 = (ghd) jpVar2.d;
                if (ghdVar3 == null) {
                    gjd.c(jpVar2.b, (Object[]) jpVar2.c, jpVar2);
                    ghd ghdVar4 = (ghd) jpVar2.d;
                    if (ghdVar4 == null) {
                        return;
                    }
                    throw ghdVar4.a();
                }
                throw ghdVar3.a();
            }
            throw ghdVar2.a();
        }
        throw ghdVar.a();
    }

    public static void a(Context context) {
        mgd mgdVar = chd.n;
        Object[] objArr = {"ica"};
        w9f.a(1, objArr);
        mid midVar = new mid(1, objArr);
        z25.b.getClass();
        if (s35.a(context) >= 221500000) {
            int i = midVar.s;
            ha4[] ha4VarArr = new ha4[i];
            for (int i2 = 0; i2 < i; i2++) {
                ha4 ha4Var = (ha4) d.get(midVar.get(i2));
                w1f.h(ha4Var);
                ha4VarArr[i2] = ha4Var;
            }
            b(context, ha4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", midVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, ha4[] ha4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lff(ha4VarArr, (byte) 0));
        w1f.a("APIs must not be empty.", !arrayList.isEmpty());
        x25 x25Var = new x25(context, oc4.p, vn.g, w25.c);
        eo b2 = eo.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new jk7(0, false));
        } else {
            zob b3 = apb.b();
            b3.c = new ha4[]{lod.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new whb(x25Var, b2, false, (byte) 10);
            e = x25Var.e(0, b3.a());
        }
        e.addOnFailureListener(new kfd((byte) 4));
    }
}
