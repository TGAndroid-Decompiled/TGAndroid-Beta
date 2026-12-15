package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class j47 implements u47 {
    public final v47 a;
    public final ty6 b;
    public final int c;

    public j47(v47 v47Var, ty6 ty6Var, int i) {
        this.a = v47Var;
        this.b = ty6Var;
        this.c = i;
    }

    @Override
    public final void a(b37 b37Var) {
        byte[] bArr;
        ty6 ty6Var = this.b;
        if (TextUtils.isEmpty(ty6Var.a)) {
            lqd.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = d96.a;
        String str = ty6Var.a;
        zy6 zy6Var = new zy6();
        cz6 cz6Var = new cz6();
        List list = Collections.EMPTY_LIST;
        xu5 xu5Var = zu5.b;
        ji9 ji9Var = ji9.e;
        ez6 ez6Var = new ez6();
        hz6 hz6Var = hz6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        lp3 lp3Var = new lp3((byte) 17, false);
        lp3Var.b = ty6Var.r;
        hz6 hz6Var2 = new hz6(lp3Var);
        CharSequence charSequence = ty6Var.b;
        rz6 rz6Var = new rz6();
        rz6Var.f = ty6Var.c;
        rz6Var.g = ty6Var.d;
        rz6Var.n = ty6Var.h;
        Bundle bundle = null;
        rz6Var.i = d96.c(null);
        Bitmap bitmap = ty6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (ty6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    ty6Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    lqd.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = ty6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            rz6Var.b(bArr, 3);
        }
        Bundle bundle2 = ty6Var.n;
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
                rz6Var.q = Integer.valueOf(i2);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            rz6Var.q = Integer.valueOf(i2);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        rz6Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            rz6Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            rz6Var.K = zu5.q(zu5.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            rz6Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            rz6Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            rz6Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            rz6Var.J = bundle;
        }
        rz6Var.s = Boolean.TRUE;
        tz6 tz6Var = new tz6(rz6Var);
        if (cz6Var.b != null && cz6Var.a == null) {
            z = false;
        }
        m7f.p(z);
        lz6 lz6Var = new lz6(str2, new az6(zy6Var), null, new fz6(ez6Var), tz6Var, hz6Var2);
        v47 v47Var = this.a;
        oe6 k = v47Var.j.k(b37Var, zu5.u(lz6Var));
        k.b(new ww4(k, new kq(v47Var, b37Var, this.c), (byte) 0), new wg2(v47Var, (byte) 4));
    }
}
