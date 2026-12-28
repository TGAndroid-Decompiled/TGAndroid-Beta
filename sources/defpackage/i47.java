package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class i47 implements u47 {
    public final v47 a;
    public final vy6 b;
    public final int c;

    public i47(v47 v47Var, vy6 vy6Var, int i) {
        this.a = v47Var;
        this.b = vy6Var;
        this.c = i;
    }

    @Override
    public final void a(c37 c37Var) {
        byte[] bArr;
        int i;
        vy6 vy6Var = this.b;
        if (TextUtils.isEmpty(vy6Var.a)) {
            cdg.g("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i2 = i96.a;
        String str = vy6Var.a;
        bz6 bz6Var = new bz6();
        ez6 ez6Var = new ez6();
        List list = Collections.EMPTY_LIST;
        xr4 xr4Var = dv5.b;
        oh9 oh9Var = oh9.e;
        gz6 gz6Var = new gz6();
        jz6 jz6Var = jz6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        bl2 bl2Var = new bl2((byte) 26, false);
        bl2Var.b = vy6Var.r;
        jz6 jz6Var2 = new jz6(bl2Var);
        CharSequence charSequence = vy6Var.b;
        tz6 tz6Var = new tz6();
        tz6Var.f = vy6Var.c;
        tz6Var.g = vy6Var.d;
        tz6Var.n = vy6Var.h;
        Bundle bundle = null;
        tz6Var.i = i96.c(null);
        Bitmap bitmap = vy6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (vy6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    vy6Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    cdg.h("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = vy6Var.f;
        }
        if (bArr != null) {
            tz6Var.b(bArr, 3);
        }
        Bundle bundle2 = vy6Var.n;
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
                tz6Var.q = Integer.valueOf(i);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i = 0;
            tz6Var.q = Integer.valueOf(i);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        tz6Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            tz6Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            tz6Var.K = dv5.q(dv5.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            tz6Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            tz6Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            tz6Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            tz6Var.J = bundle;
        }
        tz6Var.s = Boolean.TRUE;
        vz6 vz6Var = new vz6(tz6Var);
        if (ez6Var.b != null && ez6Var.a == null) {
            z = false;
        }
        evh.q(z);
        nz6 nz6Var = new nz6(str2, new cz6(bz6Var), null, new hz6(gz6Var), vz6Var, jz6Var2);
        v47 v47Var = this.a;
        se6 k = v47Var.j.k(c37Var, dv5.u(nz6Var));
        k.b(new zx4(k, new wq(v47Var, c37Var, this.c), (byte) 0), new ig2(v47Var, (byte) 3));
    }
}
