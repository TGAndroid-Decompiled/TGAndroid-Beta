package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class j37 implements v37 {
    public final w37 a;
    public final ux6 b;
    public final int c;

    public j37(w37 w37Var, ux6 ux6Var, int i) {
        this.a = w37Var;
        this.b = ux6Var;
        this.c = i;
    }

    @Override
    public final void a(d27 d27Var) {
        byte[] bArr;
        ux6 ux6Var = this.b;
        if (TextUtils.isEmpty(ux6Var.a)) {
            hod.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = e86.a;
        String str = ux6Var.a;
        ay6 ay6Var = new ay6();
        dy6 dy6Var = new dy6();
        List list = Collections.EMPTY_LIST;
        zt5 zt5Var = bu5.b;
        dh9 dh9Var = dh9.e;
        fy6 fy6Var = new fy6();
        iy6 iy6Var = iy6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        wo3 wo3Var = new wo3((byte) 17, false);
        wo3Var.b = ux6Var.r;
        iy6 iy6Var2 = new iy6(wo3Var);
        CharSequence charSequence = ux6Var.b;
        sy6 sy6Var = new sy6();
        sy6Var.f = ux6Var.c;
        sy6Var.g = ux6Var.d;
        sy6Var.n = ux6Var.h;
        Bundle bundle = null;
        sy6Var.i = e86.c(null);
        Bitmap bitmap = ux6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (ux6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    ux6Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    hod.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = ux6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            sy6Var.b(bArr, 3);
        }
        Bundle bundle2 = ux6Var.n;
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
                sy6Var.q = Integer.valueOf(i2);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            sy6Var.q = Integer.valueOf(i2);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        sy6Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            sy6Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            sy6Var.K = bu5.q(bu5.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            sy6Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            sy6Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            sy6Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            sy6Var.J = bundle;
        }
        sy6Var.s = Boolean.TRUE;
        uy6 uy6Var = new uy6(sy6Var);
        if (dy6Var.b != null && dy6Var.a == null) {
            z = false;
        }
        g5f.p(z);
        my6 my6Var = new my6(str2, new by6(ay6Var), null, new gy6(fy6Var), uy6Var, iy6Var2);
        w37 w37Var = this.a;
        pd6 k = w37Var.j.k(d27Var, bu5.u(my6Var));
        k.b(new gw4(k, new jq(w37Var, d27Var, this.c), (byte) 0), new ng2(w37Var, (byte) 4));
    }
}
