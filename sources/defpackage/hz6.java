package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class hz6 implements tz6 {
    public final uz6 a;
    public final rt6 b;
    public final int c;

    public hz6(uz6 uz6Var, rt6 rt6Var, int i) {
        this.a = uz6Var;
        this.b = rt6Var;
        this.c = i;
    }

    @Override
    public final void a(by6 by6Var) {
        byte[] bArr;
        rt6 rt6Var = this.b;
        if (TextUtils.isEmpty(rt6Var.a)) {
            bid.f("MediaSessionLegacyStub", "onAddQueueItem(): Media ID shouldn't be empty");
            return;
        }
        int i = p36.a;
        String str = rt6Var.a;
        xt6 xt6Var = new xt6();
        au6 au6Var = new au6();
        List list = Collections.EMPTY_LIST;
        mp5 mp5Var = op5.b;
        rb9 rb9Var = rb9.e;
        cu6 cu6Var = new cu6();
        fu6 fu6Var = fu6.d;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        zm3 zm3Var = new zm3((byte) 16, false);
        zm3Var.b = rt6Var.r;
        fu6 fu6Var2 = new fu6(zm3Var);
        CharSequence charSequence = rt6Var.b;
        pu6 pu6Var = new pu6();
        pu6Var.f = rt6Var.c;
        pu6Var.g = rt6Var.d;
        pu6Var.n = rt6Var.h;
        Bundle bundle = null;
        pu6Var.i = p36.c(null);
        Bitmap bitmap = rt6Var.e;
        if (bitmap == null) {
            bArr = null;
        } else {
            if (rt6Var.f == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                    rt6Var.f = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                    bid.g("MediaDescriptionCompat", "Failed to compress MediaDescriptionCompat artwork", e);
                }
            }
            bArr = rt6Var.f;
        }
        int i2 = 3;
        if (bArr != null) {
            pu6Var.b(bArr, 3);
        }
        Bundle bundle2 = rt6Var.n;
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
                pu6Var.q = Integer.valueOf(i2);
                bundle.remove("android.media.extra.BT_FOLDER_TYPE");
            }
            i2 = 0;
            pu6Var.q = Integer.valueOf(i2);
            bundle.remove("android.media.extra.BT_FOLDER_TYPE");
        }
        pu6Var.r = Boolean.FALSE;
        if (bundle != null && bundle.containsKey("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT")) {
            pu6Var.I = Integer.valueOf((int) bundle.getLong("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT"));
            bundle.remove("androidx.media3.session.EXTRAS_KEY_MEDIA_TYPE_COMPAT");
        }
        if (bundle != null && bundle.containsKey("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST")) {
            ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ID_LIST");
            stringArrayList.getClass();
            pu6Var.K = op5.q(op5.q(stringArrayList));
        }
        if (bundle != null && bundle.containsKey("androidx.media3.mediadescriptioncompat.title")) {
            pu6Var.a = bundle.getCharSequence("androidx.media3.mediadescriptioncompat.title");
            pu6Var.e = charSequence;
            bundle.remove("androidx.media3.mediadescriptioncompat.title");
        } else {
            pu6Var.a = charSequence;
        }
        if (bundle != null && !bundle.isEmpty()) {
            pu6Var.J = bundle;
        }
        pu6Var.s = Boolean.TRUE;
        ru6 ru6Var = new ru6(pu6Var);
        if (au6Var.b != null && au6Var.a == null) {
            z = false;
        }
        yye.p(z);
        ju6 ju6Var = new ju6(str2, new yt6(xt6Var), null, new du6(cu6Var), ru6Var, fu6Var2);
        uz6 uz6Var = this.a;
        a96 k = uz6Var.j.k(by6Var, op5.u(ju6Var));
        k.b(new ut4(k, new kp(uz6Var, by6Var, this.c), (byte) 0), new ye2(uz6Var, (byte) 4));
    }
}
