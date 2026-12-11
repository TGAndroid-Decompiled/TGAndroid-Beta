package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class f7d extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final g7d e;

    public f7d(g7d g7dVar, String str) {
        this.e = g7dVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f7d.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        g7d g7dVar = this.e;
        if (str != null) {
            if (o21.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                gp9.s(strArr[0], sb);
            }
            g7dVar.x = true;
            g7dVar.y = strArr[0];
            String str2 = strArr[1];
            g7dVar.E = str2;
            if (str2.equals("hls")) {
                g7dVar.I = true;
            }
            if (g7dVar.s) {
                g7dVar.i();
            }
            g7dVar.j(false, true);
            g7dVar.g0.d(true, true);
        } else if (!isCancelled()) {
            g7dVar.h();
        }
    }
}
