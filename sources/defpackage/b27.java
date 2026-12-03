package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class b27 implements n27 {
    public final o27 a;
    public final lw6 b;
    public final int c;

    public b27(o27 o27Var, lw6 lw6Var, int i) {
        this.a = o27Var;
        this.b = lw6Var;
        this.c = i;
    }

    @Override
    public final void a(u07 u07Var) {
        byte[] bArr;
        lw6 lw6Var = this.b;
        if (TextUtils.isEmpty(lw6Var.a)) {
            amd.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = l66.a;
        String str = lw6Var.a;
        rw6 rw6Var = new rw6();
        uw6 uw6Var = new uw6();
        List list = Collections.EMPTY_LIST;
        is5 is5Var = ks5.b;
        te9 te9Var = te9.e;
        ww6 ww6Var = new ww6();
        zw6 zw6Var = zw6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        oo3 oo3Var = new oo3((byte) 17, false);
        oo3Var.b = lw6Var.r;
        zw6 zw6Var2 = new zw6(oo3Var);
        CharSequence charSequence = lw6Var.b;
        jx6 jx6Var = new jx6();
        jx6Var.f = lw6Var.c;
        jx6Var.g = lw6Var.d;
        jx6Var.n = lw6Var.h;
        Bundle bundle = null;
        jx6Var.i = l66.c(null);
        Bitmap bitmap = lw6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (lw6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    lw6Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    amd.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = lw6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            jx6Var.b(bArr, 3);
        }
        Bundle bundle2 = lw6Var.n;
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
                jx6Var.q = Integer.valueOf(i2);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            jx6Var.q = Integer.valueOf(i2);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        jx6Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            jx6Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            jx6Var.K = ks5.q(ks5.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            jx6Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            jx6Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            jx6Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            jx6Var.J = bundle;
        }
        jx6Var.s = Boolean.TRUE;
        lx6 lx6Var = new lx6(jx6Var);
        if (uw6Var.b != null && uw6Var.a == null) {
            z = false;
        }
        v2f.p(z);
        dx6 dx6Var = new dx6(str2, new sw6(rw6Var), null, new xw6(ww6Var), lx6Var, zw6Var2);
        o27 o27Var = this.a;
        wb6 k = o27Var.j.k(u07Var, ks5.u(dx6Var));
        k.b(new qv4(k, new xp(o27Var, u07Var, this.c), (byte) 0), new gg2(o27Var, (byte) 4));
    }
}
