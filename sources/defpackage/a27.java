package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class a27 implements m27 {
    public final n27 a;
    public final kw6 b;
    public final int c;

    public a27(n27 n27Var, kw6 kw6Var, int i) {
        this.a = n27Var;
        this.b = kw6Var;
        this.c = i;
    }

    @Override
    public final void a(u07 u07Var) {
        byte[] bArr;
        kw6 kw6Var = this.b;
        if (TextUtils.isEmpty(kw6Var.a)) {
            bmd.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = k66.a;
        String str = kw6Var.a;
        qw6 qw6Var = new qw6();
        tw6 tw6Var = new tw6();
        List list = Collections.EMPTY_LIST;
        hs5 hs5Var = js5.b;
        te9 te9Var = te9.e;
        vw6 vw6Var = new vw6();
        yw6 yw6Var = yw6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        no3 no3Var = new no3((byte) 17, false);
        no3Var.b = kw6Var.r;
        yw6 yw6Var2 = new yw6(no3Var);
        CharSequence charSequence = kw6Var.b;
        ix6 ix6Var = new ix6();
        ix6Var.f = kw6Var.c;
        ix6Var.g = kw6Var.d;
        ix6Var.n = kw6Var.h;
        Bundle bundle = null;
        ix6Var.i = k66.c(null);
        Bitmap bitmap = kw6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (kw6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    kw6Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    bmd.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = kw6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            ix6Var.b(bArr, 3);
        }
        Bundle bundle2 = kw6Var.n;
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
                ix6Var.q = Integer.valueOf(i2);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            ix6Var.q = Integer.valueOf(i2);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        ix6Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            ix6Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            ix6Var.K = js5.q(js5.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            ix6Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            ix6Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            ix6Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            ix6Var.J = bundle;
        }
        ix6Var.s = Boolean.TRUE;
        kx6 kx6Var = new kx6(ix6Var);
        if (tw6Var.b != null && tw6Var.a == null) {
            z = false;
        }
        w2f.p(z);
        cx6 cx6Var = new cx6(str2, new rw6(qw6Var), null, new ww6(vw6Var), kx6Var, yw6Var2);
        n27 n27Var = this.a;
        vb6 k = n27Var.j.k(u07Var, js5.u(cx6Var));
        k.b(new pv4(k, new wp(n27Var, u07Var, this.c), (byte) 0), new fg2(n27Var, (byte) 4));
    }
}
