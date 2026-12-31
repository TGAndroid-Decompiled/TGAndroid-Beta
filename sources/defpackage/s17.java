package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class s17 implements f27 {
    public final g27 a;
    public final fw6 b;
    public final int c;

    public s17(g27 g27Var, fw6 fw6Var, int i) {
        this.a = g27Var;
        this.b = fw6Var;
        this.c = i;
    }

    @Override
    public final void a(l07 l07Var) {
        byte[] bArr;
        int i;
        fw6 fw6Var = this.b;
        if (TextUtils.isEmpty(fw6Var.a)) {
            log.g("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i2 = b66.a;
        String str = fw6Var.a;
        lw6 lw6Var = new lw6();
        ow6 ow6Var = new ow6();
        List list = Collections.EMPTY_LIST;
        mp4 mp4Var = vr5.b;
        wd9 wd9Var = wd9.e;
        qw6 qw6Var = new qw6();
        tw6 tw6Var = tw6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        oh2 oh2Var = new oh2((byte) 29, false);
        oh2Var.b = fw6Var.r;
        tw6 tw6Var2 = new tw6(oh2Var);
        CharSequence charSequence = fw6Var.b;
        cx6 cx6Var = new cx6();
        cx6Var.f = fw6Var.c;
        cx6Var.g = fw6Var.d;
        cx6Var.n = fw6Var.h;
        Bundle bundle = null;
        cx6Var.i = b66.c(null);
        Bitmap bitmap = fw6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (fw6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    fw6Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    log.h("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = fw6Var.f;
        }
        if (bArr != null) {
            cx6Var.b(bArr, 3);
        }
        Bundle bundle2 = fw6Var.n;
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
                cx6Var.q = Integer.valueOf(i);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i = 0;
            cx6Var.q = Integer.valueOf(i);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        cx6Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            cx6Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            cx6Var.K = vr5.q(vr5.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            cx6Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            cx6Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            cx6Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            cx6Var.J = bundle;
        }
        cx6Var.s = Boolean.TRUE;
        ex6 ex6Var = new ex6(cx6Var);
        if (ow6Var.b != null && ow6Var.a == null) {
            z = false;
        }
        a7i.q(z);
        ww6 ww6Var = new ww6(str2, new mw6(lw6Var), null, new rw6(qw6Var), ex6Var, tw6Var2);
        g27 g27Var = this.a;
        ib6 k = g27Var.j.k(l07Var, vr5.u(ww6Var));
        k.b(new kv4(k, new yq(g27Var, l07Var, this.c), (byte) 0), new xe2(g27Var, (byte) 3));
    }
}
