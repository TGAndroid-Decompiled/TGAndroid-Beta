package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class n57 implements y57 {
    public final z57 a;
    public final xz6 b;
    public final int c;

    public n57(z57 z57Var, xz6 xz6Var, int i) {
        this.a = z57Var;
        this.b = xz6Var;
        this.c = i;
    }

    @Override
    public final void a(g47 g47Var) {
        byte[] bArr;
        xz6 xz6Var = this.b;
        if (TextUtils.isEmpty(xz6Var.a)) {
            rtd.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = r96.a;
        String str = xz6Var.a;
        d07 d07Var = new d07();
        g07 g07Var = new g07();
        List list = Collections.EMPTY_LIST;
        jv5 jv5Var = lv5.b;
        gk9 gk9Var = gk9.e;
        i07 i07Var = new i07();
        l07 l07Var = l07.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        ue3 ue3Var = new ue3((byte) 18, false);
        ue3Var.b = xz6Var.r;
        l07 l07Var2 = new l07(ue3Var);
        CharSequence charSequence = xz6Var.b;
        v07 v07Var = new v07();
        v07Var.f = xz6Var.c;
        v07Var.g = xz6Var.d;
        v07Var.n = xz6Var.h;
        Bundle bundle = null;
        v07Var.i = r96.c(null);
        Bitmap bitmap = xz6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (xz6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    xz6Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    rtd.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = xz6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            v07Var.b(bArr, 3);
        }
        Bundle bundle2 = xz6Var.n;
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
                v07Var.q = Integer.valueOf(i2);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            v07Var.q = Integer.valueOf(i2);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        v07Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            v07Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            v07Var.K = lv5.q(lv5.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            v07Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            v07Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            v07Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            v07Var.J = bundle;
        }
        v07Var.s = Boolean.TRUE;
        x07 x07Var = new x07(v07Var);
        if (g07Var.b != null && g07Var.a == null) {
            z = false;
        }
        uaf.p(z);
        p07 p07Var = new p07(str2, new e07(d07Var), null, new j07(i07Var), x07Var, l07Var2);
        z57 z57Var = this.a;
        cf6 k = z57Var.j.k(g47Var, lv5.u(p07Var));
        k.b(new dx4(k, new kq(z57Var, g47Var, this.c), (byte) 0), new wg2(z57Var, (byte) 4));
    }
}
