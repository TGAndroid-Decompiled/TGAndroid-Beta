package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;
public final class bv implements RequestDelegate {
    public final byte a = 6;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public bv(int i, boolean[] zArr, File file, tke tkeVar, ArrayList arrayList, Activity activity) {
        this.b = i;
        this.c = zArr;
        this.d = file;
        this.e = tkeVar;
        this.f = arrayList;
        this.g = activity;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                pm.h3(new cv((l) obj5, this.b, (fv) obj4, tLObject, (String) obj3, (av) obj2, (oce) obj, (byte) 0));
                return;
            case 1:
                pm.h3(new cv(tLObject, (bf) obj5, (Context) obj4, this.b, (vje) obj3, (wue) obj2, (cg5) obj));
                return;
            case 2:
                String str = LaunchActivity.I1;
                pm.h3(new cv((LaunchActivity) obj5, tLObject, this.b, (jl3) obj4, (e) obj2, (s8d) obj, (String) obj3));
                return;
            case 3:
                pm.h3(new ul0(tLObject, (e) obj5, (m7c) obj4, (br8) obj3, (ctg) obj2, this.b, jxbVar, (pge) obj, (byte) 5));
                return;
            case 4:
                Context context = (Context) obj5;
                wue wueVar = (wue) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                cj9 cj9Var = (cj9) obj;
                if (tLObject != null) {
                    if (tLObject instanceof nhd) {
                        pm.h3(new vb7((nhd) tLObject, context, wueVar, bArr, eVar, cj9Var, (byte) 29));
                        return;
                    } else if (tLObject instanceof ohd) {
                        pm.i3(new uf9(eVar, context, wueVar, cj9Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof mhd) {
                        pm.i3(new lw8(eVar, i, cj9Var, (byte) 4), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (jxbVar != null && "AD_EXPIRED".equalsIgnoreCase(jxbVar.text)) {
                    pm.i3(new uf9(eVar, context, wueVar, cj9Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
            case 5:
                pm.h3(new cv((hba) obj5, tLObject, (k1c) obj4, (n3c) obj2, (waa) obj, this.b, (String) obj3, (byte) 17));
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                tke tkeVar = (tke) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof l8d) {
                    gg7.w1(i).d4((l8d) tLObject, false);
                }
                if (zArr[0] && file.exists() && tkeVar.rating < 4) {
                    hba.S(l5.a(zhf.w0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, rf6.M0(2131752545, null), 1).show();
                    return;
                }
                return;
        }
    }

    public bv(bf bfVar, Context context, int i, vje vjeVar, wue wueVar, cg5 cg5Var) {
        this.c = bfVar;
        this.d = context;
        this.b = i;
        this.e = vjeVar;
        this.f = wueVar;
        this.g = cg5Var;
    }

    public bv(hba hbaVar, k1c k1cVar, n3c n3cVar, waa waaVar, int i, String str) {
        this.c = hbaVar;
        this.d = k1cVar;
        this.f = n3cVar;
        this.g = waaVar;
        this.b = i;
        this.e = str;
    }

    public bv(Context context, wue wueVar, byte[] bArr, e eVar, cj9 cj9Var, int i) {
        this.c = context;
        this.d = wueVar;
        this.e = bArr;
        this.f = eVar;
        this.g = cj9Var;
        this.b = i;
    }

    public bv(e eVar, m7c m7cVar, br8 br8Var, ctg ctgVar, int i, pge pgeVar) {
        this.c = eVar;
        this.d = m7cVar;
        this.e = br8Var;
        this.f = ctgVar;
        this.b = i;
        this.g = pgeVar;
    }

    public bv(l lVar, int i, fv fvVar, String str, av avVar, oce oceVar) {
        this.c = lVar;
        this.b = i;
        this.d = fvVar;
        this.e = str;
        this.f = avVar;
        this.g = oceVar;
    }

    public bv(LaunchActivity launchActivity, int i, jl3 jl3Var, e eVar, s8d s8dVar, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = jl3Var;
        this.f = eVar;
        this.g = s8dVar;
        this.e = str;
    }
}
