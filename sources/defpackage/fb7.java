package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class fb7 implements rb7 {
    public final sb7 a;
    public final t57 b;
    public final int c;

    public fb7(sb7 sb7Var, t57 t57Var, int i) {
        this.a = sb7Var;
        this.b = t57Var;
        this.c = i;
    }

    @Override
    public final void a(z97 z97Var) {
        byte[] bArr;
        int i;
        t57 t57Var = this.b;
        if (TextUtils.isEmpty(t57Var.a)) {
            rmf.g("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i2 = kf6.a;
        String str = t57Var.a;
        z57 z57Var = new z57();
        c67 c67Var = new c67();
        List list = Collections.EMPTY_LIST;
        vv4 vv4Var = t06.b;
        tq9 tq9Var = tq9.e;
        e67 e67Var = new e67();
        h67 h67Var = h67.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        t63 t63Var = new t63((byte) 22, false);
        t63Var.b = t57Var.r;
        h67 h67Var2 = new h67(t63Var);
        CharSequence charSequence = t57Var.b;
        r67 r67Var = new r67();
        r67Var.f = t57Var.c;
        r67Var.g = t57Var.d;
        r67Var.n = t57Var.h;
        Bundle bundle = null;
        r67Var.i = kf6.c(null);
        Bitmap bitmap = t57Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (t57Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    t57Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    rmf.h("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = t57Var.f;
        }
        if (bArr != null) {
            r67Var.b(bArr, 3);
        }
        Bundle bundle2 = t57Var.n;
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
                r67Var.q = Integer.valueOf(i);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i = 0;
            r67Var.q = Integer.valueOf(i);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        r67Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            r67Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            r67Var.K = t06.q(t06.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            r67Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            r67Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            r67Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            r67Var.J = bundle;
        }
        r67Var.s = Boolean.TRUE;
        t67 t67Var = new t67(r67Var);
        if (c67Var.b != null && c67Var.a == null) {
            z = false;
        }
        i4h.q(z);
        l67 l67Var = new l67(str2, new a67(z57Var), null, new f67(e67Var), t67Var, h67Var2);
        sb7 sb7Var = this.a;
        xk6 k = sb7Var.j.k(z97Var, t06.u(l67Var));
        k.b(new z15(k, new jr(sb7Var, z97Var, this.c), (byte) 0), new ui2(sb7Var, (byte) 3));
    }
}
