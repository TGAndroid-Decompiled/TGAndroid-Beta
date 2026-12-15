package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class f47 implements q47 {
    public final r47 a;
    public final py6 b;
    public final int c;

    public f47(r47 r47Var, py6 py6Var, int i) {
        this.a = r47Var;
        this.b = py6Var;
        this.c = i;
    }

    @Override
    public final void a(x27 x27Var) {
        byte[] bArr;
        py6 py6Var = this.b;
        if (TextUtils.isEmpty(py6Var.a)) {
            zpd.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = a96.a;
        String str = py6Var.a;
        vy6 vy6Var = new vy6();
        yy6 yy6Var = new yy6();
        List list = Collections.EMPTY_LIST;
        uu5 uu5Var = wu5.b;
        fi9 fi9Var = fi9.e;
        az6 az6Var = new az6();
        dz6 dz6Var = dz6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        jp3 jp3Var = new jp3((byte) 17, false);
        jp3Var.b = py6Var.r;
        dz6 dz6Var2 = new dz6(jp3Var);
        CharSequence charSequence = py6Var.b;
        nz6 nz6Var = new nz6();
        nz6Var.f = py6Var.c;
        nz6Var.g = py6Var.d;
        nz6Var.n = py6Var.h;
        Bundle bundle = null;
        nz6Var.i = a96.c(null);
        Bitmap bitmap = py6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (py6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    py6Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    zpd.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = py6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            nz6Var.b(bArr, 3);
        }
        Bundle bundle2 = py6Var.n;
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
                nz6Var.q = Integer.valueOf(i2);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            nz6Var.q = Integer.valueOf(i2);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        nz6Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            nz6Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            nz6Var.K = wu5.q(wu5.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            nz6Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            nz6Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            nz6Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            nz6Var.J = bundle;
        }
        nz6Var.s = Boolean.TRUE;
        pz6 pz6Var = new pz6(nz6Var);
        if (yy6Var.b != null && yy6Var.a == null) {
            z = false;
        }
        a7f.p(z);
        hz6 hz6Var = new hz6(str2, new wy6(vy6Var), null, new bz6(az6Var), pz6Var, dz6Var2);
        r47 r47Var = this.a;
        le6 k = r47Var.j.k(x27Var, wu5.u(hz6Var));
        k.b(new tw4(k, new kq(r47Var, x27Var, this.c), (byte) 0), new wg2(r47Var, (byte) 4));
    }
}
