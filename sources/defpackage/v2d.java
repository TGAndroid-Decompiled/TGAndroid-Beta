package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class v2d extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final w2d e;

    public v2d(w2d w2dVar, String str) {
        this.e = w2dVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v2d.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        w2d w2dVar = this.e;
        if (str != null) {
            if (g11.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                jl9.r(strArr[0], sb);
            }
            w2dVar.x = true;
            w2dVar.y = strArr[0];
            String str2 = strArr[1];
            w2dVar.E = str2;
            if (str2.equals("hls")) {
                w2dVar.I = true;
            }
            if (w2dVar.s) {
                w2dVar.i();
            }
            w2dVar.j(false, true);
            w2dVar.g0.d(true, true);
        } else if (!isCancelled()) {
            w2dVar.h();
        }
    }
}
