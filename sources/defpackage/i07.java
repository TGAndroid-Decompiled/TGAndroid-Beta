package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class i07 implements u07 {
    public final v07 a;
    public final tu6 b;
    public final int c;

    public i07(v07 v07Var, tu6 tu6Var, int i) {
        this.a = v07Var;
        this.b = tu6Var;
        this.c = i;
    }

    @Override
    public final void a(cz6 cz6Var) {
        byte[] bArr;
        tu6 tu6Var = this.b;
        if (TextUtils.isEmpty(tu6Var.a)) {
            xjd.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = s46.a;
        String str = tu6Var.a;
        zu6 zu6Var = new zu6();
        cv6 cv6Var = new cv6();
        List list = Collections.EMPTY_LIST;
        qq5 qq5Var = sq5.b;
        yc9 yc9Var = yc9.e;
        ev6 ev6Var = new ev6();
        hv6 hv6Var = hv6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        cn3 cn3Var = new cn3((byte) 17, false);
        cn3Var.b = tu6Var.r;
        hv6 hv6Var2 = new hv6(cn3Var);
        CharSequence charSequence = tu6Var.b;
        rv6 rv6Var = new rv6();
        rv6Var.f = tu6Var.c;
        rv6Var.g = tu6Var.d;
        rv6Var.n = tu6Var.h;
        Bundle bundle = null;
        rv6Var.i = s46.c(null);
        Bitmap bitmap = tu6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (tu6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    tu6Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    xjd.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = tu6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            rv6Var.b(bArr, 3);
        }
        Bundle bundle2 = tu6Var.n;
        if (bundle2 != null) {
            bundle = new Bundle(bundle2);
        }
        boolean z = true;
        if (bundle != null && bundle.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            long j = bundle.getLong("android.media.extra.BT_FOLDER_TYPE");
            if (j != 0) {
                if (j == 1) {
                    i2 = 1;
                } else if (j == 2) {
                    i2 = 2;
                } else if (j != 3) {
                    if (j == 4) {
                        i2 = 4;
                    } else if (j == 5) {
                        i2 = 5;
                    } else if (j == 6) {
                        i2 = 6;
                    }
                }
                rv6Var.q = Integer.valueOf(i2);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            rv6Var.q = Integer.valueOf(i2);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        rv6Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            rv6Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            rv6Var.K = sq5.q(sq5.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            rv6Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            rv6Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            rv6Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            rv6Var.J = bundle;
        }
        rv6Var.s = Boolean.TRUE;
        tv6 tv6Var = new tv6(rv6Var);
        if (cv6Var.b != null && cv6Var.a == null) {
            z = false;
        }
        u0f.p(z);
        lv6 lv6Var = new lv6(str2, new av6(zu6Var), null, new fv6(ev6Var), tv6Var, hv6Var2);
        v07 v07Var = this.a;
        da6 k = v07Var.j.k(cz6Var, sq5.u(lv6Var));
        k.b(new zt4(k, new kp(v07Var, cz6Var, this.c), (byte) 0), new ze2(v07Var, (byte) 4));
    }
}
