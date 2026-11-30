package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class cx7 {
    public static final l94[] a = new l94[0];
    public static final l94 b;
    public static final l94 c;
    public static final did d;

    static {
        l94 l94Var = new l94("vision.barcode", 1L);
        l94 l94Var2 = new l94("vision.custom.ica", 1L);
        l94 l94Var3 = new l94("vision.face", 1L);
        l94 l94Var4 = new l94("vision.ica", 1L);
        l94 l94Var5 = new l94("vision.ocr", 1L);
        l94 l94Var6 = new l94("mlkit.langid", 1L);
        b = l94Var6;
        l94 l94Var7 = new l94("mlkit.nlclassifier", 1L);
        l94 l94Var8 = new l94("tflite_dynamite", 1L);
        l94 l94Var9 = new l94("mlkit.barcode.ui", 1L);
        l94 l94Var10 = new l94("mlkit.smartreply", 1L);
        c = new l94("mlkit.segmentation.subject", 1L);
        kp kpVar = new kp((byte) 18);
        kpVar.D("barcode", l94Var);
        kpVar.D("custom_ica", l94Var2);
        kpVar.D("face", l94Var3);
        kpVar.D("ica", l94Var4);
        kpVar.D("ocr", l94Var5);
        kpVar.D("langid", l94Var6);
        kpVar.D("nlclassifier", l94Var7);
        kpVar.D("tflite_dynamite", l94Var8);
        kpVar.D("barcode_ui", l94Var9);
        kpVar.D("smart_reply", l94Var10);
        dgd dgdVar = (dgd) kpVar.d;
        if (dgdVar == null) {
            did c2 = did.c(kpVar.b, (Object[]) kpVar.c, kpVar);
            dgd dgdVar2 = (dgd) kpVar.d;
            if (dgdVar2 == null) {
                d = c2;
                kp kpVar2 = new kp((byte) 18);
                kpVar2.D("com.google.android.gms.vision.barcode", l94Var);
                kpVar2.D("com.google.android.gms.vision.custom.ica", l94Var2);
                kpVar2.D("com.google.android.gms.vision.face", l94Var3);
                kpVar2.D("com.google.android.gms.vision.ica", l94Var4);
                kpVar2.D("com.google.android.gms.vision.ocr", l94Var5);
                kpVar2.D("com.google.android.gms.mlkit.langid", l94Var6);
                kpVar2.D("com.google.android.gms.mlkit.nlclassifier", l94Var7);
                kpVar2.D("com.google.android.gms.tflite_dynamite", l94Var8);
                kpVar2.D("com.google.android.gms.mlkit_smartreply", l94Var10);
                dgd dgdVar3 = (dgd) kpVar2.d;
                if (dgdVar3 == null) {
                    did.c(kpVar2.b, (Object[]) kpVar2.c, kpVar2);
                    dgd dgdVar4 = (dgd) kpVar2.d;
                    if (dgdVar4 == null) {
                        return;
                    }
                    throw dgdVar4.a();
                }
                throw dgdVar3.a();
            }
            throw dgdVar2.a();
        }
        throw dgdVar.a();
    }

    public static void a(Context context) {
        jfd jfdVar = zfd.n;
        Object[] objArr = {"ica"};
        t8f.a(1, objArr);
        jhd jhdVar = new jhd(1, objArr);
        a25.b.getClass();
        if (u25.a(context) >= 221500000) {
            int i = jhdVar.s;
            l94[] l94VarArr = new l94[i];
            for (int i2 = 0; i2 < i; i2++) {
                l94 l94Var = (l94) d.get(jhdVar.get(i2));
                r0f.h(l94Var);
                l94VarArr[i2] = l94Var;
            }
            b(context, l94VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", jhdVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, l94[] l94VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jef(l94VarArr, (byte) 0));
        r0f.a("APIs must not be empty.", !arrayList.isEmpty());
        y15 y15Var = new y15(context, sb4.p, wn.g, x15.c);
        fo b2 = fo.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new ij7(0, false));
        } else {
            tnb b3 = unb.b();
            b3.c = new l94[]{hnd.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new gbb(y15Var, b2, (byte) 11);
            e = y15Var.e(0, b3.a());
        }
        e.addOnFailureListener(new hed((byte) 4));
    }
}
