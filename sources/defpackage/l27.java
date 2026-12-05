package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class l27 implements x27 {
    public final y27 a;
    public final vw6 b;
    public final int c;

    public l27(y27 y27Var, vw6 vw6Var, int i) {
        this.a = y27Var;
        this.b = vw6Var;
        this.c = i;
    }

    @Override
    public final void a(f17 f17Var) {
        byte[] bArr;
        vw6 vw6Var = this.b;
        if (TextUtils.isEmpty(vw6Var.a)) {
            qnd.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = u66.a;
        String str = vw6Var.a;
        bx6 bx6Var = new bx6();
        ex6 ex6Var = new ex6();
        List list = Collections.EMPTY_LIST;
        ps5 ps5Var = rs5.b;
        yf9 yf9Var = yf9.e;
        gx6 gx6Var = new gx6();
        jx6 jx6Var = jx6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        oo3 oo3Var = new oo3((byte) 17, false);
        oo3Var.b = vw6Var.r;
        jx6 jx6Var2 = new jx6(oo3Var);
        CharSequence charSequence = vw6Var.b;
        tx6 tx6Var = new tx6();
        tx6Var.f = vw6Var.c;
        tx6Var.g = vw6Var.d;
        tx6Var.n = vw6Var.h;
        Bundle bundle = null;
        tx6Var.i = u66.c(null);
        Bitmap bitmap = vw6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (vw6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    vw6Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    qnd.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = vw6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            tx6Var.b(bArr, 3);
        }
        Bundle bundle2 = vw6Var.n;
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
                tx6Var.q = Integer.valueOf(i2);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            tx6Var.q = Integer.valueOf(i2);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        tx6Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            tx6Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            tx6Var.K = rs5.q(rs5.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            tx6Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            tx6Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            tx6Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            tx6Var.J = bundle;
        }
        tx6Var.s = Boolean.TRUE;
        vx6 vx6Var = new vx6(tx6Var);
        if (ex6Var.b != null && ex6Var.a == null) {
            z = false;
        }
        q4f.p(z);
        nx6 nx6Var = new nx6(str2, new cx6(bx6Var), null, new hx6(gx6Var), vx6Var, jx6Var2);
        y27 y27Var = this.a;
        gc6 k = y27Var.j.k(f17Var, rs5.u(nx6Var));
        k.b(new yv4(k, new xp(y27Var, f17Var, this.c), (byte) 0), new fg2(y27Var, (byte) 4));
    }
}
