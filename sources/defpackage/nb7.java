package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class nb7 implements zb7 {
    public final ac7 a;
    public final a67 b;
    public final int c;

    public nb7(ac7 ac7Var, a67 a67Var, int i) {
        this.a = ac7Var;
        this.b = a67Var;
        this.c = i;
    }

    @Override
    public final void a(ha7 ha7Var) {
        byte[] bArr;
        int i;
        a67 a67Var = this.b;
        if (TextUtils.isEmpty(a67Var.a)) {
            j3e.g("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i2 = sf6.a;
        String str = a67Var.a;
        g67 g67Var = new g67();
        j67 j67Var = new j67();
        List list = Collections.EMPTY_LIST;
        bw4 bw4Var = b16.b;
        zq9 zq9Var = zq9.e;
        l67 l67Var = new l67();
        o67 o67Var = o67.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        b73 b73Var = new b73((byte) 22, false);
        b73Var.b = a67Var.r;
        o67 o67Var2 = new o67(b73Var);
        CharSequence charSequence = a67Var.b;
        y67 y67Var = new y67();
        y67Var.f = a67Var.c;
        y67Var.g = a67Var.d;
        y67Var.n = a67Var.h;
        Bundle bundle = null;
        y67Var.i = sf6.c(null);
        Bitmap bitmap = a67Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (a67Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    a67Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    j3e.h("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = a67Var.f;
        }
        if (bArr != null) {
            y67Var.b(bArr, 3);
        }
        Bundle bundle2 = a67Var.n;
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
                y67Var.q = Integer.valueOf(i);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i = 0;
            y67Var.q = Integer.valueOf(i);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        y67Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            y67Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            y67Var.K = b16.q(b16.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            y67Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            y67Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            y67Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            y67Var.J = bundle;
        }
        y67Var.s = Boolean.TRUE;
        a77 a77Var = new a77(y67Var);
        if (j67Var.b != null && j67Var.a == null) {
            z = false;
        }
        alf.q(z);
        s67 s67Var = new s67(str2, new h67(g67Var), null, new m67(l67Var), a77Var, o67Var2);
        ac7 ac7Var = this.a;
        dl6 k = ac7Var.j.k(ha7Var, b16.u(s67Var));
        k.b(new f25(k, new lr(ac7Var, ha7Var, this.c), (byte) 0), new dj2(ac7Var, (byte) 3));
    }
}
