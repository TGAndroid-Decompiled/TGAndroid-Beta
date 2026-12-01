package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class h17 implements t17 {
    public final u17 a;
    public final rv6 b;
    public final int c;

    public h17(u17 u17Var, rv6 rv6Var, int i) {
        this.a = u17Var;
        this.b = rv6Var;
        this.c = i;
    }

    @Override
    public final void a(b07 b07Var) {
        byte[] bArr;
        rv6 rv6Var = this.b;
        if (TextUtils.isEmpty(rv6Var.a)) {
            ald.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = q56.a;
        String str = rv6Var.a;
        xv6 xv6Var = new xv6();
        aw6 aw6Var = new aw6();
        List list = Collections.EMPTY_LIST;
        nr5 nr5Var = pr5.b;
        ce9 ce9Var = ce9.e;
        cw6 cw6Var = new cw6();
        fw6 fw6Var = fw6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        vn3 vn3Var = new vn3((byte) 17, false);
        vn3Var.b = rv6Var.r;
        fw6 fw6Var2 = new fw6(vn3Var);
        CharSequence charSequence = rv6Var.b;
        pw6 pw6Var = new pw6();
        pw6Var.f = rv6Var.c;
        pw6Var.g = rv6Var.d;
        pw6Var.n = rv6Var.h;
        Bundle bundle = null;
        pw6Var.i = q56.c(null);
        Bitmap bitmap = rv6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (rv6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    rv6Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    ald.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = rv6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            pw6Var.b(bArr, 3);
        }
        Bundle bundle2 = rv6Var.n;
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
                pw6Var.q = Integer.valueOf(i2);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            pw6Var.q = Integer.valueOf(i2);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        pw6Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            pw6Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            pw6Var.K = pr5.q(pr5.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            pw6Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            pw6Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            pw6Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            pw6Var.J = bundle;
        }
        pw6Var.s = Boolean.TRUE;
        rw6 rw6Var = new rw6(pw6Var);
        if (aw6Var.b != null && aw6Var.a == null) {
            z = false;
        }
        x1f.p(z);
        jw6 jw6Var = new jw6(str2, new yv6(xv6Var), null, new dw6(cw6Var), rw6Var, fw6Var2);
        u17 u17Var = this.a;
        bb6 k = u17Var.j.k(b07Var, pr5.u(jw6Var));
        k.b(new wu4(k, new jp(u17Var, b07Var, this.c), (byte) 0), new sf2(u17Var, (byte) 4));
    }
}
