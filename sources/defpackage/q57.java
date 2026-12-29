package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class q57 implements c67 {
    public final d67 a;
    public final c07 b;
    public final int c;

    public q57(d67 d67Var, c07 c07Var, int i) {
        this.a = d67Var;
        this.b = c07Var;
        this.c = i;
    }

    @Override
    public final void a(j47 j47Var) {
        byte[] bArr;
        int i;
        c07 c07Var = this.b;
        if (TextUtils.isEmpty(c07Var.a)) {
            tgg.g("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i2 = m96.a;
        String str = c07Var.a;
        i07 i07Var = new i07();
        l07 l07Var = new l07();
        List list = Collections.EMPTY_LIST;
        yr4 yr4Var = fv5.b;
        gj9 gj9Var = gj9.e;
        n07 n07Var = new n07();
        q07 q07Var = q07.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        cl2 cl2Var = new cl2((byte) 26, false);
        cl2Var.b = c07Var.r;
        q07 q07Var2 = new q07(cl2Var);
        CharSequence charSequence = c07Var.b;
        a17 a17Var = new a17();
        a17Var.f = c07Var.c;
        a17Var.g = c07Var.d;
        a17Var.n = c07Var.h;
        Bundle bundle = null;
        a17Var.i = m96.c(null);
        Bitmap bitmap = c07Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (c07Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    c07Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    tgg.h("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = c07Var.f;
        }
        if (bArr != null) {
            a17Var.b(bArr, 3);
        }
        Bundle bundle2 = c07Var.n;
        if (bundle2 != null) {
            bundle = new Bundle(bundle2);
        }
        boolean z = true;
        if (bundle != null && bundle.containsKey("android.media.extra.BT_FOLDER_TYPE")) {
            long j = bundle.getLong("android.media.extra.BT_FOLDER_TYPE");
            if (j != 0) {
                if (j == 1) {
                    i = 1;
                } else if (j == 2) {
                    i = 2;
                } else if (j == 3) {
                    i = 3;
                } else if (j == 4) {
                    i = 4;
                } else if (j == 5) {
                    i = 5;
                } else if (j == 6) {
                    i = 6;
                }
                a17Var.q = Integer.valueOf(i);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i = 0;
            a17Var.q = Integer.valueOf(i);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        a17Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            a17Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            a17Var.K = fv5.q(fv5.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            a17Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            a17Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            a17Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            a17Var.J = bundle;
        }
        a17Var.s = Boolean.TRUE;
        c17 c17Var = new c17(a17Var);
        if (l07Var.b != null && l07Var.a == null) {
            z = false;
        }
        wyh.q(z);
        u07 u07Var = new u07(str2, new j07(i07Var), null, new o07(n07Var), c17Var, q07Var2);
        d67 d67Var = this.a;
        we6 k = d67Var.j.k(j47Var, fv5.u(u07Var));
        k.b(new ay4(k, new wq(d67Var, j47Var, this.c), (byte) 0), new jg2(d67Var, (byte) 3));
    }
}
