package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class ba7 implements ma7 {
    public final na7 a;
    public final o47 b;
    public final int c;

    public ba7(na7 na7Var, o47 o47Var, int i) {
        this.a = na7Var;
        this.b = o47Var;
        this.c = i;
    }

    @Override
    public final void a(v87 v87Var) {
        byte[] bArr;
        int i;
        o47 o47Var = this.b;
        if (TextUtils.isEmpty(o47Var.a)) {
            v0e.g("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i2 = je6.a;
        String str = o47Var.a;
        u47 u47Var = new u47();
        x47 x47Var = new x47();
        List list = Collections.EMPTY_LIST;
        xu4 xu4Var = uz5.b;
        hp9 hp9Var = hp9.e;
        z47 z47Var = new z47();
        c57 c57Var = c57.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        re3 re3Var = new re3((byte) 21, false);
        re3Var.b = o47Var.r;
        c57 c57Var2 = new c57(re3Var);
        CharSequence charSequence = o47Var.b;
        m57 m57Var = new m57();
        m57Var.f = o47Var.c;
        m57Var.g = o47Var.d;
        m57Var.n = o47Var.h;
        Bundle bundle = null;
        m57Var.i = je6.c(null);
        Bitmap bitmap = o47Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (o47Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    o47Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    v0e.h("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = o47Var.f;
        }
        if (bArr != null) {
            m57Var.b(bArr, 3);
        }
        Bundle bundle2 = o47Var.n;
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
                m57Var.q = Integer.valueOf(i);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i = 0;
            m57Var.q = Integer.valueOf(i);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        m57Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            m57Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            m57Var.K = uz5.q(uz5.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            m57Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            m57Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            m57Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            m57Var.J = bundle;
        }
        m57Var.s = Boolean.TRUE;
        o57 o57Var = new o57(m57Var);
        if (x47Var.b != null && x47Var.a == null) {
            z = false;
        }
        nif.q(z);
        g57 g57Var = new g57(str2, new v47(u47Var), null, new a57(z47Var), o57Var, c57Var2);
        na7 na7Var = this.a;
        uj6 k = na7Var.j.k(v87Var, uz5.u(g57Var));
        k.b(new a15(k, new lq(na7Var, v87Var, this.c), (byte) 0), new zh2(na7Var, (byte) 3));
    }
}
