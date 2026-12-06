package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.CountDownLatch;
public final class u6d extends AsyncTask {
    public static final int f = 0;
    public final String a;
    public final CountDownLatch b = new CountDownLatch(1);
    public final String[] c = new String[2];
    public String d;
    public final v6d e;

    public u6d(v6d v6dVar, String str) {
        this.e = v6dVar;
        this.a = str;
    }

    @Override
    public final java.lang.Object doInBackground(java.lang.Object[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u6d.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    @Override
    public final void onPostExecute(Object obj) {
        String[] strArr = (String[]) obj;
        String str = strArr[0];
        v6d v6dVar = this.e;
        if (str != null) {
            if (j21.a) {
                StringBuilder sb = new StringBuilder("start play youtube video ");
                sb.append(strArr[1]);
                sb.append(" ");
                to9.s(strArr[0], sb);
            }
            v6dVar.x = true;
            v6dVar.y = strArr[0];
            String str2 = strArr[1];
            v6dVar.E = str2;
            if (str2.equals("hls")) {
                v6dVar.I = true;
            }
            if (v6dVar.s) {
                v6dVar.i();
            }
            v6dVar.j(false, true);
            v6dVar.g0.d(true, true);
        } else if (!isCancelled()) {
            v6dVar.h();
        }
    }
}
