package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class v37 implements h47 {
    public final i47 a;
    public final gy6 b;
    public final int c;

    public v37(i47 i47Var, gy6 gy6Var, int i) {
        this.a = i47Var;
        this.b = gy6Var;
        this.c = i;
    }

    @Override
    public final void a(p27 p27Var) {
        byte[] bArr;
        gy6 gy6Var = this.b;
        if (TextUtils.isEmpty(gy6Var.a)) {
            ood.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = g86.a;
        String str = gy6Var.a;
        my6 my6Var = new my6();
        py6 py6Var = new py6();
        List list = Collections.EMPTY_LIST;
        au5 au5Var = cu5.b;
        mh9 mh9Var = mh9.e;
        ry6 ry6Var = new ry6();
        uy6 uy6Var = uy6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        xo3 xo3Var = new xo3((byte) 17, false);
        xo3Var.b = gy6Var.r;
        uy6 uy6Var2 = new uy6(xo3Var);
        CharSequence charSequence = gy6Var.b;
        ez6 ez6Var = new ez6();
        ez6Var.f = gy6Var.c;
        ez6Var.g = gy6Var.d;
        ez6Var.n = gy6Var.h;
        Bundle bundle = null;
        ez6Var.i = g86.c(null);
        Bitmap bitmap = gy6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (gy6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    gy6Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    ood.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = gy6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            ez6Var.b(bArr, 3);
        }
        Bundle bundle2 = gy6Var.n;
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
                ez6Var.q = Integer.valueOf(i2);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            ez6Var.q = Integer.valueOf(i2);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        ez6Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            ez6Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            ez6Var.K = cu5.q(cu5.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            ez6Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            ez6Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            ez6Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            ez6Var.J = bundle;
        }
        ez6Var.s = Boolean.TRUE;
        gz6 gz6Var = new gz6(ez6Var);
        if (py6Var.b != null && py6Var.a == null) {
            z = false;
        }
        p5f.p(z);
        yy6 yy6Var = new yy6(str2, new ny6(my6Var), null, new sy6(ry6Var), gz6Var, uy6Var2);
        i47 i47Var = this.a;
        qd6 k = i47Var.j.k(p27Var, cu5.u(yy6Var));
        k.b(new iw4(k, new jq(i47Var, p27Var, this.c), (byte) 0), new og2(i47Var, (byte) 4));
    }
}
