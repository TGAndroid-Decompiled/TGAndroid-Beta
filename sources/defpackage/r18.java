package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class r18 {
    public static final ib4[] a = new ib4[0];
    public static final ib4 b;
    public static final ib4 c;
    public static final tmd d;

    static {
        ib4 ib4Var = new ib4("vision.barcode", 1L);
        ib4 ib4Var2 = new ib4("vision.custom.ica", 1L);
        ib4 ib4Var3 = new ib4("vision.face", 1L);
        ib4 ib4Var4 = new ib4("vision.ica", 1L);
        ib4 ib4Var5 = new ib4("vision.ocr", 1L);
        ib4 ib4Var6 = new ib4("mlkit.langid", 1L);
        b = ib4Var6;
        ib4 ib4Var7 = new ib4("mlkit.nlclassifier", 1L);
        ib4 ib4Var8 = new ib4("tflite_dynamite", 1L);
        ib4 ib4Var9 = new ib4("mlkit.barcode.ui", 1L);
        ib4 ib4Var10 = new ib4("mlkit.smartreply", 1L);
        c = new ib4("mlkit.segmentation.subject", 1L);
        jq jqVar = new jq((byte) 17);
        jqVar.C("barcode", ib4Var);
        jqVar.C("custom_ica", ib4Var2);
        jqVar.C("face", ib4Var3);
        jqVar.C("ica", ib4Var4);
        jqVar.C("ocr", ib4Var5);
        jqVar.C("langid", ib4Var6);
        jqVar.C("nlclassifier", ib4Var7);
        jqVar.C("tflite_dynamite", ib4Var8);
        jqVar.C("barcode_ui", ib4Var9);
        jqVar.C("smart_reply", ib4Var10);
        tkd tkdVar = (tkd) jqVar.d;
        if (tkdVar == null) {
            tmd c2 = tmd.c(jqVar.b, (Object[]) jqVar.c, jqVar);
            tkd tkdVar2 = (tkd) jqVar.d;
            if (tkdVar2 == null) {
                d = c2;
                jq jqVar2 = new jq((byte) 17);
                jqVar2.C("com.google.android.gms.vision.barcode", ib4Var);
                jqVar2.C("com.google.android.gms.vision.custom.ica", ib4Var2);
                jqVar2.C("com.google.android.gms.vision.face", ib4Var3);
                jqVar2.C("com.google.android.gms.vision.ica", ib4Var4);
                jqVar2.C("com.google.android.gms.vision.ocr", ib4Var5);
                jqVar2.C("com.google.android.gms.mlkit.langid", ib4Var6);
                jqVar2.C("com.google.android.gms.mlkit.nlclassifier", ib4Var7);
                jqVar2.C("com.google.android.gms.tflite_dynamite", ib4Var8);
                jqVar2.C("com.google.android.gms.mlkit_smartreply", ib4Var10);
                tkd tkdVar3 = (tkd) jqVar2.d;
                if (tkdVar3 == null) {
                    tmd.c(jqVar2.b, (Object[]) jqVar2.c, jqVar2);
                    tkd tkdVar4 = (tkd) jqVar2.d;
                    if (tkdVar4 == null) {
                        return;
                    }
                    throw tkdVar4.a();
                }
                throw tkdVar3.a();
            }
            throw tkdVar2.a();
        }
        throw tkdVar.a();
    }

    public static void a(Context context) {
        zjd zjdVar = pkd.n;
        Object[] objArr = {"ica"};
        odf.a(1, objArr);
        zld zldVar = new zld(1, objArr);
        m55.b.getClass();
        if (f65.a(context) >= 221500000) {
            int i = zldVar.s;
            ib4[] ib4VarArr = new ib4[i];
            for (int i2 = 0; i2 < i; i2++) {
                ib4 ib4Var = (ib4) d.get(zldVar.get(i2));
                o5f.h(ib4Var);
                ib4VarArr[i2] = ib4Var;
            }
            b(context, ib4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", zldVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, ib4[] ib4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zif(ib4VarArr, (byte) 0));
        o5f.a("APIs must not be empty.", !arrayList.isEmpty());
        k55 k55Var = new k55(context, ae4.p, wo.g, j55.c);
        ep b2 = ep.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new zm7(0, false));
        } else {
            isb b3 = jsb.b();
            b3.c = new ib4[]{yrd.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new yxa(k55Var, b2, (byte) 11);
            e = k55Var.e(0, b3.a());
        }
        e.addOnFailureListener(new xid((byte) 4));
    }
}
