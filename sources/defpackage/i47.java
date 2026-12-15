package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class i47 implements t47 {
    public final u47 a;
    public final sy6 b;
    public final int c;

    public i47(u47 u47Var, sy6 sy6Var, int i) {
        this.a = u47Var;
        this.b = sy6Var;
        this.c = i;
    }

    @Override
    public final void a(a37 a37Var) {
        byte[] bArr;
        sy6 sy6Var = this.b;
        if (TextUtils.isEmpty(sy6Var.a)) {
            jqd.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = c96.a;
        String str = sy6Var.a;
        yy6 yy6Var = new yy6();
        bz6 bz6Var = new bz6();
        List list = Collections.EMPTY_LIST;
        wu5 wu5Var = yu5.b;
        ii9 ii9Var = ii9.e;
        dz6 dz6Var = new dz6();
        gz6 gz6Var = gz6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        lp3 lp3Var = new lp3((byte) 17, false);
        lp3Var.b = sy6Var.r;
        gz6 gz6Var2 = new gz6(lp3Var);
        CharSequence charSequence = sy6Var.b;
        qz6 qz6Var = new qz6();
        qz6Var.f = sy6Var.c;
        qz6Var.g = sy6Var.d;
        qz6Var.n = sy6Var.h;
        Bundle bundle = null;
        qz6Var.i = c96.c(null);
        Bitmap bitmap = sy6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (sy6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    sy6Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    jqd.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = sy6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            qz6Var.b(bArr, 3);
        }
        Bundle bundle2 = sy6Var.n;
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
                qz6Var.q = Integer.valueOf(i2);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            qz6Var.q = Integer.valueOf(i2);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        qz6Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            qz6Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            qz6Var.K = yu5.q(yu5.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            qz6Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            qz6Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            qz6Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            qz6Var.J = bundle;
        }
        qz6Var.s = Boolean.TRUE;
        sz6 sz6Var = new sz6(qz6Var);
        if (bz6Var.b != null && bz6Var.a == null) {
            z = false;
        }
        k7f.p(z);
        kz6 kz6Var = new kz6(str2, new zy6(yy6Var), null, new ez6(dz6Var), sz6Var, gz6Var2);
        u47 u47Var = this.a;
        ne6 k = u47Var.j.k(a37Var, yu5.u(kz6Var));
        k.b(new vw4(k, new kq(u47Var, a37Var, this.c), (byte) 0), new wg2(u47Var, (byte) 4));
    }
}
