package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
public abstract class b08 {
    public static final sa4[] a = new sa4[0];
    public static final sa4 b;
    public static final sa4 c;
    public static final nmg d;

    static {
        sa4 sa4Var = new sa4("vision.barcode", 1L);
        sa4 sa4Var2 = new sa4("vision.custom.ica", 1L);
        sa4 sa4Var3 = new sa4("vision.face", 1L);
        sa4 sa4Var4 = new sa4("vision.ica", 1L);
        sa4 sa4Var5 = new sa4("vision.ocr", 1L);
        sa4 sa4Var6 = new sa4("mlkit.langid", 1L);
        b = sa4Var6;
        sa4 sa4Var7 = new sa4("mlkit.nlclassifier", 1L);
        sa4 sa4Var8 = new sa4("tflite_dynamite", 1L);
        sa4 sa4Var9 = new sa4("mlkit.barcode.ui", 1L);
        sa4 sa4Var10 = new sa4("mlkit.smartreply", 1L);
        c = new sa4("mlkit.segmentation.subject", 1L);
        yq yqVar = new yq((byte) 22);
        yqVar.G("barcode", sa4Var);
        yqVar.G("custom_ica", sa4Var2);
        yqVar.G("face", sa4Var3);
        yqVar.G("ica", sa4Var4);
        yqVar.G("ocr", sa4Var5);
        yqVar.G("langid", sa4Var6);
        yqVar.G("nlclassifier", sa4Var7);
        yqVar.G("tflite_dynamite", sa4Var8);
        yqVar.G("barcode_ui", sa4Var9);
        yqVar.G("smart_reply", sa4Var10);
        nkg nkgVar = (nkg) yqVar.d;
        if (nkgVar == null) {
            nmg c2 = nmg.c(yqVar.b, (Object[]) yqVar.c, yqVar);
            nkg nkgVar2 = (nkg) yqVar.d;
            if (nkgVar2 == null) {
                d = c2;
                yq yqVar2 = new yq((byte) 22);
                yqVar2.G("com.google.android.gms.vision.barcode", sa4Var);
                yqVar2.G("com.google.android.gms.vision.custom.ica", sa4Var2);
                yqVar2.G("com.google.android.gms.vision.face", sa4Var3);
                yqVar2.G("com.google.android.gms.vision.ica", sa4Var4);
                yqVar2.G("com.google.android.gms.vision.ocr", sa4Var5);
                yqVar2.G("com.google.android.gms.mlkit.langid", sa4Var6);
                yqVar2.G("com.google.android.gms.mlkit.nlclassifier", sa4Var7);
                yqVar2.G("com.google.android.gms.tflite_dynamite", sa4Var8);
                yqVar2.G("com.google.android.gms.mlkit_smartreply", sa4Var10);
                nkg nkgVar3 = (nkg) yqVar2.d;
                if (nkgVar3 == null) {
                    nmg.c(yqVar2.b, (Object[]) yqVar2.c, yqVar2);
                    nkg nkgVar4 = (nkg) yqVar2.d;
                    if (nkgVar4 == null) {
                        return;
                    }
                    throw nkgVar4.a();
                }
                throw nkgVar3.a();
            }
            throw nkgVar2.a();
        }
        throw nkgVar.a();
    }

    public static void a(Context context) {
        vjg vjgVar = jkg.n;
        Object[] objArr = {"ica"};
        sfi.a(1, objArr);
        tlg tlgVar = new tlg(1, objArr);
        b55.b.getClass();
        if (u55.a(context) >= 221500000) {
            int i = tlgVar.s;
            sa4[] sa4VarArr = new sa4[i];
            for (int i2 = 0; i2 < i; i2++) {
                sa4 sa4Var = (sa4) d.get(tlgVar.get(i2));
                z6i.h(sa4Var);
                sa4VarArr[i2] = sa4Var;
            }
            b(context, sa4VarArr);
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", tlgVar));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }

    public static void b(Context context, sa4[] sa4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lii(sa4VarArr, (byte) 0));
        z6i.a("APIs must not be empty.", !arrayList.isEmpty());
        z45 z45Var = new z45(context, fd4.p, lp.g, y45.c);
        tp b2 = tp.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new kk7(0, false));
        } else {
            wqe b3 = xqe.b();
            b3.c = new sa4[]{wrg.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new xc9(z45Var, b2, (byte) 25);
            e = z45Var.e(0, b3.a());
        }
        e.addOnFailureListener(new pqf((byte) 5));
    }
}
