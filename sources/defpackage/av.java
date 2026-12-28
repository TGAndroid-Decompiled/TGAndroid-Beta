package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;
public final class av implements RequestDelegate {
    public final byte a = 6;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public av(int i, boolean[] zArr, File file, v8e v8eVar, ArrayList arrayList, Activity activity) {
        this.b = i;
        this.c = zArr;
        this.d = file;
        this.e = v8eVar;
        this.f = arrayList;
        this.g = activity;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                nm.h3(new bv((l) obj5, this.b, (ev) obj4, tLObject, (String) obj3, (zu) obj2, (q0e) obj, (byte) 0));
                return;
            case 1:
                nm.h3(new bv(tLObject, (ze) obj5, (Context) obj4, this.b, (x7e) obj3, (wie) obj2, (zi5) obj));
                return;
            case 2:
                String str = LaunchActivity.I1;
                nm.h3(new bv((LaunchActivity) obj5, tLObject, this.b, (zm3) obj4, (e) obj2, (qzc) obj, (String) obj3));
                return;
            case 3:
                nm.h3(new am0(tLObject, (e) obj5, (r8c) obj4, (hu8) obj3, (thg) obj2, this.b, tL_error, (r4e) obj, (byte) 5));
                return;
            case 4:
                Context context = (Context) obj5;
                wie wieVar = (wie) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                or9 or9Var = (or9) obj;
                if (tLObject != null) {
                    if (tLObject instanceof r6d) {
                        nm.h3(new jf7((r6d) tLObject, context, wieVar, bArr, eVar, or9Var, (byte) 29));
                        return;
                    } else if (tLObject instanceof s6d) {
                        nm.i3(new nj9(eVar, context, wieVar, or9Var, (byte) 0), 200L);
                        return;
                    } else if (tLObject instanceof q6d) {
                        nm.i3(new wz8(eVar, i, or9Var, (byte) 4), 200L);
                        return;
                    } else {
                        return;
                    }
                } else if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    nm.i3(new nj9(eVar, context, wieVar, or9Var, (byte) 1), 200L);
                    return;
                } else {
                    return;
                }
            case 5:
                nm.h3(new bv((vfa) obj5, tLObject, (p3c) obj4, (TLRPC.TL_inputMediaUploadedDocument) obj2, (hfa) obj, this.b, (String) obj3, (byte) 17));
                return;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                v8e v8eVar = (v8e) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof jzc) {
                    gj7.w1(i).f4((jzc) tLObject, false);
                }
                if (zArr[0] && file.exists() && v8eVar.rating < 4) {
                    vfa.S(j5.a(b6f.w0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, ki6.M0(2131752545, null), 1).show();
                    return;
                }
                return;
        }
    }

    public av(ze zeVar, Context context, int i, x7e x7eVar, wie wieVar, zi5 zi5Var) {
        this.c = zeVar;
        this.d = context;
        this.b = i;
        this.e = x7eVar;
        this.f = wieVar;
        this.g = zi5Var;
    }

    public av(vfa vfaVar, p3c p3cVar, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, hfa hfaVar, int i, String str) {
        this.c = vfaVar;
        this.d = p3cVar;
        this.f = tL_inputMediaUploadedDocument;
        this.g = hfaVar;
        this.b = i;
        this.e = str;
    }

    public av(Context context, wie wieVar, byte[] bArr, e eVar, or9 or9Var, int i) {
        this.c = context;
        this.d = wieVar;
        this.e = bArr;
        this.f = eVar;
        this.g = or9Var;
        this.b = i;
    }

    public av(e eVar, r8c r8cVar, hu8 hu8Var, thg thgVar, int i, r4e r4eVar) {
        this.c = eVar;
        this.d = r8cVar;
        this.e = hu8Var;
        this.f = thgVar;
        this.b = i;
        this.g = r4eVar;
    }

    public av(l lVar, int i, ev evVar, String str, zu zuVar, q0e q0eVar) {
        this.c = lVar;
        this.b = i;
        this.d = evVar;
        this.e = str;
        this.f = zuVar;
        this.g = q0eVar;
    }

    public av(LaunchActivity launchActivity, int i, zm3 zm3Var, e eVar, qzc qzcVar, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = zm3Var;
        this.f = eVar;
        this.g = qzcVar;
        this.e = str;
    }
}
