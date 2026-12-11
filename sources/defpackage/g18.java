package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class g18 {
    public static final hb4[] a = new hb4[0];
    public static final hb4 b;
    public static final hb4 c;
    public static final mmd d;

    static {
        hb4 hb4Var = new hb4("vision.barcode", 1L);
        hb4 hb4Var2 = new hb4("vision.custom.ica", 1L);
        hb4 hb4Var3 = new hb4("vision.face", 1L);
        hb4 hb4Var4 = new hb4("vision.ica", 1L);
        hb4 hb4Var5 = new hb4("vision.ocr", 1L);
        hb4 hb4Var6 = new hb4("mlkit.langid", 1L);
        b = hb4Var6;
        hb4 hb4Var7 = new hb4("mlkit.nlclassifier", 1L);
        hb4 hb4Var8 = new hb4("tflite_dynamite", 1L);
        hb4 hb4Var9 = new hb4("mlkit.barcode.ui", 1L);
        hb4 hb4Var10 = new hb4("mlkit.smartreply", 1L);
        c = new hb4("mlkit.segmentation.subject", 1L);
        jq jqVar = new jq((byte) 17);
        jqVar.D("barcode", hb4Var);
        jqVar.D("custom_ica", hb4Var2);
        jqVar.D("face", hb4Var3);
        jqVar.D("ica", hb4Var4);
        jqVar.D("ocr", hb4Var5);
        jqVar.D("langid", hb4Var6);
        jqVar.D("nlclassifier", hb4Var7);
        jqVar.D("tflite_dynamite", hb4Var8);
        jqVar.D("barcode_ui", hb4Var9);
        jqVar.D("smart_reply", hb4Var10);
        lkd lkdVar = (lkd) jqVar.d;
        if (lkdVar == null) {
            mmd c2 = mmd.c(jqVar.b, (Object[]) jqVar.c, jqVar);
            lkd lkdVar2 = (lkd) jqVar.d;
            if (lkdVar2 == null) {
                d = c2;
                jq jqVar2 = new jq((byte) 17);
                jqVar2.D("com.google.android.gms.vision.barcode", hb4Var);
                jqVar2.D("com.google.android.gms.vision.custom.ica", hb4Var2);
                jqVar2.D("com.google.android.gms.vision.face", hb4Var3);
                jqVar2.D("com.google.android.gms.vision.ica", hb4Var4);
                jqVar2.D("com.google.android.gms.vision.ocr", hb4Var5);
                jqVar2.D("com.google.android.gms.mlkit.langid", hb4Var6);
                jqVar2.D("com.google.android.gms.mlkit.nlclassifier", hb4Var7);
                jqVar2.D("com.google.android.gms.tflite_dynamite", hb4Var8);
                jqVar2.D("com.google.android.gms.mlkit_smartreply", hb4Var10);
                lkd lkdVar3 = (lkd) jqVar2.d;
                if (lkdVar3 == null) {
                    mmd.c(jqVar2.b, (Object[]) jqVar2.c, jqVar2);
                    lkd lkdVar4 = (lkd) jqVar2.d;
                    if (lkdVar4 == null) {
                        return;
                    }
                    throw lkdVar4.a();
                }
                throw lkdVar3.a();
            }
            throw lkdVar2.a();
        }
        throw lkdVar.a();
    }

    public static void a(Context context) {
        rjd rjdVar = hkd.n;
        Object[] objArr = {"ica"};
        gdf.a(1, objArr);
        sld sldVar = new sld(1, objArr);
        m55.b.getClass();
        if (f65.a(context) >= 221500000) {
            int i = sldVar.s;
            hb4[] hb4VarArr = new hb4[i];
            for (int i2 = 0; i2 < i; i2++) {
                hb4 hb4Var = (hb4) d.get(sldVar.get(i2));
                f5f.h(hb4Var);
                hb4VarArr[i2] = hb4Var;
            }
            b(context, hb4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", sldVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, hb4[] hb4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new rif(hb4VarArr, (byte) 0));
        f5f.a("APIs must not be empty.", !arrayList.isEmpty());
        k55 k55Var = new k55(context, zd4.p, wo.g, j55.c);
        ep b2 = ep.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new mm7(0, false));
        } else {
            esb b3 = fsb.b();
            b3.c = new hb4[]{srd.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new sxa(k55Var, b2, (byte) 11);
            e = k55Var.e(0, b3.a());
        }
        e.addOnFailureListener(new pid((byte) 4));
    }
}
