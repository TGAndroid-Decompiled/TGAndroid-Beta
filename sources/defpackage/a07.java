package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class a07 implements m07 {
    public final n07 a;
    public final lu6 b;
    public final int c;

    public a07(n07 n07Var, lu6 lu6Var, int i) {
        this.a = n07Var;
        this.b = lu6Var;
        this.c = i;
    }

    @Override
    public final void a(uy6 uy6Var) {
        byte[] bArr;
        lu6 lu6Var = this.b;
        if (TextUtils.isEmpty(lu6Var.a)) {
            rid.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = k46.a;
        String str = lu6Var.a;
        ru6 ru6Var = new ru6();
        uu6 uu6Var = new uu6();
        List list = Collections.EMPTY_LIST;
        iq5 iq5Var = kq5.b;
        bc9 bc9Var = bc9.e;
        wu6 wu6Var = new wu6();
        zu6 zu6Var = zu6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        wn3 wn3Var = new wn3((byte) 17, false);
        wn3Var.b = lu6Var.r;
        zu6 zu6Var2 = new zu6(wn3Var);
        CharSequence charSequence = lu6Var.b;
        jv6 jv6Var = new jv6();
        jv6Var.f = lu6Var.c;
        jv6Var.g = lu6Var.d;
        jv6Var.n = lu6Var.h;
        Bundle bundle = null;
        jv6Var.i = k46.c(null);
        Bitmap bitmap = lu6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (lu6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    lu6Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    rid.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = lu6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            jv6Var.b(bArr, 3);
        }
        Bundle bundle2 = lu6Var.n;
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
                jv6Var.q = Integer.valueOf(i2);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            jv6Var.q = Integer.valueOf(i2);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        jv6Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            jv6Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            jv6Var.K = kq5.q(kq5.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            jv6Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            jv6Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            jv6Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            jv6Var.J = bundle;
        }
        jv6Var.s = Boolean.TRUE;
        lv6 lv6Var = new lv6(jv6Var);
        if (uu6Var.b != null && uu6Var.a == null) {
            z = false;
        }
        kze.p(z);
        dv6 dv6Var = new dv6(str2, new su6(ru6Var), null, new xu6(wu6Var), lv6Var, zu6Var2);
        n07 n07Var = this.a;
        v96 k = n07Var.j.k(uy6Var, kq5.u(dv6Var));
        k.b(new zt4(k, new kq(n07Var, uy6Var, this.c), (byte) 0), new vf2(n07Var, (byte) 4));
    }
}
